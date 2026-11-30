package com.moon.client.hud;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.render.MoonClass_sd;
import com.moon.client.render.MoonClass_sg_tc;
import com.moon.client.render.MoonFramebuffer;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.via.MoonClass_qg;
import com.moon.client.via.MoonClass_qj;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

@RequiredArgsConstructor
public class MoonClass_nx {
    private static final MoonClass_pm xv = MoonClass_pr.av("ESP glow bloom");
    private static final Minecraft xw = Minecraft.getMinecraft();
    private static final int xx = 8;
    private static final int xy = 2;
    private static final float xz = 1.0F;
    private static final float xA = 60.0F;
    @Getter
    private final ESPModule xB;
    @Getter
    private final MoonFramebuffer xC = new MoonFramebuffer(1, 1, false);
    @Getter
    private final MoonFramebuffer[] xD = new MoonFramebuffer[9];
    @Getter
    private final MoonFramebuffer[] xE = new MoonFramebuffer[9];
    @Getter
    private final Map<RectangleEnum_sk, MoonClass_qg> xF = new EnumMap<>(RectangleEnum_sk.class);

    public void a(MoonFramebuffer baseFramebuffer, MoonFramebuffer glowFramebuffer) {
        try (MoonClass_pr.Inner_a profileScope = xv.sr()) {
            int displayWidth = xw.displayWidth;
            int displayHeight = xw.displayHeight;
            int levels = this.e(displayWidth, displayHeight);
            float decay = this.xB.getRy().value();
            float totalWeight = 0.0F;

            for (int i = 0; i < levels; i++) {
                totalWeight += (float)Math.pow(decay, i);
            }

            float intensity = this.xB.getRz().value() * 60.0F / totalWeight;
            if (this.xC.j(displayWidth, displayHeight)) {
                this.xC.X(9729);
            }

            for (int level = 1; level <= levels; level++) {
                this.xD[level] = a(this.xD[level], displayWidth >> level, displayHeight >> level);
                if (level < levels) {
                    this.xE[level] = a(this.xE[level], displayWidth >> level, displayHeight >> level);
                }
            }

            GlStateManager.enableBlend();
            GlStateManager.disableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.disableAlpha();
            GlStateManager.enableLighting();

            for (int downLevel = 1; downLevel <= levels; downLevel++) {
                boolean firstPass = downLevel == 1;
                MoonFramebuffer inputFramebuffer = firstPass ? glowFramebuffer : this.xD[downLevel - 1];
                this.a(RectangleEnum_sk.BLOOM_DOWN, this.xD[downLevel], downShader -> {
                    downShader.getGR().at(MoonClass_qj.qV());
                    f(MoonClass_qj.qV(), inputFramebuffer.Eb);
                    downShader.getGU().k(1.0F / inputFramebuffer.framebufferWidth, 1.0F / inputFramebuffer.framebufferHeight);
                    downShader.getGZ().ai(firstPass);
                });
            }

            for (int upLevel = levels - 1; upLevel >= 1; upLevel--) {
                MoonFramebuffer lowerFramebuffer = upLevel == levels - 1 ? this.xD[levels] : this.xE[upLevel + 1];
                MoonFramebuffer higherFramebuffer = this.xD[upLevel];
                this.a(RectangleEnum_sk.BLOOM_UP, this.xE[upLevel], upShader -> {
                    upShader.getGR().at(MoonClass_qj.qV());
                    f(MoonClass_qj.qV(), lowerFramebuffer.Eb);
                    upShader.getGS().at(MoonClass_qj.qW());
                    f(MoonClass_qj.qW(), higherFramebuffer.Eb);
                    upShader.getGU().k(1.0F / lowerFramebuffer.framebufferWidth, 1.0F / lowerFramebuffer.framebufferHeight);
                    upShader.getGV().bk(1.0F);
                    upShader.getGX().bk(decay);
                });
            }

            MoonFramebuffer bloomFramebuffer = levels == 1 ? this.xD[1] : this.xE[1];
            boolean bloomFlag = this.xB.getRB_2().value();
            this.a(RectangleEnum_sk.BLOOM_COMPOSITE, this.xC, compositeShader -> {
                compositeShader.getGR().at(MoonClass_qj.qV());
                f(MoonClass_qj.qV(), bloomFramebuffer.Eb);
                compositeShader.getGS().at(MoonClass_qj.qW());
                f(MoonClass_qj.qW(), glowFramebuffer.Eb);
                compositeShader.getGT().at(MoonClass_qj.tQ());
                f(MoonClass_qj.tQ(), baseFramebuffer.Eb);
                compositeShader.getHa().ai(bloomFlag);
                compositeShader.getGU().k(1.0F / bloomFramebuffer.framebufferWidth, 1.0F / bloomFramebuffer.framebufferHeight);
                compositeShader.getGV().bk(1.0F);
                compositeShader.getGY().bk(intensity);
                compositeShader.getGW().bk(this.xB.getRA_2().value());
            });
            f(MoonClass_qj.tQ(), 0);
            f(MoonClass_qj.qW(), 0);
            f(MoonClass_qj.qV(), 0);
            GlStateManager.setActiveTexture(33984);
            GlStateManager.enableAlpha();
        }
    }

    private int e(int width, int height) {
        int levels = Math.clamp(this.xB.getRx().value().intValue(), 1, 8);

        while (levels > 1 && Math.min(width, height) >> levels < 2) {
            levels--;
        }

        return levels;
    }

    private void a(RectangleEnum_sk shaderType, MoonFramebuffer targetFramebuffer, MoonClass_nx.Inner_a configurator) {
        MoonClass_qg renderPass = this.xF.computeIfAbsent(shaderType, key -> MoonClass_qg.tf().b(key).tl().tm());
        renderPass.Dq().Dv().oq(0);
        if (renderPass.Dr() instanceof MoonClass_sg_tc shaderData) {
            shaderData.getShader().xH();
            targetFramebuffer.S(true);
            MoonClass_sd.clear();
            configurator.define(shaderData);
        }

        renderPass.render();
    }

    private static MoonFramebuffer a(MoonFramebuffer framebuffer, int width, int height) {
        if (framebuffer == null) {
            framebuffer = new MoonFramebuffer(1, 1, false, 34842);
        }

        if (framebuffer.j(Math.max(2, width), Math.max(2, height))) {
            framebuffer.X(9729);
        }

        return framebuffer;
    }

    private static void f(int unit, int textureId) {
        GlStateManager.setActiveTexture(33984 + unit);
        GlStateManager.bindTexture(textureId);
    }

    @FunctionalInterface
    private interface Inner_a {
        void define(MoonClass_sg_tc shaderData);
    }
}
