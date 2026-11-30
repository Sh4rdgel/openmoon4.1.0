package com.moon.client.util;

public final class MoonClass_acy {
    private long time = System.nanoTime() / 1000000L;

    public boolean u(long delayMs) {
        return this.time() >= delayMs;
    }

    public void si() {
        this.time = System.nanoTime() / 1000000L;
    }

    public boolean v(long delayMs) {
        if (this.time() >= delayMs) {
            this.si();
            return true;
        } else {
            return false;
        }
    }

    public long time() {
        return System.nanoTime() / 1000000L - this.time;
    }
}
