package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_so implements MoonClass_sj {
    private final float EV;
    private final float EW;
    private final float EX;
    private final float EY;
    private final float EZ;
    private final float Fa;
    private final int Fb;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.EV / viewportWidth;
        float maxX = (this.EV + this.EX) / viewportWidth;
        float minY = this.EW / viewportHeight;
        float maxY = (this.EW + this.EY) / viewportHeight;
        buffer.h(maxX, minY).i(this.EX, this.EY).i(viewportWidth, viewportHeight).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
        buffer.h(minX, minY).i(this.EX, this.EY).i(viewportWidth, viewportHeight).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
        buffer.h(minX, maxY).i(this.EX, this.EY).i(viewportWidth, viewportHeight).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
        buffer.h(maxX, maxY).i(this.EX, this.EY).i(viewportWidth, viewportHeight).h(this.EV, this.EW).al(this.EZ).al(this.Fa).aa(this.Fb);
        return 4;
    }

    @Override
    public int vi() {
        return 224;
    }

    @Generated
    public static MoonClass_sjImpl_so a(float x, float y, float width, float height, float param1, float param2, int color) {
        return new MoonClass_sjImpl_so(x, y, width, height, param1, param2, color);
    }
}
