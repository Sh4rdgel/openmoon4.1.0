package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_jq extends MoonClass_gl<FlightModule> {
    private int jT;
    private double moveSpeed;
    private boolean jU;
    private double jV;
    private boolean jW;

    public MoonClass_gl_jq() {
        super(FlightModule.class);
    }

    @Override
    public void ec() {
        this.jT = 0;
        this.moveSpeed = 0.0;
        this.jV = 0.0;
        this.jW = false;
        this.jU = false;
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            double deltaX = ek.thePlayer.posX - ek.thePlayer.prevPosX;
            double deltaZ = ek.thePlayer.posZ - ek.thePlayer.prevPosZ;
            this.jV = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
            if (!ek.thePlayer.onGround) {
                event.y(ek.thePlayer.posY - 0.005);
                ek.thePlayer.motionY = 0.0;
            }

            event.dt(true);
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.onGround) {
            if (this.jU) {
                event.y(ek.thePlayer.motionY = 0.42F);
                this.moveSpeed *= 2.145F;
            } else {
                this.moveSpeed = 0.287F * this.module().iN.value();
            }
        } else if (this.jU) {
            this.moveSpeed = this.jV - 0.72 * (this.jV - MoonClass_acn.hz());
        } else {
            this.moveSpeed = this.jV - this.jV / 159.0;
            if (ek.thePlayer.isCollidedHorizontally || ek.thePlayer.isCollidedVertically) {
                this.moveSpeed = MoonClass_acn.hz();
            }
        }

        this.moveSpeed = Math.max(this.moveSpeed, MoonClass_acn.hz());
        this.jU = ek.thePlayer.onGround;
        event.b(this.moveSpeed);
    }
}
