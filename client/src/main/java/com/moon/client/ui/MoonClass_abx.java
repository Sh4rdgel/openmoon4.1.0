package com.moon.client.ui;
import lombok.RequiredArgsConstructor;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.via.MoonClass_qg;

@RequiredArgsConstructor
public abstract class MoonClass_abx {
    private static final float YD = 7.25F;
    private static final float YE = 6.0F;
    private static final float YF = 4.0F;
    private final String YG;
    private ClickGUIModule QY;

    public void C(int mouseX, int mouseY) {
        if (this.QY == null) {
            this.QY = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        }

        if (this.Ax()) {
            a(this.YG, this.Aw(), mouseX, mouseY, MoonClass_aag.Az());
        }
    }

    public static void a(String title, String subtitle, int mouseX, int mouseY, float screenWidth) {
        boolean hasTitle = title != null && !title.isEmpty();
        boolean hasSubtitle = subtitle != null && !subtitle.isEmpty();
        if (hasTitle || hasSubtitle) {
            MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
            float padX = 4.0F;
            float padY = 4.0F;
            float titleWidth = hasTitle ? font.a(title, 7.25F) : 0.0F;
            float titleHeight = hasTitle ? MoonClass_aah.a(font, 7.25F) : 0.0F;
            float subtitleWidth = hasSubtitle ? font.a(subtitle, 6.0F) : 0.0F;
            float subtitleHeight = hasSubtitle ? MoonClass_aah.a(font, 6.0F) : 0.0F;
            float contentHeight = titleHeight + subtitleHeight + (hasTitle && hasSubtitle ? 4.0F : 0.0F);
            float boxWidth = Math.max(titleWidth, subtitleWidth) + padX * 2.0F;
            float boxHeight = contentHeight + padY * 2.0F;
            float cursorOffset = 8.0F;
            MoonClass_qg bgBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
            MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
            boolean flipLeft = mouseX + cursorOffset + boxWidth > screenWidth;
            float boxX = flipLeft ? mouseX - cursorOffset - boxWidth : mouseX + cursorOffset;
            float boxY = mouseY - 2.0F;
            bgBatch.a(MoonClass_sjImpl_sq.a(boxX, boxY, boxWidth, boxHeight, 4.0F, -534370778));
            outlineBatch.a(MoonClass_sjImpl_so.a(boxX - 0.5F, boxY - 0.5F, boxWidth + 1.0F, boxHeight + 1.0F, 4.0F, 0.25F, -12763843));
            float textY = boxY + padY;
            if (hasTitle) {
                font.c(textBatch, title, 7.25F, boxX + padX, MoonClass_aah.a(font, 7.25F, textY + titleHeight / 2.0F), -1);
                textY += titleHeight + 4.0F;
            }

            if (hasSubtitle) {
                font.c(textBatch, subtitle, 6.0F, boxX + padX, MoonClass_aah.a(font, 6.0F, textY + subtitleHeight / 2.0F), -6052957);
            }

            bgBatch.render();
            outlineBatch.render();
            textBatch.render();
        }
    }

    protected String Aw() {
        return null;
    }

    public abstract boolean Ax();
}
