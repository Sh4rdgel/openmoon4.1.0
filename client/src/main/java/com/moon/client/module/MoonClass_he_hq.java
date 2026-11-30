package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class MoonClass_he_hq extends MoonClass_he {
    private boolean gN;

    @Override
    public void a(NetHandlerPlayClientEvent event) {
    }

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (this.gN) {
                int currentSlot = gp.thePlayer.inventory.currentItem;
                gp.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot % 8 + 1));
                gp.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot));
                this.gN = false;
            }

            if (this.fI() && this.gq.getFB_2().getTarget() != null) {
                gp.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(gp.thePlayer.getCurrentEquippedItem()));
                this.gN = true;
            }
        }
    }

    @Override
    public void dW() {
        this.gN = false;
    }

    @Override
    public void disable() {
    }

    @Override
    public void fG() {
        if (this.gN) {
            int currentSlot = gp.thePlayer.inventory.currentItem;
            gp.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot % 8 + 1));
            gp.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot));
            this.gN = false;
        }
    }

    @Override
    public void fH() {
    }
}
