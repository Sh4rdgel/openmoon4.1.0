package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.exploit.DisablerModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;

public class MoonClass_gl_ir extends MoonClass_gl<DisablerModule> {
    public MoonClass_gl_ir() {
        super(DisablerModule.class);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C03PacketPlayer playerPacket) {
            double roundedY = Math.round(ek.thePlayer.posY / 0.015625) * 0.015625;
            BlockPos placePos = new BlockPos(ek.thePlayer.posX, 255.0, ek.thePlayer.posZ);
            ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(placePos, 4, null, 0.0F, 1.0F, 0.0F));
            playerPacket.y(roundedY);
            playerPacket.onGround(true);
        }
    }
}
