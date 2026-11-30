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

public class MoonClass_gl_kd extends MoonClass_gl<NoSlowDownModule> {
    private KillAuraModule kv;
    private int kx;

    public MoonClass_gl_kd() {
        super(NoSlowDownModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        this.eo();
        EntityLivingBase target = this.kv.getFB_2().getTarget();
        if (ek.thePlayer.isMoving() && ek.thePlayer.isUsingItem() && (target == null || !this.kv.cT())) {
            int currentSlot = ek.thePlayer.inventory.currentItem;
            if (ek.thePlayer.isBlocking() && this.module().jd.b(NoSlowDownModule.SwordsType.SWORDS)) {
                if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST) {
                }
            } else {
                Item heldItem = ek.thePlayer.getHeldItem().getItem();
                boolean shouldPlace = false;
                if (heldItem instanceof ItemSword) {
                    return;
                }

                if (heldItem instanceof ItemBow) {
                    shouldPlace = this.module().jd.b(NoSlowDownModule.SwordsType.BOW);
                } else {
                    shouldPlace = this.module().jd.b(NoSlowDownModule.SwordsType.CONSUMABLE);
                }

                if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST && shouldPlace) {
                    ek.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(ek.thePlayer.getCurrentEquippedItem()));
                }
            }

            this.kx++;
        } else {
            this.kx = 0;
        }
    }

    private void eo() {
        if (this.kv == null) {
            this.kv = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }
}
