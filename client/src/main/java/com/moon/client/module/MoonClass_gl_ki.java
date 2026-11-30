package com.moon.client.module;

import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_ki extends MoonClass_gl<SpeedModule> {
    private int jT;
    private double moveSpeed;
    private double jV;
    private int he;

    public MoonClass_gl_ki() {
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
    public void a(EntityMoveEntityEvent event) {
        if (ek.thePlayer.isMoving()) {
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
                this.moveSpeed *= 0.98F;
            } else {
                this.moveSpeed += 0.025999999F;
            }

            switch (this.jT) {
                case 1:
                    float jumpMotionY = 0.4F;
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

            int ticksSinceVelocity = ek.thePlayer.ticksExisted - this.he;
            if (ticksSinceVelocity > 0 && ticksSinceVelocity < 5 && !ek.thePlayer.isBurning() && !ek.thePlayer.isInLava() && !ek.thePlayer.canTriggerWalking() && this.module().jr.value()) {
                event.b(MoonClass_acn.hz() * Math.max(this.module().js.value() - ticksSinceVelocity * 0.08F, 1.0F));
                this.moveSpeed *= 0.8F;
            } else {
                this.moveSpeed = Math.max(this.moveSpeed, MoonClass_acn.v(0.01F));
                event.b(this.moveSpeed);
            }
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        MoonClass_adh velocity = event.du();
        double velX = velocity.getX();
        double velZ = velocity.getZ();
        double horizontalVelocity = Math.hypot(velX, velZ);
        if (horizontalVelocity > 0.1 && !event.explosion()) {
            this.moveSpeed = 0.216 + horizontalVelocity;
            this.he = ek.thePlayer.ticksExisted;
        }
    }

    @Subscribe
    public void a(EntityLivingBaseOnLivingUpdateEvent event) {
        event.cP(true);
    }
}
