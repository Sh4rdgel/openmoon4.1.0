package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.util.Easing;
import com.moon.client.util.MoonClass_acv;
import com.moon.client.util.MoonClass_adc;
import com.moon.client.via.MoonClass_qd;
import com.moon.client.via.MoonClass_qg;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;

public class MoonClass_aaj_aas_aav extends MoonClass_aaj_aas implements MoonClass_aak {
    private static final float Uc = 17.0F;
    private static final float Ud = 7.0F;
    private final MoonClass_adc Ue = new MoonClass_adc(150L, Easing.EASE_IN_OUT_CUBIC);
    private final List<MoonClass_aaj_aas> Uf = new ArrayList<>();
    private final MoonClass_yk_yu Ug;
    private boolean St;

    public MoonClass_aaj_aas_aav(MoonClass_aak parent, MoonClass_yk_yu setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.Ug = setting;
    }

    @Override
    public void init() {
        float currentY = this.y() + 4.5F + 17.0F;

        for (MoonClass_yk childSetting : this.Ug.value()) {
            if (!childSetting.OS() || childSetting.OT() == this.Ug) {
                MoonClass_aaj_aas component = MoonClass_aat.a(this, childSetting, this.x(), currentY, this.width());
                if (component != null) {
                    component.x(this.x() + 7.0F);
                    component.width(this.width() - 7.0F);
                    this.Uf.add(component);
                    currentY += component.TW();
                }
            }
        }

        super.init();
    }

    @Override
    public void t(int mouseX, int mouseY) {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float screenHeight = scaledResolution.getScaledHeight();

        for (MoonClass_aaj_aas child : this.Uf) {
            if (child.Bg() > 0.0F || child.qL() && child.Bg() > 0.0F) {
                float uiScale = MoonClass_aag.RF;
                float translateY = child.y() / screenHeight * (uiScale - child.Bg() * uiScale);
                if (!this.AE()) {
                    MoonClass_qd.X(child.Bg());
                    MoonClass_qd.sI();
                    MoonClass_qd.e(uiScale, child.Bg() * uiScale, 1.0F);
                    MoonClass_qd.f(0.0F, translateY, 0.0F);
                }

                child.t(mouseX, mouseY);
                if (!this.AE()) {
                    MoonClass_qd.sL();
                    MoonClass_qd.sI();
                    MoonClass_qd.e(uiScale, uiScale, 1.0F);
                    MoonClass_qd.sJ();
                }
            }
        }

        super.t(mouseX, mouseY);
    }

    @Override
    public void u(int mouseX, int mouseY) {
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float screenHeight = scaledResolution.getScaledHeight();
        this.AI();

        for (MoonClass_aaj_aas child : this.Uf) {
            if (child.Bg() > 0.0F || child.qL() && child.Bg() > 0.0F) {
                float uiScale = MoonClass_aag.RF;
                float translateY = child.y() / screenHeight * (uiScale - child.Bg() * uiScale);
                if (!this.AE()) {
                    MoonClass_qd.X(child.Bg());
                    MoonClass_qd.sI();
                    MoonClass_qd.e(uiScale, child.Bg() * uiScale, 1.0F);
                    MoonClass_qd.f(0.0F, translateY, 0.0F);
                }

                child.u(mouseX, mouseY);
                if (!this.AE()) {
                    MoonClass_qd.sL();
                    MoonClass_qd.sI();
                    MoonClass_qd.e(uiScale, uiScale, 1.0F);
                    MoonClass_qd.sJ();
                }
            }

            child.jy();
        }

        this.TW = 21.5F + this.AH();
        super.u(mouseX, mouseY);
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_SEMI_BOLD);
        MoonClass_qg rectBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg triangleBatch = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
        MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        float expandProgress = this.Ue.EE();
        float hoverProgress = this.b(mouseX, mouseY, x - 0.5F, y, width + 1.0F, 17.0F);
        this.a(rectBatch, x - 0.5F, y, width + 1.0F, 17.0F, expandProgress, hoverProgress);
        float barHeight = this.AH() - 2.5F;
        if (barHeight > 1.0F) {
            rectBatch.a(MoonClass_sjImpl_sq.a(x + 0.5F, y + 17.0F + 2.5F, 1.5F, barHeight, 0.75F, MoonClass_aai.a(this.bk(), expandProgress)));
        }

        this.a(x + width - 22.0F, y + 5.5F, mouseX, mouseY);
        this.b(triangleBatch, x + width - 7.0F, y + 8.5F, 90.0F + 90.0F * expandProgress, this.p(expandProgress, hoverProgress));
        font.c(textBatch, this.Ug.displayName(), 7.0F, x + 7.0F, y + 0.5F + 8.5F - font.b(this.Ug.displayName(), 7.0F) / 2.0F, this.a(-4934472, expandProgress, hoverProgress));
        rectBatch.render();
        textBatch.render();
        GL11.glEnable(2881);
        triangleBatch.render();
        GL11.glDisable(2881);
        ScaledResolution scaledResolution = MoonClass_acv.getAaf();
        float screenHeight = scaledResolution.getScaledHeight();
        this.AI();

        for (MoonClass_aaj_aas child : this.Uf) {
            if (child.Bg() > 0.0F || child.qL() && child.Bg() > 0.0F) {
                float uiScale = MoonClass_aag.RF;
                float translateY = child.y() / screenHeight * (uiScale - child.Bg() * uiScale);
                if (!this.AE()) {
                    MoonClass_qd.X(child.Bg());
                    MoonClass_qd.sI();
                    MoonClass_qd.e(uiScale, child.Bg() * uiScale, 1.0F);
                    MoonClass_qd.f(0.0F, translateY, 0.0F);
                }

                child.v(mouseX, mouseY);
                if (!this.AE()) {
                    MoonClass_qd.sL();
                    MoonClass_qd.sI();
                    MoonClass_qd.e(uiScale, uiScale, 1.0F);
                    MoonClass_qd.sJ();
                }
            }
        }

        this.Ue.a(0.0F, 1.0F, this.St);
        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float x = this.x() + 8.0F;
        float y = this.y() + 4.5F;
        float width = this.width() - 16.0F;
        if (this.a(mouseX, mouseY, x - 0.5F, y, width + 1.0F, 17.0F)) {
            this.Ue.cw(this.St ? 1.0F : 0.0F);
            this.St = !this.St;
        }

        if (this.St) {
            for (MoonClass_aaj_aas child : this.Uf) {
                if (child.qL()) {
                    child.b(mouseX, mouseY, mouseButton);
                }
            }
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int state) {
        if (this.St) {
            for (MoonClass_aaj_aas child : this.Uf) {
                if (child.qL()) {
                    child.l(mouseX, mouseY, state);
                }
            }
        }

        super.l(mouseX, mouseY, state);
    }

    @Override
    public void a(char typedChar, int keyCode) {
        if (this.St) {
            for (MoonClass_aaj_aas child : this.Uf) {
                if (child.qL()) {
                    child.a(typedChar, keyCode);
                }
            }
        }

        super.a(typedChar, keyCode);
    }

    @Override
    public boolean AF() {
        return this.St && this.Bh();
    }

    @Override
    public boolean AD() {
        return this.AF() && this.Uf.stream().anyMatch(child -> child.qL() && child.AD());
    }

    @Override
    public boolean qL() {
        return this.Ug.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.Ug;
    }

    private float AH() {
        float totalHeight = 0.0F;

        for (MoonClass_aaj_aas child : this.Uf) {
            totalHeight += child.height();
        }

        return Math.max(totalHeight, 0.0F);
    }

    private void AI() {
        float currentY = this.y() + 4.5F + 17.0F;

        for (MoonClass_aaj_aas child : this.Uf) {
            child.x(this.x() + 7.0F);
            child.width(this.width() - 7.0F);
            child.y(currentY);
            currentY += child.height();
        }
    }
}
