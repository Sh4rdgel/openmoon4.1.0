package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.movement.NoSlowDownModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;

public class MoonClass_gl_jy extends MoonClass_gl<NoSlowDownModule> {
    private KillAuraModule kv;

    public MoonClass_gl_jy() {
        super(NoSlowDownModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (ek.thePlayer != null) {
            this.eo();
            EntityLivingBase target = this.kv.getFB_2().getTarget();
            boolean noTarget = target == null || !this.kv.cT();
            boolean pushedOrBlocking = ek.thePlayer.isUsingItem() || ek.thePlayer.isBlocking();
            if (ek.thePlayer.isMoving()
                && pushedOrBlocking
                && noTarget
                && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE
                && ek.thePlayer.getHeldItem() != null) {
                Item heldItem = ek.thePlayer.getHeldItem().getItem();
                if (heldItem instanceof ItemSword) {
                    ek.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(null));
                    return;
                }

                boolean shouldSwapSlot;
                if (heldItem instanceof ItemBow) {
                    shouldSwapSlot = this.module().jd.b(NoSlowDownModule.SwordsType.BOW);
                } else {
                    shouldSwapSlot = this.module().jd.b(NoSlowDownModule.SwordsType.CONSUMABLE);
                }

                if (shouldSwapSlot) {
                    int currentSlot = ek.thePlayer.inventory.currentItem;
                    ek.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot % 8 + 1));
                    ek.thePlayer.sendQueue.l(new C09PacketHeldItemChange(currentSlot));
                }
            }
        }
    }

    private void eo() {
        if (this.kv == null) {
            this.kv = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }
}
