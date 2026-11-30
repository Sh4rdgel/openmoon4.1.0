package com.moon.client.ui;
import lombok.Getter;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.via.MoonClass_qg;
import java.util.ArrayList;
import java.util.List;

public class MoonClass_abu extends MoonClass_abv {
    private static final float XA = 20.0F;
    @Getter
    private final List<MoonClass_aaj_aal> XB = new ArrayList<>();
    @Getter
    private final CombatEnum_gk XC;
    @Getter
    private boolean XD;
    @Getter
    private String XE = "";

    public MoonClass_abu(CombatEnum_gk category, float x, float y, float width, float height) {
        super(x, y, width, height);
        this.XC = category;
        this.CH();
    }

    public void CG() {
        this.CH();
        this.bQ(MoonClass_aag.RI);
    }

    private void CH() {
        this.XB.clear();
        float currentY = this.y() + 28.0F;

        for (Module module : MoonClass_ah.aJ().ak().a(this.XC)) {
            MoonClass_aaj_aal moduleButton = new MoonClass_aaj_aal(this, module, this.x(), currentY, this.width(), 23.0F);
            moduleButton.init();
            this.XB.add(moduleButton);
            currentY += 23.0F;
        }

        this.CO();
        this.CT();
    }

    @Override
    protected String icon() {
        return this.XC.iconCode();
    }

    @Override
    protected String title() {
        return this.XC.fancyName();
    }

    @Override
    protected MoonClass_abv.IconData_a BH() {
        long enabledCount = this.XB.stream().filter(moduleButton -> moduleButton.getSr().cT()).count();
        return new MoonClass_abv.IconData_a(null, enabledCount + "/" + this.XB.size(), 486539263, enabledCount > 0L ? -6052957 : -9539986, false);
    }

    @Override
    protected float BX() {
        return this.CI();
    }

    @Override
    protected void bL(float startY) {
        this.bX(startY);
    }

    @Override
    protected void z(int mouseX, int mouseY) {
        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.t(mouseX, mouseY);
        }
    }

    @Override
    protected void B(int mouseX, int mouseY) {
        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.u(mouseX, mouseY);
        }
    }

    @Override
    protected void y(int mouseX, int mouseY) {
        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.v(mouseX, mouseY);
        }

        if (this.XD) {
            MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
            MoonClass_qg textBatch = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
            String emptyMessage = "No matches";
            font.c(textBatch, emptyMessage, 7.0F, this.x() + this.width() / 2.0F - font.a(emptyMessage, 7.0F) / 2.0F, this.y() + 32.0F + 10.0F - font.b(emptyMessage, 7.0F) / 2.0F, -9539986);
            textBatch.render();
        }
    }

    @Override
    protected void n(int mouseX, int mouseY, int mouseButton) {
        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.b(mouseX, mouseY, mouseButton);
        }
    }

    @Override
    protected void o(int mouseX, int mouseY, int mouseButton) {
        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.l(mouseX, mouseY, mouseButton);
        }
    }

    @Override
    protected void d(char typedChar, int keyCode) {
        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.a(typedChar, keyCode);
        }
    }

    @Override
    protected boolean BY() {
        return this.XB.stream().anyMatch(MoonClass_aaj_aal::AD);
    }

    public void bQ(String query) {
        int matchCount = 0;

        for (MoonClass_aaj_aal moduleButton : this.XB) {
            if (moduleButton.bP(query)) {
                matchCount++;
            }
        }

        this.XD = !query.isEmpty() && matchCount == 0;
        if (!query.equals(this.XE)) {
            this.XE = query;
            this.CO();
        }
    }

    public boolean AR() {
        return this.XB.stream().anyMatch(MoonClass_aaj_aal::isSx);
    }

    private float CI() {
        if (this.XD) {
            return 20.0F;
        }

        float totalHeight = this.XB.size() > 0 ? 1.0F : 0.0F;

        for (MoonClass_aaj_aal moduleButton : this.XB) {
            totalHeight += moduleButton.height();
        }

        return totalHeight;
    }

    private void bX(float startY) {
        float currentY = startY;

        for (MoonClass_aaj_aal moduleButton : this.XB) {
            moduleButton.x(this.x());
            moduleButton.y(currentY);
            currentY += moduleButton.height();
        }
    }
}
