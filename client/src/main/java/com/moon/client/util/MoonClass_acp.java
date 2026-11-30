package com.moon.client.util;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public class MoonClass_acp {
    private static final byte[] ZB = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
    private static final int ZC = 1229472850;
    private static final int ZD = 1347179589;
    private static final int ZE = 1951551059;
    private static final int ZF = 1229209940;
    private static final int ZG = 1229278788;
    private static final byte ZH = 0;
    private static final byte ZI = 2;
    private static final byte ZJ = 3;
    private static final byte ZK = 4;
    private static final byte ZL = 6;
    private final InputStream ZM;
    private final CRC32 ZN;
    private final byte[] ZO;
    private int ZP;
    private int ZQ;
    private int ZR;
    private int width;
    private int height;
    private int ZS;
    private int ZT;
    private int ZU;
    private byte[] ZV;
    private byte[] ZW;
    private byte[] ZX;

    public MoonClass_acp(InputStream input) throws IOException {
        this.ZM = input;
        this.ZN = new CRC32();
        this.ZO = new byte[4096];
        this.b(this.ZO, 0, ZB.length);
        if (!b(this.ZO)) {
            throw new IOException("Not a valid PNG file");
        }

        this.aW(1229472850);
        this.Ej();
        this.Em();

        while (true) {
            this.En();
            switch (this.ZQ) {
                case 1229209940:
                    if (this.ZT == 3 && this.ZV == null) {
                        throw new IOException("Missing PLTE chunk");
                    }

                    return;
                case 1347179589:
                    this.Ek();
                    break;
                case 1951551059:
                    this.El();
            }

            this.Em();
        }
    }

    public int Ee() {
        return this.height;
    }

    public int Ef() {
        return this.width;
    }

    public boolean Eg() {
        return this.ZT == 6 || this.ZT == 4;
    }

    public boolean Eh() {
        return this.Eg() || this.ZW != null || this.ZX != null;
    }

    public boolean Ei() {
        return this.ZT == 6 || this.ZT == 2 || this.ZT == 3;
    }

    public void a(byte red, byte green, byte blue) {
        if (this.Eg()) {
            throw new UnsupportedOperationException("image has an alpha channel");
        }

        byte[] palette = this.ZV;
        if (palette == null) {
            this.ZX = new byte[]{0, red, 0, green, 0, blue};
        } else {
            this.ZW = new byte[palette.length / 3];
            byte paletteOffset = 0;

            for (int alphaIndex = 0; paletteOffset < palette.length; alphaIndex++) {
                if (palette[paletteOffset] != red || palette[paletteOffset + 1] != green || palette[paletteOffset + 2] != blue) {
                    this.ZW[alphaIndex] = -1;
                }

                paletteOffset += 3;
            }
        }
    }

    public MoonClass_acp.AlphaType a(MoonClass_acp.AlphaType format) {
        switch (this.ZT) {
            case 0:
                switch (format) {
                    case ALPHA:
                    case LUMINANCE:
                        return format;
                    default:
                        return MoonClass_acp.AlphaType.LUMINANCE;
                }
            case 1:
            case 5:
            default:
                throw new UnsupportedOperationException("Not yet implemented");
            case 2:
                switch (format) {
                    case RGB:
                    case RGBA:
                    case BGRA:
                    case ABGR:
                        return format;
                    default:
                        return MoonClass_acp.AlphaType.RGB;
                }
            case 3:
                switch (format) {
                    case RGBA:
                    case BGRA:
                    case ABGR:
                        return format;
                    default:
                        return MoonClass_acp.AlphaType.RGBA;
                }
            case 4:
                return MoonClass_acp.AlphaType.LUMINANCE_ALPHA;
            case 6:
                switch (format) {
                    case RGB:
                    case RGBA:
                    case BGRA:
                    case ABGR:
                        return format;
                    default:
                        return MoonClass_acp.AlphaType.RGBA;
                }
        }
    }

    public void a(ByteBuffer buffer, int stride, MoonClass_acp.AlphaType format) throws IOException {
        int offset = buffer.position();
        int lineSize = (this.width * this.ZS + 7) / 8 * this.ZU;
        byte[] curLine = new byte[lineSize + 1];
        byte[] prevLine = new byte[lineSize + 1];
        byte[] palLine = this.ZS < 8 ? new byte[this.width + 1] : null;
        Inflater inflater = new Inflater();

        try {
            for (int y = 0; y < this.height; y++) {
                this.a(inflater, curLine, 0, curLine.length);
                this.d(curLine, prevLine);
                buffer.position(offset + y * stride);
                label79:
                switch (this.ZT) {
                    case 0:
                        switch (format) {
                            case ALPHA:
                            case LUMINANCE:
                                this.a(buffer, curLine);
                                break label79;
                            default:
                                throw new UnsupportedOperationException("Unsupported format for this image");
                        }
                    case 1:
                    case 5:
                    default:
                        throw new UnsupportedOperationException("Not yet implemented");
                    case 2:
                        switch (format) {
                            case RGB:
                                this.a(buffer, curLine);
                                break label79;
                            case RGBA:
                                this.c(buffer, curLine);
                                break label79;
                            case BGRA:
                                this.d(buffer, curLine);
                                break label79;
                            case ABGR:
                                this.b(buffer, curLine);
                                break label79;
                            default:
                                throw new UnsupportedOperationException("Unsupported format for this image");
                        }
                    case 3:
                        switch (this.ZS) {
                            case 1:
                                this.c(curLine, palLine);
                                break;
                            case 2:
                                this.b(curLine, palLine);
                                break;
                            case 3:
                            case 5:
                            case 6:
                            case 7:
                            default:
                                throw new UnsupportedOperationException("Unsupported bitdepth for this image");
                            case 4:
                                this.a(curLine, palLine);
                                break;
                            case 8:
                                palLine = curLine;
                        }

                        switch (format) {
                            case RGBA:
                                this.i(buffer, palLine);
                                break label79;
                            case BGRA:
                                this.j(buffer, palLine);
                                break label79;
                            case ABGR:
                                this.h(buffer, palLine);
                                break label79;
                            default:
                                throw new UnsupportedOperationException("Unsupported format for this image");
                        }
                    case 4:
                        switch (format) {
                            case LUMINANCE_ALPHA:
                                this.a(buffer, curLine);
                                break label79;
                            default:
                                throw new UnsupportedOperationException("Unsupported format for this image");
                        }
                    case 6:
                        switch (format) {
                            case RGB:
                                this.g(buffer, curLine);
                                break;
                            case RGBA:
                                this.a(buffer, curLine);
                                break;
                            case BGRA:
                                this.f(buffer, curLine);
                                break;
                            case ABGR:
                                this.e(buffer, curLine);
                                break;
                            default:
                                throw new UnsupportedOperationException("Unsupported format for this image");
                        }
                }

                byte[] temp = curLine;
                curLine = prevLine;
                prevLine = temp;
            }
        } finally {
            inflater.end();
        }
    }

    public void b(ByteBuffer buffer, int stride, MoonClass_acp.AlphaType format) throws IOException {
        if (stride <= 0) {
            throw new IllegalArgumentException("stride");
        }

        int pos = buffer.position();
        int endOffset = (this.height - 1) * stride;
        buffer.position(pos + endOffset);
        this.a(buffer, -stride, format);
        buffer.position(buffer.position() + endOffset);
    }

    private void a(ByteBuffer buffer, byte[] curLine) {
        buffer.put(curLine, 1, curLine.length - 1);
    }

    private void b(ByteBuffer buffer, byte[] curLine) {
        if (this.ZX != null) {
            byte transR = this.ZX[1];
            byte transG = this.ZX[3];
            byte transB = this.ZX[5];
            byte i = 1;

            for (int len = curLine.length; i < len; i += 3) {
                byte r = curLine[i];
                byte g = curLine[i + 1];
                byte b = curLine[i + 2];
                byte a = -1;
                if (r == transR && g == transG && b == transB) {
                    a = 0;
                }

                buffer.put(a).put(b).put(g).put(r);
            }
        } else {
            byte j = 1;

            for (int lineLength = curLine.length; j < lineLength; j += 3) {
                buffer.put((byte)-1).put(curLine[j + 2]).put(curLine[j + 1]).put(curLine[j]);
            }
        }
    }

    private void c(ByteBuffer buffer, byte[] curLine) {
        if (this.ZX != null) {
            byte transR = this.ZX[1];
            byte transG = this.ZX[3];
            byte transB = this.ZX[5];
            byte i = 1;

            for (int len = curLine.length; i < len; i += 3) {
                byte r = curLine[i];
                byte g = curLine[i + 1];
                byte b = curLine[i + 2];
                byte a = -1;
                if (r == transR && g == transG && b == transB) {
                    a = 0;
                }

                buffer.put(r).put(g).put(b).put(a);
            }
        } else {
            byte j = 1;

            for (int lineLength = curLine.length; j < lineLength; j += 3) {
                buffer.put(curLine[j]).put(curLine[j + 1]).put(curLine[j + 2]).put((byte)-1);
            }
        }
    }

    private void d(ByteBuffer buffer, byte[] curLine) {
        if (this.ZX != null) {
            byte transR = this.ZX[1];
            byte transG = this.ZX[3];
            byte transB = this.ZX[5];
            byte i = 1;

            for (int len = curLine.length; i < len; i += 3) {
                byte r = curLine[i];
                byte g = curLine[i + 1];
                byte b = curLine[i + 2];
                byte a = -1;
                if (r == transR && g == transG && b == transB) {
                    a = 0;
                }

                buffer.put(b).put(g).put(r).put(a);
            }
        } else {
            byte j = 1;

            for (int lineLength = curLine.length; j < lineLength; j += 3) {
                buffer.put(curLine[j + 2]).put(curLine[j + 1]).put(curLine[j]).put((byte)-1);
            }
        }
    }

    private void e(ByteBuffer buffer, byte[] curLine) {
        byte i = 1;

        for (int len = curLine.length; i < len; i += 4) {
            buffer.put(curLine[i + 3]).put(curLine[i + 2]).put(curLine[i + 1]).put(curLine[i]);
        }
    }

    private void f(ByteBuffer buffer, byte[] curLine) {
        byte i = 1;

        for (int len = curLine.length; i < len; i += 4) {
            buffer.put(curLine[i + 2]).put(curLine[i + 1]).put(curLine[i]).put(curLine[i + 3]);
        }
    }

    private void g(ByteBuffer buffer, byte[] curLine) {
        byte i = 1;

        for (int len = curLine.length; i < len; i += 4) {
            buffer.put(curLine[i]).put(curLine[i + 1]).put(curLine[i + 2]);
        }
    }

    private void h(ByteBuffer buffer, byte[] curLine) {
        if (this.ZW != null) {
            int i = 1;

            for (int len = curLine.length; i < len; i++) {
                int idx = curLine[i] & 255;
                byte r = this.ZV[idx * 3 + 0];
                byte g = this.ZV[idx * 3 + 1];
                byte b = this.ZV[idx * 3 + 2];
                byte a = this.ZW[idx];
                buffer.put(a).put(b).put(g).put(r);
            }
        } else {
            int j = 1;

            for (int lineLength = curLine.length; j < lineLength; j++) {
                int paletteIdx = curLine[j] & 255;
                byte red = this.ZV[paletteIdx * 3 + 0];
                byte green = this.ZV[paletteIdx * 3 + 1];
                byte blue = this.ZV[paletteIdx * 3 + 2];
                byte alpha = -1;
                buffer.put(alpha).put(blue).put(green).put(red);
            }
        }
    }

    private void i(ByteBuffer buffer, byte[] curLine) {
        if (this.ZW != null) {
            int i = 1;

            for (int len = curLine.length; i < len; i++) {
                int idx = curLine[i] & 255;
                byte r = this.ZV[idx * 3 + 0];
                byte g = this.ZV[idx * 3 + 1];
                byte b = this.ZV[idx * 3 + 2];
                byte a = this.ZW[idx];
                buffer.put(r).put(g).put(b).put(a);
            }
        } else {
            int j = 1;

            for (int lineLength = curLine.length; j < lineLength; j++) {
                int paletteIdx = curLine[j] & 255;
                byte red = this.ZV[paletteIdx * 3 + 0];
                byte green = this.ZV[paletteIdx * 3 + 1];
                byte blue = this.ZV[paletteIdx * 3 + 2];
                byte alpha = -1;
                buffer.put(red).put(green).put(blue).put(alpha);
            }
        }
    }

    private void j(ByteBuffer buffer, byte[] curLine) {
        if (this.ZW != null) {
            int i = 1;

            for (int len = curLine.length; i < len; i++) {
                int idx = curLine[i] & 255;
                byte r = this.ZV[idx * 3 + 0];
                byte g = this.ZV[idx * 3 + 1];
                byte b = this.ZV[idx * 3 + 2];
                byte a = this.ZW[idx];
                buffer.put(b).put(g).put(r).put(a);
            }
        } else {
            int j = 1;

            for (int lineLength = curLine.length; j < lineLength; j++) {
                int paletteIdx = curLine[j] & 255;
                byte red = this.ZV[paletteIdx * 3 + 0];
                byte green = this.ZV[paletteIdx * 3 + 1];
                byte blue = this.ZV[paletteIdx * 3 + 2];
                byte alpha = -1;
                buffer.put(blue).put(green).put(red).put(alpha);
            }
        }
    }

    private void a(byte[] src, byte[] dst) {
        byte i = 1;

        for (int len = dst.length; i < len; i += 2) {
            int packed = src[1 + (i >> 1)] & 255;
            switch (len - i) {
                default:
                    dst[i + 1] = (byte)(packed & 15);
                case 1:
                    dst[i] = (byte)(packed >> 4);
            }
        }
    }

    private void b(byte[] src, byte[] dst) {
        byte i = 1;

        for (int len = dst.length; i < len; i += 4) {
            int packed = src[1 + (i >> 2)] & 255;
            switch (len - i) {
                default:
                    dst[i + 3] = (byte)(packed & 3);
                case 3:
                    dst[i + 2] = (byte)(packed >> 2 & 3);
                case 2:
                    dst[i + 1] = (byte)(packed >> 4 & 3);
                case 1:
                    dst[i] = (byte)(packed >> 6);
            }
        }
    }

    private void c(byte[] src, byte[] dst) {
        byte i = 1;

        for (int len = dst.length; i < len; i += 8) {
            int packed = src[1 + (i >> 3)] & 255;
            switch (len - i) {
                default:
                    dst[i + 7] = (byte)(packed & 1);
                case 7:
                    dst[i + 6] = (byte)(packed >> 1 & 1);
                case 6:
                    dst[i + 5] = (byte)(packed >> 2 & 1);
                case 5:
                    dst[i + 4] = (byte)(packed >> 3 & 1);
                case 4:
                    dst[i + 3] = (byte)(packed >> 4 & 1);
                case 3:
                    dst[i + 2] = (byte)(packed >> 5 & 1);
                case 2:
                    dst[i + 1] = (byte)(packed >> 6 & 1);
                case 1:
                    dst[i] = (byte)(packed >> 7);
            }
        }
    }

    private void d(byte[] curLine, byte[] prevLine) throws IOException {
        switch (curLine[0]) {
            case 0:
                break;
            case 1:
                this.a(curLine);
                break;
            case 2:
                this.e(curLine, prevLine);
                break;
            case 3:
                this.f(curLine, prevLine);
                break;
            case 4:
                this.g(curLine, prevLine);
                break;
            default:
                throw new IOException("invalide filter type in scanline: " + curLine[0]);
        }
    }

    private void a(byte[] curLine) {
        int bpp = this.ZU;
        int i = bpp + 1;

        for (int len = curLine.length; i < len; i++) {
            curLine[i] += curLine[i - bpp];
        }
    }

    private void e(byte[] curLine, byte[] prevLine) {
        int bpp = this.ZU;
        int i = 1;

        for (int len = curLine.length; i < len; i++) {
            curLine[i] += prevLine[i];
        }
    }

    private void f(byte[] curLine, byte[] prevLine) {
        int bpp = this.ZU;

        int i;
        for (i = 1; i <= bpp; i++) {
            curLine[i] += (byte)((prevLine[i] & 255) >>> 1);
        }

        for (int len = curLine.length; i < len; i++) {
            curLine[i] += (byte)((prevLine[i] & 255) + (curLine[i - bpp] & 255) >>> 1);
        }
    }

    private void g(byte[] curLine, byte[] prevLine) {
        int bpp = this.ZU;

        int i;
        for (i = 1; i <= bpp; i++) {
            curLine[i] += prevLine[i];
        }

        for (int len = curLine.length; i < len; i++) {
            int a = curLine[i - bpp] & 255;
            int b = prevLine[i] & 255;
            int c = prevLine[i - bpp] & 255;
            int p = a + b - c;
            int pa = p - a;
            if (pa < 0) {
                pa = -pa;
            }

            int pb = p - b;
            if (pb < 0) {
                pb = -pb;
            }

            int pc = p - c;
            if (pc < 0) {
                pc = -pc;
            }

            if (pa <= pb && pa <= pc) {
                c = a;
            } else if (pb <= pc) {
                c = b;
            }

            curLine[i] += (byte)c;
        }
    }

    private void Ej() throws IOException {
        this.aX(13);
        this.a(this.ZO, 0, 13);
        this.width = this.a(this.ZO, 0);
        this.height = this.a(this.ZO, 4);
        this.ZS = this.ZO[8] & 255;
        this.ZT = this.ZO[9] & 255;
        label43:
        switch (this.ZT) {
            case 0:
                if (this.ZS != 8) {
                    throw new IOException("Unsupported bit depth: " + this.ZS);
                }

                this.ZU = 1;
                break;
            case 1:
            case 5:
            default:
                throw new IOException("unsupported color format: " + this.ZT);
            case 2:
                if (this.ZS != 8) {
                    throw new IOException("Unsupported bit depth: " + this.ZS);
                }

                this.ZU = 3;
                break;
            case 3:
                switch (this.ZS) {
                    case 1:
                    case 2:
                    case 4:
                    case 8:
                        this.ZU = 1;
                        break label43;
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    default:
                        throw new IOException("Unsupported bit depth: " + this.ZS);
                }
            case 4:
                if (this.ZS != 8) {
                    throw new IOException("Unsupported bit depth: " + this.ZS);
                }

                this.ZU = 2;
                break;
            case 6:
                if (this.ZS != 8) {
                    throw new IOException("Unsupported bit depth: " + this.ZS);
                }

                this.ZU = 4;
        }

        if (this.ZO[10] != 0) {
            throw new IOException("unsupported compression method");
        }

        if (this.ZO[11] != 0) {
            throw new IOException("unsupported filtering method");
        }

        if (this.ZO[12] != 0) {
            throw new IOException("unsupported interlace method");
        }
    }

    private void Ek() throws IOException {
        int paletteEntries = this.ZP / 3;
        if (paletteEntries >= 1 && paletteEntries <= 256 && this.ZP % 3 == 0) {
            this.ZV = new byte[paletteEntries * 3];
            this.a(this.ZV, 0, this.ZV.length);
        } else {
            throw new IOException("PLTE chunk has wrong length");
        }
    }

    private void El() throws IOException {
        switch (this.ZT) {
            case 0:
                this.aX(2);
                this.ZX = new byte[2];
                this.a(this.ZX, 0, 2);
            case 1:
            default:
                break;
            case 2:
                this.aX(6);
                this.ZX = new byte[6];
                this.a(this.ZX, 0, 6);
                break;
            case 3:
                if (this.ZV == null) {
                    throw new IOException("tRNS chunk without PLTE chunk");
                }

                this.ZW = new byte[this.ZV.length / 3];
                Arrays.fill(this.ZW, (byte)-1);
                this.a(this.ZW, 0, this.ZW.length);
        }
    }

    private void Em() throws IOException {
        if (this.ZR > 0) {
            this.t(this.ZR + 4);
        } else {
            this.b(this.ZO, 0, 4);
            int expectedCrc = this.a(this.ZO, 0);
            int actualCrc = (int)this.ZN.getValue();
            if (actualCrc != expectedCrc) {
                throw new IOException("Invalid CRC");
            }
        }

        this.ZR = 0;
        this.ZP = 0;
        this.ZQ = 0;
    }

    private void En() throws IOException {
        this.b(this.ZO, 0, 8);
        this.ZP = this.a(this.ZO, 0);
        this.ZQ = this.a(this.ZO, 4);
        this.ZR = this.ZP;
        this.ZN.reset();
        this.ZN.update(this.ZO, 4, 4);
    }

    private void aW(int expectedType) throws IOException {
        this.En();
        if (this.ZQ != expectedType) {
            throw new IOException("Expected chunk: " + Integer.toHexString(expectedType));
        }
    }

    private void aX(int expectedLength) throws IOException {
        if (this.ZP != expectedLength) {
            throw new IOException("Chunk has wrong size");
        }
    }

    private int a(byte[] buffer, int offset, int length) throws IOException {
        if (length > this.ZR) {
            length = this.ZR;
        }

        this.b(buffer, offset, length);
        this.ZN.update(buffer, offset, length);
        this.ZR -= length;
        return length;
    }

    private void a(Inflater inflater) throws IOException {
        while (this.ZR == 0) {
            this.Em();
            this.aW(1229209940);
        }

        int read = this.a(this.ZO, 0, this.ZO.length);
        inflater.setInput(this.ZO, 0, read);
    }

    private void a(Inflater inflater, byte[] buffer, int offset, int length) throws IOException {
        assert buffer != this.ZO;

        try {
            do {
                int inflated = inflater.inflate(buffer, offset, length);
                if (inflated <= 0) {
                    if (inflater.finished()) {
                        throw new EOFException();
                    }

                    if (!inflater.needsInput()) {
                        throw new IOException("Can't inflate " + length + " bytes");
                    }

                    this.a(inflater);
                } else {
                    offset += inflated;
                    length -= inflated;
                }
            } while (length > 0);
        } catch (DataFormatException exception) {
            throw (IOException)new IOException("inflate error").initCause(exception);
        }
    }

    private void b(byte[] buffer, int offset, int length) throws IOException {
        do {
            int read = this.ZM.read(buffer, offset, length);
            if (read < 0) {
                throw new EOFException();
            }

            offset += read;
            length -= read;
        } while (length > 0);
    }

    private int a(byte[] buffer, int offset) {
        return buffer[offset] << 24 | (buffer[offset + 1] & 0xFF) << 16 | (buffer[offset + 2] & 0xFF) << 8 | buffer[offset + 3] & 0xFF;
    }

    private void t(long remaining) throws IOException {
        while (remaining > 0L) {
            long skipped = this.ZM.skip(remaining);
            if (skipped < 0L) {
                throw new EOFException();
            }

            remaining -= skipped;
        }
    }

    private static boolean b(byte[] header) {
        for (int i = 0; i < ZB.length; i++) {
            if (header[i] != ZB[i]) {
                return false;
            }
        }

        return true;
    }

    public enum AlphaType {
        ALPHA(1, true),
        LUMINANCE(1, false),
        LUMINANCE_ALPHA(2, true),
        RGB(3, false),
        RGBA(4, true),
        BGRA(4, true),
        ABGR(4, true);

        final int numComponents;
        final boolean hasAlpha;

        AlphaType(int componentCount, boolean alpha) {
            this.numComponents = componentCount;
            this.hasAlpha = alpha;
        }

        public int getNumComponents() {
            return this.numComponents;
        }

        public boolean isHasAlpha() {
            return this.hasAlpha;
        }
    }
}
