package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;

public class MoonClass_jk extends MoonClass_gl_jm {
    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && ek.thePlayer.fallDistance > this.module().getIJ().value() && !this.hv()) {
            ek.thePlayer
                .sendQueue
                .addToSendQueue(
                    new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY + ek.thePlayer.fallDistance, ek.thePlayer.posZ, false)
                );
        }
    }
}
