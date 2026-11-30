package com.moon.client.render;

import lombok.Generated;

public class SlugDecorationCommand implements MoonClass_sj {
    private final float EX;
    private final float EY;
    private final float EZ;
    private final float Fa;
    private final int Fb;

    @Override
    public int a(MoonClass_sf buffer, float screenWidth, float screenHeight) {
        float x0 = this.EX / screenWidth;
        float x1 = this.EZ / screenWidth;
        float y0 = this.EY / screenHeight;
        float y1 = this.Fa / screenHeight;
        this.b(buffer, x1, y0);
        this.b(buffer, x0, y0);
        this.b(buffer, x0, y1);
        this.b(buffer, x1, y1);
        return 4;
    }

    @Override
    public int vi() {
        return 288;
    }

    private void b(MoonClass_sf buffer, float x, float y) {
        buffer.h(x, y).i(0.0F, 0.0F).i(0.0F, 0.0F).i(0.0F, 0.0F).i(0.0F, 0.0F).al(-1.0F).al(2.0F).al(0.0F).al(0.0F).aa(this.Fb);
    }

    @Generated
    private SlugDecorationCommand(float x0, float y0, float x1, float y1, int color) {
        this.EX = x0;
        this.EY = y0;
        this.EZ = x1;
        this.Fa = y1;
        this.Fb = color;
    }

    @Generated
    public static SlugDecorationCommand a(float x0, float y0, float x1, float y1, int color) {
        return new SlugDecorationCommand(x0, y0, x1, y1, color);
    }
}
