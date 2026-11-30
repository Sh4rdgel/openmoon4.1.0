package com.moon.client.module.impl.visual;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yr;

public class GlintModule extends Module {
    public final MoonClass_yk_yr sc = MoonClass_yk_yr.bo("color").c("Color", -1).yM();

    public GlintModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }
}
