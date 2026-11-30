package com.moon.client.module;

import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;

public class MoonClass_me extends MoonClass_mf {
    private final MoonClass_acy pd = new MoonClass_acy();
    private boolean km;

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (this.jK() && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            if (pe.thePlayer.isMoving()) {
                if (pe.thePlayer.onGround) {
                    pe.thePlayer.motionY = 0.42F;
                } else if (pe.thePlayer.motionY < 0.24) {
                    pe.thePlayer.motionY = -0.2F;
                }

                return;
            }

            if (pe.thePlayer.onGround) {
                pe.thePlayer.motionY = 0.41988;
            }

            if (this.pd.u(2000L)) {
                pe.thePlayer.motionY = -0.1F;
                this.pd.si();
            }
        } else {
            this.pd.si();
        }
    }

    @Override
    public void a(EntityMoveEntityEvent event) {
        if (this.jK() && pe.thePlayer.isMoving()) {
            event.b(MoonClass_acn.hz());
        }
    }

    @Subscribe
    public void a(EntityLivingBaseOnLivingUpdateEvent event) {
        event.cP(true);
    }

    @Override
    public void jJ() {
        if (this.jK() && !pe.thePlayer.isMoving()) {
            pe.thePlayer.motionY = 0.41988;
        }
    }
}
