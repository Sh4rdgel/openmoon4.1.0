package com.moon.client.hud;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;

public class Framebuffer_no extends Framebuffer {
    private int wn;
    private int wo;
    private int wp = 1;
    private int wq = 1;

    public Framebuffer_no(boolean useDepth) {
        super(1, 1, useDepth);
    }

    public void a(int x, int y, int width, int height) {
        this.wn = x;
        this.wo = y;
        this.wp = width;
        this.wq = height;
    }

    @Override
    public void bindFramebuffer(boolean setViewport) {
        if (OpenGlHelper.useVbo()) {
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.framebufferObject);
            if (setViewport) {
                GlStateManager.glColorPointer(-this.wn, -this.wo, this.wp, this.wq);
            }
        }
    }
}
