use std::process::Command;

pub fn get_serial() -> Result<String, String> {
    let output = Command::new("lsblk")
        .arg("--nodeps")
        .arg("-no")
        .arg("serial")
        .output()
        .map_err(|e| e.to_string())?;
    super::parse_lsblk_output(&output.stdout)
}
