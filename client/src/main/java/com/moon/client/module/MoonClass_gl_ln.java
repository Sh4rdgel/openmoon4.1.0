package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_ln extends MoonClass_gl<NoFallModule> {
    private boolean oA;

    public MoonClass_gl_ln() {
        super(NoFallModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (ek.thePlayer.fallDistance > 3.0F) {
                this.oA = true;
            } else if (this.oA && ek.thePlayer.onGround) {
                event.y(event.y() - 0.125);
                event.dt(false);
                this.oA = false;
            }
        }
    }
}
