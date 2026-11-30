use crate::{xor_with_key, KEY_B};
use std::ffi::{CStr, CString};
use std::fs;
use std::ptr::null_mut;
use windows::core::{Array, PCSTR, PCWSTR};
use windows::Win32::Foundation::{CloseHandle, ERROR_SUCCESS, INVALID_HANDLE_VALUE};
use windows::Win32::Storage::FileSystem::{
    CreateFileA, FILE_ACCESS_FLAGS, FILE_FLAGS_AND_ATTRIBUTES, FILE_SHARE_READ, FILE_SHARE_WRITE,
    OPEN_EXISTING,
};
use windows::Win32::System::Ioctl::{
    PropertyStandardQuery, StorageDeviceProperty, IOCTL_STORAGE_QUERY_PROPERTY,
    STORAGE_DESCRIPTOR_HEADER, STORAGE_DEVICE_DESCRIPTOR, STORAGE_PROPERTY_QUERY,
};
use windows::Win32::System::Registry::{
    RegCloseKey, RegOpenKeyExW, HKEY, HKEY_CURRENT_USER, HKEY_LOCAL_MACHINE, KEY_READ,
};
use windows::Win32::System::IO::DeviceIoControl;

const WINE_HWID_PATH: &str = "Z:/tmp/hwid_moon_launcher";
const PHYSICAL_DRIVE_0: &str = "\\\\.\\PhysicalDrive0";

fn open_wine_key(root: HKEY) -> bool {
    let subkey: Vec<u16> = "Software\\Wine\0".encode_utf16().collect();
    let mut handle = HKEY::default();
    let status = unsafe {
        RegOpenKeyExW(
            root,
            PCWSTR(subkey.as_ptr()),
            0,
            KEY_READ,
            &mut handle,
        )
    };
    if status == ERROR_SUCCESS {
        unsafe {
            let _ = RegCloseKey(handle);
        }
        true
    } else {
        false
    }
}

/// Returns `true` when both `HKLM\Software\Wine` and `HKCU\Software\Wine` are present.
pub fn is_wine() -> bool {
    open_wine_key(HKEY_LOCAL_MACHINE) && open_wine_key(HKEY_CURRENT_USER)
}

/// Base64-decodes the Wine launcher HWID payload and XORs it with `KEY_B`.
#[allow(deprecated)]
pub fn decode_wine_hwid(encoded: &str) -> Result<String, String> {
    let bytes = base64::decode(encoded.trim()).map_err(|e| e.to_string())?;
    let s = String::from_utf8(bytes).unwrap_or_default();
    let key = String::from_utf8(KEY_B.to_vec()).unwrap();
    Ok(xor_with_key(s, key))
}

pub fn get_serial() -> Result<String, String> {
    if is_wine() {
        let content = fs::read_to_string(WINE_HWID_PATH).map_err(|e| e.to_string())?;
        return decode_wine_hwid(&content);
    }

    let drive_cstr = CString::new(PHYSICAL_DRIVE_0).unwrap();
    let handle = unsafe {
        CreateFileA(
            PCSTR(drive_cstr.as_ptr() as *const u8),
            FILE_ACCESS_FLAGS(0),
            FILE_SHARE_READ | FILE_SHARE_WRITE,
            null_mut(),
            OPEN_EXISTING,
            FILE_FLAGS_AND_ATTRIBUTES(0),
            None,
        )
    };
    if handle == INVALID_HANDLE_VALUE || handle.0 == 0 {
        return Err("Failed to open PhysicalDrive0".to_string());
    }

    let query = STORAGE_PROPERTY_QUERY {
        PropertyId: StorageDeviceProperty,
        QueryType: PropertyStandardQuery,
        AdditionalParameters: [0],
    };

    let mut header = STORAGE_DESCRIPTOR_HEADER::default();
    let mut bytes_returned: u32 = 0;

    let ok1 = unsafe {
        DeviceIoControl(
            handle,
            IOCTL_STORAGE_QUERY_PROPERTY,
            &query as *const _ as *const _,
            std::mem::size_of::<STORAGE_PROPERTY_QUERY>() as u32,
            &mut header as *mut _ as *mut _,
            std::mem::size_of::<STORAGE_DESCRIPTOR_HEADER>() as u32,
            &mut bytes_returned,
            null_mut(),
        )
        .as_bool()
    };

    if !ok1 || header.Size == 0 {
        unsafe {
            CloseHandle(handle);
        }
        return Err("IOCTL_STORAGE_QUERY_PROPERTY header query failed".to_string());
    }

    let mut buf: Array<u8> = Array::with_len(header.Size as usize);
    let mut bytes_returned2: u32 = 0;

    let ok2 = unsafe {
        DeviceIoControl(
            handle,
            IOCTL_STORAGE_QUERY_PROPERTY,
            &query as *const _ as *const _,
            std::mem::size_of::<STORAGE_PROPERTY_QUERY>() as u32,
            buf.as_mut_ptr() as *mut _,
            header.Size,
            &mut bytes_returned2,
            null_mut(),
        )
        .as_bool()
    };

    if !ok2 {
        unsafe {
            CloseHandle(handle);
        }
        return Err("IOCTL_STORAGE_QUERY_PROPERTY descriptor query failed".to_string());
    }

    let desc = unsafe { &*(buf.as_ptr() as *const STORAGE_DEVICE_DESCRIPTOR) };
    let offset = desc.SerialNumberOffset as usize;
    let raw_serial = if offset != 0 && offset < buf.len() {
        let cstr = unsafe { CStr::from_ptr(buf.as_ptr().add(offset) as *const i8) };
        cstr.to_string_lossy().into_owned()
    } else {
        String::new()
    };

    drop(buf);
    unsafe {
        CloseHandle(handle);
    }

    Ok(super::normalize_windows_serial(&raw_serial))
}
