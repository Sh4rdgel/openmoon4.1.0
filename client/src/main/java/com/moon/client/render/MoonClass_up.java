package com.moon.client.render;

import java.util.EnumMap;
import java.util.Map;
import lombok.Generated;

public class MoonClass_up {
    private final Map<RobotoMediumEnum_uq, MoonClass_un> IU = new EnumMap<>(RobotoMediumEnum_uq.class);
    private final SlugFontManager Kb = new SlugFontManager();

    public MoonClass_un a(RobotoMediumEnum_uq font) {
        this.b(font);
        return this.IU.get(font);
    }

    public synchronized void b(RobotoMediumEnum_uq font) {
        this.IU.computeIfAbsent(font, key -> {
            return switch (font.renderingType()) {
                case MSDF -> new SlugFontRenderer(font, this.Kb);
                case BITMAP -> null;
            };
        });
    }

    @Generated
    public SlugFontManager wD() {
        return this.Kb;
    }
}
