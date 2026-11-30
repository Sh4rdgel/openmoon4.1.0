package com.moon.client.module.impl.player;

import com.moon.client.event.impl.EntityRendererSetupFogEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.events.subscription.Subscribe;

public class AntiBlindModule extends Module {
    public AntiBlindModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void a(EntityRendererSetupFogEvent event) {
        event.cP(true);
    }
}
