package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.module.impl.movement.LongJumpModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_jw extends MoonClass_gl<LongJumpModule> {
    public MoonClass_gl_jw() {
        super(LongJumpModule.class);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.onGround) {
            event.y(ek.thePlayer.motionY = this.module().getJb().value().floatValue());
        }

        event.b(ek.thePlayer.isMoving() ? this.module().getJc().value().floatValue() : 0.0);
    }
}
