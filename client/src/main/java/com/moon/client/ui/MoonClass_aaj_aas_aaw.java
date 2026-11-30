package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.util.Color_acm;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class MoonClass_aaj_aas_aaw extends MoonClass_aaj_aas {
    private static final float Uh = 17.0F;
    private static final float Ui = 31.5F;
    private final MoonClass_adc Uj = new MoonClass_adc(150L, Easing.EASE_IN_OUT_CUBIC);
    private final Map<Integer, MoonClass_adc> Uk = new HashMap<>();
    private final MoonClass_ada Ul = new MoonClass_ada();
    private final MoonClass_ada Um = new MoonClass_ada();
    private final MoonClass_yk_ys<?> Un;
    private int TF = -1;
    private int TG = -1;
    private boolean St;

    public MoonClass_aaj_aas_aaw(MoonClass_aak parent, MoonClass_yk_ys<?> setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.Un = setting;

        for (int i = 0; i < setting.yN().length; i++) {
            this.Uk.put(i, new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC));
        }

        this.Uj.EH();
    }

    @Override
    public void u(int mouseX, int mouseY) {
        super.u(mouseX, mouseY);
    }

    @Override
    public void t(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg triangleBatch = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
        this.b(triangleBatch, x + width - 7.0F, y + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.Uj.EE(), Color.BLACK.getRGB());
        GL11.glEnable(2881);
        triangleBatch.render();
        GL11.glDisable(2881);
        super.t(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg triangleBatch = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        float boxY = y + 1.0F + font.M(7.0F);
        float expandProgress = this.Uj.EE();
        float hoverProgress = this.b(mouseX, mouseY, x - 0.5F, boxY, width + 1.0F, 17.0F);
        this.a(rectBatch, x - 0.5F, boxY, width + 1.0F, 17.0F, expandProgress, hoverProgress);
        this.a(x + width - 22.0F, y + 15.0F, mouseX, mouseY);
        this.b(triangleBatch, x + width - 7.0F, boxY + 8.5F, 180.0F + 180.0F * expandProgress, this.p(expandProgress, hoverProgress));
        font.c(textBatch, this.Un.displayName(), 7.0F, x, y, -1);
        font.c(
            textBatch,
            ((MoonClass_ym)((Enum)this.Un.value())).displayName(),
            7.0F,
            x + 7.0F,
            y + 1.5F + font.M(7.0F) + 8.5F - font.b(((MoonClass_ym)((Enum)this.Un.value())).displayName(), 7.0F) / 2.0F,
            this.a(-1644826, expandProgress, hoverProgress)
        );
        rectBatch.render();
        textBatch.render();
        GL11.glEnable(2881);
        triangleBatch.render();
        GL11.glDisable(2881);
        this.x(mouseX, mouseY);
        float dropdownHeight = 2.5F + this.Un.yN().length * 17.0F;
        this.TW = 31.5F + dropdownHeight * this.Uj.EE();
        this.Uj.a(0.0F, 1.0F, this.St);
        super.v(mouseX, mouseY);
    }

    private void x(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        float fullHeight = 3.0F + this.Un.yN().length * 17.0F;
        float animatedHeight = fullHeight * this.Uj.EE();
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        MoonClass_vf_vh scissor = MoonClass_vf_vh.d(x, y, width, this.TW);
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_qg iconBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(x - 0.5F, y + 29.0F, width + 1.0F, animatedHeight - 3.0F, 3.0F, 1342177280));
        float listY = y + 29.0F;
        boolean anyHovered = false;
        if (this.St || this.Uj.EE() > 0.0F) {
            for (int i = 0; i < this.Un.yN().length; i++) {
                MoonClass_adc itemAnimation = this.Uk.get(i);
                MoonClass_ym option = (MoonClass_ym)this.Un.yN()[i];
                String optionName = option.displayName();
                font.c(
                    textBatch,
                    optionName,
                    7.0F,
                    x + 7.0F,
                    listY + i * 17.0F + 8.5F - font.b(optionName, 7.0F) / 2.0F + 0.5F,
                    MoonClass_aai.d(-6052957, -1, itemAnimation.EE())
                );
                iconFont.c(
                    iconBatch,
                    "\ue5ca",
                    7.0F,
                    x + width - 8.5F - 4.0F,
                    listY + i * 17.0F + 8.5F - iconFont.M(7.0F) / 2.0F + 1.0F,
                    new Color_acm(this.bk()).cs(itemAnimation.EE()).getRGB()
                );
                if (option == this.Un.value() && this.TF != i) {
                    if (this.TF != -1) {
                        MoonClass_adc previousAnimation = this.Uk.get(this.TF);
                        previousAnimation.cw(1.0F);
                    }

                    this.TF = i;
                    MoonClass_adc selectedAnimation = this.Uk.get(i);
                    selectedAnimation.cw(0.0F);
                }

                if (itemAnimation.EB() && itemAnimation.EE() == 1.0F && this.TF != i) {
                    itemAnimation.cw(1.0F);
                }

                if (this.a(mouseX, mouseY, x, listY + i * 17.0F - 0.5F, width, 18.0F)) {
                    if (this.TG == -1) {
                        this.Ul.bK(i);
                    }

                    this.TG = i;
                    anyHovered = true;
                }
            }
        }

        if (!anyHovered) {
            this.TG = -1;
        }

        if (this.St) {
            rectBatch.a(
                MoonClass_sjImpl_sq.a(
                    x - 0.5F, listY + this.Ul.getAaj() * 17.0F, width + 1.0F, 17.0F, 3.0F, new Color_acm(-12500671).cs(this.Um.getAaj() * 0.25F).getRGB()
                )
            );
        }

        if (this.TG != -1) {
            this.Ul.d(this.TG, 0.4F);
        }

        this.Um.d(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
        rectBatch.a(scissor);
        textBatch.a(scissor);
        iconBatch.a(scissor);
        rectBatch.render();
        textBatch.render();
        iconBatch.render();

        for (Integer index : this.Uk.keySet()) {
            MoonClass_adc animation = this.Uk.get(index);
            animation.a(0.0F, 1.0F, this.Un.value().ordinal() == index);
        }
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        if (this.a(mouseX, mouseY, x - 0.5F, y + 3.0F + font.M(7.0F), width + 1.0F, 17.0F)) {
            this.Uj.cw(this.St ? 1.0F : 0.0F);
            this.St = !this.St;
        }

        if (this.St) {
            float listY = y + 29.0F;

            for (int i = 0; i < this.Un.yN().length; i++) {
                float optionY = listY + i * 17.0F;
                if (this.a(mouseX, mouseY, x - 0.5F, optionY, width + 1.0F, 17.0F) && mouseButton == 0) {
                    ((MoonClass_yk_ys)this.Un).d((Enum)this.c(this.Un.yN()[i]));
                    break;
                }
            }
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean qL() {
        return this.Un.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.Un;
    }
}
