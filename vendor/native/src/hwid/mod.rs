#[cfg(target_os = "windows")]
pub mod windows_serial;

#[cfg(not(target_os = "windows"))]
pub mod linux_serial;

/// Parses stdout from `lsblk --nodeps -no serial` by trimming and taking the first line.
pub fn parse_lsblk_output(stdout: &[u8]) -> Result<String, String> {
    let text = String::from_utf8(stdout.to_vec()).map_err(|e| e.to_string())?;
    let trimmed = text.trim();
    let first = trimmed.split('\n').next().unwrap_or(trimmed);
    Ok(first.to_string())
}

/// Normalizes a Windows `STORAGE_DEVICE_DESCRIPTOR` serial string by stripping whitespace.
pub fn normalize_windows_serial(raw: &str) -> String {
    raw.split_whitespace().collect::<String>().trim().to_string()
}

pub fn get_serial() -> Result<String, String> {
    #[cfg(target_os = "windows")]
    {
        windows_serial::get_serial()
    }
    #[cfg(not(target_os = "windows"))]
    {
        linux_serial::get_serial()
    }
}
