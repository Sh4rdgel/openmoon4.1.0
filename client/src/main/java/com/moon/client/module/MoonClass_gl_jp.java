package com.moon.client.module;

import com.moon.client.event.impl.WorldGetCollidingBoundingBoxesEvent;
import com.moon.client.module.impl.movement.FlightModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_jp extends MoonClass_gl<FlightModule> {
    public MoonClass_gl_jp() {
        super(FlightModule.class);
    }

    @Subscribe
    public void a(WorldGetCollidingBoundingBoxesEvent event) {
        event.dj().add(new AxisAlignedBB(ek.thePlayer.posX, Math.floor(ek.thePlayer.posY), ek.thePlayer.posZ));
    }
}
