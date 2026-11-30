package com.moon.client.render;
import lombok.Builder;

@Builder
public class QuadTextureTemplate implements MoonClass_sj {
    private final float topLeftX;
    private final float topLeftY;
    private final float topRightX;
    private final float topRightY;
    private final float bottomRightX;
    private final float bottomRightY;
    private final float bottomLeftX;
    private final float bottomLeftY;
    private final float s0;
    private final float t0;
    private final float s1;
    private final float t1;
    private final int color;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        buffer.h(this.topRightX / viewportWidth, this.topRightY / viewportHeight).i(this.s1, this.t0).aa(this.color);
        buffer.h(this.topLeftX / viewportWidth, this.topLeftY / viewportHeight).i(this.s0, this.t0).aa(this.color);
        buffer.h(this.bottomLeftX / viewportWidth, this.bottomLeftY / viewportHeight).i(this.s0, this.t1).aa(this.color);
        buffer.h(this.bottomRightX / viewportWidth, this.bottomRightY / viewportHeight).i(this.s1, this.t1).aa(this.color);
        return 4;
    }

    @Override
    public int vi() {
        return 128;
    }
}
