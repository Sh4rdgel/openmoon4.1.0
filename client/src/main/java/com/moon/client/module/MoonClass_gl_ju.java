package com.moon.client.module;

import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.MinecraftRunGameLoopEvent2;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.util.Tuple;

public class MoonClass_gl_ju extends MoonClass_gl<FlightModule> {
    private final LinkedList<Tuple<Packet<?>, Long>> kc = new LinkedList<>();
    private MoonClass_adh kd;
    private double ke;

    public MoonClass_gl_ju() {
        super(FlightModule.class);
    }

    @Override
    public void ec() {
        this.f(0L);
    }

    @Override
    public void ed() {
        this.f(0L);
        this.kd = null;
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        if (!event.explosion()) {
            ;
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (!event.dC()) {
            if (this.kd == null) {
                if (event.dD() instanceof S12PacketEntityVelocity velocityPacket && velocityPacket.getEntityID() == ek.thePlayer.getMaxFallHeight()) {
                    MoonClass_adh velocity = new MoonClass_adh(velocityPacket.getMotionX() / 8000.0, velocityPacket.getMotionY() / 8000.0, velocityPacket.getMotionZ() / 8000.0);
                    double magnitude = velocity.Fa();
                    if (magnitude > 0.05) {
                        this.kd = velocity;
                    }
                }

                if (event.dD() instanceof S32PacketConfirmTransaction) {
                }
            } else {
                Packet packet = event.dD();
                long timestamp = System.currentTimeMillis();
                Tuple entry = new Tuple<>(packet, timestamp);
                this.kc.add(entry);
                event.cP(true);
            }
        }
    }

    @Subscribe
    public void a(MinecraftRunGameLoopEvent2 event) {
        if (event.getDW() == MinecraftRunGameLoopEvent2.PreType.PRE) {
            if (!this.kc.isEmpty()) {
                if (ek.thePlayer == null || ek.thePlayer.ticksExisted <= 1 || ek.thePlayer.isDead) {
                    this.module().dX();
                }

                this.f(1000000L);
            }
        }
    }

    private void f(long delayMs) {
        long now = System.currentTimeMillis();

        Tuple entry;
        while ((entry = this.kc.peek()) != null) {
            Packet packet = (Packet)entry.getFirst();
            long timestamp = (Long)entry.getSecond();
            if (now - timestamp < delayMs) {
                break;
            }

            if (ek.getNetHandler() != null) {
                ek.k(packet);
            }

            this.kc.poll();
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (this.kd != null) {
                S12PacketEntityVelocity velocityPacket = new S12PacketEntityVelocity(ek.thePlayer.getMaxFallHeight(), this.kd.getX(), this.kd.getY(), this.kd.getZ());
                if (ek.getNetHandler() != null) {
                    ek.k(velocityPacket);
                }
            }
        }
    }

    @Subscribe
    public void a(EntityMoveEntityEvent event) {
    }
}
