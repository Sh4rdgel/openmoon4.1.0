package com.moon.client.render;

import java.util.HashMap;
import java.util.Map;

public class MoonClass_up {
    private final Map<RobotoMediumEnum_uq, MoonClass_un> IU = new HashMap<>();

    public MoonClass_un a(RobotoMediumEnum_uq font) {
        this.b(font);
        return this.IU.get(font);
    }

    public void b(RobotoMediumEnum_uq font) {
        this.IU.computeIfAbsent(font, fontKey -> {
            return switch (font.renderingType()) {
                case MSDF -> new MoonClass_un_ut(font.path(), font.smoothness(), font.boldModifier(), font.baseWeight());
                case BITMAP -> null;
            };
        });
    }

    public void wD() {
        this.IU.values().stream().filter(fontRenderer -> fontRenderer instanceof MoonClass_un_ut).forEach(fontRenderer2 -> {
            MoonClass_un_ut msdfRenderer = (MoonClass_un_ut)fontRenderer2;
            msdfRenderer.Jo = true;
        });
    }
}
