package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_jj extends MoonClass_gl_jm {
    private double jM;

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            float minFallDistance = this.module().getIJ().value();
            if (this.hv()) {
                this.jM = ek.thePlayer.posY;
                return;
            }

            double fallenDistance = Math.abs(ek.thePlayer.posY - this.jM);
            if (fallenDistance < minFallDistance) {
                return;
            }

            ek.thePlayer.sendQueue.l(new C03PacketPlayer(true));
            if (ek.thePlayer.hurtTime > 0) {
                ek.thePlayer.motionY = fallenDistance * 0.282F;
            }
        }
    }
}
