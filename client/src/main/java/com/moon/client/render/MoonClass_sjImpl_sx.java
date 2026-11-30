package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sx implements MoonClass_sj {
    private final float GE;
    private final float GF;
    private final float GG;
    private final float GH;
    private final float GI;
    private final float GJ;
    private final int GK;

    @Override
    public int a(MoonClass_sf buffer, float width, float height) {
        buffer.h(this.GE / width, this.GF / height).aa(this.GK);
        buffer.h(this.GG / width, this.GH / height).aa(this.GK);
        buffer.h(this.GI / width, this.GJ / height).aa(this.GK);
        return 3;
    }

    @Override
    public int vi() {
        return 72;
    }

    @Generated
    public static MoonClass_sjImpl_sx b(float x1, float y1, float x2, float y2, float x3, float y3, int color) {
        return new MoonClass_sjImpl_sx(x1, y1, x2, y2, x3, y3, color);
    }
}
