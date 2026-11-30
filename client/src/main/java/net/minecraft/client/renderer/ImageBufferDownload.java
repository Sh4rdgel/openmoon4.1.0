package net.minecraft.client.renderer;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public class ImageBufferDownload implements IImageBuffer {
    private int[] imageData;
    private int imageWidth;
    private int imageHeight;

    @Override
    public BufferedImage parseUserSkin(BufferedImage image) {
        if (image == null) {
            return null;
        }

        this.imageWidth = 64;
        this.imageHeight = 64;
        int width = image.getWidth();
        int height = image.getHeight();

        byte scale;
        for (scale = 1; this.imageWidth < width || this.imageHeight < height; scale *= 2) {
            this.imageWidth *= 2;
            this.imageHeight *= 2;
        }

        BufferedImage bufferedimage = new BufferedImage(this.imageWidth, this.imageHeight, 2);
        Graphics graphics = bufferedimage.getGraphics();
        graphics.drawImage(image, 0, 0, null);
        if (image.getHeight() == 32 * scale) {
            graphics.drawImage(bufferedimage, 24 * scale, 48 * scale, 20 * scale, 52 * scale, 4 * scale, 16 * scale, 8 * scale, 20 * scale, null);
            graphics.drawImage(bufferedimage, 28 * scale, 48 * scale, 24 * scale, 52 * scale, 8 * scale, 16 * scale, 12 * scale, 20 * scale, null);
            graphics.drawImage(bufferedimage, 20 * scale, 52 * scale, 16 * scale, 64 * scale, 8 * scale, 20 * scale, 12 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 24 * scale, 52 * scale, 20 * scale, 64 * scale, 4 * scale, 20 * scale, 8 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 28 * scale, 52 * scale, 24 * scale, 64 * scale, 0, 20 * scale, 4 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 32 * scale, 52 * scale, 28 * scale, 64 * scale, 12 * scale, 20 * scale, 16 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 40 * scale, 48 * scale, 36 * scale, 52 * scale, 44 * scale, 16 * scale, 48 * scale, 20 * scale, null);
            graphics.drawImage(bufferedimage, 44 * scale, 48 * scale, 40 * scale, 52 * scale, 48 * scale, 16 * scale, 52 * scale, 20 * scale, null);
            graphics.drawImage(bufferedimage, 36 * scale, 52 * scale, 32 * scale, 64 * scale, 48 * scale, 20 * scale, 52 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 40 * scale, 52 * scale, 36 * scale, 64 * scale, 44 * scale, 20 * scale, 48 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 44 * scale, 52 * scale, 40 * scale, 64 * scale, 40 * scale, 20 * scale, 44 * scale, 32 * scale, null);
            graphics.drawImage(bufferedimage, 48 * scale, 52 * scale, 44 * scale, 64 * scale, 52 * scale, 20 * scale, 56 * scale, 32 * scale, null);
        }

        graphics.dispose();
        this.imageData = ((DataBufferInt)bufferedimage.getRaster().getDataBuffer()).getData();
        this.setAreaOpaque(0, 0, 32 * scale, 16 * scale);
        this.setAreaTransparent(32 * scale, 0, 64 * scale, 32 * scale);
        this.setAreaOpaque(0, 16 * scale, 64 * scale, 32 * scale);
        this.setAreaTransparent(0, 32 * scale, 16 * scale, 48 * scale);
        this.setAreaTransparent(16 * scale, 32 * scale, 40 * scale, 48 * scale);
        this.setAreaTransparent(40 * scale, 32 * scale, 56 * scale, 48 * scale);
        this.setAreaTransparent(0, 48 * scale, 16 * scale, 64 * scale);
        this.setAreaOpaque(16 * scale, 48 * scale, 48 * scale, 64 * scale);
        this.setAreaTransparent(48 * scale, 48 * scale, 64 * scale, 64 * scale);
        return bufferedimage;
    }

    @Override
    public void skinAvailable() {
    }

    private void setAreaTransparent(int p_78434_1_, int p_78434_2_, int p_78434_3_, int p_78434_4_) {
        if (!this.hasTransparency(p_78434_1_, p_78434_2_, p_78434_3_, p_78434_4_)) {
            for (int i = p_78434_1_; i < p_78434_3_; i++) {
                for (int j = p_78434_2_; j < p_78434_4_; j++) {
                    this.imageData[i + j * this.imageWidth] = this.imageData[i + j * this.imageWidth] & 16777215;
                }
            }
        }
    }

    private void setAreaOpaque(int p_78433_1_, int p_78433_2_, int p_78433_3_, int p_78433_4_) {
        for (int i = p_78433_1_; i < p_78433_3_; i++) {
            for (int j = p_78433_2_; j < p_78433_4_; j++) {
                this.imageData[i + j * this.imageWidth] = this.imageData[i + j * this.imageWidth] | 0xFF000000;
            }
        }
    }

    private boolean hasTransparency(int p_78435_1_, int p_78435_2_, int p_78435_3_, int p_78435_4_) {
        for (int i = p_78435_1_; i < p_78435_3_; i++) {
            for (int j = p_78435_2_; j < p_78435_4_; j++) {
                int k = this.imageData[i + j * this.imageWidth];
                if ((k >> 24 & 0xFF) < 128) {
                    return true;
                }
            }
        }

        return false;
    }
}
