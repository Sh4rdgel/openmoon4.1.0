package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityMoveFlyingEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_kh extends MoonClass_gl<SpeedModule> {
    private int jT;
    private double moveSpeed;
    private double jV;
    private float kC;
    private float kD;
    private float kE;

    public MoonClass_gl_kh() {
        super(SpeedModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            double deltaX = ek.thePlayer.posX - ek.thePlayer.lastTickPosX;
            double deltaZ = ek.thePlayer.posZ - ek.thePlayer.lastTickPosZ;
            this.jV = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        }
    }

    @Subscribe
    public void a(EntityMoveFlyingEvent event) {
        if (!this.module().getJo().value() && ek.thePlayer.isMoving()) {
            if (ek.thePlayer.onGround) {
                ek.thePlayer.jump();
            }

            float moveYaw = MoonClass_acn.j(this.kE, this.kC, this.kD);
            if (this.module().getJp().value() && ek.thePlayer.hurtTime == 9) {
                MoonClass_acn.a(this.module().getJq().value() * 0.2F, moveYaw);
            }

            MoonClass_acn.a(MoonClass_acn.Ec(), moveYaw);
        } else if (!this.module().getJo().value()) {
            ek.thePlayer.motionX = 0.0;
            ek.thePlayer.motionZ = 0.0;
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        this.kC = event.cM();
        this.kD = event.da();
        this.kE = event.yaw();
        if (this.module().getJo().value() && ek.thePlayer.isMoving()) {
            this.jT++;
            boolean justJumped = this.jT == 1 && ek.thePlayer.onGround;
            boolean secondTick = this.jT == 2;
            float slipperiness = 0.6F;
            this.moveSpeed = this.jV;
            this.moveSpeed *= 0.91F;
            if (secondTick) {
                this.moveSpeed *= slipperiness;
            }

            if (justJumped) {
                this.moveSpeed += 0.2F;
                this.moveSpeed = this.moveSpeed + ek.thePlayer.getSoundVolume() * 0.16277136F / (float)Math.pow(0.91F * slipperiness, 3.0);
            } else {
                this.moveSpeed += 0.025999999F;
            }

            switch (this.jT) {
                case 1:
                    float jumpMotionY = 0.42F;
                    if (ek.thePlayer.onGround && ek.thePlayer.isMoving()) {
                        if (ek.thePlayer.isPotionActive(Potion.jump)) {
                            jumpMotionY += (ek.thePlayer.getActivePotionEffect(Potion.jump).deincrementDuration() + 1) * 0.1F;
                        }

                        event.y(ek.thePlayer.motionY = jumpMotionY);
                    }
                case 2:
                    break;
                default:
                    AxisAlignedBB offsetBox = ek.thePlayer.getCollisionBoundingBox().offset(0.0, ek.thePlayer.motionY, 0.0);
                    boolean collidedVertically = ek.thePlayer.isCollidedVertically;
                    if ((ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, offsetBox).size() > 0 || collidedVertically) && this.jT > 0) {
                        this.jT = 0;
                    }
            }

            this.moveSpeed = Math.max(this.moveSpeed, MoonClass_acn.aA(true));
            event.b(this.moveSpeed);
        }
    }
}
