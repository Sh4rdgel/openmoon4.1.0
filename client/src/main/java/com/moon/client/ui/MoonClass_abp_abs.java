package com.moon.client.ui;
import lombok.RequiredArgsConstructor;

import com.moon.client.render.MoonClass_sf;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.setting.MoonClass_yk_yo;
import com.moon.client.via.MoonClass_qg;
import java.util.Arrays;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

@RequiredArgsConstructor
public class MoonClass_abp_abs extends MoonClass_abp {
    private final MoonClass_abt[] Xt = new MoonClass_abt[4];
    private final MoonClass_yk_yo Xu;
    private MoonClass_abt Xv;

    @Override
    public void init() {
        this.Xt[0] = new MoonClass_abt(controlPoint -> this.Xu.bp(controlPoint.y()), false);
        this.Xt[1] = new MoonClass_abt(controlPoint2 -> this.Xu.a(new float[]{controlPoint2.x(), controlPoint2.y()}, this.Xu.getOV()[1]), true);
        this.Xt[2] = new MoonClass_abt(controlPoint3 -> this.Xu.a(this.Xu.getOV()[0], new float[]{controlPoint3.x(), controlPoint3.y()}), true);
        this.Xt[3] = new MoonClass_abt(controlPoint4 -> this.Xu.bq(controlPoint4.y()), false);
        super.init();
    }

    @Override
    public void C(int mouseX, int mouseY) {
        this.yH = 150.0F;
        this.yG = 150.0F;
        MoonClass_qg bgBatch = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        bgBatch.a(MoonClass_sjImpl_sq.a(this.x, this.y, this.yG, this.yH, 6.0F, -14606047));
        bgBatch.render();
        float padding = 8.0F;
        float graphX = this.x + padding;
        float graphY = this.y + padding;
        float graphWidth = this.yG - padding * 2.0F;
        float graphHeight = this.yH - padding * 2.0F;
        float graphBottom = graphY + graphHeight;
        this.Xt[0].x(graphX);
        this.Xt[0].y(graphBottom - this.Xu.getEy() * graphHeight);
        this.Xt[1].x(graphX + this.Xu.getOV()[0][0] * graphWidth);
        this.Xt[1].y(graphBottom - this.Xu.getOV()[0][1] * graphHeight);
        this.Xt[2].x(graphX + this.Xu.getOV()[1][0] * graphWidth);
        this.Xt[2].y(graphBottom - this.Xu.getOV()[1][1] * graphHeight);
        this.Xt[3].x(graphX + graphWidth);
        this.Xt[3].y(graphBottom - this.Xu.getEA() * graphHeight);
        GL11.glEnable(2848);
        MoonClass_qg lineBatch = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).J(3).tm();
        MoonClass_sf lineBuffer = lineBatch.Dq().Dv();
        float viewportWidth = lineBatch.Dq().width();
        float viewportHeight = lineBatch.Dq().height();

        for (int i = 0; i < 101; i++) {
            float[] sample = this.Xu.br(i / 100.0F);
            float pointX = graphX + sample[0] * graphWidth;
            float pointY = graphBottom - sample[1] * graphHeight;
            lineBuffer.h(pointX / viewportWidth, pointY / viewportHeight).aa(-5592406);
        }

        lineBatch.Dq().DI(lineBatch.Dq().DI() + 101);
        lineBatch.render();
        GL11.glEnable(2832);
        GL11.glPointSize(10.0F);
        MoonClass_qg pointBatch = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).J(0).tm();
        MoonClass_sf pointBuffer = pointBatch.Dq().Dv();

        for (MoonClass_abt controlPoint : this.Xt) {
            pointBuffer.h(controlPoint.x() / viewportWidth, controlPoint.y() / viewportHeight).aa(-1);
        }

        pointBatch.Dq().DI(pointBatch.Dq().DI() + 4);
        pointBatch.render();
        if (this.Xv != null) {
            float normY = 1.0F - (mouseY - graphY) / graphHeight;
            float normX = MathHelper.clamp_float((mouseX - graphX) / graphWidth, 0.0F, 1.0F);
            boolean allowXMove = this.Xv.Xz();
            if (allowXMove) {
                this.Xv.x(normX);
            }

            this.Xv.y(!allowXMove ? MathHelper.clamp_float(normY, 0.0F, 1.0F) : normY);
            this.Xv.jy();
        }
    }

    @Override
    public void b(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) {
            MoonClass_abt hitPoint = Arrays.stream(this.Xt).filter(point -> point.I(mouseX, mouseY)).findFirst().orElse(null);
            if (hitPoint != null) {
                this.Xv = hitPoint;
            }
        }

        super.b(mouseX, mouseY, mouseButton);
    }

    @Override
    public void l(int mouseX, int mouseY, int mouseButton) {
        this.Xv = null;
        super.l(mouseX, mouseY, mouseButton);
    }
}
