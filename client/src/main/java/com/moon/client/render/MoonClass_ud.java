package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_ud {
    private final String Ip;
    private final float size;
    private final float Iq;

    public MoonClass_ub a(BitmapEnum_ue fontType) {
        switch (fontType) {
            case BITMAP:
                return new MoonClass_ub_ui(this.Ip, this.size, this.Iq);
            default:
                throw new MatchException(null, null);
        }
    }

    @Generated
    public static MoonClass_ud a(String fontName, float size, float scaleFactor) {
        return new MoonClass_ud(fontName, size, scaleFactor);
    }
}
