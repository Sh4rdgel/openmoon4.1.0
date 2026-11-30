package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent.PreType;
import com.moon.client.module.impl.player.FastUseModule;
import com.moon.events.subscription.Subscribe;

public class TimerFastUseMode extends MoonClass_gl<FastUseModule> {
    public TimerFastUseMode() {
        super(FastUseModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == PreType.PRE) {
            if (this.module().hO() && ek.thePlayer.getItemInUseDuration() >= 13) {
                ek.timer.timerSpeed = this.module().ma.value();
            } else if (ek.timer.timerSpeed == this.module().ma.value()) {
                ek.timer.timerSpeed = 1.0F;
            }
        }
    }
}
