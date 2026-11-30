package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.potion.Potion;

public class MoonClass_gl_kf extends MoonClass_gl<SpeedModule> {
    private float ky;
    private float kz;
    private float kA;
    private boolean wasOnGround;
    private double moveSpeed;
    private int jT;

    public MoonClass_gl_kf() {
        super(SpeedModule.class);
    }

    @Override
    public void ec() {
        this.moveSpeed = 0.0;
        this.jT = 0;
        super.ec();
    }

    @Override
    public void ed() {
        super.ed();
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        boolean hasSpeedPotion = ek.thePlayer.isPotionActive(Potion.moveSpeed);
        float moveForward = ek.thePlayer.moveForward;
        float moveStrafing = ek.thePlayer.moveStrafing;
        float rotationYaw = ek.thePlayer.rotationYaw;
        double prevHorizontalSpeed = ek.thePlayer.previousHorizontalSpeed;
        if (ek.thePlayer.isMoving()) {
            double baseSpeed = this.hz();
            if (ek.thePlayer.onGround && !this.wasOnGround) {
                this.jT = ek.thePlayer.ticksExisted;
                double speedMultiplier = hasSpeedPotion ? 2.08 : 2.14;
                this.moveSpeed = baseSpeed * speedMultiplier;
                double jumpMotionY = !this.module().getJk().value() ? 0.42F : 0.4F;
                if (ek.thePlayer.isPotionActive(Potion.jump)) {
                    jumpMotionY += (ek.thePlayer.getActivePotionEffect(Potion.jump).deincrementDuration() + 1) * 0.101F;
                }

                event.y(ek.thePlayer.motionY = jumpMotionY);
                this.wasOnGround = true;
            } else if (this.wasOnGround) {
                this.wasOnGround = false;
                double frictionFactor = hasSpeedPotion ? 0.597 : 0.78;
                double speedDiff = frictionFactor * (prevHorizontalSpeed - baseSpeed);
                this.moveSpeed = prevHorizontalSpeed - speedDiff;
            } else {
                this.moveSpeed = this.moveSpeed * 0.91F + 0.026F;
            }

            event.b(this.moveSpeed);
        }
    }

    @Deprecated
    private boolean b(float forward, float strafe, float yaw) {
        float absYaw = Math.abs(yaw);
        float prevAbsYaw = Math.abs(this.kA);
        boolean changed = forward != this.ky || strafe != this.kz || absYaw - prevAbsYaw >= 45.0F;
        if (changed) {
            this.moveSpeed = this.moveSpeed * 0.91F + 0.026F;
        }

        this.ky = forward;
        this.kz = strafe;
        this.kA = yaw;
        return changed;
    }

    private double hz() {
        double baseSpeed = ek.thePlayer.getAlwaysRenderNameTagForRender() ? 0.2873 : 0.216;
        if (ek.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }
}
