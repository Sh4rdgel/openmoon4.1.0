package com.moon.client.render;
import lombok.Getter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.InputStream;
import java.io.InputStreamReader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_va {
    private static final TaggedLogger Jp = Logger.tag("engine/font/msdf/provider");
    private static final Gson Jq = new GsonBuilder().setPrettyPrinting().create();
    private static final String Jr = "/engine/font/msdf/%s";
    @Getter
    private MoonClass_vb Js;
    @Getter
    private ResourceLocation Jt;
    @Getter
    private MoonClass_uw Ju;

    public void aR(String fontName) {
        InputStream stream = this.getClass().getResourceAsStream(String.format("/engine/font/msdf/%s", fontName + ".json"));
        if (stream == null) {
            Jp.error("Could not read msdf font file " + fontName + ".json");
        } else {
            try {
                this.Jt = new ResourceLocation(fontName + ".png");
                Minecraft.getMinecraft().getTextureManager().bindTexture(this.Jt);
                GL11.glTexParameterf(3553, 10241, 9729.0F);
                GL11.glTexParameterf(3553, 10240, 9729.0F);
                GlStateManager.bindTexture(0);
                this.Ju = Jq.fromJson(new InputStreamReader(stream), MoonClass_uw.class);
                if (this.Ju == null) {
                    Jp.error("Could not parse font info " + fontName + ".json");
                }
            } catch (Exception exception) {
                Jp.error("Could not parse font info " + fontName + ".json", new Object[]{exception});
            }

            this.Js = new MoonClass_vb(this, fontName);
            this.Js.xq();
        }
    }
}
