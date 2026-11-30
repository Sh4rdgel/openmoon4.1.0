package com.moon.client.hud;

import lombok.Generated;

public enum SuccessEnum_pc {
    SUCCESS("\ue876"),
    ERROR("\ue5cd"),
    INFO("\ue7f4");

    private final String icon;

    @Generated
    public String icon() {
        return this.icon;
    }

    @Generated
    SuccessEnum_pc(String iconGlyph) {
        this.icon = iconGlyph;
    }
}
