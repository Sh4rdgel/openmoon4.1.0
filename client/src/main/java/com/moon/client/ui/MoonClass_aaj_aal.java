package com.moon.client.ui;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.command.KeyboardEnum_br;
import com.moon.client.module.Module;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sx;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

public class MoonClass_aaj_aal extends MoonClass_aaj implements MoonClass_aak {
    public static final float Si = 23.0F;
    private static final float Sj = 8.25F;
    private static final float Sk = 5.75F;
    private static final long Sl = 450L;
    @Getter
    private final MoonClass_adc Sm = new MoonClass_adc(200L, Easing.EASE_IN_OUT_CUBIC);
    @Getter
    private final MoonClass_adc Sn = new MoonClass_adc(150L, Easing.EASE_IN_SINE_OUT);
    @Getter
    private final MoonClass_ada So = new MoonClass_ada();
    @Getter
    private final List<MoonClass_aaj_aas> Sp = new ArrayList<>();
    @Getter
    private final MoonClass_abu Sq;
    @Getter
    private final Module Sr;
    @Getter
    private boolean Ss;
    private boolean St;
    @Getter
    private boolean An;
    @Getter
    private boolean Su;
    @Getter
    private MoonClass_abx_abz Sv;
    @Getter
    private long Sw;
    @Getter
    private boolean Sx;
    @Getter
    private boolean Sy;

    public MoonClass_aaj_aal(MoonClass_abu categoryPanel, Module module, float x, float y, float width, float height) {
        super(x, y, width, height);
        this.Sq = categoryPanel;
        this.Sr = module;
        this.Sm.EH();
        this.Sn.EH();
    }

    @Override
    public void init() {
        float settingY = this.y() + 23.0F;

        for (MoonClass_yk setting : this.getSr().getSettings()) {
            if (!setting.OS()) {
                MoonClass_aaj_aas component = MoonClass_aat.a(this, setting, this.x(), settingY, this.width());
                if (component != null) {
                    this.Sp.add(component);
                    settingY += component.TW();
                }
            }
        }

        this.Sv = new MoonClass_abx_abz(this);
        this.Sm.EH();
        super.init();
    }

    @Override
    public void t(int mouseX, int mouseY) {
        if (!this.Sy) {
            float toggleAnim = this.Sm.EE();
            String moduleName = this.Sr.ed();
            MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
            MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
            font.c(textRenderer, moduleName, 8.25F, this.bD(toggleAnim), MoonClass_aah.a(font, 8.25F, this.y() + 11.5F), MoonClass_aai.a(-16777216, toggleAnim * 0.5F));
            textRenderer.render();
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            float screenHeight = scaledResolution.getScaledHeight();

            for (MoonClass_aaj_aas component : this.Sp) {
                if (component.Bg() > 0.0F || component.qL() && component.Bg() > 0.0F) {
                    float guiScale = MoonClass_aag.RF;
                    float translateY = component.y() / screenHeight * (guiScale - component.Bg() * guiScale);
                    if (!this.AE()) {
                        MoonClass_qd.X(component.Bg());
                        MoonClass_qd.sI();
                        MoonClass_qd.e(guiScale, component.Bg() * guiScale, 1.0F);
                        MoonClass_qd.f(0.0F, translateY, 0.0F);
                    }

                    component.t(mouseX, mouseY);
                    if (!this.AE()) {
                        MoonClass_qd.sL();
                        MoonClass_qd.sI();
                        MoonClass_qd.e(guiScale, guiScale, 1.0F);
                        MoonClass_qd.sJ();
                    }
                }
            }

            super.t(mouseX, mouseY);
        }
    }

    @Override
    public void u(int mouseX, int mouseY) {
        if (this.Sy) {
            this.height(0.0F);
        } else {
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            float screenHeight = scaledResolution.getScaledHeight();
            this.AI();

            for (MoonClass_aaj_aas component : this.Sp) {
                if (component.Bg() > 0.0F || component.qL() && component.Bg() > 0.0F) {
                    float guiScale = MoonClass_aag.RF;
                    float translateY = component.y() / screenHeight * (guiScale - component.Bg() * guiScale);
                    if (!this.AE()) {
                        MoonClass_qd.X(component.Bg());
                        MoonClass_qd.sI();
                        MoonClass_qd.e(guiScale, component.Bg() * guiScale, 1.0F);
                        MoonClass_qd.f(0.0F, translateY, 0.0F);
                    }

                    component.u(mouseX, mouseY);
                    if (!this.AE()) {
                        MoonClass_qd.sL();
                        MoonClass_qd.sI();
                        MoonClass_qd.e(guiScale, guiScale, 1.0F);
                        MoonClass_qd.sJ();
                    }
                }

                component.jy();
            }

            this.height(23.0F + this.AH());
            super.u(mouseX, mouseY);
        }
    }

    @Override
    public void v(int mouseX, int mouseY) {
        if (this.Sy) {
            this.Su = false;
            this.Sw = 0L;
        } else {
            String moduleName = this.Sr.ed();
            MoonClass_un mediumFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
            MoonClass_un semiBoldFont = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
            float toggleAnim = this.Sm.EE();
            int accentColor = this.bk();
            MoonClass_qg rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
            MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
            MoonClass_qg titleTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(mediumFont).tm();
            MoonClass_qg bindTextRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(semiBoldFont).tm();
            boolean hovered = this.a(mouseX, mouseY, this.x(), this.y(), this.width(), 23.0F) && this.Sq.J(mouseX, mouseY);
            this.So.d(!hovered && !this.Sx ? 0.0F : 1.0F, 0.35F);
            float hoverAnim = this.So.getAaj();
            if (this.height() > 23.5F) {
                rectRenderer.a(MoonClass_sjImpl_sp.b(this.x(), this.y() + 23.0F, this.width(), this.height() - 23.0F, 704643072));
            }

            if (toggleAnim > 0.01F) {
                MoonClass_qg gradientRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.GRADIENT).tm();
                gradientRenderer.a(
                    MoonClass_sjImpl_sn.a(
                        this.x(), this.y(), this.width(), 23.0F, MoonClass_aai.a(accentColor, 0.42F * toggleAnim), MoonClass_aai.a(accentColor, 0.08F * toggleAnim), false
                    )
                );
                rectRenderer.render();
                rectRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
                gradientRenderer.render();
            }

            rectRenderer.a(MoonClass_sjImpl_sp.b(this.x(), this.y(), this.width(), 23.0F, MoonClass_aai.a(-1, 0.06F * hoverAnim)));
            int titleColor = MoonClass_aai.d(-6052957, -1, Math.max(toggleAnim, hoverAnim * 0.6F));
            mediumFont.c(titleTextRenderer, moduleName, 8.25F, this.bD(toggleAnim), MoonClass_aah.a(mediumFont, 8.25F, this.y() + 11.5F), titleColor);
            long nowMillis = System.currentTimeMillis();
            if (!hovered || this.Sx) {
                this.Sw = 0L;
            } else if (this.Sw == 0L) {
                this.Sw = nowMillis;
            }

            this.Su = this.Sw != 0L && nowMillis - this.Sw >= 450L;
            if (this.Su) {
                this.QY().qn().Rd(new MoonClass_aby(this.Sv, mouseX, mouseY));
            }

            boolean hasVisibleSettings = this.Sp.stream().anyMatch(MoonClass_aaj_aas::qL);
            float rightPadding = hasVisibleSettings ? 19.0F : 8.0F;
            String bindText = this.Sx ? "Press a key..." : this.AG();
            if (!bindText.isEmpty()) {
                float bindTextWidth = semiBoldFont.a(bindText, 5.75F);
                float badgeHeight = 11.0F;
                float badgeWidth = bindTextWidth + 8.0F;
                float badgeX = this.x() + this.width() - rightPadding - badgeWidth;
                float badgeY = this.y() + 11.5F - badgeHeight / 2.0F;
                int badgeColor = this.Sx ? MoonClass_aai.a(accentColor, 0.35F + 0.15F * (float)Math.sin(nowMillis / 150.0)) : 1073741824;
                roundedRenderer.a(MoonClass_sjImpl_sq.a(badgeX, badgeY, badgeWidth, badgeHeight, 3.0F, badgeColor));
                semiBoldFont.c(bindTextRenderer, bindText, 5.75F, badgeX + 4.0F, MoonClass_aah.a(semiBoldFont, 5.75F, badgeY + badgeHeight / 2.0F), this.Sx ? -1 : MoonClass_aai.a(-2039584, 0.85F));
            }

            rectRenderer.render();
            roundedRenderer.render();
            titleTextRenderer.render();
            bindTextRenderer.render();
            if (hasVisibleSettings) {
                float arrowSize = 5.0F;
                float arrowAngle = -90.0F * this.Sn.EE();
                MoonClass_qg triangleRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
                Vector2f arrowCenter = new Vector2f(this.x() + this.width() - 10.5F, this.y() + 11.5F);
                Vector2f bottomRightVertex = new Vector2f(arrowCenter.x + arrowSize / 2.0F, arrowCenter.y + arrowSize / 2.0F);
                Vector2f bottomLeftVertex = new Vector2f(arrowCenter.x - arrowSize / 2.0F, arrowCenter.y + arrowSize / 2.0F);
                Vector2f topVertex = new Vector2f(arrowCenter.x, arrowCenter.y - arrowSize / 2.0F);
                Vector2f rotatedTop = this.a(arrowCenter, topVertex, 180.0F + arrowAngle);
                Vector2f rotatedLeft = this.a(arrowCenter, bottomLeftVertex, 180.0F + arrowAngle);
                Vector2f rotatedRight = this.a(arrowCenter, bottomRightVertex, 180.0F + arrowAngle);
                float arrowAlpha = 0.35F + 0.65F * Math.max(Math.max(hoverAnim, this.Sn.EE()), toggleAnim);
                triangleRenderer.a(MoonClass_sjImpl_sx.b(rotatedTop.x, rotatedTop.y, rotatedLeft.x, rotatedLeft.y, rotatedRight.x, rotatedRight.y, MoonClass_aai.a(-1, arrowAlpha)));
                GL11.glEnable(2881);
                triangleRenderer.render();
                GL11.glDisable(2881);
            }

            if (this.Sr.cT() != this.Ss) {
                this.Sm.cw(this.Ss ? 1.0F : 0.0F);
                this.Ss = this.Sr.cT();
            }

            this.Sm.a(0.0F, 1.0F, this.Ss);
            ScaledResolution scaledResolution = MoonClass_acv.getAaf();
            float screenHeight = scaledResolution.getScaledHeight();
            this.AI();

            for (MoonClass_aaj_aas component : this.Sp) {
                if (component.Bg() > 0.0F || component.qL() && component.Bg() > 0.0F) {
                    float guiScale = MoonClass_aag.RF;
                    float translateY = component.y() / screenHeight * (guiScale - component.Bg() * guiScale);
                    if (!this.AE()) {
                        MoonClass_qd.X(component.Bg());
                        MoonClass_qd.sI();
                        MoonClass_qd.e(guiScale, component.Bg() * guiScale, 1.0F);
                        MoonClass_qd.f(0.0F, translateY, 0.0F);
                    }

                    component.v(mouseX, mouseY);
                    if (!this.AE()) {
                        MoonClass_qd.sL();
                        MoonClass_qd.sI();
                        MoonClass_qd.e(guiScale, guiScale, 1.0F);
                        MoonClass_qd.sJ();
                    }
                }
            }

            if (this.An != (this.St && hasVisibleSettings)) {
                this.Sn.cw(this.St && hasVisibleSettings ? 1.0F : 0.0F);
                this.An = this.St && hasVisibleSettings;
            }

            this.Sn.a(0.0F, 1.0F, this.St && hasVisibleSettings);
            super.v(mouseX, mouseY);
        }
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        if (!this.Sy) {
            boolean hovered = this.a(mouseX, mouseY, this.x(), this.y(), this.width(), 23.0F);
            if (this.Sx) {
                this.Sx = false;
                if (mouseButton >= 3) {
                    this.Sr.key(mouseButton);
                    this.Sr.ei(KeyboardEnum_br.MOUSE);
                    return;
                }

                if (hovered) {
                    return;
                }
            }

            if (hovered) {
                switch (mouseButton) {
                    case 0:
                        if (this.Sr.getClass() != ClickGUIModule.class) {
                            this.Sr.dX();
                        }
                        break;
                    case 1:
                        this.St = !this.St;
                        break;
                    case 2:
                        this.Sx = true;
                }
            }

            if (this.St) {
                for (MoonClass_aaj_aas component : this.Sp) {
                    if (component.qL()) {
                        component.b(mouseX, mouseY, mouseButton);
                    }
                }
            }

            super.b(mouseX, mouseY, mouseButton);
        }
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        if (this.St) {
            for (MoonClass_aaj_aas component : this.Sp) {
                if (component.qL()) {
                    component.l(mouseX, mouseY, mouseButton);
                }
            }
        }

        super.l(mouseX, mouseY, mouseButton);
    }

    @Override
    public void a(char typedChar, int keyCode) {
        if (this.Sx) {
            this.Sx = false;
            if (keyCode == 211 || keyCode == 14) {
                this.Sr.key(Integer.MIN_VALUE);
                this.Sr.ei(KeyboardEnum_br.KEYBOARD);
            } else if (keyCode > 0 && keyCode != 1) {
                this.Sr.key(keyCode);
                this.Sr.ei(KeyboardEnum_br.KEYBOARD);
            }
        } else {
            if (this.St) {
                for (MoonClass_aaj_aas component : this.Sp) {
                    if (component.qL()) {
                        component.a(typedChar, keyCode);
                    }
                }
            }

            super.a(typedChar, keyCode);
        }
    }

    @Override
    public boolean AD() {
        return this.Sx ? true : this.St && this.Sp.stream().anyMatch(component -> component.qL() && component.AD());
    }

    public boolean bP(String query) {
        boolean matches = query.isEmpty() || this.Sr.ed().toLowerCase().contains(query) || this.Sr.ec().toLowerCase().contains(query);
        this.Sy = !matches;
        if (this.Sy) {
            this.Sx = false;
            this.height(0.0F);
        }

        return matches;
    }

    @Override
    public boolean AF() {
        return this.St;
    }

    private String AG() {
        int keyCode = this.Sr.bO();
        if (keyCode == Integer.MIN_VALUE) {
            return "";
        }

        if (this.Sr.bP() == KeyboardEnum_br.MOUSE) {
            return "MB" + (keyCode + 1);
        }

        String keyName = Keyboard.getKeyName(keyCode);
        return keyName != null && !keyName.equals("NONE") ? keyName : "";
    }

    private float bD(float animProgress) {
        return this.x() + 8.0F;
    }

    private float AH() {
        float totalHeight = 0.0F;

        for (MoonClass_aaj_aas component : this.Sp) {
            totalHeight += component.height();
        }

        return totalHeight + 5.0F * this.Sn.EE();
    }

    private void AI() {
        float currentY = this.y() + 23.0F;

        for (MoonClass_aaj_aas component : this.Sp) {
            component.x(this.x());
            component.y(currentY);
            currentY += component.height();
        }
    }

    private Vector2f a(Vector2f origin, Vector2f point, float angleDegrees) {
        double angleRadians = Math.toRadians(angleDegrees);
        float cos = (float)Math.cos(angleRadians);
        float sin = (float)Math.sin(angleRadians);
        return new Vector2f(origin.x + (point.x - origin.x) * cos - (point.y - origin.y) * sin, origin.y + (point.x - origin.x) * sin + (point.y - origin.y) * cos);
    }
}
