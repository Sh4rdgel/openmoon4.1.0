package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.exploit.DisablerModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public class MoonClass_gl_is extends MoonClass_gl<DisablerModule> {
    public MoonClass_gl_is() {
        super(DisablerModule.class);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C03PacketPlayer) {
            if (ek.thePlayer.ticksExisted % this.module().getHZ().value() == 0) {
                double roundedY = Math.round(ek.thePlayer.posY / 0.015625) * 0.015625;
                ek.thePlayer.setPosition(ek.thePlayer.posX, roundedY, ek.thePlayer.posZ);
                event.cP(true);
                ek.thePlayer
                    .sendQueue
                    .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ, true));
                ek.thePlayer
                    .sendQueue
                    .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY - 11.725, ek.thePlayer.posZ, false));
            }
        } else if (event.dD() instanceof S08PacketPlayerPosLook posLookPacket) {
            if (ek.thePlayer == null || ek.thePlayer.ticksExisted <= 0) {
                return;
            }

            ek.thePlayer
                .sendQueue
                .addToSendQueue(new C03PacketPlayer.C06PacketPlayerPosLook(posLookPacket.getX(), posLookPacket.getY(), posLookPacket.getZ(), posLookPacket.getYaw(), posLookPacket.getPitch(), true));
            event.cP(true);
        }
    }
}
