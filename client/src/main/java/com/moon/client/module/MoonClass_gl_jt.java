package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_jt extends MoonClass_gl<FlightModule> {
    public MoonClass_gl_jt() {
        super(FlightModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        float verticalSpeed = this.module().iL.value();
        ek.thePlayer.motionY = ek.gameSettings.keyBindSneak.isKeyDown() ? -verticalSpeed : (ek.gameSettings.keyBindJump.isKeyDown() ? verticalSpeed : 0.0);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.isMoving()) {
            float horizontalSpeed = this.module().iM.value();
            event.b(horizontalSpeed);
        } else {
            event.b(0.0);
        }
    }
}
