package com.moon.client.ui;
import lombok.RequiredArgsConstructor;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;

@RequiredArgsConstructor
public class MoonClass_abmImpl_abn implements MoonClass_abm {
    private static final float Xc = 10.0F;
    private static final float Xd = 12.0F;
    private final MoonClass_adc Xe = new MoonClass_adc(100L, Easing.LINEAR);
    private final ModernOverlayConfiguration Xf;
    private ClickGUIModule nO;
    private float x;
    private float y;
    private float yG;
    private float yH;

    @Override
    public void init() {
        this.nO = this.Xf.clickGuiScreen().QY_2();
        this.Xf.content().init();
        this.Xf.buttons().forEach(MoonClass_abq::init);
    }

    @Override
    public void C(int mouseX, int mouseY) {
        this.Ct();
        this.Xe.a(0.0F, 1.0F, true);
        float screenWidth = MoonClass_acv.getAaf().getScaledWidth();
        float screenHeight = MoonClass_acv.getAaf().getScaledHeight();
        float animProgress = this.Xe.EE();
        float translateX = (this.x + 100.0F) / screenWidth * (1.0F - animProgress);
        float translateY = (this.y + 125.0F) / screenHeight * (1.0F - animProgress);
        MoonClass_qd.f(translateX, translateY, 0.0F);
        MoonClass_qd.e(animProgress, animProgress, 1.0F);
        MoonClass_qd.X(animProgress);
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
        MoonClass_abp content = this.Xf.content();
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(-20000.0F, -20000.0F, 40000.0F, 40000.0F, 0.0F, Integer.MIN_VALUE));
        rectBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.yG, this.yH, 16.0F, -15658735));
        outlineBatch.a(MoonClass_sjImpl_so.a(this.x - 1.0F, this.y - 1.0F, this.yG + 2.0F, this.yH + 2.0F, 17.0F, 0.25F, -10790053));
        String title = this.Xf.title();
        String description = this.Xf.description();
        float titleX = this.x + 10.0F;
        float titleY = this.y + 10.0F;
        float descX = this.x + 10.0F;
        float descY = this.y + 10.0F + font.M(12.0F);
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        font.c(textBatch, "§l" + title, 12.0F, titleX, titleY, -1);
        font.c(textBatch, description, 7.0F, descX, descY, -5592406);
        float buttonOffsetX = 0.0F;

        for (MoonClass_abq button : this.Xf.buttons()) {
            button.x(this.x + 200.0F - 10.0F - button.yG - buttonOffsetX);
            button.y(this.y + this.yH - 10.0F - button.yH);
            button.a(rectBatch, textBatch, this.nO);
            buttonOffsetX += button.yG + 10.0F;
        }

        rectBatch.render();
        outlineBatch.render();
        textBatch.render();
        content.x(this.x + 100.0F - content.yG / 2.0F);
        content.y(descY + font.M(7.0F) + 12.0F);
        content.C(mouseX, mouseY);
        MoonClass_qd.sI();
        MoonClass_qd.sL();
        MoonClass_qd.sJ();
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        for (MoonClass_abq button : this.Xf.buttons()) {
            if (button.q(mouseX, mouseY)) {
                button.Xr().accept(null);
                return;
            }
        }

        this.Xf.content().b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        this.Xf.content().l(mouseX, mouseY, mouseButton);
    }

    @Override
    public void a(char typedChar, int keyCode) {
        this.Xf.content().a(typedChar, keyCode);
    }

    private void Ct() {
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
        float width = Math.max(this.Xf.content().yG() + 20.0F, 200.0F);
        float height = this.Xf.content().yH() + 36.0F + 20.0F + font.M(7.0F) + font.M(12.0F);
        this.yG = width;
        this.yH = height;
        this.x = this.Xf.x().get() - width / 2.0F;
        this.y = this.Xf.y().get() - height / 2.0F;
    }
}
