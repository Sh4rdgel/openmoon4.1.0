package com.moon.client.script.api;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.script.MoonClass_xz;
import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.functions.FontFunctions;
import net.minecraft.client.Minecraft;

public class FontFunctionsImpl implements FontFunctions {
    private static final Minecraft Os = Minecraft.getMinecraft();

    @Override
    public float minecraft_width(String text) {
        return Os.fontRendererObj.getStringWidth(text);
    }

    @Override
    public float minecraft_height() {
        return Os.fontRendererObj.FONT_HEIGHT;
    }

    @Override
    public float width(CustomFontType fontType, float size, String text) {
        RobotoMediumEnum_uq fontEnum = MoonClass_xz.a(fontType);
        return MoonClass_ah.aJ().aP().a(fontEnum).a(text, size);
    }

    @Override
    public float height(CustomFontType fontType, float size, String text) {
        RobotoMediumEnum_uq fontEnum = MoonClass_xz.a(fontType);
        return MoonClass_ah.aJ().aP().a(fontEnum).b(text, size);
    }
}
