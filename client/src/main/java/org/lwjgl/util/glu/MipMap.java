package org.lwjgl.util.glu;

import java.nio.ByteBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class MipMap extends Util {
    public static int gluBuild2DMipmaps(int target, int components, int width, int height, int format, int type, ByteBuffer data) {
        if (width >= 1 && height >= 1) {
            int bpp = bytesPerPixel(format, type);
            if (bpp == 0) {
                return 100900;
            }

            int maxSize = GL11.glGetInteger(3379);
            int w = nearestPower(width);
            if (w > maxSize) {
                w = maxSize;
            }

            int h = nearestPower(height);
            if (h > maxSize) {
                h = maxSize;
            }

            PixelStoreState pss = new PixelStoreState();
            GL11.glPixelStorei(3330, 0);
            GL11.glPixelStorei(3333, 1);
            GL11.glPixelStorei(3331, 0);
            GL11.glPixelStorei(3332, 0);
            int error = 0;
            boolean done = false;
            ByteBuffer image;
            if (w == width && h == height) {
                image = data;
            } else {
                image = BufferUtils.createByteBuffer((w + 4) * h * bpp);
                int scaleErr = gluScaleImage(format, width, height, type, data, w, h, type, image);
                if (scaleErr != 0) {
                    error = scaleErr;
                    done = true;
                }

                GL11.glPixelStorei(3314, 0);
                GL11.glPixelStorei(3317, 1);
                GL11.glPixelStorei(3315, 0);
                GL11.glPixelStorei(3316, 0);
            }

            ByteBuffer buffer = null;
            ByteBuffer buffer2 = null;

            for (int level = 0; !done; level++) {
                if (image != data) {
                    GL11.glPixelStorei(3314, 0);
                    GL11.glPixelStorei(3317, 1);
                    GL11.glPixelStorei(3315, 0);
                    GL11.glPixelStorei(3316, 0);
                }

                GL11.glTexImage2D(target, level, components, w, h, 0, format, type, image);
                if (w == 1 && h == 1) {
                    break;
                }

                int newWidth = w < 2 ? 1 : w >> 1;
                int newHeight = h < 2 ? 1 : h >> 1;
                ByteBuffer newImage;
                if (buffer == null) {
                    newImage = buffer = BufferUtils.createByteBuffer((newWidth + 4) * newHeight * bpp);
                } else if (buffer2 == null) {
                    newImage = buffer2 = BufferUtils.createByteBuffer((newWidth + 4) * newHeight * bpp);
                } else {
                    newImage = buffer2;
                }

                int mipScaleErr = gluScaleImage(format, w, h, type, image, newWidth, newHeight, type, newImage);
                if (mipScaleErr != 0) {
                    error = mipScaleErr;
                    done = true;
                }

                image = newImage;
                if (buffer2 != null) {
                    buffer2 = buffer;
                }

                w = newWidth;
                h = newHeight;
            }

            pss.save();
            return error;
        } else {
            return 100901;
        }
    }

    public static int gluScaleImage(int format, int widthIn, int heightIn, int typeIn, ByteBuffer dataIn, int widthOut, int heightOut, int typeOut, ByteBuffer dataOut) {
        int components = compPerPix(format);
        if (components == -1) {
            return 100900;
        }

        float[] tempIn = new float[widthIn * heightIn * components];
        float[] tempOut = new float[widthOut * heightOut * components];
        byte sizeIn;
        switch (typeIn) {
            case 5121:
                sizeIn = 1;
                break;
            case 5126:
                sizeIn = 4;
                break;
            default:
                return 1280;
        }

        byte sizeOut;
        switch (typeOut) {
            case 5121:
                sizeOut = 1;
                break;
            case 5126:
                sizeOut = 4;
                break;
            default:
                return 1280;
        }

        PixelStoreState pss = new PixelStoreState();
        int rowlen;
        if (pss.unpackRowLength > 0) {
            rowlen = pss.unpackRowLength;
        } else {
            rowlen = widthIn;
        }

        int rowstride;
        if (sizeIn >= pss.unpackAlignment) {
            rowstride = components * rowlen;
        } else {
            rowstride = pss.unpackAlignment / sizeIn * ceil(components * rowlen * sizeIn, pss.unpackAlignment);
        }

        switch (typeIn) {
            case 5121:
                int dstIdxByte = 0;
                dataIn.rewind();

                for (int inRowByte = 0; inRowByte < heightIn; inRowByte++) {
                    int srcOffsetByte = inRowByte * rowstride + pss.unpackSkipRows * rowstride + pss.unpackSkipPixels * components;

                    for (int inColByte = 0; inColByte < widthIn * components; inColByte++) {
                        tempIn[dstIdxByte++] = dataIn.get(srcOffsetByte++) & 0xFF;
                    }
                }
                break;
            case 5126:
                int dstIdxFloat = 0;
                dataIn.rewind();

                for (int inRowFloat = 0; inRowFloat < heightIn; inRowFloat++) {
                    int srcOffsetFloat = 4 * (inRowFloat * rowstride + pss.unpackSkipRows * rowstride + pss.unpackSkipPixels * components);

                    for (int inColFloat = 0; inColFloat < widthIn * components; inColFloat++) {
                        tempIn[dstIdxFloat++] = dataIn.getFloat(srcOffsetFloat);
                        srcOffsetFloat += 4;
                    }
                }
                break;
            default:
                return 100900;
        }

        float sx = (float)widthIn / widthOut;
        float sy = (float)heightIn / heightOut;
        float[] c = new float[components];

        for (int i = 0; i < heightOut; i++) {
            for (int j = 0; j < widthOut; j++) {
                int x1 = (int)(j * sx);
                int x2 = (int)((j + 1) * sx);
                int y1 = (int)(i * sy);
                int y2 = (int)((i + 1) * sy);
                int counts = 0;

                for (int k = 0; k < components; k++) {
                    c[k] = 0.0F;
                }

                for (int ix = x1; ix < x2; ix++) {
                    for (int iy = y1; iy < y2; iy++) {
                        int srcPixelIdx = (iy * widthIn + ix) * components;

                        for (int ic = 0; ic < components; ic++) {
                            c[ic] += tempIn[srcPixelIdx + ic];
                        }

                        counts++;
                    }
                }

                int dstPixelIdx = (i * widthOut + j) * components;
                if (counts == 0) {
                    int nearestIdx = (y1 * widthIn + x1) * components;

                    for (int nc = 0; nc < components; nc++) {
                        tempOut[dstPixelIdx++] = tempIn[nearestIdx + nc];
                    }
                } else {
                    for (int ac = 0; ac < components; ac++) {
                        tempOut[dstPixelIdx++] = c[ac] / counts;
                    }
                }
            }
        }

        if (pss.packRowLength > 0) {
            rowlen = pss.packRowLength;
        } else {
            rowlen = widthOut;
        }

        if (sizeOut >= pss.packAlignment) {
            rowstride = components * rowlen;
        } else {
            rowstride = pss.packAlignment / sizeOut * ceil(components * rowlen * sizeOut, pss.packAlignment);
        }

        switch (typeOut) {
            case 5121:
                int srcIdxByte = 0;

                for (int outRowByte = 0; outRowByte < heightOut; outRowByte++) {
                    int dstOffsetByte = outRowByte * rowstride + pss.packSkipRows * rowstride + pss.packSkipPixels * components;

                    for (int outColByte = 0; outColByte < widthOut * components; outColByte++) {
                        dataOut.put(dstOffsetByte++, (byte)tempOut[srcIdxByte++]);
                    }
                }
                break;
            case 5126:
                int srcIdxFloat = 0;

                for (int outRowFloat = 0; outRowFloat < heightOut; outRowFloat++) {
                    int dstOffsetFloat = 4 * (outRowFloat * rowstride + pss.unpackSkipRows * rowstride + pss.unpackSkipPixels * components);

                    for (int outColFloat = 0; outColFloat < widthOut * components; outColFloat++) {
                        dataOut.putFloat(dstOffsetFloat, tempOut[srcIdxFloat++]);
                        dstOffsetFloat += 4;
                    }
                }
                break;
            default:
                return 100900;
        }

        return 0;
    }
}
