package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.util.Color_acm;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class MoonClass_aaj_aas_aay extends MoonClass_aaj_aas {
    private static final float Uv = 17.0F;
    private static final float Uw = 31.5F;
    private final MoonClass_adc Ux = new MoonClass_adc(150L, Easing.EASE_IN_OUT_CUBIC);
    private final Map<Integer, MoonClass_adc> Uy = new HashMap<>();
    private final Map<Integer, Boolean> Uz = new HashMap<>();
    private final MoonClass_ada UA = new MoonClass_ada();
    private final MoonClass_ada UB = new MoonClass_ada();
    private final MoonClass_yk_yz<?> UC;
    private int TF = -1;
    private int TG = -1;
    private boolean St;

    public MoonClass_aaj_aas_aay(MoonClass_aak parent, MoonClass_yk_yz<?> setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.UC = setting;

        for (int i = 0; i < setting.yN().length; i++) {
            this.Uy.put(i, new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC));
            this.Uz.put(i, false);
        }

        this.Ux.EH();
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
        this.b(triangleBatch, x + width - 7.0F, y + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.Ux.EE(), Color.BLACK.getRGB());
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
        float expandProgress = this.Ux.EE();
        float hoverProgress = this.b(mouseX, mouseY, x - 0.5F, boxY, width + 1.0F, 17.0F);
        this.a(rectBatch, x - 0.5F, boxY, width + 1.0F, 17.0F, expandProgress, hoverProgress);
        this.a(x + width - 22.0F, y + 5.5F, mouseX, mouseY);
        this.b(triangleBatch, x + width - 7.0F, boxY + 8.5F, 180.0F + 180.0F * expandProgress, this.p(expandProgress, hoverProgress));
        font.c(textBatch, this.UC.displayName(), 7.0F, x, y, -1);
        MoonClass_ym[] options = (MoonClass_ym[])this.UC.yN();
        ArrayList selectedNames = new ArrayList();

        for (MoonClass_ym option : options) {
            if (((MoonClass_yk_yz)this.UC).b((Enum)this.c(option))) {
                selectedNames.add(option.displayName());
            }
        }

        String joinedNames = String.join(", ", selectedNames);
        String displayText = font.a(joinedNames, Math.round(width - 17.0F - 6.0F - font.a("...", 7.0F)), 7.0F, false);
        if (!displayText.equals(joinedNames)) {
            displayText = displayText + "...";
        }

        if (displayText.isEmpty()) {
            displayText = "None selected";
        }

        font.c(textBatch, displayText, 7.0F, x + 7.0F, y + 1.5F + font.M(7.0F) + 8.5F - font.b(displayText, 7.0F) / 2.0F, this.a(-1644826, expandProgress, hoverProgress));
        rectBatch.render();
        textBatch.render();
        GL11.glEnable(2881);
        triangleBatch.render();
        GL11.glDisable(2881);
        this.x(mouseX, mouseY);
        this.Ux.a(0.0F, 1.0F, this.St);
        float dropdownHeight = 2.5F + this.UC.yN().length * 17.0F;
        this.TW = 31.5F + dropdownHeight * this.Ux.EE();
        super.v(mouseX, mouseY);
    }

    private void x(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        float fullHeight = 3.0F + this.UC.yN().length * 17.0F;
        float animatedHeight = fullHeight * this.Ux.EE();
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        MoonClass_vf_vh scissor = MoonClass_vf_vh.d(x, y, width, this.TW);
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_qg iconBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        rectBatch.a(MoonClass_sjImpl_sq.a(x - 0.5F, y + 29.0F, width + 1.0F, animatedHeight - 3.0F, 3.0F, 1342177280));
        float listY = y + 29.0F;
        boolean anyHovered = false;
        if (this.St || this.Ux.EE() > 0.0F) {
            for (int i = 0; i < this.UC.yN().length; i++) {
                MoonClass_adc itemAnimation = this.Uy.get(i);
                MoonClass_ym option = (MoonClass_ym)this.UC.yN()[i];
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
                boolean wasSelected = this.Uz.get(i);
                Enum enumValue = this.UC.yN()[i];
                boolean selected = ((MoonClass_yk_yz)this.UC).b((Enum)this.c(enumValue));
                if (wasSelected != selected) {
                    itemAnimation.cw(wasSelected ? 1.0F : 0.0F);
                    this.Uz.put(i, selected);
                }

                if (this.a(mouseX, mouseY, x, listY + i * 17.0F - 0.5F, width, 18.0F)) {
                    if (this.TG == -1) {
                        this.UA.bK(i);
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
                    x - 0.5F, listY + this.UA.getAaj() * 17.0F, width + 1.0F, 17.0F, 3.0F, new Color_acm(-12500671).cs(this.UB.getAaj() * 0.25F).getRGB()
                )
            );
        }

        if (this.TG != -1) {
            this.UA.d(this.TG, 0.4F);
        }

        this.UB.d(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
        rectBatch.a(scissor);
        textBatch.a(scissor);
        iconBatch.a(scissor);
        rectBatch.render();
        textBatch.render();
        iconBatch.render();

        for (Integer index : this.Uy.keySet()) {
            Enum optionEnum = this.UC.yN()[index];
            MoonClass_adc animation = this.Uy.get(index);
            animation.a(0.0F, 1.0F, ((MoonClass_yk_yz)this.UC).b((Enum)this.c(optionEnum)));
        }
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        if (this.a(mouseX, mouseY, x - 0.5F, y + 3.0F + font.M(7.0F), width + 1.0F, 17.0F)) {
            this.Ux.cw(this.St ? 1.0F : 0.0F);
            this.St = !this.St;
        }

        if (this.St) {
            float listY = y + 29.0F;

            for (int i = 0; i < this.UC.yN().length; i++) {
                float optionY = listY + i * 17.0F;
                if (this.a(mouseX, mouseY, x - 0.5F, optionY, width + 1.0F, 17.0F) && mouseButton == 0) {
                    ((MoonClass_yk_yz)this.UC).a((Enum)this.c(this.UC.yN()[i]));
                    break;
                }
            }
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean qL() {
        return this.UC.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.UC;
    }
}
