package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_jr extends MoonClass_gl<FlightModule> {
    public MoonClass_gl_jr() {
        super(FlightModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        float verticalSpeed = this.module().iL.value();
        event.y(event.y() - 2.9430145066276694E-4);
        ek.thePlayer.motionY = ek.gameSettings.keyBindSneak.isKeyDown() ? -verticalSpeed : (ek.gameSettings.keyBindJump.isKeyDown() ? verticalSpeed : 0.0);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.isMoving()) {
            event.b(0.82F);
        }
    }
}
