package com.moon.client.ui;
import lombok.Getter;

import com.google.gson.JsonObject;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.target.MoonClass_yl_zi;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

public class MoonClass_abf_abj extends MoonClass_abf implements MoonClass_aak {
    private static final float Wa = -2.0F;
    private static final float Wb = 8.5F;
    private static final float Wc = 16.0F;
    private static final float Wd = 6.0F;
    private static final float We = 7.5F;
    private static final float Wf = 17.0F;
    private static final float Wg = 21.5F;
    private static final long Wh = 3000L;
    private static final long Wi = 250L;
    @Getter
    private final MoonClass_yl_zi Wj;
    private final List<MoonClass_abf_abj.Inner_a> Wk = new ArrayList<>();
    private final List<MoonClass_abf_abj.TypeData_b> Wl = new ArrayList<>();
    private float VM;
    private long Wm;
    private int Wn;
    private long Wo;

    public MoonClass_abf_abj(MoonClass_abb parent, MoonClass_yl_zi target) {
        super(parent, target.displayName(), target.icon(), target.description());
        this.Wj = target;
        MoonClass_abf_abj.Inner_a previousEntry = null;

        for (MoonClass_yk setting : target.getSettings()) {
            if (!setting.OS()) {
                MoonClass_aaj_aas component = MoonClass_aat.a(this, setting, 0.0F, 0.0F, 140.0F);
                if (component != null) {
                    String groupLabel = target.a(setting);
                    String effectiveGroup = groupLabel != null ? groupLabel : (previousEntry != null ? previousEntry.Wr : null);
                    MoonClass_abf_abj.Inner_a entry = new MoonClass_abf_abj.Inner_a(component, groupLabel, effectiveGroup);
                    this.Wk.add(entry);
                    previousEntry = entry;
                }
            }
        }

        this.bM(0.0F);
    }

    @Override
    public boolean AF() {
        return !this.XY();
    }

    @Override
    public TitleRecord_abd bR(String query) {
        if (this.Wj.displayName().toLowerCase(Locale.ROOT).contains(query)) {
            return new TitleRecord_abd(this.Wj.displayName(), this.Wj.icon(), this, false);
        }

        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            String settingName = entry.Wp.AU().displayName();
            if (entry.Wp.qL() && settingName != null && settingName.toLowerCase(Locale.ROOT).contains(query)) {
                return new TitleRecord_abd(this.Wj.displayName(), this.Wj.icon(), this, true);
            }
        }

        return null;
    }

    @Override
    public boolean BA() {
        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            if (entry.Ws && entry.Wp.qL()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void bQ(String query) {
        super.bQ(query);
        this.Ci();
    }

    @Override
    public void Bo() {
        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            entry.Wp.jy();
        }

        this.bM(this.CU());
        this.CT();
    }

    @Override
    protected MoonClass_abv.IconData_a BH() {
        long now = System.currentTimeMillis();
        boolean confirmingReset = now < this.Wm;
        if (now - this.Wo > 250L) {
            this.Wn = this.Cl();
            this.Wo = now;
        }

        if (confirmingReset) {
            return new MoonClass_abv.IconData_a("\ue042", "Reset?", MoonClass_aai.a(-1750963, 0.25F), -27246, true);
        } else {
            return this.Wn == 0 ? null : new MoonClass_abv.IconData_a("\ue042", String.valueOf(this.Wn), 486539263, -4934472, true);
        }
    }

    @Override
    protected boolean Cf() {
        long now = System.currentTimeMillis();
        if (now < this.Wm) {
            this.Wj.si();
            this.Wm = 0L;
            this.Wo = 0L;
        } else {
            this.Wm = now + 3000L;
        }

        return true;
    }

    @Override
    protected String Cg() {
        return System.currentTimeMillis() < this.Wm
            ? "Click again to restore every " + this.Wj.displayName().toLowerCase(Locale.ROOT) + " setting"
            : this.Wn + (this.Wn == 1 ? " setting changed" : " settings changed");
    }

    @Override
    protected String Ch() {
        return System.currentTimeMillis() < this.Wm ? null : "Click to restore defaults";
    }

    @Override
    protected float BX() {
        return this.VM;
    }

    @Override
    protected void bL(float startY) {
        this.bM(startY);
    }

    @Override
    protected void y(int mouseX, int mouseY) {
        this.Cj();
        this.g(component -> component.v(mouseX, mouseY));
        if (!this.BA()) {
            this.Ck();
        }
    }

    @Override
    protected void z(int mouseX, int mouseY) {
        this.g(component -> component.t(mouseX, mouseY));
    }

    @Override
    protected void B(int mouseX, int mouseY) {
        this.g(component -> component.u(mouseX, mouseY));

        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            entry.Wp.jy();
        }
    }

    @Override
    protected void n(int mouseX, int mouseY, int mouseButton) {
        ArrayList previouslyClosed = new ArrayList();

        for (MoonClass_abf_abj.Inner_a collectEntry : this.Wk) {
            if (collectEntry.Wp instanceof MoonClass_aap closedComponent && !closedComponent.AF()) {
                previouslyClosed.add(closedComponent);
            }
        }

        for (MoonClass_abf_abj.Inner_a clickEntry : this.Wk) {
            boolean interactive = clickEntry.Ws && clickEntry.Wp.qL();
            clickEntry.Wp.b(interactive ? mouseX : -1073741824, interactive ? mouseY : -1073741824, mouseButton);
        }

        MoonClass_aap newlyOpened = null;

        for (MoonClass_aap candidate : (Iterable<MoonClass_aap>)(Object)previouslyClosed) {
            if (candidate.AF()) {
                newlyOpened = candidate;
            }
        }

        if (newlyOpened != null) {
            for (MoonClass_abf_abj.Inner_a collapseEntry : this.Wk) {
                if (collapseEntry.Wp instanceof MoonClass_aap otherExpandable && otherExpandable != newlyOpened && otherExpandable.AF()) {
                    if (this.a(collapseEntry)) {
                        otherExpandable.AZ();
                    } else {
                        boolean aboveViewport = collapseEntry.Ws && otherExpandable.y() + otherExpandable.height() < this.y() + 32.0F;
                        float prevHeight = otherExpandable.height();
                        otherExpandable.AY();
                        if (aboveViewport) {
                            this.bZ(-(prevHeight - 22.0F * otherExpandable.Bg()));
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void o(int mouseX, int mouseY, int mouseButton) {
        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            entry.Wp.l(mouseX, mouseY, mouseButton);
        }
    }

    @Override
    protected void d(char typedChar, int keyCode) {
        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            if (entry.Ws && entry.Wp.qL()) {
                entry.Wp.a(typedChar, keyCode);
            }
        }
    }

    @Override
    protected boolean BY() {
        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            if (entry.Ws && entry.Wp.qL() && entry.Wp.AD()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void Bn() {
        super.Bn();
        this.Wm = 0L;
    }

    private void Ci() {
        String targetName = this.Wj.displayName().toLowerCase(Locale.ROOT);
        boolean matchesTarget = this.Va.isEmpty() || targetName.contains(this.Va);

        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            String settingName = entry.Wp.AU().displayName();
            entry.Ws = matchesTarget
                || entry.Wr != null && entry.Wr.toLowerCase(Locale.ROOT).contains(this.Va)
                || settingName != null && settingName.toLowerCase(Locale.ROOT).contains(this.Va);
        }
    }

    private void bM(float startY) {
        if (!this.Va.isEmpty() && !this.BA()) {
            this.Wl.clear();
            this.VM = 20.0F;
        } else {
            this.Wl.clear();
            float currentY = startY + -2.0F;
            boolean firstVisible = true;

            for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
                if (!entry.Ws) {
                    entry.Wp.x(this.x());
                    entry.Wp.width(140.0F);
                    entry.Wp.y(currentY);
                } else {
                    if (entry.Wq != null) {
                        boolean sameAsGroup = entry.Wq.equalsIgnoreCase(entry.Wp.AU().displayName());
                        if (firstVisible) {
                            if (!sameAsGroup) {
                                this.Wl.add(new MoonClass_abf_abj.TypeData_b(MoonClass_abf_abj.LabelType.LABEL, currentY, entry.Wq));
                                currentY += 16.0F;
                            }
                        } else if (sameAsGroup) {
                            this.Wl.add(new MoonClass_abf_abj.TypeData_b(MoonClass_abf_abj.LabelType.HAIRLINE, currentY + 6.0F, null));
                            currentY += 7.5F;
                        } else {
                            this.Wl.add(new MoonClass_abf_abj.TypeData_b(MoonClass_abf_abj.LabelType.HAIRLINE, currentY + 6.0F, null));
                            this.Wl.add(new MoonClass_abf_abj.TypeData_b(MoonClass_abf_abj.LabelType.LABEL, currentY + 7.5F, entry.Wq));
                            currentY += 23.5F;
                        }
                    }

                    firstVisible = false;
                    entry.Wp.x(this.x());
                    entry.Wp.width(140.0F);
                    entry.Wp.y(currentY);
                    currentY += entry.Wp.height();
                    String settingKey = entry.Wp.AU().OL();
                    if (this.Wj == MoonClass_zc.zm() && settingKey.equals("accent")) {
                        this.Wl.add(new MoonClass_abf_abj.TypeData_b(MoonClass_abf_abj.LabelType.ACCENT_PREVIEW, currentY, null));
                        currentY += 21.5F;
                    }
                }
            }

            currentY += 8.5F;
            this.VM = currentY - startY;
        }
    }

    private void Cj() {
        MoonClass_un semiBoldFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
        MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        MoonClass_qg gradientRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.GRADIENT).tm();
        MoonClass_qg buttonRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg capRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg labelTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(semiBoldFont).tm();
        MoonClass_qg previewTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
        int accentColor = this.bk();

        for (MoonClass_abf_abj.TypeData_b decoration : this.Wl) {
            switch (decoration.type) {
                case LABEL:
                    MoonClass_abe.c(semiBoldFont, labelTextRenderer, decoration.text.toUpperCase(Locale.ROOT), 6.5F, this.x() + 8.0F, decoration.y + 8.0F + 1.0F, -4934472);
                    break;
                case HAIRLINE:
                    rectRenderer.a(MoonClass_sjImpl_sp.b(this.x() + 8.0F, decoration.y, 124.0F, 0.5F, 419430399));
                    break;
                case ACCENT_PREVIEW:
                    float previewX = this.x() + 8.0F;
                    float previewY = decoration.y + 4.5F;
                    float previewWidth = 124.0F;
                    float textCenterY = previewY + 8.5F;
                    float capRadius = 6.0F;
                    int baseColor = -15066598;
                    int leftColor = MoonClass_aai.d(baseColor, accentColor | 0xFF000000, 0.42F);
                    int rightColor = MoonClass_aai.d(baseColor, accentColor | 0xFF000000, 0.08F);
                    MoonClass_sjImpl_sq leftCap = MoonClass_sjImpl_sq.a(previewX, previewY - 0.75F, capRadius * 2.0F + 0.5F, 18.5F, capRadius, leftColor);
                    leftCap.Fo(false);
                    leftCap.Fq(false);
                    MoonClass_sjImpl_sq rightCap = MoonClass_sjImpl_sq.a(
                        previewX + previewWidth - capRadius * 2.0F - 0.75F, previewY - 0.5F, capRadius * 2.0F + 0.5F, 18.5F, capRadius, rightColor
                    );
                    rightCap.Fn(false);
                    rightCap.Fp(false);
                    capRenderer.a(leftCap);
                    capRenderer.a(rightCap);
                    gradientRenderer.a(MoonClass_sjImpl_sn.a(previewX + capRadius, previewY, previewWidth - capRadius * 2.0F, 17.0F, leftColor, rightColor, false));
                    MoonClass_abe.c(mediumFont, previewTextRenderer, "Enabled module", 7.0F, previewX + 5.0F, textCenterY, -1);
                    float buttonWidth = mediumFont.a("Button", 6.5F) + 10.0F;
                    float buttonX = previewX + previewWidth - 4.0F - buttonWidth;
                    buttonRenderer.a(MoonClass_sjImpl_sq.a(buttonX, textCenterY - 5.5F, buttonWidth, 11.0F, 3.0F, accentColor | 0xFF000000));
                    MoonClass_abe.c(mediumFont, previewTextRenderer, "Button", 6.5F, buttonX + 5.0F, textCenterY, -1);
            }
        }

        rectRenderer.render();
        capRenderer.render();
        gradientRenderer.render();
        buttonRenderer.render();
        labelTextRenderer.render();
        previewTextRenderer.render();
    }

    private void Ck() {
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        String message = "No matches";
        MoonClass_abe.c(font, textRenderer, message, 7.0F, this.x() + 70.0F - font.a(message, 7.0F) / 2.0F, this.y() + 32.0F + 10.0F, -7566190);
        textRenderer.render();
    }

    private boolean a(MoonClass_abf_abj.Inner_a entry) {
        MoonClass_aaj_aas component = entry.Wp;
        return entry.Ws && component.Bg() > 0.0F && component.y() <= this.y() + this.height() && component.y() + component.height() >= this.y() + 32.0F && this.XW().sZ() > 0.01F;
    }

    private void g(Consumer<MoonClass_aaj_aas> drawer) {
        float scaledHeight = MoonClass_acv.getAaf().getScaledHeight();
        boolean skipTransform = MoonClass_aag.RE;
        float clipTop = this.y() + 32.0F;
        float clipBottom = this.y() + this.height();

        for (MoonClass_abf_abj.Inner_a entry : this.Wk) {
            MoonClass_aaj_aas component = entry.Wp;
            if (entry.Ws && !(component.Bg() <= 0.0F) && !(component.y() > clipBottom) && !(component.y() + component.height() < clipTop)) {
                float baseScale = MoonClass_aag.RF;
                float offsetY = component.y() / scaledHeight * (baseScale - component.Bg() * baseScale);
                if (!skipTransform) {
                    MoonClass_qd.X(component.Bg());
                    MoonClass_qd.sI();
                    MoonClass_qd.e(baseScale, component.Bg() * baseScale, 1.0F);
                    MoonClass_qd.f(0.0F, offsetY, 0.0F);
                }

                drawer.accept(component);
                if (!skipTransform) {
                    MoonClass_qd.sL();
                    MoonClass_qd.sI();
                    MoonClass_qd.e(baseScale, baseScale, 1.0F);
                    MoonClass_qd.sJ();
                }
            }
        }
    }

    private int Cl() {
        int changedCount = 0;

        for (MoonClass_yk setting : this.Wj.getSettings()) {
            JsonObject defaultJson = this.Wj.defaults().get(setting.OL());
            if (defaultJson != null && !defaultJson.equals(setting.yt())) {
                changedCount++;
            }
        }

        return changedCount;
    }

    private static final class Inner_a {
        private final MoonClass_aaj_aas Wp;
        private final String Wq;
        private final String Wr;
        private boolean Ws = true;

        private Inner_a(MoonClass_aaj_aas component, String groupLabel, String effectiveGroup) {
            this.Wp = component;
            this.Wq = groupLabel;
            this.Wr = effectiveGroup;
        }
    }

    private enum LabelType {
        LABEL,
        HAIRLINE,
        ACCENT_PREVIEW;
    }

    private record TypeData_b(MoonClass_abf_abj.LabelType type, float y, String text) {
    }
}
