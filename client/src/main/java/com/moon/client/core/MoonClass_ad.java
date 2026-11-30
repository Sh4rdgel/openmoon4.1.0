package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class MoonClass_ad extends MoonClass_mImpl_n implements MoonClass_m {
    @Internal
    public MoonClass_ad(int version) {
        super(version);
    }

    @Internal
    public MoonClass_ad(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        this.version = buffer.aa();
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        buffer.b(this.version);
    }
}
