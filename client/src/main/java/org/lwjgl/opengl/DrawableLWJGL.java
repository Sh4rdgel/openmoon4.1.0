package org.lwjgl.opengl;

import org.lwjgl.LWJGLException;

interface DrawableLWJGL extends Drawable {
    void setPixelFormat(PixelFormatLWJGL pixelFormat) throws LWJGLException;

    void setPixelFormat(PixelFormatLWJGL pixelFormat, ContextAttribs attribs) throws LWJGLException;

    PixelFormatLWJGL getPixelFormat();

    Context getContext();

    Context createSharedContext() throws LWJGLException;

    void makeCurrent();

    void setSwapInterval(int swapInterval);

    void releaseContext() throws LWJGLException;

    void initContext(float red, float green, float blue);
}
