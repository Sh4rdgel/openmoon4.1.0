package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public class RuntimeException_e extends RuntimeException {
    private final String l;
    private final MoonClass_d m;

    @Internal
    public RuntimeException_e(String identifier, MoonClass_d reason) {
        super(String.format("Received error response '%s' from packet '%s'", reason, identifier));
        this.l = identifier;
        this.m = reason;
    }

    public String h() {
        return this.l;
    }

    public MoonClass_d i() {
        return this.m;
    }

    @Override
    public String toString() {
        return "ModAPIException{identifier='" + this.l + "', reason=" + this.m + "} " + super.toString();
    }
}
