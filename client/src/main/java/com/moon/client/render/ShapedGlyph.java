package com.moon.client.render;

public record ShapedGlyph(SlugGlyph glyph, float x, float y, float width, float height, float advance, SlugGlyphAtlas.GlyphCache atlasCache) {
}
