package com.moon.client.module;
import lombok.Getter;

import com.moon.client.util.MoonClass_adg;
import com.moon.client.util.MoonClass_adh;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class MoonClass_io {
    @Getter
    private final MoonClass_adh is = new MoonClass_adh(0.0, 0.0, 0.0);
    @Getter
    private final MoonClass_adg it = new MoonClass_adg(0.0F, 0.0F);
    @Getter
    private boolean sneaking;

    public void a(EntityPlayerSP player) {
        if (player != null) {
            this.is.f(player.posX, player.posY, player.posZ);
            this.it.w(player.rotationYaw, player.rotationPitch);
            this.sneaking = player.canRenderOnFire();
        }
    }

    public void f(Packet<?> packet) {
        if (packet instanceof C03PacketPlayer movePacket) {
            if (movePacket.isMoving()) {
                this.is.f(movePacket.x(), movePacket.y(), movePacket.z());
            }

            if (movePacket.rotating()) {
                this.it.w(movePacket.yaw(), movePacket.pitch());
            }
        } else if (packet instanceof C0BPacketEntityAction actionPacket) {
            if (actionPacket.getAction() == C0BPacketEntityAction.Action.START_SNEAKING) {
                this.sneaking = true;
            } else if (actionPacket.getAction() == C0BPacketEntityAction.Action.STOP_SNEAKING) {
                this.sneaking = false;
            }
        }
    }
}
