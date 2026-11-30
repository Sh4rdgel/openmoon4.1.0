package com.moon.client.target;
import lombok.Getter;

import com.moon.client.setting.MoonClass_yk_yp;

public class MoonClass_zg extends MoonClass_yl_zi {
    @Getter
    private final MoonClass_yk_yp applyConfigTheme = MoonClass_yk_yp.bj("apply-config-theme")
        .b("Load Config Theme", true)
        .bk("When disabled, loading a config keeps your theme and effects")
        .yK();

    public MoonClass_zg() {
        super("general", "General", "How configs are applied", "\ue8b8");
    }
}
