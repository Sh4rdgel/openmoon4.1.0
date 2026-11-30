package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_kj extends MoonClass_gl<SpeedModule> {
    public MoonClass_gl_kj() {
        super(SpeedModule.class);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.isMoving()) {
            event.b(this.module().ju.value().floatValue());
        } else {
            event.b(0.0);
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (ek.thePlayer.onGround && ek.thePlayer.isMoving() && this.module().getJt().value()) {
            ek.thePlayer.jump();
        }
    }
}
