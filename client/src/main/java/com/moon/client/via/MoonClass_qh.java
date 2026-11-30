package com.moon.client.via;

import com.moon.client.profiler.MoonClass_pq;
import com.moon.client.profiler.MoonClass_pr;
import com.moon.client.render.MoonClass_si;
import com.moon.client.render.MoonClass_uc;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.MoonClass_vl;
import com.moon.client.render.MoonClass_vm;
import com.moon.client.render.RectangleEnum_sk;
import net.minecraft.client.renderer.ActiveRenderInfo;

public class MoonClass_qh {
    private static final MoonClass_pq Ds = MoonClass_pr.aw("Render tasks built");
    private final MoonClass_qg Dt = new MoonClass_qg();

    public MoonClass_qh b(RectangleEnum_sk shapeType) {
        this.Dt.Dr(MoonClass_si.c(shapeType));
        return this;
    }

    public MoonClass_qh a(MoonClass_uc texture) {
        this.Dt.Dq().Dz(texture);
        return this;
    }

    public MoonClass_qh b(MoonClass_un font) {
        this.Dt.Dq().DA(font);
        return this;
    }

    public MoonClass_qh tj() {
        this.Dt.Dq().DB(new MoonClass_vm());
        this.Dt.Dq().DC(MoonClass_vl.xP());
        return this;
    }

    public MoonClass_qh tk() {
        this.Dt.Dq().DF(MoonClass_qe.a(ActiveRenderInfo.MODELVIEW.duplicate()));
        this.Dt.Dq().DG(MoonClass_qe.a(ActiveRenderInfo.PROJECTION.duplicate()));
        return this;
    }

    public MoonClass_qh tl() {
        this.Dt.Dq().DK(true);
        return this;
    }

    public MoonClass_qh J(int drawMode) {
        this.Dt.Dq().DL(drawMode);
        return this;
    }

    public MoonClass_qg tm() {
        Ds.ss();
        this.Dt.te();
        return this.Dt;
    }
}
