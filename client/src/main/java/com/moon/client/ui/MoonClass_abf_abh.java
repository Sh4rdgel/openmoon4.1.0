package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sx;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vf_vh;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.util.MoonClass_acb;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.via.MoonClass_qg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

public abstract class MoonClass_abf_abh<T> extends MoonClass_abf {
    protected static final float Vx = 23.0F;
    protected static final float Vy = 30.0F;
    protected static final float Vz = 46.0F;
    protected static final float VA = 20.0F;
    protected static final float VB = 8.0F;
    protected static final float VC = 124.0F;
    protected static final long VD = 3000L;
    private static final float VE = 8.25F;
    private static final long VF = 450L;
    private final Map<String, MoonClass_abf_abh.Inner_b> VG = new HashMap<>();
    private final List<T> VH = new ArrayList<>();
    private final MoonClass_acb VI = new MoonClass_acb(null, "\ue2c8", MoonClass_acb.PrimaryType.GHOST);
    private final MoonClass_acb VJ = new MoonClass_acb(null, "\ue5d5", MoonClass_acb.PrimaryType.GHOST);
    private float VK;
    private float VL;
    private float listTop;
    private float VM;
    protected String VN;
    private String VO;
    private String VP;
    private long VQ;
    private Object tooltipOwner;
    private long tooltipSince;
    private Object pendingTooltipOwner;
    private String pendingTooltipText;
    private String VR;

    protected MoonClass_abf_abh(MoonClass_abb parent, String title, String icon, String description) {
        super(parent, title, icon, description);
    }

    protected abstract List<T> BI();

    protected abstract String m(T item);

    protected abstract MoonClass_abf_abh.NoneType l(T item);

    protected abstract MoonClass_abf_abh.TextData_a k(T item);

    protected abstract float j(T item);

    protected abstract void a(T item, float x, float y, float expandedHeight, int mouseX, int mouseY, int accentColor, MoonClass_vf_vh scissor);

    protected abstract void a(T item, int mouseX, int mouseY, int mouseButton);

    protected abstract void i(T item);

    protected abstract void h(T item);

    protected abstract String BJ();

    protected abstract String BK();

    protected abstract void BL();

    protected abstract void BM();

    protected void g(T item) {
    }

    protected void a(T item, float x, float y) {
    }

    protected float BO() {
        return 0.0F;
    }

    protected void a(float y, int mouseX, int mouseY, int accentColor) {
    }

    protected boolean m(int mouseX, int mouseY, int mouseButton) {
        return false;
    }

    protected boolean c(char typedChar, int keyCode) {
        return false;
    }

    protected boolean BP() {
        return false;
    }

    protected void BQ() {
    }

    protected String BN() {
        return null;
    }

    protected MoonClass_acb BT() {
        return null;
    }

    protected void BU() {
    }

    protected String BV() {
        return null;
    }

    protected String f(T item) {
        return null;
    }

    protected String e(T item) {
        return null;
    }

    protected List<T> BW() {
        return this.VH;
    }

    @Override
    public boolean BA() {
        return !this.VH.isEmpty() || this.Va.isEmpty();
    }

    @Override
    public void Bn() {
        super.Bn();
        this.BQ();
        this.BZ();
    }

    @Override
    public boolean aG(int keyCode) {
        this.Cc();
        switch (keyCode) {
            case 28:
            case 156:
                if (Keyboard.next()) {
                    return true;
                }

                Object confirmItem = this.Cb();
                if (confirmItem == null) {
                    return false;
                }

                this.h((T)confirmItem);
                break;
            case 200:
                this.g(-1);
                break;
            case 208:
                this.g(1);
                break;
            case 211:
                if (Keyboard.next()) {
                    return true;
                }

                Object deleteItem = this.Cb();
                if (deleteItem == null) {
                    return false;
                }

                this.g((T)deleteItem);
                break;
            default:
                return false;
        }

        return true;
    }

    @Override
    protected float BX() {
        this.Cc();
        float totalHeight = this.BO();
        if (this.VH.isEmpty()) {
            totalHeight += this.Va.isEmpty() ? 46.0F : 20.0F;
        }

        for (Object item : this.VH) {
            MoonClass_abf_abh.Inner_b state = this.o((T)item);
            totalHeight += 23.0F + this.j((T)item) * state.VU.getAaj();
        }

        this.VM = totalHeight + 30.0F + 4.0F;
        return this.VM;
    }

    @Override
    protected void bL(float startY) {
        float currentY = startY;
        this.listTop = currentY;
        if (this.VH.isEmpty()) {
            currentY += this.Va.isEmpty() ? 46.0F : 20.0F;
        }

        for (Object item : this.VH) {
            MoonClass_abf_abh.Inner_b state = this.o((T)item);
            state.y = currentY;
            state.VV = this.j((T)item) * state.VU.getAaj();
            currentY += 23.0F + state.VV;
        }

        this.VK = currentY + 4.0F;
        this.VL = currentY + this.BO() + 4.0F;
    }

    @Override
    protected void y(int mouseX, int mouseY) {
        int accentColor = this.bk();
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg gradientRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.GRADIENT).tm();
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        MoonClass_qg arrowRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
        if (this.VH.isEmpty()) {
            if (this.Va.isEmpty()) {
                MoonClass_abe.c(font, textRenderer, this.BJ(), 7.5F, this.x() + 70.0F - font.a(this.BJ(), 7.5F) / 2.0F, this.listTop + 17.0F, -1644826);
                MoonClass_abe.c(font, textRenderer, this.BK(), 6.5F, this.x() + 70.0F - font.a(this.BK(), 6.5F) / 2.0F, this.listTop + 31.0F, -7566190);
            } else {
                MoonClass_abe.c(font, textRenderer, "No matches", 7.0F, this.x() + 70.0F - font.a("No matches", 7.0F) / 2.0F, this.listTop + 10.0F, -7566190);
            }
        }

        Object hoveredItem = null;

        for (Object item : this.VH) {
            MoonClass_abf_abh.Inner_b state = this.o((T)item);
            boolean hovered = this.a(mouseX, mouseY, this.x(), state.y, 140.0F, 23.0F);
            if (hovered) {
                hoveredItem = item;
            }

            MoonClass_abf_abh.NoneType status = this.l((T)item);
            state.VS.d(hovered ? 1.0F : 0.0F, 0.35F);
            state.VT.d(status != MoonClass_abf_abh.NoneType.NONE ? 1.0F : 0.0F, 0.3F);
            float hoverAnim = state.VS.getAaj();
            float activeAnim = state.VT.getAaj();
            if (state.VV > 0.5F) {
                rectRenderer.a(MoonClass_sjImpl_sp.b(this.x(), state.y + 23.0F, 140.0F, state.VV, 704643072));
            }

            if (activeAnim > 0.01F) {
                int gradientBaseColor = status == MoonClass_abf_abh.NoneType.DANGER ? -1750963 : accentColor;
                float startAlpha = status == MoonClass_abf_abh.NoneType.DANGER ? 0.3F : 0.42F;
                float endAlpha = status == MoonClass_abf_abh.NoneType.DANGER ? 0.06F : 0.08F;
                gradientRenderer.a(
                    MoonClass_sjImpl_sn.a(this.x(), state.y, 140.0F, 23.0F, MoonClass_aai.a(gradientBaseColor, startAlpha * activeAnim), MoonClass_aai.a(gradientBaseColor, endAlpha * activeAnim), false)
                );
            }

            rectRenderer.a(MoonClass_sjImpl_sp.b(this.x(), state.y, 140.0F, 23.0F, MoonClass_aai.a(-1, 0.06F * hoverAnim)));
            MoonClass_abf_abh.TextData_a badge = this.a((T)item, accentColor);
            if (badge != null) {
                float badgeWidth = font.a(badge.text(), 6.5F) + 8.0F;
                float badgeX = this.x() + 140.0F - 19.0F - badgeWidth;
                float badgeY = state.y + 11.5F - 5.5F;
                roundedRenderer.a(MoonClass_sjImpl_sq.a(badgeX, badgeY, badgeWidth, 11.0F, 3.0F, badge.background()));
                MoonClass_abe.c(font, textRenderer, badge.text(), 6.5F, badgeX + 4.0F, badgeY + 5.5F, badge.foreground());
            }

            int textColor = status == MoonClass_abf_abh.NoneType.DANGER ? -27246 : MoonClass_aai.d(MoonClass_aai.d(-4934472, -1, hoverAnim * 0.6F), -1, activeAnim);
            MoonClass_abe.c(font, textRenderer, this.a((T)item, badge, font), 8.25F, this.x() + 8.0F, state.y + 11.5F, textColor);
            state.VU.d(state.St ? 1.0F : 0.0F, 0.35F);
            a(arrowRenderer, this.x() + 140.0F - 10.5F, state.y + 11.5F, state.VU.getAaj(), 0.35F + 0.65F * Math.max(Math.max(hoverAnim, state.VU.getAaj()), activeAnim));
        }

        rectRenderer.render();
        gradientRenderer.render();
        roundedRenderer.render();
        textRenderer.render();
        GL11.glEnable(2881);
        arrowRenderer.render();
        GL11.glDisable(2881);

        for (Object expandedItem : this.VH) {
            MoonClass_abf_abh.Inner_b expandedState = this.o((T)expandedItem);
            if (expandedState.VV > 0.5F) {
                MoonClass_vf_vh scissor = MoonClass_vf_vh.d(this.x(), expandedState.y + 23.0F, 140.0F, expandedState.VV);
                this.a((T)expandedItem, this.x() + 8.0F, expandedState.y + 23.0F, expandedState.VV, mouseX, mouseY, accentColor, scissor);
            }
        }

        this.a(this.VK, mouseX, mouseY, accentColor);
        this.a(mouseX, mouseY, accentColor, font);
        if (hoveredItem != null) {
            String tooltipTitle = this.f((T)hoveredItem);
            if (tooltipTitle != null) {
                this.a(hoveredItem, tooltipTitle, this.e((T)hoveredItem));
            }
        }

        this.A(mouseX, mouseY);
    }

    @Override
    protected void z(int mouseX, int mouseY) {
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();

        for (Object item : this.VH) {
            MoonClass_abf_abh.Inner_b state = this.o((T)item);
            float activeAnim = state.VT.getAaj();
            if (activeAnim > 0.01F) {
                String truncatedName = this.a((T)item, this.a((T)item, this.bk()), font);
                MoonClass_abe.c(font, textRenderer, truncatedName, 8.25F, this.x() + 8.0F, state.y + 11.5F, MoonClass_aai.a(-16777216, activeAnim * 0.5F));
            }
        }

        textRenderer.render();
    }

    @Override
    protected void n(int mouseX, int mouseY, int mouseButton) {
        if (!this.m(mouseX, mouseY, mouseButton)) {
            if (mouseX != -1073741824) {
                this.Vl.Vb(this);
                if (this.VI.p(mouseX, mouseY, mouseButton)) {
                    this.BL();
                } else if (this.VJ.p(mouseX, mouseY, mouseButton)) {
                    this.BM();
                } else {
                    MoonClass_acb actionButton = this.BT();
                    if (actionButton != null && actionButton.p(mouseX, mouseY, mouseButton)) {
                        this.BU();
                    } else {
                        for (Object item : new ArrayList<>(this.VH)) {
                            MoonClass_abf_abh.Inner_b state = this.o((T)item);
                            if (this.a(mouseX, mouseY, this.x(), state.y, 140.0F, 23.0F)) {
                                this.VN = this.m((T)item);
                                if (mouseButton == 1) {
                                    state.St = !state.St;
                                } else if (mouseButton == 0) {
                                    this.i((T)item);
                                }

                                return;
                            }

                            if (state.VV > 0.5F && this.a(mouseX, mouseY, this.x(), state.y + 23.0F, 140.0F, state.VV)) {
                                this.a((T)item, this.x() + 8.0F, state.y + 23.0F);
                                this.a((T)item, mouseX, mouseY, mouseButton);
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void d(char typedChar, int keyCode) {
        this.c(typedChar, keyCode);
    }

    @Override
    protected boolean BY() {
        return this.BP();
    }

    protected boolean m(String key, String action) {
        return action.equals(this.VP) && key.equals(this.VO) && System.currentTimeMillis() < this.VQ;
    }

    protected void n(String key, String action) {
        this.VO = key;
        this.VP = action;
        this.VQ = System.currentTimeMillis() + 3000L;
    }

    protected void BZ() {
        this.VO = null;
        this.VP = null;
        this.VQ = 0L;
    }

    protected boolean Ca() {
        return this.VP != null && System.currentTimeMillis() < this.VQ;
    }

    protected void n(T targetItem) {
        this.VN = this.m((T)targetItem);
        float scrollY = this.BO();

        for (Object item : this.VH) {
            MoonClass_abf_abh.Inner_b state = this.o((T)item);
            if (item == targetItem) {
                this.r(scrollY, scrollY + 23.0F);
                return;
            }

            scrollY += 23.0F + state.VV;
        }
    }

    protected void a(Object owner, String title, String subtitle) {
        this.pendingTooltipOwner = owner;
        this.pendingTooltipText = title;
        this.VR = subtitle;
    }

    protected boolean a(MoonClass_acb button, float topY, float maxHeight) {
        return button.y() + button.height() <= topY + maxHeight + 0.5F;
    }

    protected T Cb() {
        for (Object item : this.VH) {
            if (this.m((T)item).equals(this.VN)) {
                return (T)item;
            }
        }

        return null;
    }

    protected void Cc() {
        this.VH.clear();

        for (Object item : this.BI()) {
            if (this.bL(this.m((T)item))) {
                this.VH.add((T)item);
            }
        }

        HashSet validKeys = new HashSet();

        for (Object allItem : this.BI()) {
            validKeys.add(this.m((T)allItem));
        }

        this.VG.keySet().retainAll(validKeys);
        if (this.VN != null && !validKeys.contains(this.VN)) {
            this.VN = null;
        }
    }

    private MoonClass_abf_abh.TextData_a a(T item, int accentColor) {
        if (this.m(this.m((T)item), "load")) {
            return new MoonClass_abf_abh.TextData_a("Load?", MoonClass_aai.a(accentColor, 0.35F), -1);
        } else {
            return this.m(this.m((T)item), "delete") ? new MoonClass_abf_abh.TextData_a("Delete?", MoonClass_aai.a(-1750963, 0.3F), -27246) : this.k((T)item);
        }
    }

    private String a(T item, MoonClass_abf_abh.TextData_a badge, MoonClass_un font) {
        float rightEdge = this.x() + 140.0F - 19.0F;
        if (badge != null) {
            rightEdge -= font.a(badge.text(), 6.5F) + 8.0F + 4.0F;
        }

        return font.a(this.m((T)item), (int)(rightEdge - this.x() - 8.0F - 2.0F), 8.25F, false);
    }

    private MoonClass_abf_abh.Inner_b o(T item) {
        return this.VG.computeIfAbsent(this.m((T)item), key -> new MoonClass_abf_abh.Inner_b());
    }

    private void g(int delta) {
        if (!this.VH.isEmpty()) {
            int selectedIndex = -1;

            for (int i = 0; i < this.VH.size(); i++) {
                if (this.m(this.VH.get(i)).equals(this.VN)) {
                    selectedIndex = i;
                }
            }

            int nextIndex = selectedIndex == -1 ? (delta > 0 ? 0 : this.VH.size() - 1) : Math.max(0, Math.min(this.VH.size() - 1, selectedIndex + delta));
            this.n(this.VH.get(nextIndex));
        }
    }

    private void a(int mouseX, int mouseY, int accentColor, MoonClass_un font) {
        MoonClass_qg dividerRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        dividerRenderer.a(MoonClass_sjImpl_sp.b(this.x() + 8.0F, this.VL + 2.0F, 124.0F, 0.5F, 419430399));
        dividerRenderer.render();
        float footerY = this.VL + 2.0F + 10.0F;
        MoonClass_acb actionButton = this.BT();
        String footerText = this.BN();
        if (actionButton != null) {
            actionButton.f(this.x() + 6.0F, footerY - 5.0F, 40.0F, 16.0F);
            actionButton.a(mouseX, mouseY, accentColor);
            if (actionButton.L(mouseX, mouseY) && this.BV() != null) {
                this.a(actionButton, this.BV(), null);
            }
        } else if (footerText != null) {
            MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
            MoonClass_abe.c(font, textRenderer, footerText, 6.5F, this.x() + 8.0F + 2.0F, footerY + 3.0F, -7566190);
            textRenderer.render();
        }

        this.VJ.f(this.x() + 116.0F, footerY - 5.0F, 16.0F, 16.0F);
        this.VI.f(this.x() + 96.0F, footerY - 5.0F, 16.0F, 16.0F);
        this.VJ.a(mouseX, mouseY, accentColor);
        this.VI.a(mouseX, mouseY, accentColor);
        if (this.VJ.L(mouseX, mouseY)) {
            this.a(this.VJ, "Rescan the folder", null);
        } else if (this.VI.L(mouseX, mouseY)) {
            this.a(this.VI, "Open the folder", null);
        }
    }

    private void A(int mouseX, int mouseY) {
        if (this.pendingTooltipOwner != this.tooltipOwner) {
            this.tooltipOwner = this.pendingTooltipOwner;
            this.tooltipSince = System.currentTimeMillis();
        }

        if (this.tooltipOwner != null && System.currentTimeMillis() - this.tooltipSince >= 450L) {
            this.a(this.pendingTooltipText, this.VR, mouseX, mouseY);
        }

        this.pendingTooltipOwner = null;
        this.pendingTooltipText = null;
        this.VR = null;
    }

    private static void a(MoonClass_qg renderer, float centerX, float centerY, float progress, float alpha) {
        float size = 5.0F;
        float angleDegrees = 180.0F - 90.0F * progress;
        Vector2f center = new Vector2f(centerX, centerY);
        Vector2f topVertex = b(center, new Vector2f(centerX, centerY - size / 2.0F), angleDegrees);
        Vector2f leftVertex = b(center, new Vector2f(centerX - size / 2.0F, centerY + size / 2.0F), angleDegrees);
        Vector2f rightVertex = b(center, new Vector2f(centerX + size / 2.0F, centerY + size / 2.0F), angleDegrees);
        renderer.a(MoonClass_sjImpl_sx.b(topVertex.x, topVertex.y, leftVertex.x, leftVertex.y, rightVertex.x, rightVertex.y, MoonClass_aai.a(-1, alpha)));
    }

    private static Vector2f b(Vector2f center, Vector2f point, float angleDegrees) {
        double radians = Math.toRadians(angleDegrees);
        float cos = (float)Math.cos(radians);
        float sin = (float)Math.sin(radians);
        return new Vector2f(center.x + (point.x - center.x) * cos - (point.y - center.y) * sin, center.y + (point.x - center.x) * sin + (point.y - center.y) * cos);
    }

    private static final class Inner_b {
        private final MoonClass_ada VS = new MoonClass_ada();
        private final MoonClass_ada VT = new MoonClass_ada();
        private final MoonClass_ada VU = new MoonClass_ada();
        private boolean St;
        private float y;
        private float VV;
    }

    public enum NoneType {
        NONE,
        ON,
        DANGER;
    }

    public record TextData_a(String text, int background, int foreground) {
    }
}
