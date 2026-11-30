package com.moon.client.hud;

import com.moon.client.profiler.MoonClass_pr;

public final class MoonClass_pm {
    private final String Ct;
    private final boolean Cu;

    public MoonClass_pm(String name, boolean flag) {
        this.Ct = name;
        this.Cu = flag;
    }

    public String name() {
        return this.Ct;
    }

    public boolean sq() {
        return this.Cu;
    }

    public MoonClass_pr.Inner_a sr() {
        return MoonClass_pr.c(this);
    }
}
