package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.movement.NoSlowDownModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class MoonClass_gl_ka extends MoonClass_gl<NoSlowDownModule> {
    private KillAuraModule kv;

    public MoonClass_gl_ka() {
        super(NoSlowDownModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        this.eo();
        EntityLivingBase target = this.kv.getFB_2().getTarget();
        boolean noTarget = target == null || !this.kv.cT();
        boolean pushedOrBlocking = ek.thePlayer.isUsingItem() || ek.thePlayer.isBlocking();
        if (ek.thePlayer.isMoving() && pushedOrBlocking && noTarget && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            int currentSlot = ek.thePlayer.inventory.currentItem;
            ek.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot % 8 + 1));
            ek.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot));
            if (this.module().jf.value()) {
                ek.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(ek.thePlayer.getCurrentEquippedItem()));
            }
        }
    }

    private void eo() {
        if (this.kv == null) {
            this.kv = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }
}
