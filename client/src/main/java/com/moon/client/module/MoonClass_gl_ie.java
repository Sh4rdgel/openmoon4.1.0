package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.combat.VelocityModule;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_ie extends MoonClass_gl<VelocityModule> {
    private boolean gZ;
    private double hd;
    private int he;

    public MoonClass_gl_ie() {
        super(VelocityModule.class);
    }

    @Override
    public void ec() {
        super.ec();
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE) {
            this.module().ag("Watchdog");
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        double motionY = event.du().y;
        if (motionY > 0.0) {
            this.hd = motionY;
            this.gZ = true;
            this.he = 0;
        }

        event.dw(true);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.gZ) {
            if (this.he == 3 && !MoonClass_ah.aJ().ak().<Module>f(SpeedModule.class).cT()) {
                ek.thePlayer.motionY = -0.0784;
            }

            this.he++;
        }
    }

    private void a(MoonClass_adh velocity) {
    }
}
