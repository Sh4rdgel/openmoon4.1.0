package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.combat.VelocityModule;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_id extends MoonClass_gl<VelocityModule> {
    private boolean hc;

    public MoonClass_gl_id() {
        super(VelocityModule.class);
    }

    @Override
    public void ec() {
        this.hc = false;
        super.ec();
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            String suffixText = String.format("%d%% %d%%", this.module().fN.value(), this.module().fO.value());
            this.module().ag(suffixText);
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        if (!event.explosion() || this.module().fW.value()) {
            this.hc = event.du().Fa() > 0.05;
            if (this.module().fP.value() == 0) {
                this.a(event.du());
                boolean cancelZero = this.module().fT.value();
                if (cancelZero && this.module().fN.value() == 0) {
                    event.dw(true);
                }

                if (cancelZero && this.module().fO.value() == 0) {
                    event.dv(true);
                }

                this.hc = false;
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.hc) {
            int maxHurtTime = 20 - this.module().fP.value();
            int minHurtTime = maxHurtTime - (this.module().fQ.value() - 1);
            if (ek.thePlayer.hurtResistantTime >= minHurtTime && ek.thePlayer.hurtResistantTime <= maxHurtTime) {
                MoonClass_adh velocity = new MoonClass_adh(ek.thePlayer.motionX, ek.thePlayer.motionY, ek.thePlayer.motionZ);
                this.a(velocity);
                ek.thePlayer.g(velocity);
            }
        }
    }

    private void a(MoonClass_adh velocity) {
        int horizontalPercent = this.module().fN.value();
        int verticalPercent = this.module().fO.value();
        velocity.h(horizontalPercent / 100.0, verticalPercent / 100.0, horizontalPercent / 100.0);
        if (this.module().fS.value() && ek.thePlayer.motionY > 0.0) {
            velocity.J(-1.0);
        }

        if (this.module().fR.value()) {
            velocity.d(-1.0, -1.0);
        }
    }
}
