package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sq implements MoonClass_sj {
    private final float Fh;
    private final float Fi;
    private final float Fj;
    private final float Fk;
    private final float Fl;
    private final int Fm;
    @Accessors(fluent = true)
    @Setter
    private boolean Fn = true;
    @Accessors(fluent = true)
    @Setter
    private boolean Fo = true;
    @Accessors(fluent = true)
    @Setter
    private boolean Fp = true;
    @Accessors(fluent = true)
    @Setter
    private boolean Fq = true;
    @Accessors(fluent = true)
    @Setter
    private boolean Fr = true;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float rectX = this.Fh + (this.Fr ? 0.0F : 0.5F);
        float rectY = this.Fi + (this.Fr ? 0.0F : 0.5F);
        float rectHeight = this.Fk - (this.Fr ? 0.0F : 1.0F);
        float rectWidth = this.Fj - (this.Fr ? 0.0F : 1.0F);
        float minX = rectX / viewportWidth;
        float maxX = (rectX + rectWidth) / viewportWidth;
        float minY = rectY / viewportHeight;
        float maxY = (rectY + rectHeight) / viewportHeight;
        byte cornerMask = 0;
        if (!this.Fn) {
            cornerMask |= 1;
        }

        if (!this.Fo) {
            cornerMask |= 2;
        }

        if (!this.Fp) {
            cornerMask |= 4;
        }

        if (!this.Fq) {
            cornerMask |= 8;
        }

        buffer.h(maxX, minY).i(rectWidth, rectHeight).i(viewportWidth, viewportHeight).h(rectX, rectY).al(this.Fl).al(cornerMask).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
        buffer.h(minX, minY).i(rectWidth, rectHeight).i(viewportWidth, viewportHeight).h(rectX, rectY).al(this.Fl).al(cornerMask).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
        buffer.h(minX, maxY).i(rectWidth, rectHeight).i(viewportWidth, viewportHeight).h(rectX, rectY).al(this.Fl).al(cornerMask).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
        buffer.h(maxX, maxY).i(rectWidth, rectHeight).i(viewportWidth, viewportHeight).h(rectX, rectY).al(this.Fl).al(cornerMask).al(this.Fr ? 1.0F : 0.0F).aa(this.Fm);
        return 4;
    }

    @Override
    public int vi() {
        return 240;
    }

    @Generated
    public static MoonClass_sjImpl_sq a(float x, float y, float width, float height, float radius, int color) {
        return new MoonClass_sjImpl_sq(x, y, width, height, radius, color);
    }
}
