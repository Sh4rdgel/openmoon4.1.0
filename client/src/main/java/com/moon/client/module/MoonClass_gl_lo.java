package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.player.NoFallModule;
import com.moon.events.subscription.Subscribe;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_lo extends MoonClass_gl<NoFallModule> {
    public MoonClass_gl_lo() {
        super(NoFallModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE && ek.thePlayer.fallDistance >= 2.9 && this.hv()) {
            event.dt(true);
            ek.thePlayer.fallDistance = 0.0F;
        }
    }

    private boolean hv() {
        if (ek.thePlayer == null) {
            return true;
        }

        for (int offsetY = 0; offsetY < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); offsetY++) {
            AxisAlignedBB checkBox = ek.thePlayer.getCollisionBoundingBox().offset(0.0, -offsetY, 0.0);
            if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, checkBox).isEmpty()) {
                return true;
            }
        }

        return false;
    }
}
