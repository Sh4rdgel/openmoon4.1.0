package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.util.MoonClass_acl;

public class MoonClass_md extends MoonClass_mf {
    private float yaw;
    private boolean km;
    private double pc;

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (this.jK() && pe.thePlayer.isMoving()) {
            if (pe.thePlayer.onGround) {
                this.yaw = pe.thePlayer.rotationYaw;
            }

            if (pe.thePlayer.onGround && event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
                pe.thePlayer.motionY = 0.41988;
                this.pc = pe.thePlayer.posY;
                this.km = true;
            } else {
                boolean alignedY = MoonClass_acl.a(pe.thePlayer.posY, 2) == Math.round(pe.thePlayer.posY);
                if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && this.km && alignedY) {
                    pe.thePlayer.motionY = 0.0;
                    this.km = false;
                }
            }
        }
    }

    @Override
    public void a(EntityMoveEntityEvent event) {
        if (this.jK() && pe.thePlayer.isMoving()) {
            event.cZ(1.0F);
            event.da(0.0F);
            event.yaw(this.yaw);
            event.b(0.19);
        }
    }

    @Override
    public void jJ() {
        this.km = true;
    }
}
