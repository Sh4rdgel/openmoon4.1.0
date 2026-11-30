package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.combat.VelocityModule;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.subscription.Subscribe;
import java.util.LinkedList;
import net.minecraft.util.Tuple;

public class MoonClass_gl_ia extends MoonClass_gl<VelocityModule> {
    private final LinkedList<Tuple<NetHandlerPlayClientHandleEntityVelocityEvent, Integer>> gX = new LinkedList<>();

    public MoonClass_gl_ia() {
        super(VelocityModule.class);
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        if (!event.explosion() || this.module().fW.value()) {
            Tuple previousEntry = null;
            if (this.module().fU.value()) {
                previousEntry = this.gX.peek();
                this.gX.clear();
            }

            int tick = previousEntry != null ? (Integer)previousEntry.getSecond() : ek.thePlayer.ticksExisted;
            this.gX.add(new Tuple<>(event, tick));
            event.cP(true);
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            Tuple entry;
            while ((entry = this.gX.peek()) != null) {
                NetHandlerPlayClientHandleEntityVelocityEvent velocityEvent = (NetHandlerPlayClientHandleEntityVelocityEvent)entry.getFirst();
                MoonClass_adh velocity = velocityEvent.du();
                int tick = (Integer)entry.getSecond();
                if (ek.thePlayer.ticksExisted - tick < this.module().fV.value()) {
                    break;
                }

                if (velocityEvent.explosion()) {
                    ek.thePlayer.f(velocity);
                } else {
                    ek.thePlayer.g(velocity);
                }

                this.gX.poll();
            }

            this.module().ag("Delayed");
        }
    }
}
