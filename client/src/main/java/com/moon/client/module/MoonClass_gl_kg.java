package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.potion.Potion;

public class MoonClass_gl_kg extends MoonClass_gl<SpeedModule> {
    private boolean wasOnGround;
    private double moveSpeed;
    private boolean gZ;
    private double kB;

    public MoonClass_gl_kg() {
        super(SpeedModule.class);
    }

    @Override
    public void ec() {
        this.moveSpeed = 0.0;
        super.ec();
    }

    @Override
    public void ed() {
        super.ed();
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        boolean hasSpeedPotion = ek.thePlayer.isPotionActive(Potion.moveSpeed);
        double prevHorizontalSpeed = ek.thePlayer.previousHorizontalSpeed;
        if (ek.thePlayer.isMoving()) {
            double baseSpeed = this.hz();
            if (ek.thePlayer.onGround && !this.wasOnGround) {
                double speedMultiplier = hasSpeedPotion ? 2.63F : 2.2;
                this.moveSpeed = baseSpeed * speedMultiplier;
                double jumpMotionY = 0.4F;
                if (ek.thePlayer.isPotionActive(Potion.jump)) {
                    jumpMotionY += (ek.thePlayer.getActivePotionEffect(Potion.jump).deincrementDuration() + 1) * 0.101F;
                }

                event.y(ek.thePlayer.motionY = jumpMotionY);
                this.wasOnGround = true;
            } else if (this.wasOnGround) {
                this.wasOnGround = false;
                double frictionFactor = hasSpeedPotion ? 0.57F : 0.64F;
                double speedDiff = frictionFactor * (prevHorizontalSpeed - baseSpeed);
                this.moveSpeed = prevHorizontalSpeed - speedDiff;
            } else {
                this.moveSpeed = prevHorizontalSpeed - prevHorizontalSpeed / 159.9;
            }

            if (this.gZ) {
                if (this.module().getJv().value()) {
                    this.moveSpeed = Math.max(this.moveSpeed, this.kB * this.module().getJw().value().floatValue());
                }

                this.gZ = false;
            }

            this.moveSpeed = Math.max(this.moveSpeed, baseSpeed);
            event.b(this.moveSpeed);
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof S27PacketExplosion explosionPacket) {
            float explosionMotionX = explosionPacket.func_149149_c();
            float explosionMotionZ = explosionPacket.func_149147_e();
            this.gZ = explosionMotionX != 0.0F || explosionPacket.func_149144_d() != 0.0F || explosionMotionZ != 0.0F;
            this.kB = Math.hypot(explosionMotionX, explosionMotionZ);
        } else if (event.dD() instanceof S12PacketEntityVelocity velocityPacket) {
            if (velocityPacket.getEntityID() != ek.thePlayer.getMaxFallHeight()) {
                return;
            }

            double velocityX = velocityPacket.getMotionX() / 8000.0;
            double velocityZ = velocityPacket.getMotionZ() / 8000.0;
            this.gZ = velocityX != 0.0 || velocityZ != 0.0 || velocityPacket.getMotionY() != 0;
            this.kB = Math.hypot(velocityX, velocityZ);
        }
    }

    private double hz() {
        double baseSpeed = 0.2873;
        if (ek.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }
}
