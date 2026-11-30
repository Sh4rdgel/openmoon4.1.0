package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class MoonClass_mImpl_n implements MoonClass_m {
    protected int version;

    @Internal
    public MoonClass_mImpl_n(int version) {
        this.version = version;
    }

    @Internal
    public MoonClass_mImpl_n(MoonClass_ae buffer) {
        this.b(buffer);
    }

    protected abstract boolean b(MoonClass_ae buffer);

    @Override
    public void a(MoonClass_ae buffer) {
        buffer.b(this.version);
    }

    public int n() {
        return this.version;
    }

    @Override
    public String toString() {
        return "VersionedPacket{version=" + this.version + "}";
    }
}
