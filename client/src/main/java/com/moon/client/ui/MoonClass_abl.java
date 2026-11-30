package com.moon.client.ui;

import com.google.gson.JsonObject;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.InventoryLayoutSetting;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.target.SwordEnum_ze;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.util.Locale;

public class MoonClass_abl implements MoonClass_abm {
    private static final int Wx = 9;
    private static final int Wy = 3;
    private static final float Wz = 14.0F;
    private static final float WA = 22.0F;
    private static final float WB = 2.0F;
    private static final float WC = 6.0F;
    private static final float WD = 30.0F;
    private static final float WE = 14.0F;
    private static final float WF = 9.0F;
    private static final float WG = 8.0F;
    private static final float WH = 16.0F;
    private static final float WI = 20.0F;
    private static final float WJ = 10.0F;
    private static final float WK = 4.0F;
    private static final float WL = 3.0F;
    private static final float WM = 242.0F;
    private static final long WN = 3000L;
    private static final int WO = -1;
    private static final SwordEnum_ze[] WP = SwordEnum_ze.VALUES;
    private final MoonClass_adc WQ = new MoonClass_adc(160L, Easing.EASE_IN_OUT_CUBIC);
    private final MoonClass_ada[] WR = new MoonClass_ada[36];
    private final MoonClass_ada[] WS = new MoonClass_ada[WP.length];
    private final MoonClass_acb WT = new MoonClass_acb("Reset", null, MoonClass_acb.PrimaryType.SECONDARY);
    private final MoonClass_acb WU = new MoonClass_acb("Done", null, MoonClass_acb.PrimaryType.PRIMARY);
    private final InventoryLayoutSetting WV;
    private SwordEnum_ze WW;
    private int WX = -1;
    private boolean WY;
    private float WZ;
    private float Xa;
    private int QW;
    private int Xb;
    private boolean Ra;
    private long Wm;
    private float x;
    private float y;

    public MoonClass_abl() {
        this.WV = MoonClass_zc.zp().getLayout();

        for (int i = 0; i < this.WR.length; i++) {
            this.WR[i] = new MoonClass_ada();
        }

        for (int j = 0; j < this.WS.length; j++) {
            this.WS[j] = new MoonClass_ada();
        }
    }

    @Override
    public void init() {
        this.WQ.cw(0.0F);
        this.Ra = false;
    }

    @Override
    public void C(int mouseX, int mouseY) {
        this.QW = mouseX;
        this.Xb = mouseY;
        this.WQ.a(0.0F, 1.0F, !this.Ra);
        float animProgress = this.WQ.EE();
        if (!this.Ra || !(animProgress <= 0.01F) && !this.WQ.EB()) {
            float scale = MoonClass_aag.RF <= 0.0F ? 1.0F : MoonClass_aag.RF;
            float screenWidth = MoonClass_aag.Az();
            float screenHeight = MoonClass_aag.AA();
            this.x = screenWidth / 2.0F - 121.0F;
            this.y = screenHeight / 2.0F - height() / 2.0F;
            MoonClass_qd.e(scale, scale, 1.0F);
            MoonClass_qd.X(animProgress);
            MoonClass_qg backdropBatch = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
            backdropBatch.a(MoonClass_sjImpl_sp.b(-1.0F, -1.0F, screenWidth + 2.0F, screenHeight + 2.0F, -1610612736));
            backdropBatch.render();
            float popupScale = 0.94F + 0.06F * animProgress;
            float centerOffset = (1.0F - popupScale) / (2.0F * popupScale * scale);
            MoonClass_qd.e(popupScale * scale, popupScale * scale, 1.0F);
            MoonClass_qd.f(centerOffset, centerOffset, 0.0F);

            try {
                this.D(mouseX, mouseY);
            } finally {
                MoonClass_qd.sL();
                MoonClass_qd.sI();
                MoonClass_qd.sJ();
            }
        } else {
            ClickGUIModule clickGui = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
            clickGui.qn().a((MoonClass_abm)null);
        }
    }

    private void D(int mouseX, int mouseY) {
        int accentColor = MoonClass_zc.zm().getAccent().value() | 0xFF000000;
        MoonClass_un boldFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg itemBatch = MoonClass_abk.kH();
        MoonClass_qg boldTextBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(boldFont).tm();
        MoonClass_qg mediumTextBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        float panelHeight = height();
        float contentX = this.x + 14.0F;
        float contentWidth = 214.0F;
        roundedBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, 242.0F, panelHeight, 10.0F, -15066598));
        outlineBatch.a(MoonClass_sjImpl_so.a(this.x - 0.5F, this.y - 0.5F, 243.0F, panelHeight + 1.0F, 10.0F, 0.25F, -12763843));
        MoonClass_abe.c(boldFont, boldTextBatch, "Inventory layout", 11.0F, contentX, this.y + 14.0F + 6.0F, -1);
        MoonClass_abe.c(mediumFont, mediumTextBatch, "Where items get sorted to and picked from", 6.75F, contentX, this.y + 14.0F + 20.0F, -6052957);
        this.a(boldFont, boldTextBatch, "Inventory", this.Cq() - 14.0F);
        this.a(boldFont, boldTextBatch, "Items", this.Cr() - 14.0F);
        rectBatch.a(MoonClass_sjImpl_sp.b(contentX, this.Cr() - 14.0F - 4.0F, contentWidth, 0.5F, 419430399));
        int hoveredSlot = this.G(mouseX, mouseY);
        int hoveredPalette = this.H(mouseX, mouseY);

        for (int slotIndex = 0; slotIndex < 36; slotIndex++) {
            float slotX = this.aI(slotIndex);
            float slotY = this.aJ(slotIndex);
            SwordEnum_ze assignedItem = this.WV.aB(slotIndex);
            boolean isDraggedSlot = slotIndex == this.WX;
            MoonClass_ada slotAnim = this.WR[slotIndex];
            slotAnim.d(slotIndex == hoveredSlot ? 1.0F : 0.0F, 0.4F);
            roundedBatch.a(MoonClass_sjImpl_sq.a(slotX, slotY, 22.0F, 22.0F, 4.0F, 1342177280));
            if (assignedItem != null && !isDraggedSlot) {
                roundedBatch.a(MoonClass_sjImpl_sq.a(slotX, slotY, 22.0F, 22.0F, 4.0F, MoonClass_aai.a(accentColor, 0.16F)));
            }

            this.a(roundedBatch, slotX, slotY, slotAnim.getAaj());
            if (this.WW != null && slotAnim.getAaj() > 0.01F) {
                outlineBatch.a(MoonClass_sjImpl_so.a(slotX - 0.5F, slotY - 0.5F, 23.0F, 23.0F, 4.5F, 0.5F, MoonClass_aai.a(accentColor, slotAnim.getAaj())));
            }

            if (assignedItem != null) {
                MoonClass_abk.a(itemBatch, assignedItem, slotX, slotY, 22.0F, isDraggedSlot ? 0.3F : 1.0F);
            }

            if (slotIndex < 9) {
                String hotkeyLabel = String.valueOf(slotIndex + 1);
                MoonClass_abe.c(mediumFont, mediumTextBatch, hotkeyLabel, 6.0F, slotX + 11.0F - mediumFont.a(hotkeyLabel, 6.0F) / 2.0F, slotY + 22.0F + 4.5F + 1.0F, -9539986);
            }
        }

        for (int paletteIndex = 0; paletteIndex < WP.length; paletteIndex++) {
            SwordEnum_ze paletteItem = WP[paletteIndex];
            float paletteX = this.aK(paletteIndex);
            float paletteY = this.aL(paletteIndex);
            boolean isSelectedPalette = this.WW == paletteItem && this.WX == -1;
            MoonClass_ada paletteAnim = this.WS[paletteIndex];
            paletteAnim.d(paletteIndex == hoveredPalette ? 1.0F : 0.0F, 0.4F);
            roundedBatch.a(MoonClass_sjImpl_sq.a(paletteX, paletteY, 22.0F, 22.0F, 4.0F, isSelectedPalette ? MoonClass_aai.a(accentColor, 0.3F) : 1342177280));
            this.a(roundedBatch, paletteX, paletteY, paletteAnim.getAaj());
            if (isSelectedPalette) {
                outlineBatch.a(MoonClass_sjImpl_so.a(paletteX - 0.5F, paletteY - 0.5F, 23.0F, 23.0F, 4.5F, 0.5F, accentColor));
            }

            boolean alreadyPlaced = paletteItem.unique() && this.WV.a(paletteItem);
            MoonClass_abk.a(itemBatch, paletteItem, paletteX, paletteY, 22.0F, alreadyPlaced && !isSelectedPalette ? 0.4F : 1.0F);
        }

        if (this.WW != null) {
            float dragIconSize = 24.0F;
            MoonClass_abk.a(itemBatch, this.WW, mouseX - dragIconSize / 2.0F, mouseY - dragIconSize / 2.0F, dragIconSize, 0.9F);
        }

        String hintText = this.F(hoveredSlot, hoveredPalette);
        if (mediumFont.a(hintText, 6.75F) > contentWidth) {
            hintText = mediumFont.a(hintText, (int)(contentWidth - mediumFont.a("...", 6.75F)), 6.75F, false) + "...";
        }

        MoonClass_abe.c(mediumFont, mediumTextBatch, hintText, 6.75F, contentX, this.Cs() + 8.0F, -7566190);
        boolean confirmReset = System.currentTimeMillis() < this.Wm;
        this.WT.YP(confirmReset ? "Click again to reset" : "Reset");
        float buttonY = this.y + panelHeight - 14.0F - 20.0F;
        float doneWidth = Math.max(56.0F, this.WU.DG());
        this.WU.f(this.x + 242.0F - 14.0F - doneWidth, buttonY, doneWidth, 20.0F);
        this.WT.f(contentX, buttonY, this.WT.DG(), 20.0F);
        roundedBatch.render();
        outlineBatch.render();
        rectBatch.render();
        boldTextBatch.render();
        mediumTextBatch.render();
        this.WT.a(mouseX, mouseY, accentColor);
        this.WU.a(mouseX, mouseY, accentColor);
        MoonClass_abk.j(itemBatch);
    }

    private void a(MoonClass_un font, MoonClass_qg textBatch, String title, float sectionY) {
        MoonClass_abe.c(font, textBatch, title.toUpperCase(Locale.ROOT), 6.5F, this.x + 14.0F, sectionY + 7.0F, -4934472);
    }

    private void a(MoonClass_qg batch, float slotX, float slotY, float hoverAlpha) {
        batch.a(MoonClass_sjImpl_sq.a(slotX, slotY, 22.0F, 22.0F, 4.0F, MoonClass_aai.a(318767103, 0.07058824F * hoverAlpha)));
    }

    @Override
    public void b(int rawMouseX, int rawMouseY, int mouseButton) {
        int mouseX = this.aH(rawMouseX);
        int mouseY = this.aH(rawMouseY);
        if (!this.Ra) {
            if (!this.a(mouseX, mouseY)) {
                if (this.WW != null) {
                    this.pU();
                } else {
                    this.close();
                }
            } else {
                int slotIndex = this.G(mouseX, mouseY);
                int paletteIndex = this.H(mouseX, mouseY);
                if (mouseButton == 1) {
                    if (this.WW != null) {
                        this.pU();
                    } else if (slotIndex != -1) {
                        this.WV.aC(slotIndex);
                    }
                } else if (mouseButton == 0) {
                    if (this.WU.p(mouseX, mouseY, mouseButton)) {
                        this.close();
                    } else if (this.WT.p(mouseX, mouseY, mouseButton)) {
                        this.si();
                    } else if (this.WW != null) {
                        this.b(slotIndex, paletteIndex, false);
                    } else {
                        if (slotIndex != -1 && this.WV.aB(slotIndex) != null) {
                            this.WW = this.WV.aB(slotIndex);
                            this.WX = slotIndex;
                            this.E(mouseX, mouseY);
                        } else if (paletteIndex != -1) {
                            this.WW = WP[paletteIndex];
                            this.WX = -1;
                            this.E(mouseX, mouseY);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void l(int rawMouseX, int rawMouseY, int mouseButton) {
        if (mouseButton == 0 && this.WY) {
            this.WY = false;
            int mouseX = this.aH(rawMouseX);
            int mouseY = this.aH(rawMouseY);
            if (!(Math.abs(mouseX - this.WZ) < 3.0F) || !(Math.abs(mouseY - this.Xa) < 3.0F)) {
                this.b(this.G(mouseX, mouseY), this.H(mouseX, mouseY), true);
            }
        }
    }

    @Override
    public void a(char typedChar, int keyCode) {
    }

    private void b(int slotIndex, int paletteIndex, boolean dragged) {
        if (slotIndex != -1) {
            if (this.WX != -1) {
                this.WV.swap(this.WX, slotIndex);
                this.pU();
            } else {
                this.WV.a(slotIndex, this.WW);
                if (this.WW.unique() || dragged) {
                    this.pU();
                }
            }
        } else if (paletteIndex == -1) {
            this.pU();
        } else {
            if (this.WX != -1) {
                this.WV.aC(this.WX);
                this.pU();
            } else if (!dragged && this.WW != WP[paletteIndex]) {
                this.WW = WP[paletteIndex];
            } else {
                this.pU();
            }
        }
    }

    private void E(int mouseX, int mouseY) {
        this.WY = true;
        this.WZ = mouseX;
        this.Xa = mouseY;
    }

    private void pU() {
        this.WW = null;
        this.WX = -1;
        this.WY = false;
    }

    private void close() {
        this.pU();
        if (!this.Ra) {
            this.Ra = true;
            this.WQ.cw(this.WQ.EE());
        }
    }

    private void si() {
        long now = System.currentTimeMillis();
        if (now >= this.Wm) {
            this.Wm = now + 3000L;
        } else {
            this.Wm = 0L;
            this.pU();
            JsonObject defaultLayout = MoonClass_zc.zp().defaults().get(this.WV.OL());
            if (defaultLayout != null) {
                this.WV.b(defaultLayout.deepCopy());
            }
        }
    }

    private String F(int slotIndex, int paletteIndex) {
        if (this.WW != null) {
            if (this.WX != -1) {
                return "Click a slot to move it, or the items to remove it";
            } else {
                return this.WW.unique()
                    ? "Click a slot to place " + this.WW.displayName()
                    : "Click slots to place " + this.WW.displayName() + ", right-click to stop";
            }
        } else if (slotIndex != -1) {
            SwordEnum_ze slotItem = this.WV.aB(slotIndex);
            if (slotItem != null) {
                return slotItem.displayName() + " · drag to move, right-click to clear";
            } else {
                return slotIndex < 9 ? "Hotbar slot " + (slotIndex + 1) + " is free" : "Inventory slot is free";
            }
        } else if (paletteIndex != -1) {
            SwordEnum_ze paletteItem = WP[paletteIndex];
            if (!paletteItem.unique()) {
                return paletteItem.displayName() + " can fill several slots";
            } else {
                return this.WV.a(paletteItem) ? paletteItem.displayName() + " is placed, placing again moves it" : paletteItem.displayName();
            }
        } else {
            return "Drag an item into a slot, or click it and then a slot";
        }
    }

    private boolean a(int mouseX, int mouseY) {
        return mouseX >= this.x && mouseX <= this.x + 242.0F && mouseY >= this.y && mouseY <= this.y + height();
    }

    private int aH(int coord) {
        float scale = MoonClass_aag.RF <= 0.0F ? 1.0F : MoonClass_aag.RF;
        return (int)(coord / scale);
    }

    private int G(int mouseX, int mouseY) {
        for (int i = 0; i < 36; i++) {
            if (a(mouseX, mouseY, this.aI(i), this.aJ(i))) {
                return i;
            }
        }

        return -1;
    }

    private int H(int mouseX, int mouseY) {
        for (int i = 0; i < WP.length; i++) {
            if (a(mouseX, mouseY, this.aK(i), this.aL(i))) {
                return i;
            }
        }

        return -1;
    }

    private static boolean a(int mouseX, int mouseY, float slotX, float slotY) {
        return mouseX >= slotX && mouseX <= slotX + 22.0F && mouseY >= slotY && mouseY <= slotY + 22.0F;
    }

    private static int Cn() {
        return (WP.length + 9 - 1) / 9;
    }

    private static float Co() {
        return 107.0F;
    }

    private static float Cp() {
        int rows = Cn();
        return rows * 22.0F + (rows - 1) * 2.0F;
    }

    private static float height() {
        return 58.0F + Co() + 8.0F + 14.0F + Cp() + 16.0F + 20.0F + 14.0F;
    }

    private float Cq() {
        return this.y + 14.0F + 30.0F + 14.0F;
    }

    private float Cr() {
        return this.Cq() + Co() + 8.0F + 14.0F;
    }

    private float Cs() {
        return this.Cr() + Cp();
    }

    private float aI(int slotIndex) {
        int col = slotIndex < 9 ? slotIndex : (slotIndex - 9) % 9;
        return this.x + 14.0F + col * 24.0F;
    }

    private float aJ(int slotIndex) {
        if (slotIndex < 9) {
            return this.Cq() + 72.0F - 2.0F + 6.0F;
        }

        int row = (slotIndex - 9) / 9;
        return this.Cq() + row * 24.0F;
    }

    private float aK(int paletteIndex) {
        return this.x + 14.0F + paletteIndex % 9 * 24.0F;
    }

    private float aL(int paletteIndex) {
        return this.Cr() + paletteIndex / 9 * 24.0F;
    }
}
