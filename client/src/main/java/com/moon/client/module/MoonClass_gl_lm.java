package com.moon.client.module;

import com.moon.client.event.impl.WorldGetCollidingBoundingBoxesEvent;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_lm extends MoonClass_gl<NoFallModule> {
    public MoonClass_gl_lm() {
        super(NoFallModule.class);
    }

    @Subscribe
    public void b(WorldGetCollidingBoundingBoxesEvent event) {
        if (ek.thePlayer.fallDistance > 2.5) {
            event.dj().add(new AxisAlignedBB(ek.thePlayer.posX, Math.floor(ek.thePlayer.posY / 0.25) * 0.25, ek.thePlayer.posZ));
        }
    }
}
