package com.moon.client.core;

import net.hypixel.data.region.Environment;
import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_jImpl_o implements MoonClass_j {
    private final Environment E;

    @Internal
    public MoonClass_jImpl_o(Environment environment) {
        this.E = environment;
    }

    @Internal
    public MoonClass_jImpl_o(MoonClass_ae buffer) {
        this.E = Environment.getById(buffer.aa()).orElseThrow(() -> new IllegalArgumentException("Invalid environment ID"));
        buffer.ad();
    }

    @Override
    public void a(MoonClass_ae buffer) {
        buffer.b(this.E.getId());
    }

    public Environment r() {
        return this.E;
    }

    @Override
    public String toString() {
        return "ClientboundHelloPacket{environment=" + this.E + "}";
    }
}
