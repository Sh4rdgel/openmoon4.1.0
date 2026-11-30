package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.optifine.util.TextureUtils;

public class NaturalTextures {
    private static NaturalProperties[] propertiesByIndex = new NaturalProperties[0];

    public static void update() {
        propertiesByIndex = new NaturalProperties[0];
        if (Config.isSmoothBiomes()) {
            String var0 = "optifine/natural.properties";

            try {
                ResourceLocation var1 = new ResourceLocation(var0);
                if (!Config.isFromDefaultResourcePack(var1)) {
                    Config.warn("NaturalTextures: configuration \"" + var0 + "\" not found");
                    return;
                }

                boolean var2 = Config.hasResource(var1);
                InputStream var3 = Config.getResourceStream(var1);
                ArrayList var4 = new ArrayList(256);
                String var5 = Config.readInputStream(var3);
                var3.close();
                String[] var6 = Config.tokenize(var5, "\n\r");
                if (var2) {
                    Config.warn("Natural Textures: Parsing default configuration \"" + var0 + "\"");
                    Config.warn("Natural Textures: Valid only for textures from default resource pack");
                } else {
                    Config.warn("Natural Textures: Parsing configuration \"" + var0 + "\"");
                }

                TextureMap var7 = TextureUtils.getTextureMapBlocks();

                for (String var11 : var6) {
                    String var12 = var11.trim();
                    if (!var12.startsWith("#")) {
                        String[] var13 = Config.tokenize(var12, "=");
                        if (var13.length != 2) {
                            Config.error("Natural Textures: Invalid \"" + var0 + "\" line: " + var12);
                        } else {
                            String var14 = var13[0].trim();
                            String var15 = var13[1].trim();
                            TextureAtlasSprite var16 = var7.getSpriteSafe("minecraft:blocks/" + var14);
                            if (var16 == null) {
                                Config.error("Natural Textures: Texture not found: \"" + var0 + "\" line: " + var12);
                            } else {
                                int var17 = var16.getIndexInMap();
                                if (var17 < 0) {
                                    Config.error("Natural Textures: Invalid \"" + var0 + "\" line: " + var12);
                                } else {
                                    if (var2 && !Config.hasResource(new ResourceLocation("textures/blocks/" + var14 + ".png"))) {
                                        return;
                                    }

                                    NaturalProperties var18 = new NaturalProperties(var15);
                                    if (var18.isValid()) {
                                        while (var4.size() <= var17) {
                                            var4.add(null);
                                        }

                                        var4.set(var17, var18);
                                        Config.warn("NaturalTextures: " + var14 + " = " + var15);
                                    }
                                }
                            }
                        }
                    }
                }

                propertiesByIndex = (NaturalProperties[])var4.toArray(new NaturalProperties[0]);
            } catch (FileNotFoundException var19) {
                Config.error("NaturalTextures: configuration \"" + var0 + "\" not found");
            } catch (Exception var20) {
                var20.printStackTrace();
            }
        }
    }

    public static BakedQuad getNaturalTexture(BlockPos var0, BakedQuad var1) {
        TextureAtlasSprite var2 = var1.getSprite();
        if (var2 == null) {
            return var1;
        }

        NaturalProperties var3 = getNaturalProperties(var2);
        if (var3 == null) {
            return var1;
        }

        int var4 = ConnectedTextures.getSide(var1.getFace());
        int var5 = Config.getRandom(var0, var4);
        int var6 = 0;
        boolean var7 = false;
        if (var3.rotation > 1) {
            var6 = var5 & 3;
        }

        if (var3.rotation == 2) {
            var6 = var6 / 2 * 2;
        }

        if (var3.flip) {
            var7 = (var5 & 4) != 0;
        }

        return var3.getQuad(var1, var6, var7);
    }

    public static NaturalProperties getNaturalProperties(TextureAtlasSprite var0) {
        if (!(var0 instanceof TextureAtlasSprite)) {
            return null;
        }

        int var1 = var0.getIndexInMap();
        return var1 >= 0 && var1 < propertiesByIndex.length ? propertiesByIndex[var1] : null;
    }
}
