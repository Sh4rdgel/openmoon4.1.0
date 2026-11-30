package com.moon.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.src.Config;
import net.minecraft.util.Vec3;
import net.optifine.shaders.Shaders;
import org.lwjgl.util.glu.GLU;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_acs {
    public static Vector4f d(Vec3 worldPos) {
        RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
        Vector4f projectedBounds = null;
        worldPos = k((float)(worldPos.xCoord - renderManager.renderPosX()), (float)(worldPos.yCoord - renderManager.renderPosY()), (float)(worldPos.zCoord - renderManager.renderPosZ()));
        if (worldPos != null && worldPos.zCoord >= 0.0 && worldPos.zCoord <= 1.0) {
            projectedBounds = new Vector4f((float)worldPos.xCoord, (float)worldPos.yCoord, (float)worldPos.zCoord, (float)worldPos.yCoord);
            projectedBounds.x = (float)Math.min(worldPos.xCoord, projectedBounds.x);
            projectedBounds.y = (float)Math.min(worldPos.yCoord, projectedBounds.y);
            projectedBounds.z = (float)Math.max(worldPos.xCoord, projectedBounds.z);
            projectedBounds.w = (float)Math.max(worldPos.yCoord, projectedBounds.w);
        }

        return projectedBounds;
    }

    public static boolean a(float x, float y, float z, double[] screenCoords) {
        if (!GLU.gluProject(x, y, z, ActiveRenderInfo.MODELVIEW, ActiveRenderInfo.PROJECTION, ActiveRenderInfo.VIEWPORT, ActiveRenderInfo.OBJECTCOORDS)
            )
         {
            return false;
        }

        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float shaderScale = Config.isShowGlErrors() ? (float)Shaders.renderWidth / Minecraft.getMinecraft().displayWidth : 1.0F;
        screenCoords[0] = ActiveRenderInfo.OBJECTCOORDS.get(0) / scaledResolution.getScaleFactor() / shaderScale;
        screenCoords[1] = scaledResolution.getScaledHeight() - ActiveRenderInfo.OBJECTCOORDS.get(1) / scaledResolution.getScaleFactor() / shaderScale;
        screenCoords[2] = ActiveRenderInfo.OBJECTCOORDS.get(2);
        return true;
    }

    public static Vec3 k(float x, float y, float z) {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float shaderScale = Config.isShowGlErrors() ? (float)Shaders.renderWidth / Minecraft.getMinecraft().displayWidth : 1.0F;
        return GLU.gluProject(
                x, y, z, ActiveRenderInfo.MODELVIEW, ActiveRenderInfo.PROJECTION, ActiveRenderInfo.VIEWPORT, ActiveRenderInfo.OBJECTCOORDS
            )
            ? new Vec3(
                ActiveRenderInfo.OBJECTCOORDS.get(0) / scaledResolution.getScaleFactor() / shaderScale,
                scaledResolution.getScaledHeight() - ActiveRenderInfo.OBJECTCOORDS.get(1) / scaledResolution.getScaleFactor() / shaderScale,
                ActiveRenderInfo.OBJECTCOORDS.get(2)
            )
            : null;
    }
}
