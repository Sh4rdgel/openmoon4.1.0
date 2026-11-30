package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sl implements MoonClass_sj {
    private final float Ex;
    private final float Ey;
    private final float Ez;
    private final float EA;
    private final int EB;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.Ex / viewportWidth;
        float maxX = this.Ez / viewportWidth;
        float minY = this.Ey / viewportHeight;
        float maxY = this.EA / viewportHeight;
        buffer.h(maxX, minY).i(-1.0F, -1.0F).al(1.0F).al(1.0F).aa(this.EB);
        buffer.h(minX, minY).i(-1.0F, -1.0F).al(1.0F).al(1.0F).aa(this.EB);
        buffer.h(minX, maxY).i(-1.0F, -1.0F).al(1.0F).al(1.0F).aa(this.EB);
        buffer.h(maxX, maxY).i(-1.0F, -1.0F).al(1.0F).al(1.0F).aa(this.EB);
        return 4;
    }

    @Override
    public int vi() {
        return 160;
    }

    @Generated
    public static MoonClass_sjImpl_sl a(float x1, float y1, float x2, float y2, int color) {
        return new MoonClass_sjImpl_sl(x1, y1, x2, y2, color);
    }
}
