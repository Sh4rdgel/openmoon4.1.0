package com.moon.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public final class MoonClass_ve {
    public static void a(int textureId, float red, float green, float blue, float alpha) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.getMinecraft());
        a(textureId, 0.0F, 0.0F, (float)scaledResolution.getScaledWidth_double(), (float)scaledResolution.getScaledHeight_double(), red, green, blue, alpha);
    }

    public static void b(int textureId, float red, float green, float blue, float alpha) {
        GlStateManager.cullFace(5889);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        GlStateManager.cullFace(5888);
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        a(textureId, -1.0F, 1.0F, 1.0F, -1.0F, red, green, blue, alpha);
        GlStateManager.cullFace(5889);
        GlStateManager.popMatrix();
        GlStateManager.cullFace(5888);
        GlStateManager.popMatrix();
    }

    public static void a(int textureId, float x1, float y1, float x2, float y2, float red, float green, float blue, float alpha) {
        a(textureId, x1, y1, x2, y2, 0.0F, 0.0F, 1.0F, 1.0F, red, green, blue, alpha);
    }

    public static void a(
        int textureId,
        float x1,
        float y1,
        float x2,
        float y2,
        float u1,
        float v1,
        float u2,
        float v2,
        float red,
        float green,
        float blue,
        float alpha
    ) {
        GlStateManager.bindTexture(textureId);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.aqH);
        worldRenderer.pos(x1, y2, 0.0).tex(u1, v1).color(red, green, blue, alpha).endVertex();
        worldRenderer.pos(x2, y2, 0.0).tex(u2, v1).color(red, green, blue, alpha).endVertex();
        worldRenderer.pos(x2, y1, 0.0).tex(u2, v2).color(red, green, blue, alpha).endVertex();
        worldRenderer.pos(x1, y1, 0.0).tex(u1, v2).color(red, green, blue, alpha).endVertex();
        tessellator.draw();
    }
}
