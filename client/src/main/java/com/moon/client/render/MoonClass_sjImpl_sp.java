package com.moon.client.render;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sp implements MoonClass_sj {
    @Getter
    private final float Fc;
    @Getter
    private final float Fd;
    @Getter
    private final float Fe;
    @Getter
    private final float Ff;
    @Getter
    private final int Fg;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float minX = this.Fc / viewportWidth;
        float maxX = (this.Fc + this.Fe) / viewportWidth;
        float minY = this.Fd / viewportHeight;
        float maxY = (this.Fd + this.Ff) / viewportHeight;
        buffer.h(maxX, minY).aa(this.Fg);
        buffer.h(minX, minY).aa(this.Fg);
        buffer.h(minX, maxY).aa(this.Fg);
        buffer.h(maxX, maxY).aa(this.Fg);
        return 4;
    }

    @Override
    public int vi() {
        return 96;
    }

    @Generated
    public static MoonClass_sjImpl_sp b(float x, float y, float width, float height, int color) {
        return new MoonClass_sjImpl_sp(x, y, width, height, color);
    }
}
