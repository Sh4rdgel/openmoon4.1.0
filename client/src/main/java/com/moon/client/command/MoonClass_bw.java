package com.moon.client.command;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import lombok.Generated;

public abstract class MoonClass_bw<T> {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String name;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String description;
    @Accessors(fluent = true)
    @Setter
    private Class<T> ce;
    @Accessors(fluent = true)
    @Setter
    private boolean cf;
    @Accessors(fluent = true)
    @Getter
    @Setter
    protected T value;

    public abstract boolean Q(String input);

    public boolean b(String[] args) {
        return false;
    }

    public abstract String R(String input);

    public abstract AlwaysEnum_bz ce();

    public abstract boolean cf();

    @Generated
    public Class<T> cg() {
        return this.ce;
    }

    @Generated
    public boolean ch() {
        return this.cf;
    }
}
