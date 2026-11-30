package com.moon.client.module;

import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;

public class MoonClass_gl_kl extends MoonClass_gl<SpeedModule> {
    private int kK;
    private double moveSpeed = 0.0;

    public MoonClass_gl_kl() {
        super(SpeedModule.class);
    }

    @Override
    public void ed() {
        if (ek.thePlayer.onGround) {
            ek.thePlayer.motionY = 0.05F;
        }

        MoonClass_acn.b(0.0);
    }

    @Subscribe
    public void a(EntityLivingBaseOnLivingUpdateEvent event) {
        event.cP(true);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            this.kK++;
            if (ek.thePlayer.onGround && ek.thePlayer.isMoving()) {
                event.y(event.y() + 0.0125F);
                ek.thePlayer.motionY = 0.0125F;
                this.moveSpeed = MoonClass_acn.v(0.6) + 0.31;
                this.kK = 0;
            }
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.isMoving()) {
            event.b(this.moveSpeed);
            int speedAmplifier = ek.thePlayer.isPotionActive(Potion.moveSpeed) ? ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration() + 1 : 0;
            this.moveSpeed = MoonClass_acn.hz() - (speedAmplifier >= 2 ? 0.061F : 0.0F);
        } else {
            event.b(0.0);
        }
    }
}
