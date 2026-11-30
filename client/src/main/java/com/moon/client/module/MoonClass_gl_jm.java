package com.moon.client.module;

import com.moon.client.module.impl.movement.AntiVoidModule;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_jm extends MoonClass_gl<AntiVoidModule> {
    public MoonClass_gl_jm() {
        super(AntiVoidModule.class);
    }

    public boolean hv() {
        if (ek.thePlayer == null) {
            return true;
        }

        for (int yOffset = 0; yOffset < ek.thePlayer.posY + ek.thePlayer.getEyeHeight(); yOffset++) {
            AxisAlignedBB boundingBox = ek.thePlayer.getCollisionBoundingBox().offset(0.0, -yOffset, 0.0);
            if (!ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, boundingBox).isEmpty()) {
                return true;
            }
        }

        return false;
    }
}
