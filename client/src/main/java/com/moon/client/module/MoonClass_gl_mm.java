package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.player.TimerModule;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_mm extends MoonClass_gl<TimerModule> {
    public MoonClass_gl_mm() {
        super(TimerModule.class);
    }

    @Override
    public void ed() {
        ek.timer.timerSpeed = 1.0F;
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            ek.timer.timerSpeed = ek.thePlayer.ticksExisted % this.module().getOw().value() != 0.0F && this.module().getOv().value() ? 1.0F : this.module().getOt().value();
        }
    }
}
