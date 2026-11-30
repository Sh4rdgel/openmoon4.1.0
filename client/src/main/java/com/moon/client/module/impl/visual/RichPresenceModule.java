package com.moon.client.module.impl.visual;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;

public class RichPresenceModule extends Module {
    public RichPresenceModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Override
    public void dW() {
        MoonClass_ah.aJ().ba().FE();
    }

    @Override
    public void disable() {
        MoonClass_ah.aJ().ba().Bl();
    }
}
