package com.moon.client.render;

import java.util.List;

public record ShapedRun(float advance, List<ShapedGlyph> glyphs) {
    public static final ShapedRun EMPTY = new ShapedRun(0.0F, List.of());
}
