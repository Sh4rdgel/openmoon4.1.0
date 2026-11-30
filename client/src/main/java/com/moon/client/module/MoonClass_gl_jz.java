package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.movement.NoSlowDownModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.EnumFacing;

public class MoonClass_gl_jz extends MoonClass_gl<NoSlowDownModule> {
    private KillAuraModule kv;

    public MoonClass_gl_jz() {
        super(NoSlowDownModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        this.eo();
        EntityLivingBase target = this.kv.getFB_2().getTarget();
        if (ek.thePlayer.isMoving() && ek.thePlayer.isUsingItem() && (target == null || !this.kv.cT())) {
            if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
                ek.thePlayer
                    .sendQueue
                    .l(
                        new C07PacketPlayerDigging(
                            C07PacketPlayerDigging.Action.RELEASE_USE_ITEM, C08PacketPlayerBlockPlacement.field_179726_a, EnumFacing.DOWN
                        )
                    );
            } else if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST) {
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
