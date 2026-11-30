package com.moon.client.ui;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vk;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acx;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import org.lwjgl.input.Mouse;

public abstract class MoonClass_abv extends MoonClass_abw {
    public static final float XF = 28.0F;
    public static final float XG = 4.0F;
    public static final float XH = 32.0F;
    protected static final float XI = 13.0F;
    private static final float XJ = 8.0F;
    protected static final int XK = -1073741824;
    private static final float XL = 550.0F;
    private static final float XM = 8.0F;
    private static final float XN = 23.0F;
    private static final long XO = 700L;
    private static final long XP = 450L;
    private static final long XQ = 600L;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada XR = new MoonClass_ada();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada XS = new MoonClass_ada();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada XT = new MoonClass_ada();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ada XU = new MoonClass_ada();
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_adc XV = new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC);
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_abc XW = new MoonClass_abc();
    @Accessors(fluent = true)
    @Getter
    private int XX;
    @Accessors(fluent = true)
    @Getter
    private boolean XY;
    @Accessors(fluent = true)
    @Getter
    private boolean dragging;
    @Accessors(fluent = true)
    @Getter
    private float Ya;
    @Accessors(fluent = true)
    @Getter
    private float Yb;
    @Accessors(fluent = true)
    @Getter
    private float Yc;
    @Accessors(fluent = true)
    @Getter
    private float Yd;
    @Accessors(fluent = true)
    @Getter
    private long Ye;
    @Accessors(fluent = true)
    @Getter
    private long Yf;
    @Accessors(fluent = true)
    @Getter
    private boolean Yg;
    @Accessors(fluent = true)
    @Getter
    private boolean Yh;
    @Accessors(fluent = true)
    @Getter
    private float Yi;
    @Accessors(fluent = true)
    @Getter
    private float Yj;
    @Accessors(fluent = true)
    @Getter
    private float Yk;
    @Accessors(fluent = true)
    @Getter
    private float Yl;
    @Accessors(fluent = true)
    @Getter
    private int Ym = -1073741824;
    @Accessors(fluent = true)
    @Getter
    private int Yn = -1073741824;
    @Accessors(fluent = true)
    @Getter
    private long Yo;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float Yp = -1.0F;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean Yq;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean Yr;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_abx Ys = new MoonClass_abx(null) {
        @Override
        protected String Aw() {
            return MoonClass_abv.this.CV();
        }

        @Override
        public boolean Ax() {
            return MoonClass_abv.this.Yg;
        }
    };

    protected MoonClass_abv(float x, float y, float width, float height) {
        super(x, y, width, height);
        this.XV.EH();
    }

    protected abstract String icon();

    protected abstract String title();

    protected abstract float BX();

    protected abstract void bL(float contentY);

    protected abstract void y(int mouseX, int mouseY);

    protected MoonClass_abv.IconData_a BH() {
        return null;
    }

    protected boolean Cf() {
        return false;
    }

    protected String Cg() {
        return null;
    }

    protected String Ch() {
        return null;
    }

    protected String BC() {
        return null;
    }

    protected int CL() {
        return -870704614;
    }

    protected int CM() {
        return -12763843;
    }

    protected float CN() {
        return 0.25F;
    }

    protected int aM(int color) {
        return color;
    }

    protected int bY(float expandProgress) {
        return MoonClass_aai.a(419430399, 0.09411765F * expandProgress);
    }

    protected void z(int mouseX, int mouseY) {
    }

    protected void B(int mouseX, int mouseY) {
    }

    protected void n(int mouseX, int mouseY, int mouseButton) {
    }

    protected void o(int mouseX, int mouseY, int mouseButton) {
    }

    protected void d(char typedChar, int keyCode) {
    }

    protected boolean BY() {
        return false;
    }

    @Override
    public void ao(boolean shadow) {
        MoonClass_qg batch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        batch.a(MoonClass_sjImpl_sq.a(this.x(), this.y(), this.width(), this.height(), 13.0F, shadow ? -872415232 : -1));
        batch.render();
    }

    @Override
    public void AC() {
        if (this.Yw() != this.x() || this.Yx() != this.y() || this.Yy() != this.width() || this.Yz() != this.height()) {
            this.bg().getVR().ua(true);
            this.bg().getVS().pJ();
            this.Yw(this.x());
            this.Yx(this.y());
            this.Yy(this.width());
            this.Yz(this.height());
        }

        super.AC();
    }

    @Override
    public void t(int mouseX, int mouseY) {
        if (this.CR() >= 1.0F) {
            this.CX();
            this.bL(this.CU());
            this.z(this.Ym, this.Yn);
            MoonClass_acx.Ev();
        }

        super.t(mouseX, mouseY);
    }

    @Override
    public void u(int mouseX, int mouseY) {
        if (this.CR() >= 1.0F) {
            this.CX();
            this.bL(this.CU());
            this.B(this.Ym, this.Yn);
            MoonClass_acx.Ev();
        }

        this.CT();
        super.u(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        if (this.dragging) {
            float dragX = mouseX - this.Ya;
            float dragY = mouseY - this.Yb;
            if (!this.YB() && (Math.abs(dragX - this.Yc) > 2.0F || Math.abs(dragY - this.Yd) > 2.0F)) {
                this.YB(true);
            }

            if (this.YB()) {
                this.x(dragX);
                this.y(dragY);
            }
        }

        this.CW();
        float contentHeight = this.BX();
        float viewportHeight = this.CR();
        boolean scrollable = !this.XY && contentHeight > viewportHeight + 0.5F;
        float maxScroll = Math.max(0.0F, contentHeight - viewportHeight);
        this.XX = scrollable ? (int)Math.max(0.0F, Math.min(this.XX, maxScroll)) : 0;
        this.XR.d(this.XX, 0.4F);
        if (this.XR.getAaj() > this.XX) {
            this.XR.bK(Math.max(0.0F, Math.min(this.XR.getAaj(), maxScroll)));
        }

        boolean bodyHovered = this.J(mouseX, mouseY);
        boolean draggingContent = this.Yq && this.Yr;
        boolean passMouseToContent = bodyHovered ? !Mouse.isButtonDown(0) || draggingContent : draggingContent;
        this.Ym = passMouseToContent ? mouseX : -1073741824;
        this.Yn = passMouseToContent ? mouseY : -1073741824;
        this.K(mouseX, mouseY);
        if (this.CR() >= 1.0F) {
            this.CX();
            this.bL(this.CU());
            this.y(this.Ym, this.Yn);
            MoonClass_acx.Ev();
        }

        long flashElapsed = System.currentTimeMillis() - this.Yo;
        float flashStrength = flashElapsed < 600L ? 1.0F - (float)flashElapsed / 600.0F * ((float)flashElapsed / 600.0F) : 0.0F;
        int outlineColor = this.dragging ? MoonClass_aai.a(-1, 0.35F) : this.CM();
        if (flashStrength > 0.0F) {
            outlineColor = MoonClass_aai.d(outlineColor, this.bk() | 0xFF000000, flashStrength);
        }

        MoonClass_qg outlineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        outlineBatch.a(MoonClass_sjImpl_so.a(this.x() - 0.5F, this.y() - 0.5F, this.width() + 1.0F, this.height() + 1.0F, 13.0F, this.CN() + 0.5F * flashStrength, outlineColor));
        outlineBatch.render();
        this.XS.d(scrollable ? (bodyHovered ? 1.0F : 0.45F) : 0.0F, 0.3F);
        if (this.XS.getAaj() > 0.01F && maxScroll > 0.0F) {
            float trackY = this.y() + 32.0F + 1.0F;
            float trackHeight = viewportHeight - 1.0F - 8.0F;
            if (trackHeight > 10.0F) {
                float thumbHeight = Math.min(trackHeight, Math.max(14.0F, trackHeight * (viewportHeight / contentHeight)));
                float scrollRatio = Math.max(0.0F, Math.min(1.0F, this.XR.getAaj() / maxScroll));
                float thumbY = trackY + (trackHeight - thumbHeight) * scrollRatio;
                MoonClass_qg scrollbarBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
                scrollbarBatch.a(MoonClass_sjImpl_sq.a(this.x() + this.width() - 4.0F, thumbY, 2.0F, thumbHeight, 1.0F, MoonClass_aai.a(-1, 0.35F * this.XS.getAaj())));
                this.CX();
                scrollbarBatch.render();
                MoonClass_acx.Ev();
            }
        }

        this.XV.a(0.0F, 1.0F, this.XY);
        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        boolean headerClicked = this.a(mouseX, mouseY, this.x(), this.y(), this.width(), 28.0F);
        if (headerClicked) {
            MoonClass_abv.IconData_a badgeData = this.BH();
            boolean badgeClicked = badgeData != null && badgeData.interactive() && this.a(mouseX, mouseY, this.Yi, this.Yj, this.Yk, this.Yl);
            if (mouseButton == 0 && badgeClicked && this.Cf()) {
                this.Yf = 0L;
            } else if (mouseButton == 0) {
                this.dragging = true;
                this.Ya = mouseX - this.x();
                this.Yb = mouseY - this.y();
                this.Yc = this.x();
                this.Yd = this.y();
            } else if (mouseButton == 1) {
                this.ap(!this.XY);
            }
        }

        boolean bodyClicked = !this.XY && this.a(mouseX, mouseY, this.x(), this.y() + 32.0F, this.width(), this.CR());
        if (mouseButton == 0) {
            this.Yr = bodyClicked;
        }

        this.n(bodyClicked ? mouseX : -1073741824, bodyClicked ? mouseY : -1073741824, mouseButton);
        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        this.dragging = false;
        this.o(mouseX, mouseY, mouseButton);
        super.l(mouseX, mouseY, mouseButton);
    }

    @Override
    public void a(char typedChar, int keyCode) {
        this.d(typedChar, keyCode);
        super.a(typedChar, keyCode);
    }

    @Override
    public boolean AD() {
        return this.BY();
    }

    public void ap(boolean collapsed) {
        if (this.XY != collapsed) {
            this.XY = collapsed;
            this.XV.cw(collapsed ? 0.0F : 1.0F);
            if (this.XW.sZ() <= 0.01F) {
                this.XV.cx(collapsed ? 1.0F : 0.0F);
                this.XV.EH();
            }
        }
    }

    public void aN(int scrollDelta) {
        if (scrollDelta != 0 && !this.XY && !(this.BX() <= this.CR() + 0.5F)) {
            this.XX += scrollDelta > 0 ? -23 : 23;
        }
    }

    public void CO() {
        this.XX = 0;
        this.XR.bK(0.0F);
    }

    protected void r(float minY, float maxY) {
        float viewportHeight = this.CR();
        if (minY < this.XX) {
            this.XX = (int)Math.max(0.0F, minY);
        } else if (maxY > this.XX + viewportHeight) {
            this.XX = (int)Math.ceil(maxY - viewportHeight);
        }
    }

    protected void bZ(float delta) {
        this.XX = (int)Math.max(0.0F, this.XX + delta);
        this.XR.bK(Math.max(0.0F, this.XR.getAaj() + delta));
    }

    public void CP() {
        this.Yo = System.currentTimeMillis();
    }

    public void CQ() {
        this.dragging = false;
    }

    public boolean J(int mouseX, int mouseY) {
        return this.YC() && !this.XY && this.a(mouseX, mouseY, this.x(), this.y() + 32.0F, this.width(), this.CR());
    }

    public float CR() {
        return Math.max(0.0F, this.height() - 32.0F);
    }

    public float CS() {
        return 28.0F + Math.min(522.0F, this.BX() + 4.0F) * (1.0F - this.XV.EE());
    }

    public void CT() {
        if (this.Yp > 0.0F) {
            this.height(Math.max(28.0F, Math.min(this.Yp, this.CS())));
        } else {
            float maxAllowedHeight = Math.max(MoonClass_aag.AA() - this.y() - 8.0F, 150.0F);
            float targetHeight = Math.min(maxAllowedHeight, Math.min(550.0F, this.BX() + 28.0F + 4.0F));
            float bodyTargetHeight = Math.max(0.0F, targetHeight - 28.0F);
            this.height(28.0F + bodyTargetHeight * (1.0F - this.XV.EE()));
        }
    }

    protected float CU() {
        return this.y() + 32.0F - this.XR.getAaj();
    }

    protected int bk() {
        return MoonClass_zc.zm().getAccent().value();
    }

    protected void a(MoonClass_abx tooltip, int mouseX, int mouseY) {
        ClickGUIModule clickGui = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        if (clickGui.qn() != null) {
            clickGui.qn().Rd(new MoonClass_aby(tooltip, mouseX, mouseY));
        }
    }

    protected void a(String title, final String description, int mouseX, int mouseY) {
        this.a(new MoonClass_abx(title) {
            @Override
            protected String Aw() {
                return description;
            }

            @Override
            public boolean Ax() {
                return true;
            }
        }, mouseX, mouseY);
    }

    private void K(int mouseX, int mouseY) {
        MoonClass_un semiBoldFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_un iconFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.MATERIAL_ICONS);
        MoonClass_qg roundedBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg titleTextBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(semiBoldFont).tm();
        MoonClass_qg badgeTextBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        MoonClass_qg iconTextBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(iconFont).tm();
        boolean headerHovered = this.YC() && this.a(mouseX, mouseY, this.x(), this.y(), this.width(), 28.0F);
        this.XT.d(!headerHovered && !this.dragging ? 0.0F : 1.0F, 0.35F);
        float expandProgress = 1.0F - this.XV.EE();
        roundedBatch.a(MoonClass_sjImpl_sq.a(this.x(), this.y(), this.width(), this.height(), 13.0F, this.CL()));
        MoonClass_sjImpl_sq headerOverlay = MoonClass_sjImpl_sq.a(this.x(), this.y(), this.width(), 28.0F, 13.0F, MoonClass_aai.a(-1, 0.04F * this.XT.getAaj()));
        if (expandProgress > 0.05F) {
            headerOverlay.Fp(false);
            headerOverlay.Fq(false);
        }

        roundedBatch.a(headerOverlay);
        int headerTextColor = MoonClass_aai.d(-570425345, -1, this.XT.getAaj());
        float headerCenterY = this.y() + 14.0F;
        String headerIcon = this.icon();
        iconFont.c(iconTextBatch, headerIcon, 12.0F, this.x() + 10.0F, MoonClass_aah.a(iconFont, headerIcon, 12.0F, headerCenterY), this.aM(headerTextColor));
        semiBoldFont.c(titleTextBatch, this.title(), 12.0F, this.x() + 10.0F + iconFont.a(headerIcon, 12.0F) + 6.0F, MoonClass_aah.a(semiBoldFont, 12.0F, headerCenterY), headerTextColor);
        MoonClass_abv.IconData_a badgeData = this.BH();
        this.Yh = false;
        if (badgeData != null) {
            float badgeTextSize = 6.5F;
            float badgeIconWidth = badgeData.icon() == null ? 0.0F : iconFont.a(badgeData.icon(), 7.5F) + 2.0F;
            this.Yl = 12.0F;
            this.Yk = badgeIconWidth + mediumFont.a(badgeData.text(), badgeTextSize) + 8.0F;
            this.Yi = this.x() + this.width() - 9.0F - this.Yk;
            this.Yj = headerCenterY - this.Yl / 2.0F;
            this.Yh = badgeData.interactive() && headerHovered && !this.dragging && this.a(mouseX, mouseY, this.Yi, this.Yj, this.Yk, this.Yl);
            this.XU.d(this.Yh ? 1.0F : 0.0F, 0.35F);
            float badgeHover = badgeData.interactive() ? this.XU.getAaj() : 0.0F;
            roundedBatch.a(
                MoonClass_sjImpl_sq.a(
                    this.Yi, this.Yj, this.Yk, this.Yl, 4.0F, MoonClass_aai.d(badgeData.background(), MoonClass_aai.d(badgeData.background(), -1, 0.12F), badgeHover)
                )
            );
            int badgeTextColor = MoonClass_aai.d(badgeData.foreground(), -1, badgeHover);
            if (badgeData.icon() != null) {
                iconFont.c(iconTextBatch, badgeData.icon(), 7.5F, this.Yi + 4.0F, MoonClass_aah.a(iconFont, badgeData.icon(), 7.5F, headerCenterY), badgeTextColor);
            }

            mediumFont.c(badgeTextBatch, badgeData.text(), badgeTextSize, this.Yi + 4.0F + badgeIconWidth, MoonClass_aah.a(mediumFont, badgeTextSize, headerCenterY), badgeTextColor);
        }

        if (expandProgress > 0.01F) {
            rectBatch.a(MoonClass_sjImpl_sp.b(this.x() + 8.0F, this.y() + 28.0F - 0.5F, this.width() - 16.0F, 0.5F, this.bY(expandProgress)));
        }

        roundedBatch.render();
        rectBatch.render();
        iconTextBatch.render();
        titleTextBatch.render();
        badgeTextBatch.render();
        long now = System.currentTimeMillis();
        if (this.Yh) {
            if (this.Yf == 0L) {
                this.Yf = now;
            }
        } else {
            this.Yf = 0L;
        }

        if (!headerHovered || this.dragging || this.Yh) {
            this.Ye = 0L;
        } else if (this.Ye == 0L) {
            this.Ye = now;
        }

        this.Yg = this.Ye != 0L && now - this.Ye > 700L;
        if (this.Yf != 0L && now - this.Yf > 450L && this.Cg() != null) {
            this.a(this.Cg(), this.Ch(), mouseX, mouseY);
        } else if (this.Yg) {
            String customTooltipTitle = this.BC();
            if (customTooltipTitle == null) {
                this.a(this.Ys, mouseX, mouseY);
            } else {
                this.a(customTooltipTitle, this.CV(), mouseX, mouseY);
            }
        }
    }

    private String CV() {
        return "Drag to move   |   Right-click to " + (this.XY ? "expand" : "collapse");
    }

    private void CW() {
        float screenWidth = MoonClass_aag.Az();
        float screenHeight = MoonClass_aag.AA();
        this.x(Math.max(-this.width() + 40.0F, Math.min(this.x(), screenWidth - 40.0F)));
        this.y(Math.max(0.0F, Math.min(this.y(), screenHeight - 28.0F)));
    }

    private void CX() {
        float prevAlpha = MoonClass_qd.getAlpha();
        MoonClass_qd.X(1.0F);
        MoonClass_acx.aB(false);
        MoonClass_qg maskBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_sjImpl_sq maskRect = MoonClass_sjImpl_sq.a(this.x() + 0.5F, this.y() + 32.0F, this.width() - 1.0F, this.height() - 32.0F - 0.5F, 13.0F, -1);
        maskRect.Fn(false);
        maskRect.Fo(false);
        maskRect.Fr(false);
        maskBatch.a(maskRect);
        MoonClass_vk.a(maskBatch::render);
        MoonClass_acx.aC(true);
        MoonClass_qd.X(prevAlpha);
    }

    public record IconData_a(String icon, String text, int background, int foreground, boolean interactive) {
    }
}
