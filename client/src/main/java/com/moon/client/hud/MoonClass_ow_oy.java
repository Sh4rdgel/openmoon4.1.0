package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sv;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acf;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;

public class MoonClass_ow_oy extends MoonClass_ow {
    private final MoonClass_adc Ao = new MoonClass_adc(450L, Easing.EASE_IN_OUT_BACK);
    private final MoonClass_ada Ap = new MoonClass_ada();
    private HUDModule pr;
    private MoonClass_nl bg;
    private EntityPlayer Aj;
    private EntityPlayer Ak;
    private long Al;
    private long Am;
    private boolean An;
    private boolean visible;

    @Override
    public void render() {
        this.iO();
        EntityPlayer target = this.rz();
        if (this.rA()) {
            if (this.Ak != null) {
                this.width = this.rE();
                this.height = 40.0F;
                MoonClass_nq.a(this.Ag, this.x(), this.y(), this.width, this.height, this::F, this::rD);
            }
        } else {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            double scaledWidth = scaledResolution.getScaledWidth_double();
            double scaledHeight = scaledResolution.getScaledHeight_double();
            float animProgress = this.Ao.EE();
            float translateX = (float)((this.x() + this.width / 2.0F) / scaledWidth) * (1.0F - animProgress);
            float translateY = (float)((this.y() + this.height / 2.0F) / scaledHeight) * (1.0F - animProgress);
            MoonClass_qd.e(animProgress, animProgress, 1.0F);
            MoonClass_qd.f(translateX, translateY, 0.0F);
            MoonClass_qd.X(animProgress);
            if (this.Ak != null) {
                this.rD();
            }

            MoonClass_qd.sJ();
            MoonClass_qd.sI();
            MoonClass_qd.sL();
        }

        if (target != null) {
            this.Aj = target;
            this.Ak = target;
            this.visible = true;
        } else {
            this.Aj = null;
            this.visible = false;
        }

        if (this.visible != this.An) {
            this.Ao.cw(this.Ao.EE());
            this.An = this.visible;
            this.bg.getVS().pJ();
        }

        if (!this.bg.ps() && !this.bg.pr()) {
            this.Ao.a(0.0F, 1.0F, this.visible);
        }
    }

    private void rD() {
        int accentColor = this.color();
        GlStateManager.enableBlend();
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
        this.width = this.rE();
        this.height = 40.0F;
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(this.x(), this.y(), this.width, this.height, 8.0F, -870704614));
        float barHeight = 8.0F;
        float barWidth = this.width - 32.0F - 8.0F - 4.0F;
        float healthPercent = Math.min(this.Ak.getHealth(), this.Ak.getMaxHealth()) / this.Ak.getMaxHealth();
        this.Ap.d(healthPercent, 0.3F);
        rectBatch.a(MoonClass_sjImpl_sq.a(this.x() + 32.0F + 7.0F, this.y() + this.height - 7.0F - barHeight + 1.0F, barWidth, barHeight, 3.0F, Integer.MIN_VALUE));
        rectBatch.a(MoonClass_sjImpl_sq.a(this.x() + 32.0F + 7.0F, this.y() + this.height - 7.0F - barHeight + 1.0F, barWidth * this.Ap.getAaj(), barHeight, 3.0F, accentColor));
        rectBatch.render();
        MoonClass_qg headBatch = MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_ROUND).tm();
        float headX = this.x() + 5.0F;
        float headY = this.y() + 5.0F;
        float headWidth = 29.0F;
        float headHeight = 29.0F;
        float uMin = 0.125F;
        float uMax = 0.25F;
        float hatUMin = 0.625F;
        float hatUMax = 0.75F;
        headBatch.a(MoonClass_sjImpl_sv.a(headX - 1.0F, headY - 1.0F, headX + headWidth + 2.0F, headY + headHeight + 2.0F, uMin, uMin, uMax, uMax, 5.0F, -1));
        headBatch.a(MoonClass_sjImpl_sv.a(headX - 1.0F, headY - 1.0F, headX + headWidth + 2.0F, headY + headHeight + 2.0F, hatUMin, uMin, hatUMax, uMax, 5.0F, -1));
        if (this.Ak instanceof AbstractClientPlayer player) {
            Ae.getTextureManager().bindTexture(player.getLocationSkin());
        }

        headBatch.render();
        GlStateManager.bindTexture(0);
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        font.c(textBatch, this.Ak.getName(), 10.0F, this.x() + 32.0F + 8.0F, this.y() + 7.0F, -1);
        font.c(textBatch, MoonClass_acl.a(this.Ak.getHealth(), 1) + " HP", 6.5F, this.x() + 32.0F + 8.0F, this.y() + 5.5F + font.M(10.0F), -1);
        textBatch.render();
        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        outlineBatch.a(MoonClass_sjImpl_so.a(this.x() - 1.0F, this.y() - 1.0F, this.width + 2.0F, this.height + 2.0F, 8.5F, 0.25F, -12763843));
        outlineBatch.render();
    }

    private void F(boolean flag) {
        if (this.Ak != null) {
            this.width = this.rE();
            this.height = 40.0F;
            MoonClass_qg batch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            batch.a(MoonClass_sjImpl_sq.a(this.x(), this.y(), this.width, this.height, 8.0F, Color.BLACK.getRGB()));
            batch.render();
        }
    }

    @Override
    public void E(boolean flag) {
        if (this.rA()) {
            if (this.Ag.pP() > 0.001F && !this.Ag.pQ()) {
                this.F(flag);
            }
        } else {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            double scaledWidth = scaledResolution.getScaledWidth_double();
            double scaledHeight = scaledResolution.getScaledHeight_double();
            float animProgress = this.Ao.EE();
            float translateX = (float)((this.x() + this.width / 2.0F) / scaledWidth) * (1.0F - animProgress);
            float translateY = (float)((this.y() + this.height / 2.0F) / scaledHeight) * (1.0F - animProgress);
            MoonClass_qd.e(animProgress, animProgress, 1.0F);
            MoonClass_qd.f(translateX, translateY, 0.0F);
            MoonClass_qd.X(animProgress);
            this.F(flag);
            if (!this.Ao.EB()) {
                this.bg.getVS().pJ();
            }

            MoonClass_qd.sJ();
            MoonClass_qd.sL();
            MoonClass_qd.sI();
        }
    }

    @Override
    public void ry() {
        this.iO();
        this.Ao.a(0.0F, 1.0F, this.visible);
        this.Ag.A(this.visible);
        if (this.rz() != this.Aj) {
            this.Al = 50L;
            this.Am = System.currentTimeMillis();
            this.Aj = this.rz();
        }

        boolean animating = this.rA() ? this.Ag.pR() : !this.Ao.EB();
        if (this.rA() && this.Ag.pR()) {
            this.bg.getVT().pt();
        }

        if (System.currentTimeMillis() - this.Am < this.Al || animating) {
            this.bg.getVS().pJ();
            this.bg.getVR().ua(true);
        }
    }

    private float rE() {
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
        String name = this.Ak.getName();
        return Math.max(font.a(name, 10.0F) + 32.0F + 8.0F + 5.5F, 110.0F);
    }

    private int color() {
        this.iO();
        return this.Af().getVb().value() ? this.a(0.0F, this.pr, HUDModule.SyncType.SYNC, MoonClass_op.qV(), MoonClass_op.qW()) : this.Af().getVc().value();
    }

    private void iO() {
        if (this.pr == null || this.bg == null) {
            this.pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
            this.bg = MoonClass_ah.aJ().bg();
        }
    }

    private int a(float offset, HUDModule hudModule, HUDModule.SyncType syncType, int primaryColor, int secondaryColor) {
        return this.a(offset, 4500.0, hudModule, syncType, primaryColor, secondaryColor);
    }

    private int a(float offset, double duration, HUDModule hudModule, HUDModule.SyncType syncType, int primaryColor, int secondaryColor) {
        int modeIndex = syncType.ordinal();
        if (syncType == HUDModule.SyncType.SYNC) {
            primaryColor = MoonClass_op.qV();
            secondaryColor = MoonClass_op.qW();
            modeIndex = MoonClass_op.qX().ordinal() + 1;
        }

        int resultColor = -1;
        long currentTime = System.currentTimeMillis();
        switch (modeIndex) {
            case 2:
                long gradientCycle = (long)(1.5 * duration);
                int[] gradientColors = new int[]{primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor, secondaryColor, primaryColor};
                resultColor = MoonClass_acf.a(gradientColors, (float)((currentTime + (int)offset * -100L) % gradientCycle) / ((float)gradientCycle / 2.0F));
                break;
            case 3:
                long pulseCycle = (long)(1.5 * duration);
                int darkerColor = new Color(primaryColor).darker().darker().getRGB();
                int[] pulseColors = new int[]{primaryColor, darkerColor, primaryColor, darkerColor, primaryColor, darkerColor, primaryColor};
                resultColor = MoonClass_acf.a(pulseColors, (float)((currentTime + (int)offset * -100L) % pulseCycle) / ((float)pulseCycle / 2.0F));
                break;
            default:
                return primaryColor;
        }

        return resultColor;
    }
}
