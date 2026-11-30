package org.lwjgl.opengl;

import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;

public final class Pbuffer extends DrawableGL {
    public static final int PBUFFER_SUPPORTED = 0;
    public static final int RENDER_TEXTURE_SUPPORTED = 2;
    public static final int RENDER_TEXTURE_RECTANGLE_SUPPORTED = 4;
    public static final int RENDER_DEPTH_TEXTURE_SUPPORTED = 8;
    public static final int MIPMAP_LEVEL = 8315;
    public static final int CUBE_MAP_FACE = 8316;
    public static final int TEXTURE_CUBE_MAP_POSITIVE_X = 8317;
    public static final int TEXTURE_CUBE_MAP_NEGATIVE_X = 8318;
    public static final int TEXTURE_CUBE_MAP_POSITIVE_Y = 8319;
    public static final int TEXTURE_CUBE_MAP_NEGATIVE_Y = 8320;
    public static final int TEXTURE_CUBE_MAP_POSITIVE_Z = 8321;
    public static final int TEXTURE_CUBE_MAP_NEGATIVE_Z = 8322;
    public static final int FRONT_LEFT_BUFFER = 8323;
    public static final int FRONT_RIGHT_BUFFER = 8324;
    public static final int BACK_LEFT_BUFFER = 8325;
    public static final int BACK_RIGHT_BUFFER = 8326;
    public static final int DEPTH_BUFFER = 8359;
    private final int width;
    private final int height;

    public Pbuffer(int pbufferWidth, int pbufferHeight, PixelFormat pixelFormat, Drawable sharedDrawable) throws LWJGLException {
        this(pbufferWidth, pbufferHeight, pixelFormat, null, sharedDrawable);
    }

    public Pbuffer(int pbufferWidth, int pbufferHeight, PixelFormat pixelFormat, RenderTexture renderTexture, Drawable sharedDrawable) throws LWJGLException {
        this(pbufferWidth, pbufferHeight, pixelFormat, renderTexture, sharedDrawable, null);
    }

    public Pbuffer(int pbufferWidth, int pbufferHeight, PixelFormat pixelFormat, RenderTexture renderTexture, Drawable sharedDrawable, ContextAttribs attribs) throws LWJGLException {
        if (pixelFormat == null) {
            throw new NullPointerException("Pixel format must be non-null");
        }

        this.width = pbufferWidth;
        this.height = pbufferHeight;
        this.peer_info = createPbuffer(pbufferWidth, pbufferHeight, pixelFormat, attribs, renderTexture);
        Object sharedContext = null;
        if (sharedDrawable == null) {
            sharedDrawable = Display.aSK();
        }

        if (sharedDrawable != null) {
            sharedContext = ((DrawableLWJGL)sharedDrawable).getContext();
        }
    }

    private static PeerInfo createPbuffer(int pbufferWidth, int pbufferHeight, PixelFormat pixelFormat, ContextAttribs attribs, RenderTexture renderTexture) throws LWJGLException {
        if (renderTexture == null) {
            IntBuffer pBufferAttribs = BufferUtils.createIntBuffer(1);
            return Display.getImplementation().createPbuffer(pbufferWidth, pbufferHeight, pixelFormat, attribs, null, pBufferAttribs);
        } else {
            return Display.getImplementation().createPbuffer(pbufferWidth, pbufferHeight, pixelFormat, attribs, renderTexture.pixelFormatCaps, renderTexture.pBufferAttribs);
        }
    }

    public synchronized boolean isBufferLost() {
        this.checkDestroyed();
        return Display.getImplementation().isBufferLost(this.peer_info);
    }

    public static int getCapabilities() {
        return Display.getImplementation().getPbufferCapabilities();
    }

    public synchronized void setAttrib(int attrib, int value) {
        this.checkDestroyed();
        Display.getImplementation().setPbufferAttrib(this.peer_info, attrib, value);
    }

    public synchronized void bindTexImage(int buffer) {
        this.checkDestroyed();
        Display.getImplementation().bindTexImageToPbuffer(this.peer_info, buffer);
    }

    public synchronized void releaseTexImage(int buffer) {
        this.checkDestroyed();
        Display.getImplementation().releaseTexImageFromPbuffer(this.peer_info, buffer);
    }

    public synchronized int getHeight() {
        this.checkDestroyed();
        return this.height;
    }

    public synchronized int getWidth() {
        this.checkDestroyed();
        return this.width;
    }

    static {
        Sys.initialize();
    }
}
