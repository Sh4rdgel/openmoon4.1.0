package com.moon.client.render;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import lombok.Generated;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class SlugDataTexture {
    public static final int Kh = 4096;
    private static final TaggedLogger Ki = Logger.tag("engine/font/slug/texture");
    private static final int Kj = 16;
    private final SlugFloatBuffer Kk;
    private final boolean Kl;
    private int id;
    private int Km;
    private int Kn;

    public SlugDataTexture(SlugFloatBuffer buffer, boolean halfFloat) {
        this.Kk = buffer;
        this.Kl = halfFloat;
    }

    public void wG() {
        int texelCount = this.Kk.wE();
        if (this.id == 0 || this.Kn != texelCount) {
            int requiredRows = Math.max(1, (texelCount + 4096 - 1) / 4096);
            if (this.id == 0 || requiredRows > this.Km) {
                this.ar(requiredRows);
            }

            int uploadedRows = this.Kn / 4096;
            int dirtyRows = requiredRows - uploadedRows;
            if (dirtyRows > 0 && texelCount > 0) {
                this.l(uploadedRows, dirtyRows);
            }

            this.Kn = texelCount;
        }
    }

    private void ar(int requiredRows) {
        int maxTexSize = GL11.glGetInteger(3379);
        int targetRows = Math.max(16, Integer.highestOneBit(requiredRows - 1) << 1);
        if (targetRows > maxTexSize) {
            Ki.error("Slug data texture needs {} rows but the GPU only supports {}", targetRows, maxTexSize);
            targetRows = maxTexSize;
        }

        if (this.id != 0) {
            GlStateManager.deleteTexture(this.id);
        }

        this.id = GlStateManager.getBoundTexture();
        this.Km = targetRows;
        this.Kn = 0;
        GlStateManager.bindTexture(this.id);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GL11.glTexImage2D(3553, 0, this.Kl ? 34842 : 34836, 4096, targetRows, 0, 6408, this.Kl ? 5131 : 5126, (ByteBuffer) null);
        GlStateManager.bindTexture(0);
    }

    private void l(int startRow, int rowCount) {
        int uploadRows = Math.min(rowCount, this.Km - startRow);
        if (uploadRows > 0) {
            int floatOffset = startRow * 4096 * 4;
            int totalFloats = uploadRows * 4096 * 4;
            int copyCount = Math.min(totalFloats, this.Kk.size() - floatOffset);
            float[] data = this.Kk.wF();
            GlStateManager.bindTexture(this.id);
            if (this.Kl) {
                ShortBuffer halfBuf = MemoryUtil.memCallocShort(totalFloats);

                for (int i = 0; i < copyCount; i++) {
                    halfBuf.put(i, Float.floatToFloat16(data[floatOffset + i]));
                }

                GL11.glTexSubImage2D(3553, 0, 0, startRow, 4096, uploadRows, 6408, 5131, halfBuf);
                MemoryUtil.memFree(halfBuf);
            } else {
                FloatBuffer floatBuf = MemoryUtil.memCallocFloat(totalFloats);
                floatBuf.put(0, data, floatOffset, copyCount);
                GL11.glTexSubImage2D(3553, 0, 0, startRow, 4096, uploadRows, 6408, 5126, floatBuf);
                MemoryUtil.memFree(floatBuf);
            }

            GlStateManager.bindTexture(0);
        }
    }

    @Generated
    public int sO() {
        return this.id;
    }
}
