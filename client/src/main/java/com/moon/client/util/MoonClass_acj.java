package com.moon.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;

public class MoonClass_acj {
    private static final Frustum Zm = new Frustum();

    public static boolean q(Entity entity) {
        return a(entity.getCollisionBoundingBox()) || entity.ignoreFrustumCheck;
    }

    public static boolean a(AxisAlignedBB boundingBox) {
        return DT().isBoundingBoxInFrustum(boundingBox);
    }

    public static Frustum DT() {
        Entity renderViewEntity = Minecraft.getMinecraft().getRenderViewEntity();
        Zm.setPosition(renderViewEntity.posX, renderViewEntity.posY, renderViewEntity.posZ);
        return Zm;
    }
}
