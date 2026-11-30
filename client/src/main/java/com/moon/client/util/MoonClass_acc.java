package com.moon.client.util;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.ui.MoonClass_aah;
import com.moon.client.ui.MoonClass_aai;
import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.Keyboard;

public class MoonClass_acc {
    private static final float YR = 7.5F;
    private static final float YS = 9.5F;
    private static final float YT = 7.0F;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada YU = new MoonClass_ada();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada YV = new MoonClass_ada();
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
    private String text = "";
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String YW;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String pp;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int YX = 32;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean YY;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean YZ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean Za;

    public MoonClass_acc(String placeholder, String icon) {
        this.YW = placeholder;
        this.pp = icon;
    }

    public MoonClass_acc g(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        return this;
    }

    public void a(int mouseX, int mouseY, int accentColor) {
        MoonClass_un textFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        this.YU.d(this.L(mouseX, mouseY) ? 1.0F : 0.0F, 0.35F);
        this.YV.d(this.YY ? 1.0F : 0.0F, 0.35F);
        float focusProgress = this.YV.getAaj();
        float centerY = this.y + this.height / 2.0F;
        MoonClass_qg bgBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(textFont).tm();
        MoonClass_qg iconBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        int borderColor = this.YZ ? -1750963 : MoonClass_aai.d(-12763843, accentColor | 0xFF000000, focusProgress);
        bgBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.width, this.height, 5.0F, 1073741824));
        bgBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.width, this.height, 5.0F, MoonClass_aai.a(-1, 0.04F * Math.max(this.YU.getAaj(), focusProgress))));
        outlineBatch.a(
            MoonClass_sjImpl_so.a(
                this.x - 0.5F, this.y - 0.5F, this.width + 1.0F, this.height + 1.0F, 5.0F, 0.25F + 0.25F * Math.max(focusProgress, this.YZ ? 1.0F : 0.0F), borderColor
            )
        );
        float textX = this.x + 7.0F;
        if (this.pp != null && !this.pp.isEmpty()) {
            iconFont.c(iconBatch, this.pp, 9.5F, textX, MoonClass_aah.a(iconFont, this.pp, 9.5F, centerY), MoonClass_aai.d(-9539986, -1, focusProgress));
            textX += iconFont.a(this.pp, 9.5F) + 4.0F;
        }

        boolean showClearButton = this.Za && !this.text.isEmpty();
        float clearButtonWidth = showClearButton ? this.height : 0.0F;
        float maxTextWidth = this.x + this.width - textX - 7.0F - clearButtonWidth;
        float textBaselineY = MoonClass_aah.a(textFont, 7.5F, centerY);
        boolean showCaret = this.YY && System.currentTimeMillis() / 500L % 2L == 0L;
        if (this.text.isEmpty()) {
            if (this.YW != null) {
                textFont.c(textBatch, this.YW, 7.5F, textX, textBaselineY, -9539986);
            }

            if (showCaret) {
                textFont.c(textBatch, "|", 7.5F, textX - 1.5F, textBaselineY, -1);
            }
        } else {
            String clippedText = textFont.a(this.text, (int)maxTextWidth, 7.5F, true);
            textFont.c(textBatch, clippedText, 7.5F, textX, textBaselineY, -1);
            if (showCaret) {
                textFont.c(textBatch, "|", 7.5F, textX + textFont.a(clippedText, 7.5F) + 0.5F, textBaselineY, -1);
            }
        }

        if (showClearButton) {
            String clearIcon = "\ue5cd";
            boolean clearHovered = this.M(mouseX, mouseY);
            iconFont.c(iconBatch, clearIcon, 9.5F, this.x + this.width - 7.0F - iconFont.a(clearIcon, 9.5F) + 1.0F, MoonClass_aah.a(iconFont, clearIcon, 9.5F, centerY), clearHovered ? -1 : -9539986);
        }

        bgBatch.render();
        outlineBatch.render();
        iconBatch.render();
        textBatch.render();
    }

    public boolean q(int mouseX, int mouseY, int mouseButton) {
        boolean hovered = this.L(mouseX, mouseY);
        if (hovered && mouseButton == 0 && this.Za && !this.text.isEmpty() && this.M(mouseX, mouseY)) {
            this.text = "";
        }

        this.aw(hovered && mouseButton == 0);
        return hovered;
    }

    public boolean e(char typedChar, int keyCode) {
        if (!this.YY) {
            return false;
        }

        this.YZ = false;
        if (keyCode == 14) {
            if (GuiScreen.isCtrlKeyDown()) {
                this.text = "";
            } else if (!this.text.isEmpty()) {
                this.text = this.text.substring(0, this.text.length() - 1);
            }

            return true;
        } else if (GuiScreen.isKeyComboCtrlV(keyCode)) {
            this.bZ(GuiScreen.getClipboardString());
            return true;
        } else if (ChatAllowedCharacters.isAllowedCharacter(typedChar)) {
            this.bZ(String.valueOf(typedChar));
            return true;
        } else {
            return false;
        }
    }

    public void bZ(String input) {
        if (input != null) {
            String filtered = ChatAllowedCharacters.filterAllowedCharacters(input.length() > 1 ? input.trim() : input);
            this.text = (this.text + filtered).substring(0, Math.min(this.YX, (this.text + filtered).length()));
        }
    }

    public void aw(boolean focused) {
        this.YY = focused;
        if (focused) {
            Keyboard.enableRepeatEvents(true);
        }
    }

    public boolean L(int mouseX, int mouseY) {
        return mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + this.height;
    }

    private boolean M(int mouseX, int mouseY) {
        return mouseX >= this.x + this.width - this.height && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + this.height;
    }
}
