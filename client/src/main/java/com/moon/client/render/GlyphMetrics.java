package com.moon.client.render;

public record GlyphMetrics(float advance, float left, float bottom, float right, float top, boolean visible) {
    public float height() {
        return this.top - this.bottom;
    }
}
