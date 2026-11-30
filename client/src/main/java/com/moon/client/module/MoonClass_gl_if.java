package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.combat.WTapModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class MoonClass_gl_if extends MoonClass_gl<WTapModule> {
    public MoonClass_gl_if() {
        super(WTapModule.class);
    }

    @Override
    public void ec() {
        super.ec();
    }

    @Override
    public void ed() {
        super.ed();
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        this.module().ag("Blatant");
        if (event.dD() instanceof C02PacketUseEntity useEntityPacket && useEntityPacket.getAction() == C02PacketUseEntity.Action.ATTACK && ek.thePlayer.isMoving()) {
            boolean sprinting = ek.thePlayer.getAlwaysRenderNameTagForRender();
            if (sprinting) {
                ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
            }

            ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
            if (this.module().getFY().value()) {
                ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
                ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
            }

            ek.thePlayer.sendQueue.addToSendQueue(event.dD());
            if (!sprinting) {
                ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
            }

            event.cP(true);
        }
    }
}
