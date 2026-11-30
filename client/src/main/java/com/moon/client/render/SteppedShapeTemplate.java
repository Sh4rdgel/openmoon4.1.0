package com.moon.client.render;
import lombok.Builder;

@Builder
public class SteppedShapeTemplate implements MoonClass_sj {
    private static final int Fs = 24;
    private final float left;
    private final float top;
    private final float right;
    private final float bottom;
    private final float prevLeft;
    private final float prevRight;
    private final float nextLeft;
    private final float nextRight;
    private final boolean hasPrev;
    private final boolean hasNext;
    private final float topLeftRadius;
    private final float topRightRadius;
    private final float bottomLeftRadius;
    private final float bottomRightRadius;
    private final float thickness;
    private final float spread;
    private final int color;

    @Override
    public int a(MoonClass_sf buffer, float viewportWidth, float viewportHeight) {
        float padding = this.thickness + this.spread + 2.0F;
        float minX = Math.min(this.left, Math.min(this.hasPrev ? this.prevLeft : this.left, this.hasNext ? this.nextLeft : this.left)) - padding;
        float maxX = Math.max(this.right, Math.max(this.hasPrev ? this.prevRight : this.right, this.hasNext ? this.nextRight : this.right)) + padding;
        float minY = this.hasPrev ? this.top : this.top - padding;
        float maxY = this.hasNext ? this.bottom : this.bottom + padding;
        float leftNorm = minX / viewportWidth;
        float rightNorm = maxX / viewportWidth;
        float topNorm = minY / viewportHeight;
        float bottomNorm = maxY / viewportHeight;
        this.a(buffer, rightNorm, topNorm, viewportWidth, viewportHeight);
        this.a(buffer, leftNorm, topNorm, viewportWidth, viewportHeight);
        this.a(buffer, leftNorm, bottomNorm, viewportWidth, viewportHeight);
        this.a(buffer, rightNorm, bottomNorm, viewportWidth, viewportHeight);
        return 4;
    }

    private void a(MoonClass_sf buffer, float x, float y, float viewportWidth, float viewportHeight) {
        buffer.h(x, y)
            .i(viewportWidth, viewportHeight)
            .al(this.left)
            .al(this.top)
            .al(this.right)
            .al(this.bottom)
            .al(this.prevLeft)
            .al(this.prevRight)
            .al(this.nextLeft)
            .al(this.nextRight)
            .al(this.topLeftRadius)
            .al(this.topRightRadius)
            .al(this.bottomLeftRadius)
            .al(this.bottomRightRadius)
            .al(this.hasPrev ? 1.0F : 0.0F)
            .al(this.hasNext ? 1.0F : 0.0F)
            .al(this.thickness)
            .al(this.spread)
            .aa(this.color);
    }

    @Override
    public int vi() {
        return 384;
    }
}
