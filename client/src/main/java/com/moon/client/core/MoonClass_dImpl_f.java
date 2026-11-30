package com.moon.client.core;

public class MoonClass_dImpl_f implements MoonClass_d {
    private final int n;

    MoonClass_dImpl_f(int id) {
        this.n = id;
    }

    @Override
    public int getId() {
        return this.n;
    }

    @Override
    public String toString() {
        return "UnknownErrorReason{id=" + this.n + "}";
    }
}
