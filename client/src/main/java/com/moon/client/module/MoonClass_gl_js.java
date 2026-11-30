package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acn;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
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

    public MoonClass_gl_js() {
        super(FlightModule.class);
    }

    @Override
    public void ec() {
        this.counter = 0;
        this.jV = 0.0;
        this.jY = false;
        this.jZ = false;
        this.jX.si();
        if (ek.thePlayer.lastGroundY - ek.thePlayer.posY >= 2.5 && this.module().getIU().value()) {
            this.ka = true;
        }
    }

    @Override
    public void ed() {
        ek.timer.timerSpeed = 1.0F;
        ek.thePlayer.motionX = 0.0;
        ek.thePlayer.motionZ = 0.0;
        this.ka = false;
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        FlightModule flight = this.module();
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (this.ka) {
                double verticalSpeed = flight.getIV().value().floatValue();
                ek.thePlayer.motionY = ek.gameSettings.keyBindSneak.isKeyDown() ? -verticalSpeed : (ek.gameSettings.keyBindJump.isKeyDown() ? verticalSpeed : 0.0);
                return;
            }

            boolean directMode = !flight.iR.value();
            if (directMode) {
                this.counter++;
            }

            if (flight.iW.value()) {
                this.hw();
            }

            if (this.counter > 1) {
                if (this.counter % 5 != 0) {
                    this.kb = this.kb + MoonClass_acl.c(1.0E-13, 1.0E-12);
                }

                event.y(ek.thePlayer.posY + this.kb);
            } else if (this.counter == 1) {
                ek.timer.timerSpeed = 1.0F;
            }

            ek.thePlayer.motionY = 0.0;
            if (!directMode && !this.jZ) {
                this.hy();
                this.jZ = true;
            }

            if (ek.thePlayer.isMoving() && directMode && ek.thePlayer.onGround) {
                ek.thePlayer.motionY = this.hx();
            }
        }

        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST) {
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

    private void hw() {
        FlightModule flight = this.module();
        if (this.jY && !this.jX.u(flight.iY.value().intValue())) {
            ek.timer.timerSpeed = flight.iX.value();
        } else {
            ek.timer.timerSpeed = 1.0F;
        }
    }

    private void b(EntityMoveEntityEvent event) {
        FlightModule flight = this.module();
        if (this.counter == 0 && !ek.thePlayer.onGround) {
            this.module().r(false);
            MoonClass_ah.aJ().bc().a(Notification.builder().title("Flight").message("Can only be enabled while being on ground").duration(4000L).type(SuccessEnum_pc.ERROR).build());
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
                    double speedMultiplier = 1.7 - (hasSpeed ? 0.21 : 0.0);
                    this.moveSpeed = speedMultiplier * baseSpeed;
                    this.counter++;
                    this.jY = true;
                    break;
                case 3:
                    this.moveSpeed = this.moveSpeed * (flight.iT.value().floatValue() - (hasSpeed ? 0.3 : 0.0));
                    this.counter++;
                    break;
                case 4:
                    double friction = 0.06 * (this.jV - baseSpeed);
                    this.moveSpeed = this.jV - friction;
                    this.counter++;
                    break;
                default:
                    this.counter++;
                    this.moveSpeed = this.jV - this.jV / 158.0;
                    List collidingBoxes = ek.theWorld
                        .getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getCollisionBoundingBox().offset(0.0, ek.thePlayer.motionY, 0.0));
                    if (!collidingBoxes.isEmpty() || ek.thePlayer.isCollidedVertically) {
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
        NetHandlerPlayClient netHandler = ek.thePlayer.sendQueue;
        double posX = ek.thePlayer.posX;
        double posY = ek.thePlayer.posY;
        double posZ = ek.thePlayer.posZ;
        int packetCount = 67 + (ek.thePlayer.getActivePotionEffect(Potion.jump) != null ? 89 : 0);

        for (int i = 0; i < packetCount; i++) {
            netHandler.l(new C03PacketPlayer.C04PacketPlayerPosition(posX, posY + 0.055, posZ, false));
            netHandler.l(new C03PacketPlayer.C04PacketPlayerPosition(posX, posY, posZ, false));
            netHandler.l(new C03PacketPlayer.C04PacketPlayerPosition(posX, posY + 5.1E-5, posZ, false));
        }

        netHandler.addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(posX, posY, posZ, true));
    }
}
