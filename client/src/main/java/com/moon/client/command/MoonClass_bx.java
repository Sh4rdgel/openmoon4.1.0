package com.moon.client.command;

public class MoonClass_bx<T extends MoonClass_bw<?>> {
    protected T cb;

    public MoonClass_bx<T> U(String name) {
        this.cb.name(name);
        return this;
    }

    public MoonClass_bx<T> V(String description) {
        this.cb.description(description);
        return this;
    }

    public MoonClass_bx<T> cj() {
        this.cb.cf(true);
        return this;
    }

    public T ck() {
        return this.cb;
    }
}
