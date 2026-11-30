package com.moon.client.module.impl.movement;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent.PreType;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;

public class AntiPlateModule extends Module {
    private double moveSpeed;
    private int iJ;

    public AntiPlateModule(String name, String alias, String description, CombatEnum_gk category) {
        super(name, alias, description, category);
    }

    @Override
    public void disable() {
        this.iJ = 9;
        this.moveSpeed = 0.0;
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (eb.theWorld != null && eb.thePlayer != null && event.ds() != PreType.PRE && event.ds() != PreType.BEFORE) {
            if (eb.thePlayer.isMoving()) {
                if (eb.thePlayer.onGround) {
                    this.moveSpeed = 0.29;
                    MoonClass_acn.b(this.moveSpeed);
                    eb.thePlayer.jump();
                    this.iJ = 9;
                } else {
                    this.moveSpeed = 0.262;
                    MoonClass_acn.b(this.moveSpeed);
                    this.iJ--;
                    if (this.iJ < 0) {
                        eb.thePlayer.setPosition(eb.thePlayer.posX, eb.thePlayer.posY - 8.0E-15, eb.thePlayer.posZ);
                        eb.thePlayer.motionY = 0.0;
                    }
                }
            }
        }
    }

    @Generated
    public double gL() {
        return this.moveSpeed;
    }

    @Generated
    public int gM() {
        return this.iJ;
    }
}
