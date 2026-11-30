package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class MoonClass_mImpl_n_s extends MoonClass_mImpl_n implements MoonClass_j {
    @Internal
    public MoonClass_mImpl_n_s(int version) {
        super(version);
    }

    @Internal
    public MoonClass_mImpl_n_s(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        this.version = buffer.aa();
        return this.I();
    }

    @Override
    public void a(MoonClass_ae buffer) {
        buffer.b(this.version);
    }

    protected abstract int t();

    @Internal
    public boolean I() {
        return this.n() == this.t();
    }
}
