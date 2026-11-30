package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_q extends MoonClass_mImpl_n_s {
    private static final int K = 1;
    private String L;

    @Internal
    public MoonClass_q(String response) {
        super(1);
        this.L = response;
    }

    @Internal
    public MoonClass_q(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.L = buffer.ab();
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.g(this.L);
    }

    @Override
    protected int t() {
        return 1;
    }

    public String D() {
        return this.L;
    }

    @Override
    public String toString() {
        return "ClientboundPingPacket{response='" + this.L + "'} " + super.toString();
    }
}
