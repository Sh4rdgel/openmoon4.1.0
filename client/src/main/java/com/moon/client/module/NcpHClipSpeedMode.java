package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.module.impl.movement.SpeedModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;

public class NcpHClipSpeedMode extends MoonClass_gl<SpeedModule> {
    private boolean wasOnGround;
    private double moveSpeed;

    public NcpHClipSpeedMode() {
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
        boolean hasSpeed = ek.thePlayer.isPotionActive(Potion.moveSpeed);
        if (!ek.thePlayer.isMoving()) {
            this.moveSpeed = 0.0;
            event.b(0.0);
        } else {
            if (ek.thePlayer.onGround) {
                this.p(hasSpeed ? 0.45F : 0.4F);
                ek.getNetHandler().addToSendQueue(new C04PacketPlayerPosition(ek.thePlayer.posX, ek.thePlayer.posY, ek.thePlayer.posZ, ek.thePlayer.onGround));
                double jumpMotion = !this.module().getJk().value() ? 0.42F : 0.4F;
                if (ek.thePlayer.isPotionActive(Potion.jump)) {
                    jumpMotion += (ek.thePlayer.getActivePotionEffect(Potion.jump).deincrementDuration() + 1) * 0.101F;
                }

                event.y(ek.thePlayer.motionY = jumpMotion);
                this.moveSpeed = (hasSpeed ? 0.4F : 0.3F) * (hasSpeed ? 2.08F : 2.14F);
                this.wasOnGround = true;
            } else {
                if (this.wasOnGround) {
                    this.moveSpeed = hasSpeed ? 0.55 : 0.4;
                    this.wasOnGround = false;
                    event.b(this.moveSpeed);
                }

                this.moveSpeed = Math.max(this.moveSpeed - this.moveSpeed / 158.0, this.hE());
            }

            event.b(this.moveSpeed);
        }
    }

    private void p(double distance) {
        if (!ek.thePlayer.isCollidedHorizontally) {
            double offsetX = -MathHelper.sin(MoonClass_acn.Ed()) * distance;
            double offsetZ = MathHelper.cos(MoonClass_acn.Ed()) * distance;
            AxisAlignedBB targetBox = ek.thePlayer.getCollisionBoundingBox().offset(offsetX, 0.0, offsetZ);
            if (ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, targetBox).isEmpty()) {
                ek.thePlayer.setPosition(ek.thePlayer.posX + offsetX, ek.thePlayer.posY, ek.thePlayer.posZ + offsetZ);
            }
        }
    }

    private double hE() {
        double baseSpeed = 0.2873;
        if (ek.thePlayer.isPotionActive(Potion.moveSpeed)) {
            baseSpeed *= 1.0 + 0.2 * ek.thePlayer.getActivePotionEffect(Potion.moveSpeed).deincrementDuration();
        }

        return baseSpeed;
    }
}
