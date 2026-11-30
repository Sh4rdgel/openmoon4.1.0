package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.impl.movement.SpiderModule;
import com.moon.client.util.MoonClass_acl;
import com.moon.events.subscription.Subscribe;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_gl_kn extends MoonClass_gl<SpiderModule> {
    private boolean kL = false;

    public MoonClass_gl_kn() {
        super(SpiderModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (ek.thePlayer.isCollidedHorizontally && !ek.thePlayer.isOnLadder()) {
            AtomicBoolean canClimb = new AtomicBoolean(true);
            List<AxisAlignedBB> boundingBoxes = ek.theWorld.getCollidingBoundingBoxes(ek.thePlayer, ek.thePlayer.getCollisionBoundingBox().expand(0.01, 0.0, 0.01));
            if (boundingBoxes.isEmpty()) {
                canClimb.set(false);
            }

            boundingBoxes.forEach(box -> canClimb.set(box.maxX == Math.round(box.maxX) || box.maxZ == Math.round(box.maxZ)));
            if (canClimb.get()) {
                if (ek.thePlayer.ticksExisted % 2 == 0) {
                    ek.thePlayer.motionY = 1.0;
                } else {
                    ek.thePlayer.motionY = 0.20000005F + MoonClass_acl.u(1.0E-4F, 0.001F);
                }

                this.kL = true;
            } else {
                this.kL = false;
            }
        } else if (this.kL) {
            ek.thePlayer.motionY = 0.0;
            this.kL = false;
        }
    }
}
