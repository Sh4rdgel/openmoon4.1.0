package com.moon.client.hud;
import lombok.Getter;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_sg_tn;
import com.moon.client.render.MoonClass_sg_to;
import com.moon.client.render.MoonClass_sg_tp;
import com.moon.client.render.MoonFramebuffer;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qg;
import com.moon.client.via.MoonClass_qj;
import java.util.Arrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL13;

public class MoonClass_nt_ob extends MoonClass_nt {
    private static final Minecraft yc = Minecraft.getMinecraft();
    @Getter
    private final MoonFramebuffer yd = new MoonFramebuffer(1, 1, false);
    @Getter
    private MoonFramebuffer xY = new MoonFramebuffer(1, 1, false, 33324);
    @Getter
    private MoonFramebuffer xZ = new MoonFramebuffer(1, 1, false, 33324);
    @Getter
    private final float[] ye = new float[100];
    @Getter
    private final MoonClass_nm yf = new MoonClass_nm();
    @Getter
    private final MoonClass_nt_nw yg;
    @Getter
    private MoonClass_qg ya;
    @Getter
    private MoonClass_qg tw;
    @Getter
    private MoonClass_qg yb;

    public MoonClass_nt_ob(ESPModule espModule, MoonClass_nt_nw sourceLayer) {
        super(espModule);
        this.yg = sourceLayer;
        Arrays.fill(this.ye, 1.0F);
    }

    @Override
    public void render() {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        double width = scaledResolution.getScaledWidth_double();
        double height = scaledResolution.getScaledHeight_double();
        double x = 0.0;
        double y = 0.0;
        double minU = 0.0;
        double maxU = 1.0;
        double maxV = 1.0;
        double minV = 0.0;
        GlStateManager.resetColor();
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.enableAlpha();
        GlStateManager.enableLighting();
        GlStateManager.alphaFunc(516, 0.0F);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        worldRenderer.begin(7, DefaultVertexFormats.aqF);
        worldRenderer.pos(x, y + height, 0.0).tex(minU, minV).endVertex();
        worldRenderer.pos(x + width, y + height, 0.0).tex(maxU, minV).endVertex();
        worldRenderer.pos(x + width, y, 0.0).tex(maxU, maxV).endVertex();
        worldRenderer.pos(x, y, 0.0).tex(minU, maxV).endVertex();
        this.yd.uD();
        tessellator.draw();
        GlStateManager.bindTexture(0);
        GlStateManager.alphaFunc(516, 0.1F);
    }

    @Override
    public void oC() {
        this.b(this.yg.getXr());
    }

    @Override
    public void pV() {
    }

    @Override
    public boolean pW() {
        return true;
    }

    public void b(MoonFramebuffer sourceFramebuffer) {
        if (this.yb == null) {
            this.tw = MoonClass_qg.tf().b(RectangleEnum_sk.ENTITY_OUTLINE).tl().tj().tm();
            this.ya = MoonClass_qg.tf().b(RectangleEnum_sk.JUMP_FLOOD_OUTLINE).tl().tj().tm();
            this.yb = MoonClass_qg.tf().b(RectangleEnum_sk.JUMP_FLOOD_OUTLINE_BASE).tl().tj().tm();
        }

        if (this.xY.j(yc.displayWidth, yc.displayHeight)) {
            this.xY.X(9728);
        }

        if (this.xZ.j(yc.displayWidth, yc.displayHeight)) {
            this.xZ.X(9728);
        }

        if (this.yd.j(yc.displayWidth, yc.displayHeight)) {
            this.yd.X(9728);
        }

        int outlineRadius = this.getXa().getRH_2().value();
        if (outlineRadius <= 0) {
            this.yd.S(false);
            this.yd.clear();
        } else {
            GlStateManager.enableBlend();
            GlStateManager.disableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.disableAlpha();
            this.a(sourceFramebuffer);
            this.c(sourceFramebuffer);
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
        }
    }

    public void a(MoonFramebuffer sourceFramebuffer) {
        GlStateManager.enableLighting();
        GL13.glActiveTexture(33984);
        sourceFramebuffer.uD();
        this.xY.S(false);
        this.xY.clear();
        if (this.yb.Dr() instanceof MoonClass_sg_to baseShader) {
            baseShader.getShader().xH();
            GL13.glActiveTexture(33984);
            GlStateManager.bindTexture(sourceFramebuffer.Eb);
            baseShader.getHQ().at(0);
        }

        this.yb.render();
    }

    public void c(MoonFramebuffer sourceFramebuffer) {
        int outlineRadius = this.getXa().getRH_2().value();

        for (int step = Integer.highestOneBit(outlineRadius); step > 0; step >>= 1) {
            this.xZ.S(false);
            if (this.ya.Dr() instanceof MoonClass_sg_tp jumpFloodShader) {
                jumpFloodShader.getShader().xH();
                GL13.glActiveTexture(33984);
                GlStateManager.bindTexture(this.xY.Eb);
                jumpFloodShader.getHS().at(0);
                jumpFloodShader.getHU().e(step, 0.0F, 0.0F, 0.0F);
                jumpFloodShader.getHW().k(yc.displayWidth, yc.displayHeight);
            }

            MoonFramebuffer swapBuffer = this.xY;
            this.xY = this.xZ;
            this.xZ = swapBuffer;
            this.ya.render();
        }

        GlStateManager.tryBlendFuncSeparate(1, 0, 1, 0);
        this.yd.S(false);
        this.yd.clear();
        if (this.tw.Dr() instanceof MoonClass_sg_tn outlineShader) {
            outlineShader.getShader().xH();
            GL13.glActiveTexture(MoonClass_qj.tS());
            outlineShader.getHB().at(MoonClass_qj.qW());
            GlStateManager.bindTexture(this.xY.Eb);
            GL13.glActiveTexture(33984);
            outlineShader.getHA().at(0);
            GlStateManager.bindTexture(sourceFramebuffer.Eb);
            outlineShader.getHI().k(1.0F / yc.displayWidth, 1.0F / yc.displayHeight);
            outlineShader.getHK().bk(outlineRadius);
            outlineShader.getHH().a(this.ye);
            outlineShader.getHD().ai(false);
            outlineShader.getHL().bk(this.getXa().getRI_2().value());
            outlineShader.getHM().bk(this.getXa().getRJ_2().value());
            outlineShader.getHN().bk(this.getXa().getRK_2().value());
        }

        this.tw.render();
        GL13.glActiveTexture(MoonClass_qj.tS());
        GlStateManager.bindTexture(0);
        GL13.glActiveTexture(MoonClass_qj.tR());
        GlStateManager.bindTexture(0);
        GL13.glActiveTexture(33984);
        GlStateManager.bindTexture(0);
    }
}
