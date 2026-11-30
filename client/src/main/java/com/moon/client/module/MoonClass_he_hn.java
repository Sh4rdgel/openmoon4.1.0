package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import net.minecraft.entity.EntityLivingBase;

public class MoonClass_he_hn extends MoonClass_he {
    @Override
    public void a(NetHandlerPlayClientEvent event) {
    }

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.fI()) {
            boolean hasTarget = this.gq.getFB_2().gj();
            EntityLivingBase target = this.gq.getFB_2().getTarget();
            int elapsedTicks = this.gq.getFD_2().elapsedTicks();
            double attackDelay = this.gq.getFD_2().eG();
            if (!hasTarget || !(elapsedTicks < attackDelay - 1.0) && target.hurtResistantTime <= 13) {
                this.fK();
            } else {
                this.fJ();
            }
        }
    }

    @Override
    public void dW() {
    }

    @Override
    public void disable() {
        this.fK();
    }

    @Override
    public void fG() {
    }

    @Override
    public void fH() {
    }
}
