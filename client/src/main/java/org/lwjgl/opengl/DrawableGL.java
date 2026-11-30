package org.lwjgl.opengl;

import org.lwjgl.LWJGLException;
import org.lwjgl.LWJGLUtil;
import org.lwjgl.PointerBuffer;

abstract class DrawableGL implements DrawableLWJGL {
    protected PixelFormat pixel_format;
    protected PeerInfo peer_info;
    protected ContextGL context;

    protected DrawableGL() {
    }

    @Override
    public void setPixelFormat(PixelFormatLWJGL pixelFormat) throws LWJGLException {
        throw new UnsupportedOperationException();
    }

    @Override
    public void setPixelFormat(PixelFormatLWJGL pixelFormat, ContextAttribs attribs) throws LWJGLException {
        this.pixel_format = (PixelFormat)pixelFormat;
        this.peer_info = Display.getImplementation().createPeerInfo(this.pixel_format, attribs);
    }

    @Override
    public PixelFormatLWJGL getPixelFormat() {
        return this.pixel_format;
    }

    public ContextGL getContext() {
        synchronized (GlobalLock.lock) {
            return this.context;
        }
    }

    public ContextGL createSharedContext() throws LWJGLException {
        synchronized (GlobalLock.lock) {
            this.checkDestroyed();
            return new ContextGL(this.peer_info, this.context.getContextAttribs(), this.context);
        }
    }

    @Override
    public void makeCurrent() {
        Util.checkGLError();
    }

    @Override
    public void setSwapInterval(int swapInterval) {
        ContextGL.setSwapInterval(swapInterval);
    }

    @Override
    public void releaseContext() throws LWJGLException {
        ContextGL.swapBuffers();
    }

    @Override
    public void initContext(float red, float green, float blue) {
        GL11.glClearColor(red, green, blue, 0.0F);
        GL11.glClear(16384);
    }

    @Override
    public boolean isCurrent() throws LWJGLException {
        synchronized (GlobalLock.lock) {
            this.checkDestroyed();
            return this.context.isCurrent();
        }
    }

    @Override
    public void checkGLError() throws LWJGLException {
        synchronized (GlobalLock.lock) {
            this.checkDestroyed();
            this.context.makeCurrent();
        }
    }

    @Override
    public void swapBuffers() throws LWJGLException {
        synchronized (GlobalLock.lock) {
            this.checkDestroyed();
            if (this.context.isCurrent()) {
                this.context.releaseCurrent();
            }
        }
    }

    @Override
    public void destroy() {
        synchronized (GlobalLock.lock) {
            if (this.context != null) {
                try {
                    this.swapBuffers();
                    this.context.forceDestroy();
                    this.context = null;
                    if (this.peer_info != null) {
                        this.peer_info.destroy();
                        this.peer_info = null;
                    }
                } catch (LWJGLException exception) {
                    LWJGLUtil.log("Exception occurred while destroying Drawable: " + exception);
                }
            }
        }
    }

    @Override
    public void setCLSharingProperties(PointerBuffer properties) throws LWJGLException {
        synchronized (GlobalLock.lock) {
            this.checkDestroyed();
            this.context.setCLSharingProperties(properties);
        }
    }

    protected final void checkDestroyed() {
        if (this.context == null) {
            throw new IllegalStateException("The Drawable has no context available.");
        }
    }
}
