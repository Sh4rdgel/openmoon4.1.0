package com.moon.client.command;

public class MoonClass_bx_cd extends MoonClass_bx<MoonClass_bw_ck> {
    public MoonClass_bx_cd() {
        this.cb = new MoonClass_bw_ck();
        this.cb.ce(Integer.class);
    }

    public MoonClass_bx_cd c(int min, int max) {
        this.cb.cj(min);
        this.cb.ck(max);
        return this;
    }
}
