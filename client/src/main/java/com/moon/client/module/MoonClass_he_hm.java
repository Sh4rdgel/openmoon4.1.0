package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class MoonClass_he_hm extends MoonClass_he {
    private boolean gN;
    private int gO;

    @Override
    public void a(NetHandlerPlayClientEvent event) {
    }

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (this.fI() && this.gq.getFB_2().getTarget() != null) {
                if (!this.gN) {
                    gp.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(null));
                    this.gO = gp.thePlayer.ticksExisted;
                }

                this.gN = true;
            } else if ((!this.fI() || this.gq.getFB_2().getTarget() == null) && this.gN) {
                gp.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
                this.gN = false;
            }
        }
    }

    @Override
    public void dW() {
        this.gN = false;
    }

    @Override
    public void disable() {
        if (this.gN) {
            int currentSlot = gp.thePlayer.inventory.currentItem;
            gp.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot % 8 + 1));
            gp.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot));
        }
    }

    @Override
    public void fG() {
        this.gN = false;
    }

    @Override
    public void fH() {
        if (!this.gN && this.gO != gp.thePlayer.ticksExisted) {
            gp.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(null));
        }
    }
}
