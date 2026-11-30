package com.moon.client.render;

import lombok.Generated;

public class SlugFontException extends RuntimeException {
    private final String KN;

    public SlugFontException(String fontName) {
        super("Failed to initialize font " + fontName);
        this.KN = fontName;
    }

    @Generated
    public String xa() {
        return this.KN;
    }
}
