package com.moon.client.target;
import lombok.Getter;

import com.moon.client.setting.MoonClass_yk_yr;

public class MoonClass_yl_zi_zj extends MoonClass_yl_zi {
    public static final int PE = -16744453;
    @Getter
    private final MoonClass_yk_yr accent = MoonClass_yk_yr.bo("accent").c("Accent", -16744453).bp("Used by menus, buttons and notifications").yM();

    public MoonClass_yl_zi_zj() {
        super("theme", "Theme", "Accent color used by menus, buttons and notifications", "\ue40a");
    }

    public int zK() {
        return this.accent.value() | 0xFF000000;
    }
}
