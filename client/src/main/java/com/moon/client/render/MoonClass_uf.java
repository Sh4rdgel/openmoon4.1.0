package com.moon.client.render;

import java.util.HashMap;
import java.util.Map;

public class MoonClass_uf {
    private final Map<Integer, MoonClass_uc> Is = new HashMap<>();

    public MoonClass_uc wi() {
        this.a(this.Is, "skeet", 5, BitmapEnum_ue.BITMAP);
        return this.Is.get(5);
    }

    private void a(Map<Integer, MoonClass_uc> fonts, String fontName, int fontSize, BitmapEnum_ue fontType) {
        if (!fonts.containsKey(fontSize)) {
            fonts.put(fontSize, new MoonClass_uc(fontName, fontSize, fontType));
        }
    }
}
