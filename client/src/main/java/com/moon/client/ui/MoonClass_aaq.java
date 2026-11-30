package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.InventoryLayoutSetting;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.target.SwordEnum_ze;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.via.MoonClass_qg;

public class MoonClass_aaq extends MoonClass_aaj_aas {
    private static final int Tm = 9;
    private static final float Tn = 1.5F;
    private static final float To = 2.5F;
    private static final float Tp = 13.0F;
    private static final float Tq = 18.0F;
    private final MoonClass_ada Tr = new MoonClass_ada();
    private final MoonClass_acb Ts = new MoonClass_acb("Edit layout", null, MoonClass_acb.PrimaryType.SECONDARY);
    private final InventoryLayoutSetting Tt;

    public MoonClass_aaq(MoonClass_aak parent, InventoryLayoutSetting setting, float x, float y, float width) {
        super(parent, x, y, width, 0.0F);
        this.Tt = setting;
        this.TW = bJ(width);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float slotSize = bI(this.width());
        float contentX = this.x() + 8.0F;
        float contentWidth = this.width() - 16.0F;
        float contentY = this.y() + 4.5F;
        int accentColor = this.bk() | 0xFF000000;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_qg itemRenderer = MoonClass_abk.kH();
        this.Tr.d(this.a(mouseX, mouseY, contentX, contentY, contentWidth, slotSize) ? 1.0F : 0.0F, 0.4F);

        for (int slot = 0; slot < 9; slot++) {
            float slotX = contentX + slot * (slotSize + 1.5F);
            SwordEnum_ze slotCategory = this.Tt.aB(slot);
            roundedRenderer.a(MoonClass_sjImpl_sq.a(slotX, contentY, slotSize, slotSize, 2.5F, 1342177280));
            if (slotCategory != null) {
                roundedRenderer.a(MoonClass_sjImpl_sq.a(slotX, contentY, slotSize, slotSize, 2.5F, MoonClass_aai.a(accentColor, 0.16F)));
            }

            roundedRenderer.a(MoonClass_sjImpl_sq.a(slotX, contentY, slotSize, slotSize, 2.5F, MoonClass_aai.a(318767103, 0.07058824F * this.Tr.getAaj())));
            if (slotCategory != null) {
                MoonClass_abk.a(itemRenderer, slotCategory, slotX, contentY, slotSize, 1.0F);
            }
        }

        int inventoryCount = 0;

        for (int invSlot = 9; invSlot < 36; invSlot++) {
            if (this.Tt.aB(invSlot) != null) {
                inventoryCount++;
            }
        }

        String label = inventoryCount == 0 ? "Hotbar" : "Hotbar · " + inventoryCount + " more in the inventory";
        float hotbarBottom = contentY + slotSize;
        MoonClass_abe.c(font, textRenderer, label, 6.25F, contentX, hotbarBottom + 6.5F, -7566190);
        this.Ts.f(contentX, hotbarBottom + 13.0F, contentWidth, 18.0F);
        roundedRenderer.render();
        textRenderer.render();
        MoonClass_abk.j(itemRenderer);
        this.Ts.a(mouseX, mouseY, accentColor);
        this.TW = bJ(this.width());
        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float slotSize = bI(this.width());
        boolean clickedHotbar = this.a(mouseX, mouseY, this.x() + 8.0F, this.y() + 4.5F, this.width() - 16.0F, slotSize);
        if (mouseButton == 0 && (clickedHotbar || this.Ts.p(mouseX, mouseY, mouseButton))) {
            this.QY().qn().a(new MoonClass_abl());
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    private static float bI(float totalWidth) {
        return (totalWidth - 16.0F - 12.0F) / 9.0F;
    }

    private static float bJ(float totalWidth) {
        return 4.5F + bI(totalWidth) + 13.0F + 18.0F;
    }

    @Override
    public boolean qL() {
        return this.Tt.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.Tt;
    }
}
