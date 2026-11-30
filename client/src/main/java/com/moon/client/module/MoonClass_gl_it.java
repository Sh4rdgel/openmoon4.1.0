package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.exploit.DisablerModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S07PacketRespawn;

public class MoonClass_gl_it extends MoonClass_gl<DisablerModule> {
    private boolean iv;

    public MoonClass_gl_it() {
        super(DisablerModule.class);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof S07PacketRespawn) {
            this.iv = true;
        } else if (event.dD() instanceof C02PacketUseEntity) {
            this.iv = false;
        } else if (event.dD() instanceof C03PacketPlayer && ek.thePlayer.ticksExisted <= 10) {
            this.iv = true;
        } else if (event.dD() instanceof C0FPacketConfirmTransaction transactionPacket) {
            short uid = transactionPacket.getUid();
            boolean shouldModify = this.iv && ek.thePlayer.ticksExisted <= 350;
            if (shouldModify) {
                transactionPacket.uid((short)(ek.thePlayer.ticksExisted % 2 == 0 ? -32768 : 32767));
            }
        }
    }
}
