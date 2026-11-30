package com.moon.client.util;

import java.awt.Color;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.src.Config;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class MoonClass_aci {
    private static final FloatBuffer Zl = GLAllocation.createDirectFloatBuffer(4);

    public static void a(Color color) {
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.defaultTexUnit, 1.0F, 1.0F);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableLighting();
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
        Zl.position(0);
        Zl.put(color.getRed() / 255.0F);
        Zl.put(color.getGreen() / 255.0F);
        Zl.put(color.getBlue() / 255.0F);
        Zl.put(color.getAlpha() / 255.0F);
        if (Config.isShowGlErrors()) {
            Shaders.setEntityColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
        }

        Zl.flip();
        GL11.glTexEnv(8960, 8705, Zl);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
    }

    public static void DS() {
        GlStateManager.enableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 5890);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_CONSTANT);
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        if (Config.isShowGlErrors()) {
            Shaders.setEntityColor(0.0F, 0.0F, 0.0F, 0.0F);
        }
    }
}
