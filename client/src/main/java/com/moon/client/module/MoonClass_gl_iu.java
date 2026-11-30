package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityPropertiesEvent;
import com.moon.client.module.impl.combat.VelocityModule;
import com.moon.client.module.impl.exploit.DisablerModule;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class MoonClass_gl_iu extends MoonClass_gl<DisablerModule> {
    private VelocityModule iw;
    private boolean ix;

    public MoonClass_gl_iu() {
        super(DisablerModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (this.module().getHW().value()) {
                ek.thePlayer
                    .sendQueue
                    .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK, new BlockPos(0, 0, 0), EnumFacing.DOWN));
            }

            if (this.module().getHX().value()) {
                if (ek.thePlayer.ticksExisted % 10 == 0) {
                    ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SPRINTING));
                }

                if (ek.thePlayer.ticksExisted % 20 == 0) {
                    ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.STOP_SNEAKING));
                }
            }
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(NetHandlerPlayClientEvent event) {
        this.eo();
        if (ek.thePlayer != null) {
            if (event.dD() instanceof S19PacketEntityStatus statusPacket) {
                Entity entity = statusPacket.getEntity(ek.theWorld);
                if (entity == ek.thePlayer && statusPacket.getOpCode() == 2) {
                    this.ix = true;
                }
            }

            if (event.dD() instanceof S1CPacketEntityMetadata metadataPacket && this.module().getHX().value() && metadataPacket.getEntityId() == ek.thePlayer.getMaxFallHeight()) {
                for (DataWatcher.WatchableObject watchable : metadataPacket.func_149376_c()) {
                    if (watchable.getDataValueId() == 0
                        && watchable.getObject() instanceof Byte flags
                        && (flags & 8) == 0
                        && ek.thePlayer.getAlwaysRenderNameTagForRender()) {
                        watchable.setObject((byte)(flags | 8));
                        ek.thePlayer.setSprinting(true);
                        event.cP(true);
                    }
                }
            }

            if (event.dD() instanceof S32PacketConfirmTransaction && this.module().getHY().value() && (ek.thePlayer.hurtTime > 0 || this.ix) && this.iw.cT()) {
                event.cP(true);
            }

            if (ek.thePlayer.hurtTime > 0) {
                this.ix = false;
            }
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityPropertiesEvent event) {
        if (ek.thePlayer.getAlwaysRenderNameTagForRender() && this.module().getHX().value() && ek.thePlayer.isMoving()) {
            event.cP(true);
        }
    }

    private void eo() {
        if (this.iw == null) {
            this.iw = MoonClass_ah.aJ().ak().f(VelocityModule.class);
        }
    }
}
