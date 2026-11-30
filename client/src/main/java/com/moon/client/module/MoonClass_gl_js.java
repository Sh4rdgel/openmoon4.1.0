package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent.PreType;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.potion.Potion;

public class MoonClass_gl_js extends MoonClass_gl<FlightModule> {
    private final MoonClass_acy jX = new MoonClass_acy();
    private boolean jY;
    private boolean jZ;
    private boolean ka;
    private int counter;
    private double moveSpeed;
    private double jV;
    private double kb;
    private float ke = 1.0F;
    private double kf;

    public MoonClass_gl_js() {
        super(FlightModule.class);
    }

    @Override
    public void ec() {
        this.counter = 0;
        this.jV = 0.0;
        this.jY = false;
        this.jZ = false;
        this.ke = 1.0F;
        this.kf = 0.0;
        this.jX.si();
        if (ek.thePlayer.lastGroundY - ek.thePlayer.posY >= 2.5 && this.module().getIU().value()) {
            this.ka = true;
        }
    }

    @Override
    public void ed() {
        ek.timer.timerSpeed = 1.0F;
        this.ke = 1.0F;
        this.kf = 0.0;
        ek.thePlayer.motionX = 0.0;
        ek.thePlayer.motionZ = 0.0;
        this.ka = false;
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        FlightModule flight = this.module();
        if (event.ds() == PreType.PRE) {
            if (this.ka) {
                double dropSpeed = flight.getIV().value().floatValue();
                ek.thePlayer.motionY = ek.gameSettings.keyBindSneak.isKeyDown() ? -dropSpeed : (ek.gameSettings.keyBindJump.isKeyDown() ? dropSpeed : 0.0);
                return;
            }

            boolean noBoost = !flight.iR.value();
            if (noBoost) {
                this.counter++;
            }

            if (flight.iW.value()) {
                this.hB();
            }

            if (this.counter > 1) {
                if (this.counter % 5 != 0) {
                    this.kb = this.kb + MoonClass_acl.c(1.0E-13, 1.0E-12);
                }

                event.y(ek.thePlayer.posY + this.kb);
            } else if (this.counter == 1) {
                ek.timer.timerSpeed = 1.0F;
                this.ke = 1.0F;
            }

            ek.thePlayer.motionY = 0.0;
            if (!noBoost && !this.jZ) {
                this.hy();
                this.jZ = true;
            }

            if (ek.thePlayer.isMoving() && noBoost && ek.thePlayer.onGround) {
                ek.thePlayer.motionY = this.hx();
            }
        }

        if (event.ds() == PreType.POST) {
            double deltaX = ek.thePlayer.posX - ek.thePlayer.prevPosX;
            double deltaZ = ek.thePlayer.posZ - ek.thePlayer.prevPosZ;
            this.jV = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        FlightModule flight = this.module();
        if (this.ka) {
            event.b(flight.getIV().value().floatValue());
        } else {
            if (flight.iR.value()) {
                this.b(event);
            } else {
                event.b(MoonClass_acn.hz());
            }
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == com.moon.client.event.impl.MinecraftRunTickEvent4.PreType.POST && ek.thePlayer != null && ek.theWorld != null) {
            this.kf = this.kf + Math.max(0.0F, this.ke - 1.0F);

            while (this.kf >= 1.0) {
                this.kf--;
                this.hw();
            }
        }
    }

    private void hw() {
        EntityPlayerSP player = ek.thePlayer;
        if (player != null && !player.isDead && player.ridingEntity == null) {
            double prevX = player.prevPosX;
            double prevY = player.prevPosY;
            double prevZ = player.prevPosZ;
            player.ticksExisted++;
            player.updateRiderPosition();
            player.prevPosX = prevX;
            player.prevPosY = prevY;
            player.prevPosZ = prevZ;
        } else {
            this.kf = 0.0;
        }
    }

    private void hB() {
        FlightModule flight = this.module();
        boolean boostActive = this.jY && !this.jX.u(flight.iY.value().intValue());
        float speed = boostActive ? flight.iX.value() : 1.0F;
        if (flight.ja.value()) {
            ek.timer.timerSpeed = 1.0F;
            this.ke = speed;
        } else {
            ek.timer.timerSpeed = speed;
            this.ke = 1.0F;
        }
    }

    private void b(EntityMoveEntityEvent event) {
        FlightModule flight = this.module();
        if (this.counter == 0 && !ek.thePlayer.onGround) {
            this.module().r(false);
            MoonClass_ah.aJ()
                .bc()
                .a(Notification.builder().title("Flight").message("Can only be enabled while being on ground").duration(4000L).type(SuccessEnum_pc.ERROR).build());
        } else {
            if (!ek.thePlayer.isMoving()) {
                this.moveSpeed = 0.0;
            }

            double baseSpeed = MoonClass_acn.hz();
            boolean hasSpeed = ek.thePlayer.isPotionActive(Potion.moveSpeed);
            switch (this.counter) {
                case 2:
                    double jumpMotion = this.hx();
                    ek.thePlayer.motionY = jumpMotion;
                    event.y(jumpMotion);
                    double launchFactor = 1.7 - (hasSpeed ? 0.21 : 0.0);
                    this.moveSpeed = launchFactor * baseSpeed;
                    this.counter++;
                    this.jY = true;
                    break;
                case 3:
                    this.moveSpeed = this.moveSpeed * (flight.iT.value().floatValue() - (hasSpeed ? 0.3 : 0.0));
                    this.counter++;
                    break;
                case 4:
                    double decay = 0.06 * (this.jV - baseSpeed);
                    this.moveSpeed = this.jV - decay;
                    this.counter++;
                    break;
                default:
                    this.counter++;
                    this.moveSpeed = this.jV - this.jV / 158.0;
                    List collisions = ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getCollisionBoundingBox().offset(0.0, ek.thePlayer.motionY, 0.0));
                    if (!collisions.isEmpty() || ek.thePlayer.isCollidedVertically) {
                        this.counter = 1;
                    }
            }

            this.moveSpeed = Math.max(this.moveSpeed, baseSpeed);
            if (ek.thePlayer.isMoving()) {
                event.b(this.moveSpeed);
            } else {
                event.b(0.0);
            }
        }
    }

    private double hx() {
        return ek.thePlayer.isPotionActive(Potion.jump) ? 0.8125 : 0.42F;
    }

    private void hy() {
        NetHandlerPlayClient sendQueue = ek.thePlayer.sendQueue;
        double x = ek.thePlayer.posX;
        double y = ek.thePlayer.posY;
        double z = ek.thePlayer.posZ;
        int packets = 67 + (ek.thePlayer.getActivePotionEffect(Potion.jump) != null ? 89 : 0);

        for (int i = 0; i < packets; i++) {
            sendQueue.l(new C04PacketPlayerPosition(x, y + 0.055, z, false));
            sendQueue.l(new C04PacketPlayerPosition(x, y, z, false));
            sendQueue.l(new C04PacketPlayerPosition(x, y + 5.1E-5, z, false));
        }

        sendQueue.addToSendQueue(new C04PacketPlayerPosition(x, y, z, true));
    }
}
