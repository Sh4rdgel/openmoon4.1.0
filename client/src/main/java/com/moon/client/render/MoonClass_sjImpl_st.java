package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_st implements MoonClass_sj {
    private final float FQ;
    private final float FR;
    private final float FS;
    private final float FT;
    private final float FU;
    private final float FV;
    private final float FW;
    private final float FX;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.FQ / viewportWidth;
        float maxX = this.FS / viewportWidth;
        float minY = this.FR / viewportHeight;
        float maxY = this.FT / viewportHeight;
        buffer.h(maxX, minY).i(this.FW, this.FV);
        buffer.h(minX, minY).i(this.FU, this.FV);
        buffer.h(minX, maxY).i(this.FU, this.FX);
        buffer.h(maxX, maxY).i(this.FW, this.FX);
        return 4;
    }

    @Override
    public int vi() {
        return 64;
    }

    @Generated
    public static MoonClass_sjImpl_st a(float x1, float y1, float x2, float y2, float u1, float v1, float u2, float v2) {
        return new MoonClass_sjImpl_st(x1, y1, x2, y2, u1, v1, u2, v2);
    }
}
