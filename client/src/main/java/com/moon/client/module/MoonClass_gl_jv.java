package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.WorldGetCollidingBoundingBoxesEvent;
import com.moon.client.event.impl.gtEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.util.MoonClass_acn;
import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Tuple;

public class MoonClass_gl_jv extends MoonClass_gl<FlightModule> {
    private static final int kf = 9;
    private final LinkedList<Tuple<Packet<?>, Long>> kg = new LinkedList<>();
    private int kh;
    private int ki;
    private boolean kj;
    private boolean kk;
    private boolean kl;
    private boolean km;

    public MoonClass_gl_jv() {
        super(FlightModule.class);
    }

    @Override
    public void ec() {
        this.kk = false;
        this.kj = true;
        this.ki = 0;
        this.km = false;
        this.f(0L);
    }

    @Override
    public void ed() {
        this.kh = 0;
        this.f(0L);
    }

    @Subscribe
    public void a(gtEvent event) {
        if (this.module().getIO().value()) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        boolean enabled = this.module().getIO().value();
        if (enabled) {
            Packet packet = event.dD();
            boolean shouldDelay = packet instanceof S00PacketKeepAlive || packet instanceof S32PacketConfirmTransaction;
            if (shouldDelay) {
                this.kg.add(new Tuple<>(packet, System.currentTimeMillis()));
                event.cP(true);
            } else if (event.dD() instanceof C0FPacketConfirmTransaction) {
                this.kk = true;
                this.kj = false;
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            boolean enabled = this.module().getIO().value();
            int delayTicks = this.module().getIP().value();
            boolean active = this.module().getIQ().value();
            if (!this.kg.isEmpty()) {
                this.f(delayTicks * 50L);
            }

            if (enabled && !this.kk) {
                active = true;
            }

            if (!this.kj && active && enabled) {
                double posX = ek.thePlayer.posX;
                double posY = ek.thePlayer.posY;
                double posZ = ek.thePlayer.posZ;
                BlockPos belowPos = new BlockPos(posX, posY - 1.5, posZ);
                ItemStack blockStack = new ItemStack(Blocks.stone.getItem(ek.theWorld, belowPos));
                ek.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(belowPos, 1, blockStack, 0.0F, (float)(0.5 + Math.random() * 0.1F), 0.0F));
                this.kh++;
                if (this.kh < 4) {
                    event.cP(true);
                    if (this.kh == 2) {
                        ek.thePlayer.sendQueue.addToSendQueue(new C0BPacketEntityAction(ek.thePlayer, C0BPacketEntityAction.Action.START_SPRINTING));
                    }
                } else if (this.kh == 4) {
                    ek.thePlayer
                        .sendQueue
                        .addToSendQueue(
                            new C03PacketPlayer.C06PacketPlayerPosLook(posX, posY + 5.0, posZ, ek.thePlayer.rotationYaw, ek.thePlayer.rotationPitch, false)
                        );
                    ek.thePlayer
                        .sendQueue
                        .addToSendQueue(
                            new C03PacketPlayer.C06PacketPlayerPosLook(posX, posY, posZ, ek.thePlayer.rotationYaw, ek.thePlayer.rotationPitch, false)
                        );
                    ek.thePlayer
                        .sendQueue
                        .addToSendQueue(
                            new C03PacketPlayer.C06PacketPlayerPosLook(posX, posY, posZ, ek.thePlayer.rotationYaw, ek.thePlayer.rotationPitch, true)
                        );
                }

                if (ek.thePlayer.hurtResistantTime >= 15) {
                    this.kl = true;
                }

                if (this.kl) {
                    this.ki++;
                }
            }
        }
    }

    private void f(long delayMs) {
        long now = System.currentTimeMillis();

        Tuple entry;
        while ((entry = this.kg.peek()) != null) {
            Packet packet = (Packet)entry.getFirst();
            long timestamp = (Long)entry.getSecond();
            if (now - timestamp < delayMs) {
                break;
            }

            if (ek.getNetHandler() != null) {
                ek.k(packet);
            }

            this.kg.poll();
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
        if (this.kh >= 5 && this.kl) {
            if (ek.thePlayer.onGround && !this.km) {
                event.y(0.42F);
                this.km = true;
            } else {
                event.y(0.0);
            }

            int boostTicks = 9 + this.module().getIP().value() * 2;
            if (this.ki < boostTicks) {
                event.b(2.5);
            } else {
                event.b(MoonClass_acn.hz());
            }
        } else {
            event.b(0.0);
        }
    }

    @Subscribe
    public void a(WorldGetCollidingBoundingBoxesEvent event) {
        event.dj().add(new AxisAlignedBB(ek.thePlayer.posX, Math.floor(ek.thePlayer.posY), ek.thePlayer.posZ));
    }
}
