package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_za;
import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.Keyboard;

public class MoonClass_aaj_aas_aau extends MoonClass_aaj_aas {
    private static final float TZ = 17.0F;
    private final MoonClass_yk_za Ua;
    private boolean Ub;
    private boolean TJ;
    private boolean TK;
    private long TL;

    public MoonClass_aaj_aas_aau(MoonClass_aak parent, MoonClass_yk_za setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.Ua = setting;
    }

    @Override
    public void u(int mouseX, int mouseY) {
        super.u(mouseX, mouseY);
    }

    @Override
    public void t(int mouseX, int mouseY) {
        super.t(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg labelRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_qg valueRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_vf_vh stencilArea = MoonClass_vf_vh.d(contentX + 4.0F, contentY + 1.0F + font.M(7.0F), contentWidth - 8.0F, 17.0F);
        rectRenderer.a(MoonClass_sjImpl_sq.a(contentX - 0.5F, contentY + 1.0F + font.M(7.0F), contentWidth + 1.0F, 17.0F, 3.0F, 1342177280));
        float textWidth = font.a(this.Ua.value(), 7.0F);
        float overflow = textWidth - contentWidth + 8.0F;
        font.c(labelRenderer, this.Ua.displayName(), 7.0F, contentX, contentY, -1);
        font.c(valueRenderer, this.Ua.value(), 7.0F, contentX + 4.0F + (overflow > 0.0F ? -overflow : 0.0F), contentY + 1.0F + font.M(7.0F) + 8.5F - font.M(7.0F) / 2.0F + 0.5F, -1);
        if (this.TK) {
            float selectionWidth = Math.min(textWidth + 4.0F, contentWidth - 4.0F);
            rectRenderer.a(MoonClass_sjImpl_sq.a(contentX + 2.0F, contentY + 3.0F + font.M(7.0F), selectionWidth, 13.0F, 2.0F, 1354480571));
        }

        if (this.Ub) {
            if (System.currentTimeMillis() - this.TL > 500L) {
                this.TJ = !this.TJ;
                this.TL = System.currentTimeMillis();
            }

            float caretOffset = textWidth + 4.0F;
            float scrollOverflow = textWidth - contentWidth + 8.0F;
            if (scrollOverflow > 0.0F) {
                caretOffset -= scrollOverflow;
            }

            if (this.TJ) {
                rectRenderer.a(MoonClass_sjImpl_sq.a(contentX + caretOffset, contentY + 4.0F + font.M(7.0F), 2.0F, 11.0F, 0.5F, -1));
            }
        }

        rectRenderer.render();
        labelRenderer.render();
        valueRenderer.a(stencilArea);
        valueRenderer.render();
        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        this.Ub = this.a(mouseX, mouseY, contentX, contentY + 1.0F + font.M(7.0F), contentWidth, 17.0F) && mouseButton == 0;
        if (!this.Ub) {
            this.TK = false;
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void a(char typedChar, int keyCode) {
        if (this.Ub) {
            if (aF(keyCode)) {
                Keyboard.enableRepeatEvents(false);
                this.TK = true;
                return;
            }

            if (keyCode == 28) {
                this.Ub = false;
                this.TK = false;
                Keyboard.enableRepeatEvents(false);
                return;
            }

            if (keyCode == 14) {
                if (!this.Ua.value().isEmpty()) {
                    Keyboard.enableRepeatEvents(true);
                    this.Ua.d(this.TK ? "" : this.Ua.value().substring(0, Math.max(this.Ua.value().length() - 1, 0)));
                    this.TK = false;
                }

                return;
            }

            if (ChatAllowedCharacters.isAllowedCharacter(typedChar)) {
                if (this.TK) {
                    this.Ua.d("");
                    this.TK = false;
                }

                this.Ua.d(this.Ua.value() + typedChar);
            }

            Keyboard.enableRepeatEvents(false);
        }

        super.a(typedChar, keyCode);
    }

    public static boolean aF(int keyCode) {
        return keyCode == 30 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
    }

    @Override
    public boolean AD() {
        return this.Ub;
    }

    @Override
    public boolean qL() {
        return this.Ua.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.Ua;
    }
}
