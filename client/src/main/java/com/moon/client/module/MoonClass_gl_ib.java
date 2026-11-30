package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.combat.VelocityModule;
import com.moon.events.subscription.Subscribe;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;

public class MoonClass_gl_ib extends MoonClass_gl<VelocityModule> {
    private final Queue<C0FPacketConfirmTransaction> gY = new LinkedBlockingQueue<>();
    private boolean gZ = false;
    private boolean ha = false;

    public MoonClass_gl_ib() {
        super(VelocityModule.class);
    }

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (ek.thePlayer != null && ek.thePlayer.ticksExisted > 20) {
            if (event.dD() instanceof C0FPacketConfirmTransaction transactionPacket) {
                if (!this.gZ && this.ha) {
                    event.cP(true);
                    this.gY.add(transactionPacket);
                }

                this.gZ = false;
            } else if (event.dD() instanceof S08PacketPlayerPosLook) {
                this.gZ = true;
            }
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST) {
            this.ha = false;

            C0FPacketConfirmTransaction transactionPacket;
            while ((transactionPacket = this.gY.poll()) != null) {
                ek.thePlayer.sendQueue.addToSendQueue(transactionPacket);
            }

            this.module().ag("Grim (2.0)");
        }
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        if (!this.gZ) {
            event.dw(true);
            event.dv(true);
            this.ha = true;
        }
    }
}
