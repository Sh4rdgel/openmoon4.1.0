package com.moon.client.command;

public class MoonClass_bx_cb<T extends Enum<?>> extends MoonClass_bx<MoonClass_bw_ci<T>> {
    public MoonClass_bx_cb(Class<T> enumClass) {
        this.cb = new MoonClass_bw_ci<>();
        this.cb.ce(enumClass);
    }

    public MoonClass_bw_ci<T> ck() {
        this.cb.co();
        return (MoonClass_bw_ci<T>)super.ck();
    }
}
