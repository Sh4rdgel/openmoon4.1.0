package com.moon.client.module.impl.movement;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.events.subscription.Subscribe;

public class NoJumpDelayModule extends Module {
    public NoJumpDelayModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        eb.thePlayer.jumpTicks = 0;
    }
}
