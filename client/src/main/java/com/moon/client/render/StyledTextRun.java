package com.moon.client.render;

public record StyledTextRun(SlugFontFace font, ShapedRun shaped, float x, int colorCode, boolean bold, boolean italic, boolean underlined, boolean strikethrough) {
}
