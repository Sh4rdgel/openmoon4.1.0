package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MoonClass_gz {
    @Getter
    private final long gd;
    @Getter
    private final int entityId;
    @Getter
    private final double ge;
    @Getter
    private long dh;
    @Getter
    private int gf;
    @Getter
    private boolean gg;
    @Getter
    private boolean gh;

    public void d(long value) {
        this.dh = value;
    }

    public void ft() {
        this.gf++;
    }

    public void fu() {
        this.gg = true;
    }

    public void fv() {
        this.gh = true;
    }
}
