package com.moon.client.render;

import lombok.Generated;

public class SlugGlyphCommand implements MoonClass_sj {
    public static final int Fc = 18;
    public static final float Fd = 0.0F;
    public static final float Fe = 1.0F;
    public static final float Ff = 2.0F;
    private static final float Fg = 48.0F;
    private final float Fh;
    private final float Fi;
    private final float Fj;
    private final float Fk;
    private final float Fl;
    private final float Fm;
    private final SlugGlyph Fn;
    private final SlugGlyphAtlas.GlyphCache Fo;
    private final float Fp;
    private final float Fq;
    private final float Fr;
    private final int Fs;
    private SlugGlyphAtlas.AtlasEntry Ft;
    private float Fu = 1.0F;
    private float Fv;
    private float Fw;
    private float Fx;
    private float Fy;

    public void a(SlugGlyphAtlas atlas, SlugTransform transform) {
        this.Fu = Math.max(transform.scaleX(), 1.0E-4F);
        this.Ft = null;
        if (transform.axisAligned() && this.Fm == 0.0F) {
            float xHeightPixels = this.Fr * this.Fq * transform.scaleY();
            boolean snapY = xHeightPixels >= 1.0F && xHeightPixels <= 48.0F;
            float ySnapScale = snapY ? Math.round(xHeightPixels) / xHeightPixels : 1.0F;
            float pixelWidth = SlugGlyphAtlas.aP(this.Fj * transform.scaleX());
            float pixelHeight = SlugGlyphAtlas.aP(this.Fk * transform.scaleY() * ySnapScale);
            float snappedX = SlugGlyphAtlas.aO(this.Fh * transform.scaleX() + transform.offsetX());
            float snappedBaseline = Math.round(this.Fl * transform.scaleY() + transform.offsetY());
            float baselineOffset = this.Fk > 0.0F ? (this.Fi - this.Fl) / this.Fk * pixelHeight : 0.0F;
            float pixelY = snappedBaseline + baselineOffset;
            float subpixelY = pixelY - (float) Math.floor(pixelY);
            long key = atlas.a(this.Fn.header(), this.Fp, snappedX, 0.0F, pixelWidth, pixelHeight);
            this.Ft = atlas.a(key, this.Fn, this.dilationX(), this.dilationY(), subpixelY, this.Fo);
            if (this.Ft != null) {
                this.Fv = (snappedX - transform.offsetX()) / transform.scaleX();
                this.Fw = (pixelY - transform.offsetY()) / transform.scaleY();
                this.Fx = pixelWidth / transform.scaleX();
                this.Fy = pixelHeight / transform.scaleY();
            }
        }
    }

    @Override
    public int a(MoonClass_sf buffer, float screenWidth, float screenHeight) {
        float dilX = this.dilationX();
        float dilY = this.dilationY();
        if (this.Ft != null) {
            float[] bounds = new float[]{this.Ft.u0(), this.Ft.v0(), this.Ft.u1(), this.Ft.v1()};
            this.a(buffer, screenWidth, screenHeight, this.Fv, this.Fw, this.Fx, this.Fy, this.Ft.maxX(), this.Ft.minY(), this.Ft.u1(), this.Ft.v0(), bounds, 1.0F, dilX, dilY);
            this.a(buffer, screenWidth, screenHeight, this.Fv, this.Fw, this.Fx, this.Fy, this.Ft.minX(), this.Ft.minY(), this.Ft.u0(), this.Ft.v0(), bounds, 1.0F, dilX, dilY);
            this.a(buffer, screenWidth, screenHeight, this.Fv, this.Fw, this.Fx, this.Fy, this.Ft.minX(), this.Ft.maxY(), this.Ft.u0(), this.Ft.v1(), bounds, 1.0F, dilX, dilY);
            this.a(buffer, screenWidth, screenHeight, this.Fv, this.Fw, this.Fx, this.Fy, this.Ft.maxX(), this.Ft.maxY(), this.Ft.u1(), this.Ft.v1(), bounds, 1.0F, dilX, dilY);
            return 4;
        } else {
            float[] bounds = new float[]{this.Fn.xn(), this.Fn.xo(), this.Fn.xp(), this.Fn.xq()};
            float padX = 1.0F / Math.max(this.Fj * this.Fu, 1.0E-4F) + Math.abs(dilX);
            float padY = 1.0F / Math.max(this.Fk * this.Fu, 1.0E-4F) + Math.abs(dilY);
            float minX = bounds[0] - padX;
            float minY = bounds[1] - padY;
            float maxX = bounds[2] + padX;
            float maxY = bounds[3] + padY;
            this.a(buffer, screenWidth, screenHeight, this.Fh, this.Fi, this.Fj, this.Fk, maxX, minY, 0.0F, 0.0F, bounds, 0.0F, dilX, dilY);
            this.a(buffer, screenWidth, screenHeight, this.Fh, this.Fi, this.Fj, this.Fk, minX, minY, 0.0F, 0.0F, bounds, 0.0F, dilX, dilY);
            this.a(buffer, screenWidth, screenHeight, this.Fh, this.Fi, this.Fj, this.Fk, minX, maxY, 0.0F, 0.0F, bounds, 0.0F, dilX, dilY);
            this.a(buffer, screenWidth, screenHeight, this.Fh, this.Fi, this.Fj, this.Fk, maxX, maxY, 0.0F, 0.0F, bounds, 0.0F, dilX, dilY);
            return 4;
        }
    }

    @Override
    public int vi() {
        return 288;
    }

    private void a(
        MoonClass_sf buffer,
        float screenWidth,
        float screenHeight,
        float originX,
        float originY,
        float glyphWidth,
        float glyphHeight,
        float glyphU,
        float glyphV,
        float atlasU,
        float atlasV,
        float[] bounds,
        float mode,
        float dilX,
        float dilY
    ) {
        float y = originY + glyphV * glyphHeight;
        float x = originX + glyphU * glyphWidth + this.Fm * (this.Fl - y);
        buffer.h(x / screenWidth, y / screenHeight)
            .i(glyphU, glyphV)
            .i(bounds[0], bounds[1])
            .i(bounds[2], bounds[3])
            .i(atlasU, atlasV)
            .al(this.Fn.header())
            .al(mode)
            .al(dilX)
            .al(dilY)
            .aa(this.Fs);
    }

    private float dilationX() {
        return this.Fj > 0.0F ? this.Fp * this.Fq / this.Fj : 0.0F;
    }

    private float dilationY() {
        return this.Fk > 0.0F ? this.Fp * this.Fq / this.Fk : 0.0F;
    }

    @Generated
    private SlugGlyphCommand(
        float x,
        float y,
        float width,
        float height,
        float baselineY,
        float italicSkew,
        SlugGlyph glyph,
        SlugGlyphAtlas.GlyphCache atlasCache,
        float dilation,
        float fontSize,
        float xHeight,
        int color
    ) {
        this.Fh = x;
        this.Fi = y;
        this.Fj = width;
        this.Fk = height;
        this.Fl = baselineY;
        this.Fm = italicSkew;
        this.Fn = glyph;
        this.Fo = atlasCache;
        this.Fp = dilation;
        this.Fq = fontSize;
        this.Fr = xHeight;
        this.Fs = color;
    }

    @Generated
    public static SlugGlyphCommand a(
        float x,
        float y,
        float width,
        float height,
        float baselineY,
        float italicSkew,
        SlugGlyph glyph,
        SlugGlyphAtlas.GlyphCache atlasCache,
        float dilation,
        float fontSize,
        float xHeight,
        int color
    ) {
        return new SlugGlyphCommand(x, y, width, height, baselineY, italicSkew, glyph, atlasCache, dilation, fontSize, xHeight, color);
    }
}
