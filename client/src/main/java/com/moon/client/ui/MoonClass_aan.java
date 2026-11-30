package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.util.Color_acm;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;

public class MoonClass_aan extends MoonClass_aaj_aas {
    private final MoonClass_adc SC = new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC);
    private final MoonClass_yk_yp SD;
    private boolean Ss;

    public MoonClass_aan(MoonClass_aak parent, MoonClass_yk_yp setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.SD = setting;
        this.SC.a(0.0F, 0.0F, true);
        this.SC.EH();
    }

    @Override
    public void t(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float progress = this.SC.EE();
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        float knobOffset = 7.5F * progress;
        renderer.a(MoonClass_sjImpl_sq.a(contentX + contentWidth - 20.0F + knobOffset, contentY + 2.0F, 10.5F, 10.5F, 4.0F, new Color_acm(Color.BLACK.getRGB()).cs(progress * 0.9F).getRGB()));
        renderer.render();
        super.t(mouseX, mouseY);
    }

    @Override
    public void u(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float progress = this.SC.EE();
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        float knobOffset = 7.5F * progress;
        renderer.a(MoonClass_sjImpl_sq.a(contentX + contentWidth - 20.0F + knobOffset, contentY + 2.0F, 10.5F, 10.5F, 4.0F, -1));
        renderer.render();
        super.u(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float innerHeight = this.TW - 4.5F;
        float progress = this.SC.EE();
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX + contentWidth - 22.0F, contentY, 22.0F, 14.5F, 6.0F, 1073741824));
        outlineRenderer.a(MoonClass_sjImpl_so.a(contentX + contentWidth - 22.5F, contentY - 0.5F, 23.0F, 15.5F, 6.5F, 0.25F, new Color_acm(-11382190).cs(1.0F - progress).getRGB()));
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX + contentWidth - 22.0F, contentY, 22.0F, 14.5F, 6.0F, new Color_acm(this.bk()).cs(progress).getRGB()));
        font.c(textRenderer, this.SD.displayName(), 7.0F, contentX, contentY + innerHeight / 2.0F - font.b(this.SD.displayName(), 7.0F) / 2.0F + 0.5F, -1);
        this.a(contentX + contentWidth - 33.0F, contentY + 4.0F, mouseX, mouseY);
        roundedRenderer.render();
        outlineRenderer.render();
        textRenderer.render();
        if (this.Ss != this.SD.value()) {
            this.SC.cw(this.SD.value() ? 1.0F : 0.0F);
            this.Ss = this.SD.value();
        }

        this.SC.a(0.0F, 1.0F, this.Ss);
        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        if (this.a(mouseX, mouseY, this.x(), this.y(), this.width(), this.TW) && mouseButton == 0) {
            this.SD.d(!this.SD.value());
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        super.l(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean qL() {
        return this.SD.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.SD;
    }
}
