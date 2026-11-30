package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.util.Color_acm;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import net.minecraft.util.MathHelper;

public class MoonClass_aaj_aas_aaz extends MoonClass_aaj_aas {
    private final MoonClass_yk_yt UD;
    private String UE;
    private boolean UF;
    private boolean dragging;

    public MoonClass_aaj_aas_aaz(MoonClass_aak parent, MoonClass_yk_yt setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.UD = setting;
    }

    @Override
    public void t(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        float fraction = (this.UD.yP() - this.UD.yD()) / (this.UD.yE() - this.UD.yD());
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        float knobX = MathHelper.clamp_float(x + (width + 1.0F) * fraction - 4.0F, x - 0.5F, x + width - 7.5F);
        rectBatch.a(MoonClass_sjImpl_sq.a(knobX, y + 9.5F, 8.0F, 8.0F, 3.0F, new Color_acm(Color.BLACK.getRGB()).cs(0.75F).getRGB()));
        rectBatch.render();
        super.t(mouseX, mouseY);
    }

    @Override
    public void u(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        float fraction = (this.UD.yP() - this.UD.yD()) / (this.UD.yE() - this.UD.yD());
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        float knobX = MathHelper.clamp_float(x + (width + 1.0F) * fraction - 4.0F, x - 0.5F, x + width - 7.5F);
        rectBatch.a(MoonClass_sjImpl_sq.a(knobX, y + 9.5F, 8.0F, 8.0F, 3.0F, this.bk()));
        rectBatch.render();
        super.u(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        float fraction = (this.UD.yP() - this.UD.yD()) / (this.UD.yE() - this.UD.yD());
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(x - 0.5F, y + 3.5F + font.M(7.0F), width + 1.0F, 3.0F, 0.75F, 1342177280));
        rectBatch.a(MoonClass_sjImpl_sq.a(x - 0.5F, y + 3.5F + font.M(7.0F), (width + 1.0F) * fraction, 3.0F, 0.75F, this.bk()));
        font.c(textBatch, this.UD.displayName(), 7.0F, x, y, -1);
        String valueText = this.UF ? this.UE + "_" : this.UD.value().toString();
        float valueWidth = font.a(valueText, 7.0F);
        rectBatch.a(
            MoonClass_sjImpl_sq.a(
                x + width - valueWidth - 3.0F, y - 1.5F, valueWidth + 6.0F, font.M(7.0F) + 3.0F, 2.5F, this.UF ? MoonClass_aai.a(this.bk(), 0.35F) : 805306368
            )
        );
        String renderedValueText = this.UF ? this.UE + "_" : this.UD.value().toString();
        font.c(textBatch, renderedValueText, 7.0F, x + width - font.a(renderedValueText, 7.0F), y, -1);
        this.a(x + font.a(this.UD.displayName(), 7.0F) + 4.0F, y + 0.5F, mouseX, mouseY);
        rectBatch.render();
        textBatch.render();
        if (this.dragging) {
            float newValue = (mouseX - x) * (this.UD.yE() - this.UD.yD()) / width + this.UD.yD();
            this.UD.d(MathHelper.clamp_float(newValue, Math.max(this.UD.yD(), this.UD.yR()), this.UD.yE()));
        }

        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        String valueText = this.UD.value().toString();
        float valueWidth = font.a(valueText, 7.0F);
        boolean clickedValueBox = this.a(mouseX, mouseY, x + width - valueWidth - 3.0F, y - 1.5F, valueWidth + 6.0F, font.M(7.0F) + 3.0F);
        if (!clickedValueBox && this.a(mouseX, mouseY, x - 2.0F, this.y(), width + 4.0F, this.TW) && mouseButton == 0) {
            this.dragging = true;
        }

        if (clickedValueBox && mouseButton == 0) {
            this.UE = this.UD.value().toString();
            this.UF = true;
        } else {
            this.Bk();
            this.UF = false;
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int state) {
        this.dragging = false;
        super.l(mouseX, mouseY, state);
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
        return this.UD.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.UD;
    }

    private void Bk() {
        if (this.UF) {
            try {
                float parsedValue = Float.parseFloat(this.UE);
                this.UD.d(parsedValue);
            } catch (NumberFormatException exception) {
                this.UF = false;
            }
        }
    }
}
