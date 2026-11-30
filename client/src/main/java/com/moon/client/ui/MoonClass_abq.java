package com.moon.client.ui;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.via.MoonClass_qg;
import java.util.function.Consumer;

@RequiredArgsConstructor
public class MoonClass_abq {
    public static final MoonClass_abq Xn = new MoonClass_abq("Close", SuccessEnum_abr.ERROR, ignored -> {
        ClickGUIModule clickGui = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        clickGui.qn().a((MoonClass_abm)null);
    });
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_un Xo = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.ROBOTO_MEDIUM);
    @Accessors(fluent = true)
    @Getter
    private final String Xp;
    @Accessors(fluent = true)
    @Getter
    private final SuccessEnum_abr Xq;
    @Accessors(fluent = true)
    @Getter
    private final Consumer<Void> Xr;
    @Accessors(fluent = true)
    @Getter
    @Setter
    public float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    public float y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    public float yG;
    @Accessors(fluent = true)
    @Getter
    @Setter
    public float yH;

    public void init() {
        this.yG = this.Xo.a(this.Xp, 8.0F) + 6.0F;
        this.yH = this.Xo.M(8.0F) + 6.0F;
    }

    public void a(MoonClass_qg rectBatch, MoonClass_qg textBatch, ClickGUIModule clickGui) {
        int bgColor = switch (this.Xq) {
            case ERROR -> -1096636;
            case SUCCESS -> -14498466;
            case DEFAULT -> MoonClass_zc.zm().getAccent().value();
        };
        byte textColor = -1;
        rectBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.yG, this.yH, 6.0F, bgColor));
        this.Xo.c(textBatch, this.Xp, 8.0F, this.x + 3.0F, this.y + 3.5F, textColor);
    }

    public boolean q(float mouseX, float mouseY) {
        return mouseX >= this.x && mouseX <= this.x + this.yG && mouseY >= this.y && mouseY <= this.y + this.yH;
    }
}
