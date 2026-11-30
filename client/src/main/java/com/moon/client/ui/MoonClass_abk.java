package com.moon.client.ui;

import com.moon.client.render.MoonClass_sjImpl_sw;
import com.moon.client.render.QuadTextureTemplate;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.target.SwordEnum_ze;
import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class MoonClass_abk {
    private static final float Wt = 0.14F;
    private static final float Wu = 1.0F;
    private static final float Wv = 0.8F;
    private static final float Ww = 0.6F;

    public static MoonClass_qg kH() {
        return MoonClass_qg.tf().b(RectangleEnum_sk.TEXTURE_COL).tm();
    }

    public static void j(MoonClass_qg batch) {
        GlStateManager.enableBlend();
        Minecraft.getMinecraft().getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        batch.render();
        GlStateManager.bindTexture(0);
    }

    public static void a(MoonClass_qg batch, SwordEnum_ze itemType, float x, float y, float size, float alpha) {
        TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
        if (textureMap != null) {
            float padding = size * 0.14F;

            for (SwordEnum_ze.SpriteData_a spriteData : itemType.icon()) {
                TextureAtlasSprite sprite = textureMap.getAtlasSprite(spriteData.sprite());
                if (sprite != null) {
                    if (spriteData.cube()) {
                        a(batch, sprite, spriteData.tint(), x + padding, y + padding, size - padding * 2.0F, alpha);
                    } else {
                        batch.a(
                            MoonClass_sjImpl_sw.a(
                                x + padding,
                                y + padding,
                                x + size - padding,
                                y + size - padding,
                                sprite.getMinU(),
                                sprite.getMinV(),
                                sprite.getMaxU(),
                                sprite.getMaxV(),
                                b(spriteData.tint(), 1.0F, alpha)
                            )
                        );
                    }
                }
            }
        }
    }

    private static void a(MoonClass_qg batch, TextureAtlasSprite sprite, int tint, float x, float y, float size, float alpha) {
        float halfWidth = size * 0.47F;
        float centerX = x + size / 2.0F;
        float leftX = centerX - halfWidth;
        float rightX = centerX + halfWidth;
        float topY = y;
        float bottomY = y + size;
        float quarterHeight = size * 0.25F;
        float upperMidY = topY + quarterHeight;
        float centerY = topY + quarterHeight * 2.0F;
        float lowerMidY = bottomY - quarterHeight;
        QuadTextureTemplate.QuadTextureTemplateBuilder builder = QuadTextureTemplate.builder()
            .s0(sprite.getMinU())
            .t0(sprite.getMinV())
            .s1(sprite.getMaxU())
            .t1(sprite.getMaxV());
        batch.a(builder.topLeftX(leftX).topLeftY(upperMidY).topRightX(centerX).topRightY(topY).bottomRightX(rightX).bottomRightY(upperMidY).bottomLeftX(centerX).bottomLeftY(centerY).color(b(tint, 1.0F, alpha)).build());
        batch.a(builder.topLeftX(leftX).topLeftY(upperMidY).topRightX(centerX).topRightY(centerY).bottomRightX(centerX).bottomRightY(bottomY).bottomLeftX(leftX).bottomLeftY(lowerMidY).color(b(tint, 0.8F, alpha)).build());
        batch.a(builder.topLeftX(centerX).topLeftY(centerY).topRightX(rightX).topRightY(upperMidY).bottomRightX(rightX).bottomRightY(lowerMidY).bottomLeftX(centerX).bottomLeftY(bottomY).color(b(tint, 0.6F, alpha)).build());
    }

    private static int b(int color, float shade, float alpha) {
        int red = (int)((color >> 16 & 0xFF) * shade);
        int green = (int)((color >> 8 & 0xFF) * shade);
        int blue = (int)((color & 0xFF) * shade);
        return MoonClass_aai.a(red << 16 | green << 8 | blue, (color >>> 24) / 255.0F * alpha);
    }
}
