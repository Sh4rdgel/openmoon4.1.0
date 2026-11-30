package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sv implements MoonClass_sj {
    private final float Gl;
    private final float Gm;
    private final float Gn;
    private final float Go;
    private final float Gp;
    private final float Gq;
    private final float Gr;
    private final float Gs;
    private final float Gt;
    private final int Gu;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.Gl / viewportWidth;
        float maxX = this.Gn / viewportWidth;
        float minY = this.Gm / viewportHeight;
        float maxY = this.Go / viewportHeight;
        float width = this.Gn - this.Gl;
        float height = this.Go - this.Gm;
        buffer.h(maxX, minY).i(this.Gr, this.Gq).i(width, height).i(viewportWidth, viewportHeight).h(this.Gl, this.Gm).al(this.Gt).aa(this.Gu);
        buffer.h(minX, minY).i(this.Gp, this.Gq).i(width, height).i(viewportWidth, viewportHeight).h(this.Gl, this.Gm).al(this.Gt).aa(this.Gu);
        buffer.h(minX, maxY).i(this.Gp, this.Gs).i(width, height).i(viewportWidth, viewportHeight).h(this.Gl, this.Gm).al(this.Gt).aa(this.Gu);
        buffer.h(maxX, maxY).i(this.Gr, this.Gs).i(width, height).i(viewportWidth, viewportHeight).h(this.Gl, this.Gm).al(this.Gt).aa(this.Gu);
        return 4;
    }

    @Override
    public int vi() {
        return 240;
    }

    @Generated
    public static MoonClass_sjImpl_sv a(float x1, float y1, float x2, float y2, float u1, float v1, float u2, float v2, float radius, int color) {
        return new MoonClass_sjImpl_sv(x1, y1, x2, y2, u1, v1, u2, v2, radius, color);
    }
}
