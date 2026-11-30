package com.moon.client.module;

import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class MoonClass_hsImpl_hu implements MoonClass_hs {
    @Override
    public Comparator<Entity> gq() {
        return Comparator.comparingDouble(entity -> this.b((EntityLivingBase)entity));
    }

    private double b(EntityLivingBase entity) {
        Vec3 delta = entity.getPositionVector()
            .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
            .subtract(gR.thePlayer.getPositionVector().addVector(0.0, gR.thePlayer.getEyeHeight(), 0.0));
        double yawDiff = Math.abs(gR.thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(delta.zCoord, delta.xCoord)) - 90.0)) % 360.0;
        return yawDiff > 180.0 ? 360.0 - yawDiff : yawDiff;
    }
}
