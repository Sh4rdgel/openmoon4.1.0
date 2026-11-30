package com.moon.client.via;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.MoonClass_mc;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acn;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.potion.Potion;

public class MoonClass_ma extends MoonClass_mc {
    private final List<Packet> oX = new LinkedList<>();
    private int oY;
    private double oZ;
    private double pa;

    @Override
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            if (pb.gameSettings.keyBindJump.isKeyDown() && pb.thePlayer.isMoving()) {
                KeyBinding.setKeyBindState(pb.gameSettings.keyBindSprint.getKeyCode(), false);
                pb.thePlayer.setSprinting(false);
            }

            if (MoonClass_acn.hz() > 0.216 && pb.thePlayer.isMoving() && pb.thePlayer.onGround && pb.thePlayer.isPotionActive(Potion.moveSpeed.id)) {
                MoonClass_acn.b(this.fE.mC().value() ? 0.108 : (MoonClass_adq.getAbp().getAbv() > R1191Enum_adr.R1_12_2.version().getVersion() ? 0.176 : 0.126));
            } else if (pb.thePlayer.isMoving() && this.fE.mC().value()) {
                MoonClass_acn.b(0.122);
            }
        }
    }

    @Override
    public void a(EntityMoveEntityEvent event) {
    }

    @Override
    public void a(NetHandlerPlayClientEvent event) {
        boolean notJumpSneaking = !pb.gameSettings.keyBindJump.isKeyDown() || !pb.thePlayer.isMoving();
        if (event.dD() instanceof S08PacketPlayerPosLook) {
            this.oZ = 20.0;
        }

        if (notJumpSneaking && this.oZ == 0.0) {
            if (!(event.dD() instanceof C0APacketAnimation) && !(event.dD() instanceof C08PacketPlayerBlockPlacement)) {
                if (event.dD() instanceof C03PacketPlayer movePacket && !movePacket.anq()) {
                    double moveDist = Math.hypot(pb.thePlayer.posX - pb.thePlayer.prevPosX, pb.thePlayer.posZ - pb.thePlayer.prevPosZ);
                    if (movePacket.isMoving() && pb.thePlayer.onGround) {
                        double moveAngle = MoonClass_acn.Ed();
                        double dirX = -Math.sin(moveAngle);
                        double dirZ = Math.cos(moveAngle);
                        double offsetDist = this.fE.mC().value()
                            ? Math.abs(moveDist - (pb.thePlayer.isPotionActive(Potion.moveSpeed.id) ? MoonClass_acl.c(0.16, 0.18) : MoonClass_acl.c(0.08, 0.1)))
                            : Math.max(moveDist - MoonClass_acl.c(0.12, 0.125), 0.0);
                        this.oY++;
                        if (this.oY == 1) {
                            movePacket.x(movePacket.x() - dirX * offsetDist);
                            movePacket.z(movePacket.z() - dirZ * offsetDist);
                        } else {
                            this.oX.forEach(queuedPacket -> pb.thePlayer.sendQueue.addToSendQueue((Packet<?>)queuedPacket));
                            this.oX.clear();
                            event.cP(true);
                            pb.thePlayer.sendQueue.addToSendQueue(event.dD());
                            this.oY = 0;
                        }
                    } else {
                        this.oX.forEach(queuedPacket2 -> pb.thePlayer.sendQueue.addToSendQueue((Packet<?>)queuedPacket2));
                        this.oX.clear();
                        event.cP(true);
                        pb.thePlayer.sendQueue.addToSendQueue(event.dD());
                        this.oY = 0;
                    }
                }
            } else {
                event.cP(true);
                this.oX.add(event.dD());
            }
        } else if (event.dC()) {
            if (this.oZ > 0.0) {
                this.oZ--;
            }

            KeyBinding.setKeyBindState(pb.gameSettings.keyBindSprint.getKeyCode(), false);
            pb.thePlayer.setSprinting(false);
            this.oX.forEach(queuedPacket3 -> pb.thePlayer.sendQueue.addToSendQueue((Packet<?>)queuedPacket3));
            this.oX.clear();
            event.cP(true);
            pb.thePlayer.sendQueue.addToSendQueue(event.dD());
            this.oY = 0;
        }
    }

    @Override
    public void jJ() {
    }

    @Override
    public void disable() {
    }

    @Override
    public void dW() {
        this.oY = 0;
    }
}
