package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityLivingBaseOnLivingUpdateEvent;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityMoveFlyingEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.event.impl.kmEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;

public class MoonClass_gl_km extends MoonClass_gl<SpeedModule> {
    private float ky;
    private float kz;
    private float kA;
    private int kK = 0;
    private int he = 0;
    private int jumpTicks = 0;
    private double moveSpeed;

    public MoonClass_gl_km() {
        super(SpeedModule.class);
    }

    @Override
    public void ec() {
        super.ec();
        this.jumpTicks = 0;
    }

    @Subscribe
    public void a(EntityMoveFlyingEvent event) {
        kmEvent strafeEvent = new kmEvent(ek.thePlayer.moveForward, ek.thePlayer.moveStrafing, ek.thePlayer.rotationYaw);
        MoonClass_ah.aJ().aj().publish(strafeEvent);
        event.yaw(strafeEvent.yaw());
    }

    @Subscribe
    public void b(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            this.kK = ek.thePlayer.onGround ? 0 : ++this.kK;
            if (ek.thePlayer.isMoving()) {
                boolean noTriggerWalking = !ek.thePlayer.canTriggerWalking();
                if (ek.thePlayer.onGround) {
                    ek.thePlayer.jump();
                    if (noTriggerWalking) {
                        boolean hasSpeedPotion = ek.thePlayer.isPotionActive(Potion.moveSpeed);
                        double speedMultiplier = hasSpeedPotion ? 1.8 : 1.68;
                        if (hasSpeedPotion) {
                            int speedAmplifier = ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
                            if (speedAmplifier > 0) {
                                speedMultiplier = 1.6;
                            }
                        }

                        if (hasSpeedPotion) {
                            speedMultiplier *= 1.0 + 0.07 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
                        }

                        kmEvent strafeEvent = new kmEvent(ek.thePlayer.moveForward, ek.thePlayer.moveStrafing, ek.thePlayer.rotationYaw);
                        MoonClass_ah.aJ().aj().publish(strafeEvent);
                        MoonClass_acn.a(this.hz() * speedMultiplier, strafeEvent.yaw(), strafeEvent.cZ(), strafeEvent.da());
                    }

                    this.jumpTicks++;
                }
            }
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        int ticksSinceVelocity = ek.thePlayer.ticksExisted - this.he;
        this.c(event.cM(), event.da(), event.yaw());
        if (ticksSinceVelocity == 1 && !ek.thePlayer.isBurning() && !ek.thePlayer.isInLava() && !ek.thePlayer.canTriggerWalking() && this.module().jl.value()) {
            event.b(this.hz() * Math.max(this.module().jm.value() - ticksSinceVelocity * 0.08F, 1.0F));
            this.moveSpeed *= 0.8F;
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

    private void c(float forward, float strafe, float yaw) {
        float absYaw = Math.abs(yaw);
        float prevAbsYaw = Math.abs(this.kA);
        if (forward != this.ky || strafe != this.kz || absYaw - prevAbsYaw >= 25.0F) {
            this.moveSpeed *= 0.91F;
        }

        this.ky = forward;
        this.kz = strafe;
        this.kA = yaw;
    }

    private double hz() {
        double baseSpeed = ek.thePlayer.getAlwaysRenderNameTagForRender() ? 0.2873 : 0.216;
        if (ek.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }
}
