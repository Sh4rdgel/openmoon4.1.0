package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acf;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;

public class MoonClass_ow_ox extends MoonClass_ow {
    private final MoonClass_adc Ah = new MoonClass_adc(450L, Easing.EASE_IN_OUT_BACK);
    private final MoonClass_ada Ai = new MoonClass_ada();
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
                MoonClass_nq.a(this.Ag, this.x() - 1.0F, this.y() - 1.0F, 127.0F, 52.0F, null, this::rD);
            }
        } else if (this.Ak != null && this.visible) {
            this.rD();
        }

        MoonClass_qd.sJ();
        MoonClass_qd.sI();
        MoonClass_qd.sL();
        if (target != null) {
            this.Aj = target;
            this.Ak = target;
            this.visible = true;
        } else {
            this.Aj = null;
            this.visible = false;
        }
    }

    private void rD() {
        int healthColor = this.color();
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        this.width = 125.0F;
        this.height = 50.0F;
        MoonClass_qg batch = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        int borderColor = 1610612736;
        float borderThickness = 1.0F;
        batch.a(MoonClass_sjImpl_sp.b(this.x() - borderThickness, this.y() - borderThickness, this.width + borderThickness * 2.0F, borderThickness, borderColor));
        batch.a(MoonClass_sjImpl_sp.b(this.x() - borderThickness, this.y() + this.height, this.width + borderThickness * 2.0F, borderThickness, borderColor));
        batch.a(MoonClass_sjImpl_sp.b(this.x() - borderThickness, this.y(), borderThickness, this.height, borderColor));
        batch.a(MoonClass_sjImpl_sp.b(this.x() + this.width, this.y(), borderThickness, this.height, borderColor));
        batch.a(MoonClass_sjImpl_sp.b(this.x(), this.y(), this.width, this.height, -1728053248));
        float barHeight = 11.0F;
        float barWidth = this.width - 34.0F;
        float healthPercent = Math.min(this.Ak.getHealth(), this.Ak.getMaxHealth()) / this.Ak.getMaxHealth();
        float barY = this.y() + 17.0F;
        batch.a(MoonClass_sjImpl_sp.b(this.x() + 30.0F, barY, barWidth, barHeight, Integer.MIN_VALUE));
        batch.a(MoonClass_sjImpl_sp.b(this.x() + 30.0F, barY, barWidth * healthPercent, barHeight, healthColor));
        batch.render();
        float armorStartX = this.x() + 27.0F;
        float armorY = barY + barHeight + 1.5F;
        float armorSize = 14.0F;

        for (int i = 0; i < 4; i++) {
            float slotX = armorStartX + (armorSize + 3.0F) * i;
            ItemStack armorStack = this.Ak.getEquipmentInSlot(4 - i);
            if (armorStack != null) {
                GlStateManager.disableRescaleNormal();
                RenderHelper.enableStandardItemLighting();
                Ae.getRenderItem().a(armorStack, slotX, armorY + 1.0F);
                Ae.getRenderItem().a(Ae.fontRendererObj, armorStack, slotX, armorY + 1.0F);
                RenderHelper.disableStandardItemLighting();
                GlStateManager.enableRescaleNormal();
            }
        }

        String healthText = MoonClass_acl.a(this.Ak.getHealth(), 1) + "";
        Ae.fontRendererObj.drawStringWithShadow(healthText, this.x() + 30.0F + barWidth / 2.0F - Ae.fontRendererObj.getStringWidth(healthText) / 2.0F, barY + 1.5F, healthColor);
        this.a(this.x() + 14.0F, this.y() + 45.5F, 21, MathHelper.clamp_float(this.Ak.rotationYawHead, -35.0F, 35.0F), this.Ak.rotationPitch, this.Ak);
        Ae.fontRendererObj.drawStringWithShadow(this.Ak.getName(), this.x() + 30.0F, this.y() + 6.0F, -1);
    }

    @Override
    public void E(boolean flag) {
    }

    @Override
    public void ry() {
        this.iO();
        this.Ah.a(0.0F, 1.0F, this.visible);
        this.Ag.A(this.visible);
        if (this.rz() != this.Aj) {
            this.Al = 50L;
            this.Am = System.currentTimeMillis();
            this.Aj = this.rz();
        }

        if (System.currentTimeMillis() - this.Am < this.Al || !this.Ah.EB()) {
            this.bg.getVS().pJ();
            this.bg.getVR().ua(true);
        }
    }

    private int color() {
        this.iO();
        return this.Ak != null
            ? Color.HSBtoRGB(Math.max(0.0F, Math.min(this.Ak.getHealth(), this.Ak.getMaxHealth()) / this.Ak.getMaxHealth()) / 3.0F, 1.0F, 0.9F) | 0xFF000000
            : -1;
    }

    private void iO() {
        if (this.pr == null || this.bg == null) {
            this.pr = MoonClass_ah.aJ().ak().f(HUDModule.class);
            this.bg = MoonClass_ah.aJ().bg();
        }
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
