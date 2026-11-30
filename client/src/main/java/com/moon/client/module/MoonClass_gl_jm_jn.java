package com.moon.client.module;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class MoonClass_gl_jm_jn extends MoonClass_gl_jm {
    private final List<Packet> jN = new ArrayList<>();
    private Vec3 jO;
    private BlockPos jP;
    private boolean jQ;
    private boolean jR;
    private int jS;

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dC()
            && (
                event.dD() instanceof C02PacketUseEntity
                    || event.dD() instanceof C07PacketPlayerDigging
                    || event.dD() instanceof C08PacketPlayerBlockPlacement
                    || event.dD() instanceof C0APacketAnimation
            )) {
            if (ek.getNetHandler().doneLoadingTerrain
                && !ek.thePlayer.capabilities.allowFlying
                && !ek.thePlayer.capabilities.isFlying
                && !this.hv()
                && this.jO != null) {
                if (ek.thePlayer.fallDistance > 20.0F) {
                    return;
                }

                if (this.jP == null) {
                    return;
                }

                Block savedBlock = ek.theWorld.getBlockState(this.jP).getBlock();
                if (savedBlock.getMaterial() == Material.air) {
                    return;
                }

                this.jN.add(event.dD());
                event.cP(true);
            }
        } else if (event.dD() instanceof C03PacketPlayer movePacket) {
            if (ek.thePlayer.ticksExisted <= 100) {
                this.jN.clear();
                return;
            }

            if (ek.getNetHandler().doneLoadingTerrain && !ek.thePlayer.capabilities.allowFlying && !ek.thePlayer.capabilities.isFlying) {
                if (!this.hv()) {
                    if (this.jO != null) {
                        if (ek.thePlayer.fallDistance > 20.0F) {
                            return;
                        }

                        if (this.jP == null) {
                            return;
                        }

                        Block cachedBlock = ek.theWorld.getBlockState(this.jP).getBlock();
                        if (cachedBlock.getMaterial() == Material.air) {
                            return;
                        }

                        this.jN.add(event.dD());
                        event.cP(true);
                        if (ek.thePlayer.fallDistance > this.module().getIJ().value() && ++this.jS >= 20) {
                            ek.thePlayer
                                .sendQueue
                                .addToSendQueue(new C03PacketPlayer.C04PacketPlayerPosition(this.jO.xCoord, this.jO.yCoord - 1.0, this.jO.zCoord, false));
                            this.jS = 0;
                            this.jQ = true;
                        }
                    }
                } else {
                    if (ek.thePlayer.onGround) {
                        this.jO = ek.thePlayer.getPositionVector();
                        BlockPos groundPos = new BlockPos(this.jO.xCoord, this.jO.yCoord - 1.0, this.jO.zCoord);
                        Block groundBlock = ek.theWorld.getBlockState(groundPos).getBlock();
                        if (groundBlock.getMaterial() != Material.air) {
                            this.jP = groundPos;
                        }

                        this.jS = 20;
                    }

                    if (!this.jN.isEmpty()) {
                        this.jN.forEach(ek.thePlayer.sendQueue::addToSendQueue);
                        this.jN.clear();
                    }
                }
            }
        } else if (event.dD() instanceof S08PacketPlayerPosLook posLookPacket) {
            this.jN.clear();
            this.jQ = false;
            if (this.jO != null) {
                double yDelta = posLookPacket.getY() - this.jO.yCoord;
                if (Math.abs(yDelta) > 2.0) {
                    this.jO = null;
                }
            }

            this.jS = 0;
        }
    }
}
