package com.moon.client.module.impl.player;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.events.subscription.Subscribe;

public class AutoRespawnModule extends Module {
    public AutoRespawnModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && eb.thePlayer != null && (eb.thePlayer.isDead || eb.thePlayer.getHealth() <= 0.0F)) {
            eb.thePlayer.sendPlayerAbilities();
            if (eb.currentScreen != null) {
                eb.displayGuiScreen(null);
            }
        }
    }
}
