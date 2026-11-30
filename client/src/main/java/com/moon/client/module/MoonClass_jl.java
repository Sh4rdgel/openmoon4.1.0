package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.events.subscription.Subscribe;

public class MoonClass_jl extends MoonClass_gl_jm {
    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && ek.thePlayer.fallDistance > this.module().getIJ().value() && !this.hv()) {
            event.y(ek.thePlayer.posY + ek.thePlayer.fallDistance);
        }
    }
}
