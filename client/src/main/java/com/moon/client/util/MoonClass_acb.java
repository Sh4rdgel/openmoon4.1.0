package com.moon.client.util;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.ui.MoonClass_aai;
import com.moon.client.via.MoonClass_qg;

public class MoonClass_acb {
    public static final float YK = 7.0F;
    public static final float YL = 9.0F;
    private static final float YM = 4.0F;
    private static final float YN = 8.0F;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada YO = new MoonClass_ada();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float width;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float height;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String YP;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String pp;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_acb.PrimaryType YQ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean enabled = true;

    public MoonClass_acb(String label, String icon, MoonClass_acb.PrimaryType style) {
        this.YP = label;
        this.pp = icon;
        this.YQ = style;
    }

    public MoonClass_acb f(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        return this;
    }

    public float DG() {
        MoonClass_un textFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        boolean hasLabel = this.YP != null && !this.YP.isEmpty();
        boolean hasIcon = this.pp != null && !this.pp.isEmpty();
        if (!hasLabel) {
            return this.height;
        }

        float contentWidth = textFont.a(this.YP, 7.0F);
        if (hasIcon) {
            contentWidth += iconFont.a(this.pp, 9.0F) + 4.0F;
        }

        return contentWidth + 16.0F;
    }

    public void a(int mouseX, int mouseY, int accentColor) {
        MoonClass_un textFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        this.YO.d(this.enabled && this.L(mouseX, mouseY) ? 1.0F : 0.0F, 0.35F);
        float hoverProgress = this.YO.getAaj();
        int backgroundColor;
        int foregroundColor;
        switch (this.YQ) {
            case PRIMARY:
                backgroundColor = MoonClass_aai.d(accentColor | 0xFF000000, -1, 0.12F * hoverProgress);
                foregroundColor = -1;
                break;
            case SECONDARY:
            default:
                backgroundColor = MoonClass_aai.d(486539263, 754974719, hoverProgress);
                foregroundColor = MoonClass_aai.d(-6052957, -1, hoverProgress);
                break;
            case GHOST:
                backgroundColor = MoonClass_aai.a(-1, 0.07F * hoverProgress);
                foregroundColor = MoonClass_aai.d(-6052957, -1, hoverProgress);
                break;
            case DANGER:
                backgroundColor = MoonClass_aai.a(-1750963, 0.22F + 0.18F * hoverProgress);
                foregroundColor = MoonClass_aai.d(-27246, -1, hoverProgress);
        }

        if (!this.enabled) {
            backgroundColor = MoonClass_aai.a(backgroundColor, (backgroundColor >>> 24) / 255.0F * 0.5F);
            foregroundColor = -9539986;
        }

        MoonClass_qg bgBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(textFont).tm();
        MoonClass_qg iconBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        bgBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.width, this.height, 5.0F, backgroundColor));
        boolean hasLabel = this.YP != null && !this.YP.isEmpty();
        boolean hasIcon = this.pp != null && !this.pp.isEmpty();
        float iconWidth = hasIcon ? iconFont.a(this.pp, 9.0F) : 0.0F;
        float labelWidth = hasLabel ? textFont.a(this.YP, 7.0F) : 0.0F;
        float totalContentWidth = iconWidth + labelWidth + (hasIcon && hasLabel ? 4.0F : 0.0F);
        float startX = this.x + this.width / 2.0F - totalContentWidth / 2.0F;
        float centerY = this.y + this.height / 2.0F;
        if (hasIcon) {
            iconFont.c(iconBatch, this.pp, 9.0F, startX, MoonClass_aah.a(iconFont, this.pp, 9.0F, centerY), foregroundColor);
        }

        if (hasLabel) {
            textFont.c(textBatch, this.YP, 7.0F, startX + iconWidth + (hasIcon ? 4.0F : 0.0F), MoonClass_aah.a(textFont, 7.0F, centerY), foregroundColor);
        }

        bgBatch.render();
        iconBatch.render();
        textBatch.render();
    }

    public boolean L(int mouseX, int mouseY) {
        return mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + this.height;
    }

    public boolean p(int mouseX, int mouseY, int mouseButton) {
        return this.enabled && mouseButton == 0 && this.L(mouseX, mouseY);
    }

    public enum PrimaryType {
        PRIMARY,
        SECONDARY,
        GHOST,
        DANGER;
    }
}
