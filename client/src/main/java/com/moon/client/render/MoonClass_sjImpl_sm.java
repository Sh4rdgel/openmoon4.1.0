package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sm implements MoonClass_sj {
    private final float EC;
    private final float ED;
    private final float EE;
    private final float EF;
    private final float EG;
    private final float EH;
    private final float EI;
    private final float EJ;
    private final float EK;
    private final float EL;
    private final float EM;
    private final int EN;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.EC / viewportWidth;
        float maxX = this.EE / viewportWidth;
        float minY = this.ED / viewportHeight;
        float maxY = this.EF / viewportHeight;
        float skewOffset = this.EM / viewportWidth;
        buffer.h(maxX + skewOffset, minY).i(this.EI, this.EH).al(this.EK).al(this.EL).aa(this.EN);
        buffer.h(minX + skewOffset, minY).i(this.EG, this.EH).al(this.EK).al(this.EL).aa(this.EN);
        buffer.h(minX - skewOffset, maxY).i(this.EG, this.EJ).al(this.EK).al(this.EL).aa(this.EN);
        buffer.h(maxX - skewOffset, maxY).i(this.EI, this.EJ).al(this.EK).al(this.EL).aa(this.EN);
        return 4;
    }

    @Override
    public int vi() {
        return 160;
    }

    @Generated
    public static MoonClass_sjImpl_sm a(
        float x1, float y1, float x2, float y2, float u1, float v1, float u2, float v2, float value1, float value2, float skew, int color
    ) {
        return new MoonClass_sjImpl_sm(x1, y1, x2, y2, u1, v1, u2, v2, value1, value2, skew, color);
    }
}
