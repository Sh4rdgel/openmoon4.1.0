package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.movement.NoSlowDownModule;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class MoonClass_gl_kb extends MoonClass_gl<NoSlowDownModule> {
    private KillAuraModule kv;
    private final List<Packet> kw = new CopyOnWriteArrayList<>();
    private boolean gN;

    public MoonClass_gl_kb() {
        super(NoSlowDownModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        this.eo();
        if (ek.thePlayer.isMoving()
            && ek.thePlayer.isUsingItem()
            && !ek.thePlayer.isBlocking()
            && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            ek.thePlayer.sendQueue.l(new C09PacketHeldItemChange(ek.thePlayer.inventory.currentItem + 1));
            ek.thePlayer.sendQueue.l(new C09PacketHeldItemChange(ek.thePlayer.inventory.currentItem));
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        this.eo();
        EntityLivingBase target = this.kv.getFB_2().getTarget();
        if (event.dD() instanceof C03PacketPlayer && (target == null || !this.kv.cT())) {
            if (ek.thePlayer.isBlocking()) {
                this.kw.add(event.dD());
                event.cP(true);
                if (this.kw.size() > 5) {
                    ek.thePlayer.sendQueue.addToSendQueue(this.kw.get(0));
                    ek.thePlayer
                        .sendQueue
                        .addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));

                    for (int i = 1; i < this.kw.size(); i++) {
                        Packet packet = this.kw.get(i);
                        ek.thePlayer.sendQueue.addToSendQueue(packet);
                    }

                    this.kw.clear();
                    ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(ek.thePlayer.getHeldItem()));
                }

                this.gN = true;
            } else if (this.gN && this.kw.size() > 3) {
                ek.thePlayer.sendQueue.addToSendQueue(this.kw.get(0));
                ek.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
                if (this.kw.size() > 1) {
                    for (int j = 1; j < this.kw.size(); j++) {
                        Packet queuedPacket = this.kw.get(j);
                        ek.thePlayer.sendQueue.addToSendQueue(queuedPacket);
                    }

                    this.kw.clear();
                }

                this.gN = false;
            } else if (this.gN) {
                this.kw.add(event.dD());
                event.cP(true);
            }
        }
    }

    private void eo() {
        if (this.kv == null) {
            this.kv = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }
}
