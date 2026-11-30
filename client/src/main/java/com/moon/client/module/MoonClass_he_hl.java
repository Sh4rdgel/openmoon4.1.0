package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import net.minecraft.entity.EntityLivingBase;

public class MoonClass_he_hl extends MoonClass_he {
    @Override
    public void a(NetHandlerPlayClientEvent event) {
    }

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.fI()) {
            boolean shouldBlock = this.gq.getFB_2().gj();
            EntityLivingBase target = this.gq.getFB_2().getTarget();
            if (shouldBlock && target.hurtResistantTime > 13) {
                this.fJ();
            } else {
                this.fK();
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
