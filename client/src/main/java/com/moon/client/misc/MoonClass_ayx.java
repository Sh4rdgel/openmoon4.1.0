package com.moon.client.misc;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.CameraModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerHeldItemWitch;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.player.PlayerItemsLayer;

public final class MoonClass_ayx {
    private static CameraModule moduleCamera;

    public static boolean p(EntityLivingBase entity) {
        if (moduleCamera == null) {
            moduleCamera = MoonClass_ah.aJ().ak().f(CameraModule.class);
        }

        if (moduleCamera.cT() && moduleCamera.pR.value()) {
            Minecraft mc = Minecraft.getMinecraft();
            if (mc.thePlayer != null && entity != mc.thePlayer && (!mc.getRenderManager().ignoreDistance() || mc.getRenderManager().colorEntities())) {
                double maxDistance = moduleCamera.pV.value().intValue();
                return entity.getDistanceSqToEntity(mc.thePlayer) > maxDistance * maxDistance;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static boolean c(LayerRenderer<?> layer) {
        return layer instanceof LayerHeldItem
            || layer instanceof LayerHeldItemWitch
            || layer instanceof LayerArrow
            || layer instanceof LayerCape
            || layer instanceof LayerDeadmau5Head
            || layer instanceof PlayerItemsLayer;
    }
}
