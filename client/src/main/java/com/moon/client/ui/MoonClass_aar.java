package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yy;
import com.moon.client.util.Color_acm;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ChatAllowedCharacters;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

public class MoonClass_aar extends MoonClass_aaj_aas {
    private static final float Tu = 17.0F;
    private static final float Tv = 31.5F;
    private final MoonClass_adc Tw = new MoonClass_adc(150L, Easing.EASE_IN_OUT_CUBIC);
    private final MoonClass_ada Tx = new MoonClass_ada();
    private final MoonClass_ada Ty = new MoonClass_ada();
    private final MoonClass_ada Tz = new MoonClass_ada();
    private final Map<Integer, MoonClass_adc> TA = new HashMap<>();
    private final MoonClass_ada TB = new MoonClass_ada();
    private final MoonClass_ada TC = new MoonClass_ada();
    private final Map<String, MoonClass_ada> TD = new HashMap<>();
    private final MoonClass_yk_yy TE;
    private int TF = -1;
    private int TG = -1;
    private boolean St;
    private boolean TH;
    private String TI = "";
    private boolean TJ;
    private boolean TK;
    private long TL;
    private boolean TM;
    private boolean TN;

    public MoonClass_aar(MoonClass_aak parent, MoonClass_yk_yy setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.TE = setting;

        for (int i = 0; i < setting.getPr().size(); i++) {
            this.TA.put(i, new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC));
        }

        this.Tw.EH();
    }

    @Override
    public void u(int mouseX, int mouseY) {
        this.Be();
        super.u(mouseX, mouseY);
    }

    @Override
    public void t(int mouseX, int mouseY) {
        this.Be();
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg triangleRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
        this.b(triangleRenderer, contentX + contentWidth - 7.0F, contentY + 1.0F + font.M(7.0F) + 8.5F, 180.0F + 180.0F * this.Tw.EE(), Color.BLACK.getRGB());
        GL11.glEnable(2881);
        triangleRenderer.render();
        GL11.glDisable(2881);
        super.t(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        this.Be();
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        if (!this.TH) {
            MoonClass_qg triangleRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
            float boxY = contentY + 1.0F + font.M(7.0F);
            float expandProgress = this.Tw.EE();
            float hoverProgress = this.b(mouseX, mouseY, contentX - 0.5F, boxY, contentWidth + 1.0F, 17.0F);
            this.a(roundedRenderer, contentX - 0.5F, boxY, contentWidth + 1.0F, 17.0F, expandProgress, hoverProgress);
            this.b(triangleRenderer, contentX + contentWidth - 7.0F, boxY + 8.5F, 180.0F + 180.0F * expandProgress, this.p(expandProgress, hoverProgress));
            font.c(textRenderer, this.TE.displayName(), 7.0F, contentX, contentY, -1);
            font.c(textRenderer, this.TE.value(), 7.0F, contentX + 7.0F, contentY + 1.5F + font.M(7.0F) + 8.5F - font.b(this.TE.value(), 7.0F) / 2.0F, this.a(-1644826, expandProgress, hoverProgress));
            roundedRenderer.render();
            textRenderer.render();
            GL11.glEnable(2881);
            triangleRenderer.render();
            GL11.glDisable(2881);
            float addIconX = contentX + contentWidth - 22.0F;
            float addIconY = contentY + 15.0F;
            MoonClass_un addIconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
            float addIconSize = 8.25F;
            String addIconGlyph = "\ue147";
            MoonClass_qg addIconRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(addIconFont).tm();
            float addIconWidth = addIconFont.a(addIconGlyph, addIconSize);
            float addIconHeight = addIconFont.b(addIconGlyph, addIconSize);
            boolean addHovered = this.a(mouseX, mouseY, addIconX, addIconY, addIconWidth, addIconHeight);
            this.Su = addHovered;
            this.Tx.d(addHovered ? 0.5F : 1.0F, 0.4F);
            addIconFont.c(addIconRenderer, addIconGlyph, addIconSize, addIconX, addIconY, new Color_acm(-3355444).cs(this.Tx.getAaj()).getRGB());
            addIconRenderer.render();
            this.a(contentX + contentWidth - 32.5F, contentY + 15.0F, mouseX, mouseY);
        } else {
            this.o(contentX, contentY);
            MoonClass_un actionIconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
            MoonClass_qg actionIconRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(actionIconFont).tm();
            float actionIconX = contentX + contentWidth - 21.5F;
            float actionIconY = contentY + 15.0F;
            float actionIconSize = 8.25F;
            String actionIconGlyph = "\ue5c9";
            float actionIconWidth = actionIconFont.a(actionIconGlyph, actionIconSize);
            float actionIconHeight = actionIconFont.b(actionIconGlyph, actionIconSize);
            boolean actionHovered = this.a(mouseX, mouseY, actionIconX, actionIconY, actionIconWidth, actionIconHeight);
            this.Su = actionHovered;
            this.Ty.d(actionHovered ? 0.5F : 1.0F, 0.4F);
            actionIconFont.c(actionIconRenderer, actionIconGlyph, actionIconSize, actionIconX, actionIconY, new Color_acm(-3355444).cs(this.Ty.getAaj()).getRGB());
            if (actionHovered && Mouse.isButtonDown(0) && !this.TN) {
                this.TH = false;
                this.TI = "";
                this.TM = true;
            }

            actionIconX = contentX + contentWidth - 11.0F;
            actionIconY = contentY + 15.0F;
            actionIconSize = 8.25F;
            actionIconGlyph = "\ue86c";
            actionIconWidth = actionIconFont.a(actionIconGlyph, actionIconSize);
            actionIconHeight = actionIconFont.b(actionIconGlyph, actionIconSize);
            actionHovered = this.a(mouseX, mouseY, actionIconX, actionIconY, actionIconWidth, actionIconHeight);
            this.Su = actionHovered;
            this.Tz.d(actionHovered ? 0.5F : 1.0F, 0.4F);
            actionIconFont.c(actionIconRenderer, actionIconGlyph, actionIconSize, actionIconX, actionIconY, new Color_acm(-3355444).cs(this.Tz.getAaj()).getRGB());
            if (actionHovered && Mouse.isButtonDown(0) && !this.TN) {
                this.TE.bC(this.TI);
                this.Bf();
                this.TH = false;
                this.TI = "";
                this.TM = true;
            }

            actionIconRenderer.render();
        }

        if (!Mouse.isButtonDown(0)) {
            this.TN = false;
        }

        this.x(mouseX, mouseY);
        this.Tw.a(0.0F, 1.0F, this.St);
        float dropdownHeight = 2.5F + this.TE.getPr().size() * 17.0F;
        this.TW = 31.5F + dropdownHeight * this.Tw.EE();
        super.v(mouseX, mouseY);
    }

    private void x(int mouseX, int mouseY) {
        this.Be();
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        float fullListHeight = 3.0F + this.TE.getPr().size() * 17.0F;
        float visibleListHeight = fullListHeight * this.Tw.EE();
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        MoonClass_vf_vh scissorBox = MoonClass_vf_vh.d(contentX, contentY, contentWidth, this.TW);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        MoonClass_qg iconRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX - 0.5F, contentY + 29.0F, contentWidth + 1.0F, visibleListHeight - 3.0F, 3.0F, 1342177280));
        float listTopY = contentY + 29.0F;
        boolean anyHovered = false;
        if (this.St || this.Tw.EE() > 0.0F) {
            for (int i = 0; i < this.TE.getPr().size(); i++) {
                MoonClass_adc selectAnim = this.TA.get(i);
                String item = this.TE.getPr().get(i);
                this.TD.putIfAbsent(item, new MoonClass_ada());
                MoonClass_ada hoverAnim = this.TD.get(item);
                mediumFont.c(textRenderer, item, 7.0F, contentX + 7.0F, listTopY + i * 17.0F + 8.5F - mediumFont.b(item, 7.0F) / 2.0F + 0.5F, -1);
                iconFont.c(
                    iconRenderer,
                    "\ue5ca",
                    7.0F,
                    contentX + contentWidth - 8.5F - 4.0F,
                    listTopY + i * 17.0F + 8.5F - iconFont.M(7.0F) / 2.0F + 1.0F,
                    new Color_acm(this.bk()).cs(Math.min(selectAnim.EE(), 1.0F - hoverAnim.getAaj())).getRGB()
                );
                iconFont.c(
                    iconRenderer,
                    "\ue92b",
                    8.0F,
                    contentX + contentWidth - 8.5F - 4.0F,
                    listTopY + i * 17.0F + 8.5F - iconFont.M(7.0F) / 2.0F + 0.5F,
                    new Color_acm(-1096636).cs(hoverAnim.getAaj()).getRGB()
                );
                if (item.equals(this.TE.value()) && this.TF != i) {
                    if (this.TF != -1) {
                        MoonClass_adc previousSelectAnim = this.TA.get(this.TF);
                        previousSelectAnim.cw(1.0F);
                    }

                    this.TF = i;
                    MoonClass_adc selectedAnim = this.TA.get(i);
                    selectedAnim.cw(0.0F);
                }

                if (selectAnim.EB() && selectAnim.EE() == 1.0F && this.TF != i) {
                    selectAnim.cw(1.0F);
                }

                boolean rowHovered = this.a(mouseX, mouseY, contentX, listTopY + i * 17.0F - 0.5F, contentWidth, 18.0F);
                hoverAnim.d(rowHovered ? 1.0F : 0.0F, 0.4F);
                if (rowHovered) {
                    if (this.TG == -1) {
                        this.TB.bK(i);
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
            roundedRenderer.a(
                MoonClass_sjImpl_sq.a(
                    contentX - 0.5F, listTopY + this.TB.getAaj() * 17.0F, contentWidth + 1.0F, 17.0F, 3.0F, new Color_acm(-12500671).cs(this.TC.getAaj() * 0.25F).getRGB()
                )
            );
        }

        if (this.TG != -1) {
            this.TB.d(this.TG, 0.4F);
        }

        this.TC.d(this.TG != -1 ? 1.0F : 0.0F, 0.4F);
        roundedRenderer.a(scissorBox);
        textRenderer.a(scissorBox);
        iconRenderer.a(scissorBox);
        roundedRenderer.render();
        textRenderer.render();
        iconRenderer.render();

        for (Integer index : this.TA.keySet()) {
            MoonClass_adc itemAnim = this.TA.get(index);
            String itemLabel = this.TE.getPr().get(index);
            itemAnim.a(0.0F, 1.0F, this.TE.value().equals(itemLabel));
        }
    }

    private void o(float contentX, float contentY) {
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg titleRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_qg inputTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_vf_vh scissorBox = MoonClass_vf_vh.d(contentX + 4.0F, contentY + 1.0F + font.M(7.0F), contentWidth - 8.0F, 17.0F);
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX - 0.5F, contentY + 1.0F + font.M(7.0F), contentWidth + 1.0F, 17.0F, 3.0F, 1342177280));
        float inputWidth = font.a(this.TI, 7.0F);
        float overflowWidth = inputWidth - contentWidth + 28.0F;
        font.c(titleRenderer, this.TE.displayName(), 7.0F, contentX, contentY, -1);
        font.c(inputTextRenderer, this.TI, 7.0F, contentX + 4.0F + (overflowWidth > 0.0F ? -overflowWidth : 0.0F), contentY + 1.0F + font.M(7.0F) + 8.5F - font.M(7.0F) / 2.0F + 0.5F, -1);
        if (this.TK) {
            float selectionWidth = Math.min(inputWidth + 4.0F, contentWidth - 24.0F);
            roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX + 2.0F, contentY + 3.0F + font.M(7.0F), selectionWidth, 13.0F, 2.0F, 1354480571));
        }

        if (System.currentTimeMillis() - this.TL > 500L) {
            this.TJ = !this.TJ;
            this.TL = System.currentTimeMillis();
        }

        float caretX = inputWidth + 4.0F;
        float caretOverflow = inputWidth - contentWidth + 28.0F;
        if (caretOverflow > 0.0F) {
            caretX -= caretOverflow;
        }

        if (this.TJ) {
            roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX + caretX, contentY + 4.0F + font.M(7.0F), 2.0F, 11.0F, 0.5F, -1));
        }

        roundedRenderer.render();
        titleRenderer.render();
        inputTextRenderer.a(scissorBox);
        inputTextRenderer.render();
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        if (this.TM) {
            this.TM = false;
        } else {
            float addIconX = contentX + contentWidth - 22.0F;
            float addIconY = contentY + 15.0F;
            MoonClass_un addIconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
            float addIconSize = 8.25F;
            String addIconGlyph = "\ue147";
            float addIconWidth = addIconFont.a(addIconGlyph, addIconSize);
            float addIconHeight = addIconFont.b(addIconGlyph, addIconSize);
            boolean clickedAdd = this.a(mouseX, mouseY, addIconX, addIconY, addIconWidth, addIconHeight);
            if (clickedAdd) {
                this.TN = true;
                this.TH = true;
                this.TI = "";
                if (!this.St) {
                    this.Tw.cw(0.0F);
                }

                this.St = true;
            } else {
                if (this.a(mouseX, mouseY, contentX - 0.5F, contentY + 3.0F + mediumFont.M(7.0F), contentWidth + 1.0F, 17.0F) && !this.TH) {
                    this.Tw.cw(this.St ? 1.0F : 0.0F);
                    this.St = !this.St;
                }

                if (this.St) {
                    float listTopY = contentY + 29.0F;
                    List items = this.TE.getPr();

                    for (int i = 0; i < items.size(); i++) {
                        String item = (String)items.get(i);
                        float rowY = listTopY + i * 17.0F;
                        String deleteGlyph = "\ue92b";
                        float deleteWidth = iconFont.a(deleteGlyph, 8.0F);
                        float deleteHeight = iconFont.b(deleteGlyph, 8.0F) - 6.0F;
                        if (this.a(mouseX, mouseY, contentX + contentWidth - 8.5F - 4.0F, listTopY + i * 17.0F + 8.5F - iconFont.M(7.0F) / 2.0F + 0.5F, deleteWidth, deleteHeight)) {
                            boolean wasSelected = item.equals(this.TE.value());
                            if (items.size() == 1) {
                                MoonClass_ah.aJ()
                                    .bc()
                                    .a(Notification.builder().title("Settings").message("You cannot delete the last list element!").duration(2000L).type(SuccessEnum_pc.ERROR).build());
                                return;
                            }

                            this.TD.remove(item);
                            items.remove(i);
                            if (wasSelected) {
                                this.TE.d((String)items.get(0));
                            }

                            this.TF = 0;
                            break;
                        }

                        if (this.a(mouseX, mouseY, contentX - 0.5F, rowY, contentWidth + 1.0F, 17.0F) && mouseButton == 0) {
                            this.TE.d(this.c(items.get(i)));
                            break;
                        }
                    }
                }

                super.b(mouseX, mouseY, mouseButton);
            }
        }
    }

    @Override
    public void a(char typedChar, int keyCode) {
        if (this.TH) {
            if (aF(keyCode)) {
                Keyboard.enableRepeatEvents(false);
                this.TK = true;
                return;
            }

            if (keyCode == 14) {
                if (!this.TE.value().isEmpty()) {
                    Keyboard.enableRepeatEvents(true);
                    this.TI = this.TK ? "" : this.TI.substring(0, Math.max(this.TI.length() - 1, 0));
                    this.TK = false;
                }

                return;
            }

            if (ChatAllowedCharacters.isAllowedCharacter(typedChar)) {
                if (this.TK) {
                    this.TI = "";
                    this.TK = false;
                }

                this.TI = this.TI + typedChar;
            }

            Keyboard.enableRepeatEvents(false);
        }
    }

    public static boolean aF(int keyCode) {
        return keyCode == 30 && GuiScreen.isCtrlKeyDown() && !GuiScreen.isShiftKeyDown() && !GuiScreen.isAltKeyDown();
    }

    @Override
    public boolean AD() {
        return this.TH;
    }

    @Override
    public boolean qL() {
        return this.TE.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.TE;
    }

    private void Be() {
        if (this.TA.size() != this.TE.getPr().size()) {
            this.Bf();
        }
    }

    private void Bf() {
        this.TA.clear();

        for (int i = 0; i < this.TE.getPr().size(); i++) {
            this.TA.put(i, new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC));
        }

        for (Integer index : this.TA.keySet()) {
            MoonClass_adc anim = this.TA.get(index);
            String item = this.TE.getPr().get(index);
            boolean selected = this.TE.value().equals(item);
            anim.a(0.0F, 1.0F, !selected);
            anim.EH();
        }
    }
}
