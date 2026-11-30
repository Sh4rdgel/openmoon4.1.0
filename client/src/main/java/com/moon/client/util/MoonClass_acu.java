package com.moon.client.util;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class MoonClass_acu {
    public static double c(double target, double current, double factor) {
        return current + (target - current) * factor;
    }

    public static void c(float x, float y, float width, float height, int color) {
        if (width < 0.0F) {
            width = -width;
            x -= width;
        }

        if (height < 0.0F) {
            height = -height;
            y -= height;
        }

        GlStateManager.enableBlend();
        GlStateManager.disableLighting();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        aY(color);
        GL11.glBegin(7);
        GL11.glVertex2f(x, y + height);
        GL11.glVertex2f(x + width, y + height);
        GL11.glVertex2f(x + width, y);
        GL11.glVertex2f(x, y);
        GL11.glEnd();
        GlStateManager.enableLighting();
        GlStateManager.disableBlend();
        GlStateManager.resetColor();
    }

    public static void a(float x, float y, float width, float height, float thickness, int color, boolean extendCorners, float extension) {
        float cornerWidth = width / 4.0F;
        float cornerHeight = height / 4.0F;
        float rightSegmentX = x + width - (cornerWidth + (extendCorners ? extension : 0.0F));
        float bottomSegmentY = y + height - (cornerHeight + (extendCorners ? extension : 0.0F));
        c(x, y, cornerWidth + (extendCorners ? extension : 0.0F), thickness, color);
        c(rightSegmentX, y, cornerWidth, thickness, color);
        c(x, y + height - thickness, cornerWidth + (extendCorners ? extension : 0.0F), thickness, color);
        c(rightSegmentX, y + height - thickness, cornerWidth, thickness, color);
        c(x, y, thickness, cornerHeight + (extendCorners ? extension : 0.0F), color);
        c(x + width - thickness, y, thickness, cornerHeight + (extendCorners ? extension : 0.0F), color);
        c(x, bottomSegmentY, thickness, cornerHeight, color);
        c(x + width - thickness, bottomSegmentY, thickness, cornerHeight, color);
    }

    public static void aY(int color) {
        float red = (color >> 16 & 0xFF) / 255.0F;
        float green = (color >> 8 & 0xFF) / 255.0F;
        float blue = (color & 0xFF) / 255.0F;
        float alpha = (color >> 24 & 0xFF) / 255.0F;
        GL11.glColor4f(red, green, blue, alpha);
    }
}
