package com.moon.client.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class MoonClass_sd {
    public static final int Ea = 0;

    private MoonClass_sd() {
    }

    public static void a(Framebuffer framebuffer, int width, int height) {
        a(framebuffer, width, height, 0);
    }

    public static void a(Framebuffer framebuffer, int width, int height, int filter) {
        if (framebuffer.aH(width, height)) {
            framebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
            framebuffer.setFramebufferFilter(9729);
            if (filter != 0) {
                framebuffer.ej(filter);
            }
        }
    }

    public static void clear() {
        GL11.glColorMask(true, true, true, true);
        GlStateManager.colorMask(true, true, true, true);
        GlStateManager.color(0.0F, 0.0F, 0.0F, 0.0F);
        GlStateManager.matrixMode(16384);
    }
}
