package com.moon.client.hud;
import lombok.Getter;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.render.MoonClass_vd;
import com.moon.client.render.MoonFramebuffer;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.via.MoonClass_qg;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class MoonClass_ny {
    private static final MoonClass_pm xG = MoonClass_pr.av("ESP glow blur");
    private static final Minecraft xH = Minecraft.getMinecraft();
    private static final int[] xI = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2084, 4096};
    @Getter
    private final ESPModule xJ;
    @Getter
    private final MoonFramebuffer xK = new MoonFramebuffer(1, 1, false);
    @Getter
    private final MoonFramebuffer xL = new MoonFramebuffer(1, 1, false);
    @Getter
    private final MoonFramebuffer[] xM = new MoonFramebuffer[6];
    @Getter
    private int xN;
    @Getter
    private int xO;
    @Getter
    private MoonClass_qg xP;
    @Getter
    private MoonClass_qg xQ;

    public void b(MoonFramebuffer sourceFramebuffer, MoonFramebuffer glowFramebuffer) {
        try (MoonClass_pr.Inner_a profileScope = xG.sr()) {
            int iterations = this.getXJ().getRu().value();
            float radius = this.getXJ().getRv().value();
            int displayWidth = xH.displayWidth;
            int displayHeight = xH.displayHeight;
            if (this.xN != displayWidth || this.xO != displayHeight || this.xP == null || this.xQ == null) {
                this.xN = displayWidth;
                this.xO = displayHeight;
                if (this.xP != null) {
                    this.xP.Dq().rV();
                }

                if (this.xQ != null) {
                    this.xQ.Dq().rV();
                }

                this.xP = MoonClass_qg.tf().b(RectangleEnum_sk.GLOW_DOWN).tl().tj().tm();
                this.xQ = MoonClass_qg.tf().b(RectangleEnum_sk.GLOW_UP).tl().tj().tm();
            }

            if (this.xK.j(xH.displayWidth, xH.displayHeight)) {
                this.xK.X(9729);
            }

            if (this.xL.j(xH.displayWidth / 2, xH.displayHeight / 2)) {
                this.xL.X(9729);
            }

            for (int i = 0; i < this.xM.length; i++) {
                int divisor = xI[i];
                MoonFramebuffer mipFramebuffer = this.xM[i];
                if (mipFramebuffer.j(xH.displayWidth / divisor, xH.displayHeight / divisor)) {
                    mipFramebuffer.X(9729);
                    mipFramebuffer.Y(33648);
                }
            }

            GlStateManager.tryBlendFuncSeparate(1, 0, 1, 0);
            this.a(glowFramebuffer, this.xL, radius);

            for (int passIndex = iterations; passIndex > 0; passIndex--) {
                this.a(sourceFramebuffer, passIndex == iterations ? this.xL.Eb : this.xM[passIndex].Eb, passIndex == 1 ? this.xK : this.xM[passIndex - 1], radius);
            }
        }
    }

    private void a(MoonFramebuffer sourceFramebuffer, MoonFramebuffer targetFramebuffer, float radius) {
        MoonClass_vd.d(RectangleEnum_sk.GLOW_DOWN).i(this.xP).as(sourceFramebuffer.Eb).d(targetFramebuffer).bi(radius).render();
    }

    private void a(MoonFramebuffer baseFramebuffer, int sourceTexture, MoonFramebuffer targetFramebuffer, float radius) {
        boolean isFinalPass = targetFramebuffer == this.xK;
        MoonClass_vd.d(RectangleEnum_sk.GLOW_UP)
            .i(this.xQ)
            .as(sourceTexture)
            .d(targetFramebuffer)
            .bi(radius)
            .bj(isFinalPass ? this.getXJ().getRw().value() : 1.0F)
            .b(baseFramebuffer.Eb, isFinalPass && this.getXJ().getRB_2().value())
            .render();
    }

    @Generated
    public MoonClass_ny(ESPModule espModule) {
        for (int i = 0; i < this.xM.length; i++) {
            this.xM[i] = new MoonFramebuffer(1, 1, false);
        }

        this.xJ = espModule;
    }
}
