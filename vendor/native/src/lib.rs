pub mod hwid;

use jni::objects::{JClass, JString};
use jni::sys::{jboolean, jstring};
use jni::JNIEnv;
use std::sync::RwLock;
use std::time::{SystemTime, UNIX_EPOCH};

/// 20-byte repeating XOR key for `initialize(token)` timestamp decoding.
pub const KEY_A: [u8; 20] = [
    0x02, 0x03, 0x01, 0x01, 0x05, 0x06, 0x05, 0x01, 0x06, 0x04,
    0x06, 0x03, 0x03, 0x05, 0x05, 0x04, 0x06, 0x02, 0x06, 0x01,
];

/// 20-byte repeating XOR key for `getHWID(true)` and Wine HWID decoding.
pub const KEY_B: [u8; 20] = [
    0x01, 0x05, 0x07, 0x06, 0x01, 0x02, 0x04, 0x07, 0x03, 0x05,
    0x06, 0x04, 0x03, 0x02, 0x04, 0x02, 0x05, 0x06, 0x01, 0x03,
];

static UNLOCKED: RwLock<bool> = RwLock::new(false);

#[cfg(feature = "vmprotect")]
extern "C" {
    fn VMProtectIsDebuggerPresent(check_kernel_mode: bool) -> bool;
    fn VMProtectIsVirtualMachinePresent() -> bool;
}

#[cfg(feature = "vmprotect")]
#[inline]
fn is_environment_blocked() -> bool {
    unsafe { VMProtectIsDebuggerPresent(true) || VMProtectIsVirtualMachinePresent() }
}

#[cfg(not(feature = "vmprotect"))]
#[inline]
fn is_environment_blocked() -> bool {
    false
}

/// Repeating-key character-level XOR: `((c as u32 ^ k as u32) as u8) as char`.
pub fn xor_with_key(input: String, key: String) -> String {
    input
        .chars()
        .zip(key.chars().cycle())
        .map(|(a, b)| (((a as u32) ^ (b as u32)) as u8) as char)
        .collect()
}

pub fn decode_token_ms(token: &str) -> Result<u128, std::num::ParseIntError> {
    let key = String::from_utf8(KEY_A.to_vec()).unwrap();
    let decoded = xor_with_key(token.to_string(), key);
    decoded.parse::<u128>()
}

pub fn check_timestamp_window(now_ms: u128, parsed_ms: u128) -> bool {
    ((now_ms as i64).wrapping_sub(parsed_ms as i64)).abs() < 20000
}

#[no_mangle]
pub extern "system" fn Java_com_moon_security_API_getSparkyDisabler(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    if is_environment_blocked() {
        return env.new_string("INVALID").unwrap().into_raw();
    }

    #[cfg(target_os = "windows")]
    if hwid::windows_serial::is_wine() {
        return env.new_string("CHINASPYWARE.APPIMAGE").unwrap().into_raw();
    }

    env.new_string("EASYANTICHEAT_X64.DLL").unwrap().into_raw()
}

#[no_mangle]
pub extern "system" fn Java_com_moon_security_API_getHost(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    if is_environment_blocked() {
        return env.new_string("INVALID").unwrap().into_raw();
    }

    let unlocked = UNLOCKED.read().unwrap();
    if *unlocked {
        env.new_string("https://backend.moonclient.xyz/")
            .expect("Could not create java string, please contact support")
            .into_raw()
    } else {
        env.new_string("INVALID").unwrap().into_raw()
    }
}

#[no_mangle]
pub extern "system" fn Java_com_moon_security_API_getHWID(
    env: JNIEnv,
    _class: JClass,
    obfuscate: jboolean,
) -> jstring {
    if is_environment_blocked() {
        return env.new_string("INVALID").unwrap().into_raw();
    }

    let unlocked = UNLOCKED.read().unwrap();
    if *unlocked {
        if obfuscate == 0 {
            let hwid = hwid::get_serial()
                .expect("Failed to get hwid 1, please contact support");
            env.new_string(hwid)
                .expect("Failed to create java string 2, please contact support")
                .into_raw()
        } else {
            let key = String::from_utf8(KEY_B.to_vec()).unwrap();
            let hwid = hwid::get_serial()
                .map(|s| xor_with_key(s, key))
                .expect("Failed to get hwid 2, please contact support");
            env.new_string(hwid)
                .expect("Failed to create java string 2, please contact support")
                .into_raw()
        }
    } else {
        env.new_string("INVALID").unwrap().into_raw()
    }
}

#[no_mangle]
pub extern "system" fn Java_com_moon_security_API_initialize(
    env: JNIEnv,
    _class: JClass,
    token: JString,
) {
    if is_environment_blocked() {
        return;
    }

    let now_ms = SystemTime::now()
        .duration_since(UNIX_EPOCH)
        .expect("Time went backwards")
        .as_millis();

    let input: String = env
        .get_string(token)
        .expect("Could not unwrap java string!")
        .into();

    let parsed = decode_token_ms(&input).unwrap();

    if check_timestamp_window(now_ms, parsed) {
        *UNLOCKED.write().unwrap() = true;
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    fn encode_with_key(plain: &str, key: &[u8; 20]) -> String {
        let key_s = String::from_utf8(key.to_vec()).unwrap();
        xor_with_key(plain.to_string(), key_s)
    }

    #[test]
    fn xor_round_trip_key_a_and_key_b() {
        let ts = "1795866162000";
        let enc_a = encode_with_key(ts, &KEY_A);
        assert_eq!(decode_token_ms(&enc_a).unwrap(), 1795866162000u128);

        let serial = "S3Z9NB0K123456X";
        let enc_b = encode_with_key(serial, &KEY_B);
        assert_eq!(
            xor_with_key(enc_b, String::from_utf8(KEY_B.to_vec()).unwrap()),
            serial
        );
    }

    #[test]
    fn token_window_boundaries() {
        let now: u128 = 1_700_000_000_000;
        assert!(check_timestamp_window(now, now));
        assert!(check_timestamp_window(now, now + 19_999));
        assert!(check_timestamp_window(now, now - 19_999));
        assert!(!check_timestamp_window(now, now + 20_000));
        assert!(!check_timestamp_window(now, now - 20_000));
    }

    #[test]
    fn token_parse_rejects_empty_non_numeric_and_negative() {
        assert!(decode_token_ms("").is_err());
        assert!(decode_token_ms(&encode_with_key("not_a_number", &KEY_A)).is_err());
        assert!(decode_token_ms(&encode_with_key("-12345", &KEY_A)).is_err());
        assert_eq!(
            decode_token_ms(&encode_with_key("+12345", &KEY_A)).unwrap(),
            12345u128
        );
    }

    #[test]
    fn lsblk_serial_parsing_edge_cases() {
        assert_eq!(
            hwid::parse_lsblk_output(b"FAKE-DISK-SERIAL-123\n").unwrap(),
            "FAKE-DISK-SERIAL-123"
        );
        // `.trim()` runs before splitting on '\n', preserving trailing spaces on the first line.
        assert_eq!(
            hwid::parse_lsblk_output(b"  S3Z9NB0K123456X \nWD-WX12A3456789\n\n").unwrap(),
            "S3Z9NB0K123456X "
        );
        assert_eq!(
            hwid::parse_lsblk_output(b"\n\n  ONLY-SECOND-LINE  \n").unwrap(),
            "ONLY-SECOND-LINE"
        );
        assert_eq!(hwid::parse_lsblk_output(b"   \n  ").unwrap(), "");
        assert!(hwid::parse_lsblk_output(b"\xff\xfe").is_err());
    }

    #[test]
    fn windows_serial_normalization_and_wine_decode() {
        assert_eq!(
            hwid::normalize_windows_serial("  WD-WMC 1234\t5678 \r\n"),
            "WD-WMC12345678"
        );
        let plain = "S3Z9NB0K123456X";
        let xored = encode_with_key(plain, &KEY_B);
        // Simulate Wine Z:/tmp/hwid_moon_launcher contents (base64 of XOR(serial, KEY_B))
        #[cfg(target_os = "windows")]
        {
            #[allow(deprecated)]
            let b64 = base64::encode(xored.as_bytes());
            assert_eq!(hwid::windows_serial::decode_wine_hwid(&b64).unwrap(), plain);
        }
    }
}
