package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sw implements MoonClass_sj {
    private final float Gv;
    private final float Gw;
    private final float Gx;
    private final float Gy;
    private final float Gz;
    private final float GA;
    private final float GB;
    private final float GC;
    private final int GD;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.Gv / viewportWidth;
        float maxX = this.Gx / viewportWidth;
        float minY = this.Gw / viewportHeight;
        float maxY = this.Gy / viewportHeight;
        buffer.h(maxX, minY).i(this.GB, this.GA).aa(this.GD);
        buffer.h(minX, minY).i(this.Gz, this.GA).aa(this.GD);
        buffer.h(minX, maxY).i(this.Gz, this.GC).aa(this.GD);
        buffer.h(maxX, maxY).i(this.GB, this.GC).aa(this.GD);
        return 4;
    }

    @Override
    public int vi() {
        return 128;
    }

    @Generated
    public static MoonClass_sjImpl_sw a(float x1, float y1, float x2, float y2, float u1, float v1, float u2, float v2, int color) {
        return new MoonClass_sjImpl_sw(x1, y1, x2, y2, u1, v1, u2, v2, color);
    }
}
