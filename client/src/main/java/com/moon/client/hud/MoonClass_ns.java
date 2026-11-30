package com.moon.client.hud;

import com.moon.client.render.MoonClass_vc;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

public final class MoonClass_ns {
    Framebuffer_no wR;
    Framebuffer_no wS;
    MoonClass_vc vs;
    MoonClass_ns.RegionWidthData_a wT;
    long wU = Long.MIN_VALUE;
    int wV = -1;
    LeftRecord_nr wW;
    float progress;
    float wX;
    float wY;

    void pS() {
        if (this.wR == null) {
            this.wR = new Framebuffer_no(true);
            this.wS = new Framebuffer_no(false);
            this.vs = new MoonClass_vc(1, 0);
        }
    }

    boolean a(long cacheKey, LeftRecord_nr bounds) {
        return cacheKey >= 0L && this.wU == cacheKey && this.wV >= 0 && bounds.equals(this.wW);
    }

    void pT() {
        this.wU = Long.MIN_VALUE;
        this.wV = -1;
    }

    public void pU() {
        if (this.wR != null) {
            int previousFbo = GL11.glGetInteger(36006);
            this.wR.deleteFramebuffer();
            this.wS.deleteFramebuffer();
            this.vs.rV();
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, previousFbo);
            this.wR = null;
            this.wS = null;
            this.vs = null;
            this.wT = null;
            this.wW = null;
            this.pT();
        }
    }

    record RegionWidthData_a(int regionWidth, int regionHeight, float relativeX, float relativeY, float width, float height, float radius, float strength) {
    }
}
