package com.moon.client.render;

import java.util.List;
import lombok.Generated;

public class SlugGlyph {
    private final int LW;
    private final float LX;
    private final float LY;
    private final float LZ;
    private final float Ma;
    private float Mb;
    private float Mc;
    private float Md = 1.0F;
    private float Me = 1.0F;
    private float Mf = 1.0F;
    private int Mg;
    private int header = -1;
    private volatile boolean Mh;

    public SlugGlyph(int glyphId, float minX, float minY, float maxX, float maxY) {
        this.LW = glyphId;
        this.LX = minX;
        this.LY = minY;
        this.LZ = maxX;
        this.Ma = maxY;
    }

    public static float e(List<SlugQuadraticCurve> curves) {
        float signedArea = 0.0F;

        for (SlugQuadraticCurve curve : curves) {
            signedArea += curve.signedArea();
        }

        return signedArea < 0.0F ? -1.0F : 1.0F;
    }

    public void a(List<SlugQuadraticCurve> curves, float windingSign, int bandHeader) {
        this.Mg = curves.size();
        this.Mf = windingSign;
        this.header = bandHeader;
        if (!curves.isEmpty()) {
            float minX = Float.POSITIVE_INFINITY;
            float minY = Float.POSITIVE_INFINITY;
            float maxX = Float.NEGATIVE_INFINITY;
            float maxY = Float.NEGATIVE_INFINITY;

            for (SlugQuadraticCurve curve : curves) {
                minX = Math.min(minX, curve.minX());
                minY = Math.min(minY, curve.minY());
                maxX = Math.max(maxX, curve.maxX());
                maxY = Math.max(maxY, curve.maxY());
            }

            this.Mb = minX;
            this.Mc = minY;
            this.Md = maxX;
            this.Me = maxY;
        }

        this.Mh = true;
    }

    public float width() {
        return Math.max(0.0F, this.LZ - this.LX);
    }

    public float height() {
        return Math.max(0.0F, this.Ma - this.LY);
    }

    public boolean isEmpty() {
        return this.Mh && this.Mg == 0 || this.width() <= 0.0F || this.height() <= 0.0F;
    }

    @Generated
    public int xi() {
        return this.LW;
    }

    @Generated
    public float xj() {
        return this.LX;
    }

    @Generated
    public float xk() {
        return this.LY;
    }

    @Generated
    public float xl() {
        return this.LZ;
    }

    @Generated
    public float xm() {
        return this.Ma;
    }

    @Generated
    public float xn() {
        return this.Mb;
    }

    @Generated
    public float xo() {
        return this.Mc;
    }

    @Generated
    public float xp() {
        return this.Md;
    }

    @Generated
    public float xq() {
        return this.Me;
    }

    @Generated
    public float xr() {
        return this.Mf;
    }

    @Generated
    public int xs() {
        return this.Mg;
    }

    @Generated
    public int header() {
        return this.header;
    }

    @Generated
    public boolean xt() {
        return this.Mh;
    }
}
