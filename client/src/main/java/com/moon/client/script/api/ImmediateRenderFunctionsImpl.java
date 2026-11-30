package com.moon.client.script.api;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_so;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_sq;
import com.moon.client.render.MoonClass_sjImpl_sx;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.script.MoonClass_xz;
import com.moon.client.via.MoonClass_qg;
import com.moon.scripting.api.enums.CustomFontType;
import com.moon.scripting.api.functions.render.ImmediateRenderFunctions;
import net.minecraft.client.Minecraft;

public class ImmediateRenderFunctionsImpl implements ImmediateRenderFunctions {
    @Override
    public void rect(float x, float y, float width, float height, int color) {
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.RECTANGLE).tm();
        renderer.a(MoonClass_sjImpl_sp.b(x, y, width, height, color));
        renderer.render();
    }

    @Override
    public void gradient_rect(float x, float y, float width, float height, int fromColor, int toColor, boolean vertical) {
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.GRADIENT).tm();
        renderer.a(MoonClass_sjImpl_sn.a(x, y, width, height, fromColor, toColor, vertical));
        renderer.render();
    }

    @Override
    public void rounded_rect(float x, float y, float width, float height, float radius, int color) {
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.ROUNDED_RECTANGLE).tm();
        renderer.a(MoonClass_sjImpl_sq.a(x, y, width, height, radius, color));
        renderer.render();
    }

    @Override
    public void outline_rounded_rect(float x, float y, float width, float height, float radius, float thickness, int color) {
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.OUTLINE_ROUNDED_RECTANGLE).tm();
        renderer.a(MoonClass_sjImpl_so.a(x, y, width, height, radius, thickness, color));
        renderer.render();
    }

    @Override
    public void triangle(float topX, float topY, float leftX, float leftY, float rightX, float rightY, int color) {
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.TRIANGLE).tm();
        renderer.a(MoonClass_sjImpl_sx.b(topX, topY, leftX, leftY, rightX, rightY, color));
        renderer.render();
    }

    @Override
    public void minecraft_text(String text, float x, float y, int color, boolean shadow) {
        if (shadow) {
            Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(text, x, y, color);
        } else {
            Minecraft.getMinecraft().fontRendererObj.b(text, x, y, color);
        }
    }

    @Override
    public void text(CustomFontType fontType, String text, float size, float x, float y, int color, boolean shadow) {
        RobotoMediumEnum_uq fontEnum = MoonClass_xz.a(fontType);
        MoonClass_un font = MoonClass_ah.aJ().aP().a(fontEnum);
        MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.MSDF).b(font).tm();
        if (shadow) {
            font.b(renderer, text, size, x, y, color);
        } else {
            font.c(renderer, text, size, x, y, color);
        }

        renderer.render();
    }
}
