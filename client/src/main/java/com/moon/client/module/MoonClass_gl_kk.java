package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.EntityRendererRenderWorldEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;

public class MoonClass_gl_kk extends MoonClass_gl<SpeedModule> {
    private double kF;
    private double kG;
    private double kH;
    private double speed;
    private double kI;

    public MoonClass_gl_kk() {
        super(SpeedModule.class);
    }

    @Override
    public void ec() {
        this.kI = ek.thePlayer.posY;
    }

    @Override
    public void ed() {
        this.kF = 0.0;
        this.kG = 0.0;
        this.speed = 0.0;
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
    }

    @Subscribe
    public void a(EntityRendererRenderWorldEvent event) {
        if (this.module().getJn().value() == SpeedModule.GroundType.GROUND) {
            event.y(this.kI);
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        switch ((SpeedModule.GroundType)this.module().getJn().value()) {
            case GROUND:
                if (this.kG > 10.0) {
                    if (this.kF <= 8.0 && this.kF > 0.0) {
                        this.speed = MoonClass_acn.hz() * 0.9 + this.kF * 0.15;
                    } else {
                        this.speed = MoonClass_acn.hz() * 1.3F;
                    }

                    boolean sprintActive = ek.thePlayer.getAlwaysRenderNameTagForRender();
                    if (!sprintActive) {
                        this.speed *= 0.8;
                    }

                    event.b(this.speed);
                }
                break;
            case HOP:
                if (ek.thePlayer.isMoving() && ++this.kG >= 2.0) {
                    double hopSpeed = ek.thePlayer.onGround ? MoonClass_acn.hz() * 2.38F : MoonClass_acn.hz() * 1.4F;
                    event.b(hopSpeed);
                } else if (!ek.thePlayer.isMoving()) {
                    this.kG = 0.0;
                }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        switch ((SpeedModule.GroundType)this.module().getJn().value()) {
            case GROUND:
                if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
                    if (ek.thePlayer.posY % 0.015625 == 0.0) {
                        this.kI = ek.thePlayer.posY;
                    }

                    if (ek.thePlayer.isMoving()) {
                        this.kG++;
                        if (ek.thePlayer.onGround) {
                            ek.thePlayer.motionY = 0.42F;
                            this.kF = 1.0;
                        } else if (++this.kF <= 10.0) {
                            ek.thePlayer.motionY = 0.0;
                            event.dt(true);
                        }
                    } else {
                        this.kG = 0.0;
                    }
                }
                break;
            case HOP:
                if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
                    if (ek.thePlayer.onGround && ek.thePlayer.isMoving()) {
                        ek.thePlayer.motionY = 0.42F;
                        this.kH = 0.0;
                    }

                    if (!ek.thePlayer.onGround && this.kH == 0.0) {
                        ek.thePlayer.motionY = -0.0784000015258789;
                        this.kH++;
                    }
                }
        }
    }
}
