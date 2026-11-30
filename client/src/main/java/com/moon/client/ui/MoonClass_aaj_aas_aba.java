package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.util.Color_acm;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.util.MathHelper;

public class MoonClass_aaj_aas_aba extends MoonClass_aaj_aas {
    private final MoonClass_yk_yv UG;
    private String UE;
    private boolean UF;
    private boolean dragging;

    public MoonClass_aaj_aas_aba(MoonClass_aak parent, MoonClass_yk_yv setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.UG = setting;
    }

    @Override
    public void t(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float progress = (this.UG.yP() - this.UG.yV()) / (this.UG.yW() - this.UG.yV());
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        float knobX = MathHelper.clamp_float(contentX + (contentWidth + 1.0F) * progress - 4.0F, contentX - 0.5F, contentX + contentWidth - 7.5F);
        renderer.a(MoonClass_sjImpl_sq.a(knobX, contentY + 9.5F, 8.0F, 8.0F, 3.0F, new Color_acm(Color.BLACK.getRGB()).cs(0.75F).getRGB()));
        renderer.render();
        super.t(mouseX, mouseY);
    }

    @Override
    public void u(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float progress = (this.UG.yP() - this.UG.yV()) / (this.UG.yW() - this.UG.yV());
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        float knobX = MathHelper.clamp_float(contentX + (contentWidth + 1.0F) * progress - 4.0F, contentX - 0.5F, contentX + contentWidth - 7.5F);
        renderer.a(MoonClass_sjImpl_sq.a(knobX, contentY + 9.5F, 8.0F, 8.0F, 3.0F, this.bk()));
        renderer.render();
        super.u(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float progress = (this.UG.yP() - this.UG.yV()) / (this.UG.yW() - this.UG.yV());
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX - 0.5F, contentY + 3.5F + font.M(7.0F), contentWidth + 1.0F, 3.0F, 0.75F, 1342177280));
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX - 0.5F, contentY + 3.5F + font.M(7.0F), (contentWidth + 1.0F) * progress, 3.0F, 0.75F, this.bk()));
        font.c(textRenderer, this.UG.displayName(), 7.0F, contentX, contentY, -1);
        String boxText = this.UF ? this.UE + "_" : this.UG.value().toString();
        float boxTextWidth = font.a(boxText, 7.0F);
        roundedRenderer.a(
            MoonClass_sjImpl_sq.a(
                contentX + contentWidth - boxTextWidth - 3.0F, contentY - 1.5F, boxTextWidth + 6.0F, font.M(7.0F) + 3.0F, 2.5F, this.UF ? MoonClass_aai.a(this.bk(), 0.35F) : 805306368
            )
        );
        this.a(contentX + font.a(this.UG.displayName(), 7.0F) + 4.0F, contentY + 0.5F, mouseX, mouseY);
        String valueText = this.UF ? this.UE + "_" : this.UG.value().toString();
        font.c(textRenderer, valueText, 7.0F, contentX + contentWidth - font.a(valueText, 7.0F), contentY, -1);
        roundedRenderer.render();
        textRenderer.render();
        if (this.dragging) {
            float dragValue = (mouseX - contentX) * (this.UG.yW() - this.UG.yV()) / contentWidth + this.UG.yV();
            this.UG.bv(MathHelper.clamp_float(dragValue, this.UG.yV(), this.UG.yW()));
        }

        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        String valueText = this.UG.value().toString();
        float valueWidth = font.a(valueText, 7.0F);
        boolean clickedValueBox = this.a(mouseX, mouseY, contentX + contentWidth - valueWidth - 3.0F, contentY - 1.5F, valueWidth + 6.0F, font.M(7.0F) + 3.0F);
        if (!clickedValueBox && this.a(mouseX, mouseY, contentX - 2.0F, this.y(), contentWidth + 4.0F, this.TW) && mouseButton == 0) {
            this.dragging = true;
        }

        if (clickedValueBox && mouseButton == 0) {
            this.UE = this.UG.value().toString();
            this.UF = true;
        } else {
            this.Bk();
            this.UF = false;
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        this.dragging = false;
        super.l(mouseX, mouseY, mouseButton);
    }

    @Override
    public void a(char typedChar, int keyCode) {
        if (keyCode == 28) {
            this.Bk();
            this.UF = false;
        } else if (this.UF) {
            if (keyCode == 14) {
                this.UE = this.UE.substring(0, Math.max(this.UE.length() - 1, 0));
            } else {
                this.UE = this.UE + typedChar;
            }
        }

        super.a(typedChar, keyCode);
    }

    @Override
    public boolean AD() {
        return this.UF;
    }

    @Override
    public boolean qL() {
        return this.UG.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.UG;
    }

    private void Bk() {
        if (this.UF) {
            try {
                int parsedValue = Integer.parseInt(this.UE);
                this.UG.bv(parsedValue);
            } catch (NumberFormatException exception) {
                this.UF = false;
            }
        }
    }
}
