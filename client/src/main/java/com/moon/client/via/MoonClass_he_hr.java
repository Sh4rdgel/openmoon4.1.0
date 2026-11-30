package com.moon.client.via;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.MoonClass_he;
import com.moon.client.util.MoonClass_ace;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class MoonClass_he_hr extends MoonClass_he {
    private boolean gN;
    private int gP = Integer.MAX_VALUE;
    private int gQ;

    @Override
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof C07PacketPlayerDigging || event.dD() instanceof C09PacketHeldItemChange) {
            this.gN = false;
        }
    }

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        int currentSlot = gp.thePlayer.inventory.currentItem;
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            if (this.fI() && this.gq.getFB_2().getTarget() != null) {
                if (this.gq.getFy().value()) {
                    gp.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(null));
                    this.gN = true;
                } else if (MoonClass_adq.getAbp().getAbv() != R1191Enum_adr.R1_12_2.version().getVersion()) {
                    MoonClass_ace.ci("Please use 1.12 for autoblock");
                } else if (!this.gN && --this.gQ <= 0) {
                    gp.thePlayer.sendQueue.addToSendQueue(new PacketImpl_qa_qc(32, 0));
                    this.gN = true;
                    this.gQ = 3;
                } else if (this.gN && gp.thePlayer.ticksExisted % 3 == 0) {
                    gp.thePlayer.sendQueue.addToSendQueue(new PacketImpl_qa_qc(32, 1));
                    this.gQ = 3;
                }
            } else if ((!this.fI() || this.gq.getFB_2().getTarget() == null) && this.gN) {
                gp.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
                this.gN = false;
                this.gQ = 0;
            }
        }
    }

    @Override
    public void dW() {
        this.gP = gp.thePlayer.inventory.currentItem;
        this.gN = false;
    }

    @Override
    public void disable() {
        if (this.gN) {
            gp.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
            this.gN = false;
        }
    }

    @Override
    public void fG() {
    }

    @Override
    public void fH() {
    }

    private boolean gp() {
        return this.gP < 10;
    }
}
