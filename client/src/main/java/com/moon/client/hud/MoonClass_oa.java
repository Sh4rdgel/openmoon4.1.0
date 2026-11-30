package com.moon.client.hud;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_sg_tn;
import com.moon.client.render.MoonClass_sg_to;
import com.moon.client.render.MoonClass_sg_tp;
import com.moon.client.render.MoonFramebuffer;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.via.MoonClass_qg;
import com.moon.client.via.MoonClass_qj;
import java.nio.FloatBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL13;

@RequiredArgsConstructor
public class MoonClass_oa {
    private static final Minecraft xV = Minecraft.getMinecraft();
    @Getter
    private final ESPModule xW;
    @Getter
    private final MoonFramebuffer xX = new MoonFramebuffer(1, 1, false);
    @Getter
    private MoonFramebuffer xY = new MoonFramebuffer(1, 1, false, 33324);
    @Getter
    private MoonFramebuffer xZ = new MoonFramebuffer(1, 1, false, 33324);
    @Getter
    private MoonClass_qg ya;
    @Getter
    private MoonClass_qg tw;
    @Getter
    private MoonClass_qg yb;

    public void a(MoonFramebuffer sourceFramebuffer, FloatBuffer matrixBuffer) {
        if (this.yb == null) {
            this.tw = MoonClass_qg.tf().b(RectangleEnum_sk.ENTITY_OUTLINE).tl().tj().tm();
            this.ya = MoonClass_qg.tf().b(RectangleEnum_sk.JUMP_FLOOD_OUTLINE).tl().tj().tm();
            this.yb = MoonClass_qg.tf().b(RectangleEnum_sk.JUMP_FLOOD_OUTLINE_BASE).tl().tj().tm();
        }

        if (this.xY.j(xV.displayWidth, xV.displayHeight)) {
            this.xY.X(9728);
        }

        if (this.xZ.j(xV.displayWidth, xV.displayHeight)) {
            this.xZ.X(9728);
        }

        if (this.xX.j(xV.displayWidth, xV.displayHeight)) {
            this.xX.X(9728);
        }

        int outlineRadius = this.xW.getRr().value();
        if (outlineRadius <= 0) {
            this.xX.S(false);
            this.xX.clear();
        } else {
            GlStateManager.enableBlend();
            GlStateManager.disableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.disableAlpha();
            this.a(sourceFramebuffer);
            this.b(sourceFramebuffer, matrixBuffer);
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
            baseShader.getHQ().at(0);
        }

        this.yb.render();
    }

    public void b(MoonFramebuffer sourceFramebuffer, FloatBuffer matrixBuffer) {
        int outlineRadius = this.xW.getRr().value();

        for (int step = Integer.highestOneBit(outlineRadius); step > 0; step >>= 1) {
            this.xZ.S(false);
            if (this.ya.Dr() instanceof MoonClass_sg_tp jumpFloodShader) {
                jumpFloodShader.getShader().xH();
                GL13.glActiveTexture(33984);
                GlStateManager.bindTexture(this.xY.Eb);
                jumpFloodShader.getHS().at(0);
                jumpFloodShader.getHU().e(step, 0.0F, 0.0F, 0.0F);
                jumpFloodShader.getHW().k(xV.displayWidth, xV.displayHeight);
            }

            MoonFramebuffer swapBuffer = this.xY;
            this.xY = this.xZ;
            this.xZ = swapBuffer;
            this.ya.render();
        }

        GlStateManager.tryBlendFuncSeparate(1, 0, 1, 0);
        this.xX.S(false);
        this.xX.clear();
        if (this.tw.Dr() instanceof MoonClass_sg_tn outlineShader) {
            outlineShader.getShader().xH();
            GL13.glActiveTexture(MoonClass_qj.tS());
            outlineShader.getHB().at(MoonClass_qj.qW());
            GlStateManager.bindTexture(this.xY.Eb);
            GL13.glActiveTexture(33984);
            outlineShader.getHA().at(0);
            GlStateManager.bindTexture(sourceFramebuffer.Eb);
            outlineShader.getHI().k(1.0F / xV.displayWidth, 1.0F / xV.displayHeight);
            outlineShader.getHK().bk(outlineRadius);
            outlineShader.getHH().a(this.xW.getRs().getOW());
            boolean useDepth = this.xW.getRC_2().value();
            outlineShader.getHD().ai(useDepth);
            if (useDepth) {
                GL13.glActiveTexture(MoonClass_qj.tT());
                outlineShader.getHC().at(MoonClass_qj.tQ());
                GlStateManager.bindTexture(sourceFramebuffer.Ec);
                GL13.glActiveTexture(33984);
                outlineShader.getHE().bk(this.xW.getRD_2().value());
                outlineShader.getHF().bk(this.xW.getRE_2().value().intValue());
                outlineShader.getHG().e(matrixBuffer.get(0), matrixBuffer.get(5), matrixBuffer.get(10), matrixBuffer.get(14));
            }

            outlineShader.getHL().bk(0.0F);
            outlineShader.getHM().bk(1.0F);
            outlineShader.getHN().bk(1.0F);
        }

        this.tw.render();
        GL13.glActiveTexture(MoonClass_qj.tT());
        GlStateManager.bindTexture(0);
        GL13.glActiveTexture(MoonClass_qj.tS());
        GlStateManager.bindTexture(0);
        GL13.glActiveTexture(MoonClass_qj.tR());
        GlStateManager.bindTexture(0);
        GL13.glActiveTexture(33984);
        GlStateManager.bindTexture(0);
    }
}
