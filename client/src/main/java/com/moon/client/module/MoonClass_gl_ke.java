package com.moon.client.module;

import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_ke extends MoonClass_gl<SpeedModule> {
    public MoonClass_gl_ke() {
        super(SpeedModule.class);
    }

    @Subscribe
    public void c(MinecraftRunTickEvent4 event) {
        if (ek.thePlayer != null && event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            if (ek.thePlayer.onGround && ek.thePlayer.isMoving()) {
                ek.thePlayer.tryJumping = true;
            }
        }
    }

    @Subscribe
    public void a(EntityLivingBaseOnLivingUpdateEvent event) {
    }
}
