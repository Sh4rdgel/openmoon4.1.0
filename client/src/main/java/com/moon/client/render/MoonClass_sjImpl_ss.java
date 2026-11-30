package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_ss implements MoonClass_sj {
    private final float FK;
    private final float FL;
    private final float FM;
    private final float FN;
    private final int FO;
    private final int FP;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.FK / viewportWidth;
        float maxX = this.FM / viewportWidth;
        float minY = this.FL / viewportHeight;
        float maxY = this.FN / viewportHeight;
        buffer.h(minX, minY).aa(this.FO);
        buffer.h(minX, maxY).aa(this.FO);
        buffer.h(minX + 1.5F / viewportWidth, maxY).aa(this.FO);
        buffer.h(minX + 1.5F / viewportWidth, minY).aa(this.FO);
        buffer.h(maxX - 1.5F / viewportWidth, minY).aa(this.FO);
        buffer.h(maxX - 1.5F / viewportWidth, maxY).aa(this.FO);
        buffer.h(maxX, maxY).aa(this.FO);
        buffer.h(maxX, minY).aa(this.FO);
        buffer.h(minX + 1.5F / viewportWidth, minY).aa(this.FO);
        buffer.h(minX + 1.5F / viewportWidth, minY + 1.5F / viewportHeight).aa(this.FO);
        buffer.h(maxX - 1.5F / viewportWidth, minY + 1.5F / viewportHeight).aa(this.FO);
        buffer.h(maxX - 1.5F / viewportWidth, minY).aa(this.FO);
        buffer.h(minX + 1.5F / viewportWidth, maxY - 1.5F / viewportHeight).aa(this.FO);
        buffer.h(minX + 1.5F / viewportWidth, maxY).aa(this.FO);
        buffer.h(maxX - 1.5F / viewportWidth, maxY).aa(this.FO);
        buffer.h(maxX - 1.5F / viewportWidth, maxY - 1.5F / viewportHeight).aa(this.FO);
        buffer.h(minX + 0.5F / viewportWidth, minY + 0.5F / viewportHeight).aa(this.FP);
        buffer.h(minX + 0.5F / viewportWidth, maxY - 0.5F / viewportHeight).aa(this.FP);
        buffer.h(minX + 1.0F / viewportWidth, maxY - 0.5F / viewportHeight).aa(this.FP);
        buffer.h(minX + 1.0F / viewportWidth, minY + 0.5F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 1.0F / viewportWidth, minY + 0.5F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 1.0F / viewportWidth, maxY - 0.5F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 0.5F / viewportWidth, maxY - 0.5F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 0.5F / viewportWidth, minY + 0.5F / viewportHeight).aa(this.FP);
        buffer.h(minX + 0.5F / viewportWidth, minY + 0.5F / viewportHeight).aa(this.FP);
        buffer.h(minX + 0.5F / viewportWidth, minY + 1.0F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 0.5F / viewportWidth, minY + 1.0F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 0.5F / viewportWidth, minY + 0.5F / viewportHeight).aa(this.FP);
        buffer.h(minX + 0.5F / viewportWidth, maxY - 1.0F / viewportHeight).aa(this.FP);
        buffer.h(minX + 0.5F / viewportWidth, maxY - 0.5F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 0.5F / viewportWidth, maxY - 0.5F / viewportHeight).aa(this.FP);
        buffer.h(maxX - 0.5F / viewportWidth, maxY - 1.0F / viewportHeight).aa(this.FP);
        return 32;
    }

    @Override
    public int vi() {
        return 768;
    }

    @Generated
    public static MoonClass_sjImpl_ss a(float x1, float y1, float x2, float y2, int outlineColor, int innerColor) {
        return new MoonClass_sjImpl_ss(x1, y1, x2, y2, outlineColor, innerColor);
    }
}
