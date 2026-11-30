package com.moon.client.command;

public class MoonClass_bx_cc extends MoonClass_bx<MoonClass_bw_cj> {
    public MoonClass_bx_cc() {
        this.cb = new MoonClass_bw_cj();
        this.cb.ce(Float.class);
    }

    public MoonClass_bx_cc b(float min, float max) {
        this.cb.ch(min);
        this.cb.ci(max);
        return this;
    }
}
