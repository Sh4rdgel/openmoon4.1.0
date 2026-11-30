package net.optifine.shaders;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import org.apache.commons.io.IOUtils;

public class SimpleShaderTexture extends AbstractTexture {
    private final String texturePath;
    private static final IMetadataSerializer METADATA_SERIALIZER = makeMetadataSerializer();

    public SimpleShaderTexture(String var1) {
        this.texturePath = var1;
    }

    @Override
    public void loadTexture(IResourceManager var1) throws IOException {
        this.deleteGlTexture();
        InputStream var2 = Shaders.getShaderPackResourceStream(this.texturePath);
        if (var2 == null) {
            throw new FileNotFoundException("Shader texture not found: " + this.texturePath);
        }

        try {
            BufferedImage var3 = TextureUtil.readBufferedImage(var2);
            TextureMetadataSection var4 = loadTextureMetadataSection(this.texturePath, new TextureMetadataSection(false, false, new ArrayList<>()));
            TextureUtil.uploadTextureImageAllocate(this.getGlTextureId(), var3, var4.getTextureBlur(), var4.getTextureClamp());
        } finally {
            IOUtils.closeQuietly(var2);
        }
    }

    public static TextureMetadataSection loadTextureMetadataSection(String var0, TextureMetadataSection var1) {
        String var2 = var0 + ".mcmeta";
        String var3 = "texture";
        InputStream var4 = Shaders.getShaderPackResourceStream(var2);
        if (var4 != null) {
            BufferedReader var5 = new BufferedReader(new InputStreamReader(var4));

            TextureMetadataSection var6;
            try {
                JsonObject var7 = JsonParser.parseReader(var5).getAsJsonObject();
                TextureMetadataSection var8 = METADATA_SERIALIZER.parseMetadataSection(var3, var7);
                if (var8 == null) {
                    return var1;
                }

                var6 = var8;
            } catch (RuntimeException var13) {
                SMCLog.warning("Error reading metadata: " + var2);
                SMCLog.warning(var13.getClass().getName() + ": " + var13.getMessage());
                return var1;
            } finally {
                IOUtils.closeQuietly(var5);
                IOUtils.closeQuietly(var4);
            }

            return var6;
        } else {
            return var1;
        }
    }

    private static IMetadataSerializer makeMetadataSerializer() {
        IMetadataSerializer var0 = new IMetadataSerializer();
        var0.registerMetadataSectionType(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
        var0.registerMetadataSectionType(new FontMetadataSectionSerializer(), FontMetadataSection.class);
        var0.registerMetadataSectionType(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
        var0.registerMetadataSectionType(new PackMetadataSectionSerializer(), PackMetadataSection.class);
        var0.registerMetadataSectionType(new LanguageMetadataSectionSerializer(), LanguageMetadataSection.class);
        return var0;
    }
}
