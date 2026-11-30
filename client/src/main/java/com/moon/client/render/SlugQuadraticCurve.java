package com.moon.client.render;

public record SlugQuadraticCurve(float x0, float y0, float x1, float y1, float x2, float y2, float minY, float maxY) {
    public float minX() {
        return Math.min(this.x0, Math.min(this.x1, this.x2));
    }

    public float maxX() {
        return Math.max(this.x0, Math.max(this.x1, this.x2));
    }

    public float signedArea() {
        return this.x0 * this.y1 - this.x1 * this.y0 + this.x1 * this.y2 - this.x2 * this.y1;
    }
}
