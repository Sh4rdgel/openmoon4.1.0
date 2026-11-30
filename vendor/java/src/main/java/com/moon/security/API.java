package com.moon.security;

/**
 * Isolated JNI declarations corresponding to the {@code api_native} native module.
 * Kept detached from the client runtime with no native library loader or call sites.
 */
public class API {

    public static native void initialize(String token);

    public static native String getHWID(boolean obfuscate);

    public static native String getHost();

    public static native String getSparkyDisabler();
}
