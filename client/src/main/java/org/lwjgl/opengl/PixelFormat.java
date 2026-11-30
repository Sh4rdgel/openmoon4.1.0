package org.lwjgl.opengl;

public final class PixelFormat implements PixelFormatLWJGL {
    private int bpp;
    private int alpha;
    private int depth;
    private int stencil;
    private int samples;
    private int colorSamples;
    private int num_aux_buffers;
    private int accum_bpp;
    private int accum_alpha;
    private boolean stereo;
    private boolean floating_point;
    private boolean floating_point_packed;
    private boolean sRGB;

    public PixelFormat() {
        this(0, 8, 0);
    }

    public PixelFormat(int alphaBits, int depthBits, int stencilBits) {
        this(alphaBits, depthBits, stencilBits, 0);
    }

    public PixelFormat(int alphaBits, int depthBits, int stencilBits, int sampleCount) {
        this(0, alphaBits, depthBits, stencilBits, sampleCount);
    }

    public PixelFormat(int bitsPerPixel, int alphaBits, int depthBits, int stencilBits, int sampleCount) {
        this(bitsPerPixel, alphaBits, depthBits, stencilBits, sampleCount, 0, 0, 0, false);
    }

    public PixelFormat(int bitsPerPixel, int alphaBits, int depthBits, int stencilBits, int sampleCount, int auxBuffers, int accumBpp, int accumAlpha, boolean stereoMode) {
        this(bitsPerPixel, alphaBits, depthBits, stencilBits, sampleCount, auxBuffers, accumBpp, accumAlpha, stereoMode, false);
    }

    public PixelFormat(int bitsPerPixel, int alphaBits, int depthBits, int stencilBits, int sampleCount, int auxBuffers, int accumBpp, int accumAlpha, boolean stereoMode, boolean floatingPointMode) {
        this.bpp = bitsPerPixel;
        this.alpha = alphaBits;
        this.depth = depthBits;
        this.stencil = stencilBits;
        this.samples = sampleCount;
        this.num_aux_buffers = auxBuffers;
        this.accum_bpp = accumBpp;
        this.accum_alpha = accumAlpha;
        this.stereo = stereoMode;
        this.floating_point = floatingPointMode;
        this.floating_point_packed = false;
        this.sRGB = false;
    }

    private PixelFormat(PixelFormat source) {
        this.bpp = source.bpp;
        this.alpha = source.alpha;
        this.depth = source.depth;
        this.stencil = source.stencil;
        this.samples = source.samples;
        this.colorSamples = source.colorSamples;
        this.num_aux_buffers = source.num_aux_buffers;
        this.accum_bpp = source.accum_bpp;
        this.accum_alpha = source.accum_alpha;
        this.stereo = source.stereo;
        this.floating_point = source.floating_point;
        this.floating_point_packed = source.floating_point_packed;
        this.sRGB = source.sRGB;
    }

    public int getBitsPerPixel() {
        return this.bpp;
    }

    public PixelFormat withBitsPerPixel(int bitsPerPixel) {
        if (bitsPerPixel < 0) {
            throw new IllegalArgumentException("Invalid number of bits per pixel specified: " + bitsPerPixel);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.bpp = bitsPerPixel;
        return copy;
    }

    public int getAlphaBits() {
        return this.alpha;
    }

    public PixelFormat withAlphaBits(int alphaBits) {
        if (alphaBits < 0) {
            throw new IllegalArgumentException("Invalid number of alpha bits specified: " + alphaBits);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.alpha = alphaBits;
        return copy;
    }

    public int getDepthBits() {
        return this.depth;
    }

    public PixelFormat withDepthBits(int depthBits) {
        if (depthBits < 0) {
            throw new IllegalArgumentException("Invalid number of depth bits specified: " + depthBits);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.depth = depthBits;
        return copy;
    }

    public int getStencilBits() {
        return this.stencil;
    }

    public PixelFormat withStencilBits(int stencilBits) {
        if (stencilBits < 0) {
            throw new IllegalArgumentException("Invalid number of stencil bits specified: " + stencilBits);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.stencil = stencilBits;
        return copy;
    }

    public int getSamples() {
        return this.samples;
    }

    public PixelFormat withSamples(int sampleCount) {
        if (sampleCount < 0) {
            throw new IllegalArgumentException("Invalid number of samples specified: " + sampleCount);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.samples = sampleCount;
        return copy;
    }

    public PixelFormat withCoverageSamples(int colorSampleCount) {
        return this.withCoverageSamples(colorSampleCount, this.samples);
    }

    public PixelFormat withCoverageSamples(int colorSampleCount, int coverageSamples) {
        if (colorSampleCount >= 0 && coverageSamples >= colorSampleCount) {
            PixelFormat copy = new PixelFormat(this);
            copy.samples = coverageSamples;
            copy.colorSamples = colorSampleCount;
            return copy;
        } else {
            throw new IllegalArgumentException("Invalid number of coverage samples specified: " + coverageSamples + " - " + colorSampleCount);
        }
    }

    public int getAuxBuffers() {
        return this.num_aux_buffers;
    }

    public PixelFormat withAuxBuffers(int auxBuffers) {
        if (auxBuffers < 0) {
            throw new IllegalArgumentException("Invalid number of auxiliary buffers specified: " + auxBuffers);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.num_aux_buffers = auxBuffers;
        return copy;
    }

    public int getAccumulationBitsPerPixel() {
        return this.accum_bpp;
    }

    public PixelFormat withAccumulationBitsPerPixel(int accumBpp) {
        if (accumBpp < 0) {
            throw new IllegalArgumentException("Invalid number of bits per pixel in the accumulation buffer specified: " + accumBpp);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.accum_bpp = accumBpp;
        return copy;
    }

    public int getAccumulationAlpha() {
        return this.accum_alpha;
    }

    public PixelFormat withAccumulationAlpha(int accumAlpha) {
        if (accumAlpha < 0) {
            throw new IllegalArgumentException("Invalid number of alpha bits in the accumulation buffer specified: " + accumAlpha);
        }

        PixelFormat copy = new PixelFormat(this);
        copy.accum_alpha = accumAlpha;
        return copy;
    }

    public boolean isStereo() {
        return this.stereo;
    }

    public PixelFormat withFloatingPoint(boolean enabled) {
        PixelFormat copy = new PixelFormat(this);
        copy.stereo = enabled;
        return copy;
    }

    public boolean isFloatingPoint() {
        return this.floating_point;
    }

    public PixelFormat withStereo(boolean enabled) {
        PixelFormat copy = new PixelFormat(this);
        copy.floating_point = enabled;
        if (enabled) {
            copy.floating_point_packed = false;
        }

        return copy;
    }

    public PixelFormat withSRGB(boolean enabled) {
        PixelFormat copy = new PixelFormat(this);
        copy.floating_point_packed = enabled;
        if (enabled) {
            copy.floating_point = false;
        }

        return copy;
    }

    public boolean isSRGB() {
        return this.sRGB;
    }

    public PixelFormat withFloatingPointPacked(boolean enabled) {
        PixelFormat copy = new PixelFormat(this);
        copy.sRGB = enabled;
        return copy;
    }
}
