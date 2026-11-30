package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_yk;
import com.moon.client.setting.MoonClass_yk_yo;
import com.moon.client.util.Color_acm;
import com.moon.client.util.MoonClass_ada;
import com.moon.client.via.MoonClass_qg;
import java.util.List;

public class MoonClass_aam extends MoonClass_aaj_aas {
    private final MoonClass_ada Sz = new MoonClass_ada();
    private static final float SA = 21.0F;
    private final MoonClass_yk_yo SB;

    public MoonClass_aam(MoonClass_aak parent, MoonClass_yk_yo setting, float x, float y, float width, float height) {
        super(parent, x, y, width, height);
        this.SB = setting;
    }

    @Override
    public void v(int mouseX, int mouseY) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        MoonClass_un font = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.INTER_MEDIUM);
        MoonClass_qg roundedRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        MoonClass_qg textRenderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX, contentY, contentWidth, 21.0F, 6.0F, this.bk()));
        roundedRenderer.a(MoonClass_sjImpl_sq.a(contentX, contentY, contentWidth, 21.0F, 6.0F, new Color_acm(this.bk()).darker().cs(this.Sz.getAaj()).getRGB()));
        font.c(
            textRenderer,
            "Show " + this.SB.displayName(),
            7.5F,
            contentX + contentWidth / 2.0F - font.a("Show " + this.SB.displayName(), 7.5F) / 2.0F,
            contentY + 10.5F - font.M(7.5F) / 2.0F + 0.5F,
            -1
        );
        roundedRenderer.render();
        textRenderer.render();
        this.Sz.d(this.a(mouseX, mouseY, contentX, contentY, contentWidth, 21.0F) ? 1.0F : 0.0F, 0.3F);
        this.TW = 25.5F;
        super.v(mouseX, mouseY);
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        float contentX = this.x() + 8.0F;
        float contentY = this.y() + 4.5F;
        float contentWidth = this.width() - 16.0F;
        if (this.a(mouseX, mouseY, contentX, contentY, contentWidth, 21.0F) && mouseButton == 0) {
            this.QY()
                .qn()
                .a(
                    new MoonClass_abmImpl_abn(
                        ModernOverlayConfiguration.builder()
                            .title("Curve Editor")
                            .description("Click and drag the points to edit the curve")
                            .x(() -> (this.x() + this.width() / 2.0F) * MoonClass_aag.RF)
                            .y(() -> (this.y() + this.height()) * MoonClass_aag.RF)
                            .clickGuiScreen(this.QY().qn())
                            .content(new MoonClass_abp_abs(this.SB))
                            .buttons(List.of(MoonClass_abq.Xn))
                            .build()
                    )
                );
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean qL() {
        return this.SB.qL();
    }

    @Override
    public MoonClass_yk AU() {
        return this.SB;
    }
}
