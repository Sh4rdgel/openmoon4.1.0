package com.moon.client.event.impl;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

public class MinecraftRunTickEvent4 extends Event {
    @Accessors(fluent = true)
    @Getter
    private final MinecraftRunTickEvent4.PreType dn;
    @Accessors(fluent = true)
    @Getter
    private int doField;

    public MinecraftRunTickEvent4(MinecraftRunTickEvent4.PreType phase) {
        this.dn = phase;
    }

    public void dl() {
        this.doField++;
    }

    public boolean dm() {
        return this.doField-- > 0;
    }

    public enum PreType {
        PRE,
        POST;
    }
}
