package com.moon.client.ui;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sx;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.util.Color_acm;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qg;
import org.lwjgl.util.vector.Vector2f;

public abstract class MoonClass_aaj_aas extends MoonClass_aaj {
    protected static final float TO = 8.0F;
    public static final float TP = 4.5F;
    protected static final int TQ = 939524096;
    private final MoonClass_adc TR = new MoonClass_adc(150L, Easing.EASE_IN_SINE_OUT);
    private final MoonClass_ada TS = new MoonClass_ada();
    private final MoonClass_ada TT = new MoonClass_ada();
    private final MoonClass_aak TU;
    private boolean TV;
    @Accessors(fluent = true)
    @Getter
    protected float TW;
    @Accessors(fluent = true)
    @Getter
    protected boolean Su;
    @Accessors(fluent = true)
    @Setter
    @Getter
    protected MoonClass_abx_aca TX;

    public MoonClass_aaj_aas(MoonClass_aak parent, float x, float y, float width, float height) {
        super(x, y, width, height);
        this.height(0.0F);
        this.TW = height;
        this.TU = parent;
        this.TR.EH();
        this.TS.bK(1.0F);
    }

    protected void a(float iconX, float iconY, int mouseX, int mouseY) {
        if (this.TX != null) {
            MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
            float iconSize = 8.25F;
            String iconGlyph = "\ue887";
            MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
            float iconWidth = iconFont.a(iconGlyph, iconSize);
            float iconHeight = iconFont.b(iconGlyph, iconSize) - 6.0F;
            boolean hovered = this.a(mouseX, mouseY, iconX, iconY, iconWidth, iconHeight);
            this.Su = hovered;
            this.TS.d(hovered ? 0.5F : 1.0F, 0.4F);
            iconFont.c(textRenderer, iconGlyph, iconSize, iconX, iconY, new Color_acm(-3355444).cs(this.TS.getAaj()).getRGB());
            textRenderer.render();
            if (hovered) {
                this.QY().qn().Rd(new MoonClass_aby(this.TX, mouseX, mouseY));
            }
        }
    }

    protected float b(int mouseX, int mouseY, float boundsX, float boundsY, float boundsWidth, float boundsHeight) {
        this.TT.d(this.a(mouseX, mouseY, boundsX, boundsY, boundsWidth, boundsHeight) ? 1.0F : 0.0F, 0.4F);
        return this.TT.getAaj();
    }

    protected void a(MoonClass_qg renderer, float boxX, float boxY, float boxWidth, float boxHeight, float activeAnim, float hoverAnim) {
        renderer.a(MoonClass_sjImpl_sq.a(boxX, boxY, boxWidth, boxHeight, 3.0F, MoonClass_aai.d(939524096, MoonClass_aai.a(this.bk(), 0.18F), activeAnim)));
        renderer.a(MoonClass_sjImpl_sq.a(boxX, boxY, boxWidth, boxHeight, 3.0F, MoonClass_aai.a(318767103, 0.07058824F * hoverAnim)));
    }

    protected int a(int baseColor, float activeAnim, float hoverAnim) {
        return MoonClass_aai.d(baseColor, -1, Math.max(activeAnim, hoverAnim));
    }

    protected int p(float activeAnim, float hoverAnim) {
        return MoonClass_aai.d(MoonClass_aai.d(-7566190, -1, hoverAnim), MoonClass_aai.aE(this.bk()), activeAnim);
    }

    protected void b(MoonClass_qg renderer, float centerX, float centerY, float angleDegrees, int color) {
        float arrowWidth = 5.0F;
        float arrowHeight = 3.25F;
        Vector2f center = new Vector2f(centerX, centerY);
        Vector2f tipVertex = this.a(center, new Vector2f(centerX, centerY - arrowHeight / 2.0F), angleDegrees);
        Vector2f leftVertex = this.a(center, new Vector2f(centerX - arrowWidth / 2.0F, centerY + arrowHeight / 2.0F), angleDegrees);
        Vector2f rightVertex = this.a(center, new Vector2f(centerX + arrowWidth / 2.0F, centerY + arrowHeight / 2.0F), angleDegrees);
        renderer.a(MoonClass_sjImpl_sx.b(tipVertex.x, tipVertex.y, leftVertex.x, leftVertex.y, rightVertex.x, rightVertex.y, color));
    }

    protected Vector2f a(Vector2f origin, Vector2f point, float angleDegrees) {
        double angleRadians = Math.toRadians(angleDegrees);
        float cos = (float)Math.cos(angleRadians);
        float sin = (float)Math.sin(angleRadians);
        return new Vector2f(origin.x + (point.x - origin.x) * cos - (point.y - origin.y) * sin, origin.y + (point.x - origin.x) * sin + (point.y - origin.y) * cos);
    }

    public void jy() {
        boolean visible = this.qL() && this.Bh();
        if (visible != this.TV) {
            this.TR.cw(this.TV ? 1.0F : 0.0F);
            this.TV = visible;
        }

        this.TR.a(0.0F, 1.0F, this.TV);
        this.height(this.TW * this.TR.EE());
    }

    protected <T> T c(Object value) {
        try {
            return (T)value;
        } catch (ClassCastException exception) {
            return null;
        }
    }

    public float Bg() {
        return this.TR.EE();
    }

    public abstract boolean qL();

    public abstract MoonClass_yk AU();

    protected boolean Bh() {
        return this.TU.AF();
    }
}
