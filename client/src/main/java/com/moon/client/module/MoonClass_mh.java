package com.moon.client.module;
import lombok.Getter;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.Validate;

public class MoonClass_mh {
    private static final Minecraft pj = Minecraft.getMinecraft();
    @Getter
    private final ResourceLocation pk;
    @Getter
    private final ServerData pl;
    @Getter
    private DynamicTexture pm;
    @Getter
    private boolean pn = false;

    public MoonClass_mh(ServerData serverData) {
        this.pl = serverData;
        this.pk = new ResourceLocation("servers/" + serverData.serverIP + "/icon");
        ITextureObject texture = pj.getTextureManager().getTexture(this.pk);
        if (texture != null) {
            this.pm = (DynamicTexture)texture;
        }

        this.jQ();
    }

    private void jQ() {
        if (this.pl.getBase64EncodedIconData() == null) {
            pj.getTextureManager().deleteTexture(this.pk);
        } else {
            ByteBuf encodedBuffer = Unpooled.copiedBuffer(this.pl.getBase64EncodedIconData(), Charsets.UTF_8);
            ByteBuf decodedBuffer = Base64.decode(encodedBuffer);

            BufferedImage image;
            label68: {
                try {
                    image = TextureUtil.readBufferedImage(new ByteBufInputStream(decodedBuffer));
                    Validate.validState(image.getWidth() == 64, "Must be 64 pixels wide");
                    Validate.validState(image.getHeight() == 64, "Must be 64 pixels high");
                    break label68;
                } catch (Throwable throwable) {
                    this.pn = false;
                    this.pl.setBase64EncodedIconData(null);
                } finally {
                    encodedBuffer.release();
                    decodedBuffer.release();
                }

                return;
            }

            if (this.pm == null) {
                DynamicTexture dynamicTexture = new DynamicTexture(image.getWidth(), image.getHeight());
                pj.getTextureManager().loadTexture(this.pk, dynamicTexture);
            }

            if (this.pm == null) {
                return;
            }

            image.getRGB(0, 0, image.getWidth(), image.getHeight(), this.pm.getTextureData(), 0, image.getWidth());
            this.pm.updateDynamicTexture();
            this.pn = true;
        }
    }
}
