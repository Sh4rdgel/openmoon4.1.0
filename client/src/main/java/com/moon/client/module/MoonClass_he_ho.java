package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.EnumFacing;

public class MoonClass_he_ho extends MoonClass_he {
    private boolean gN;

    @Override
    public void a(NetHandlerPlayClientEvent event) {
    }

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST && this.gq.getFB_2().gj() && this.fI()) {
            gp.playerController.sendUseItem(gp.thePlayer, gp.theWorld, gp.thePlayer.getHeldItem());
            this.gN = true;
        }
    }

    @Override
    public void dW() {
        this.gN = false;
    }

    @Override
    public void disable() {
        if (this.gN) {
            gp.thePlayer
                .sendQueue
                .l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, C08PacketPlayerBlockPlacement.field_179726_a, EnumFacing.DOWN));
        }
    }

    @Override
    public void fG() {
        if (this.gq.getFv().value() && this.gN) {
            gp.playerController.syncCurrentPlayItem();
            gp.thePlayer
                .sendQueue
                .l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, C08PacketPlayerBlockPlacement.field_179726_a, EnumFacing.DOWN));
            this.gN = false;
        }
    }

    @Override
    public void fH() {
        if (this.gq.getFv().value() && !this.gN && this.fI()) {
            gp.playerController.sendUseItem(gp.thePlayer, gp.theWorld, gp.thePlayer.getHeldItem());
            this.gN = true;
        }
    }
}
