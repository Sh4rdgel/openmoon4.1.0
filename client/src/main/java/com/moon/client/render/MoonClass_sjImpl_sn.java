package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sn implements MoonClass_sj {
    private final float EO;
    private final float EP;
    private final float EQ;
    private final float ER;
    private final int ES;
    private final int ET;
    private final boolean EU;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.EO / viewportWidth;
        float maxX = (this.EO + this.EQ) / viewportWidth;
        float minY = this.EP / viewportHeight;
        float maxY = (this.EP + this.ER) / viewportHeight;
        float verticalFlag = this.EU ? 1.0F : 0.0F;
        buffer.h(maxX, minY).i(this.EQ, this.ER).h(this.EO, this.EP).i(viewportWidth, viewportHeight).al(verticalFlag).aa(this.ES).aa(this.ET);
        buffer.h(minX, minY).i(this.EQ, this.ER).h(this.EO, this.EP).i(viewportWidth, viewportHeight).al(verticalFlag).aa(this.ES).aa(this.ET);
        buffer.h(minX, maxY).i(this.EQ, this.ER).h(this.EO, this.EP).i(viewportWidth, viewportHeight).al(verticalFlag).aa(this.ES).aa(this.ET);
        buffer.h(maxX, maxY).i(this.EQ, this.ER).h(this.EO, this.EP).i(viewportWidth, viewportHeight).al(verticalFlag).aa(this.ES).aa(this.ET);
        return 4;
    }

    @Override
    public int vi() {
        return 272;
    }

    @Generated
    public static MoonClass_sjImpl_sn a(float x, float y, float width, float height, int startColor, int endColor, boolean vertical) {
        return new MoonClass_sjImpl_sn(x, y, width, height, startColor, endColor, vertical);
    }
}
