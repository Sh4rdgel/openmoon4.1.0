package org.lwjgl.opengl;

import org.lwjgl.LWJGLException;
import org.lwjgl.PointerBuffer;

public interface Drawable {
    boolean isCurrent() throws LWJGLException;

    void checkGLError() throws LWJGLException;

    void swapBuffers() throws LWJGLException;

    void destroy();

    void setCLSharingProperties(PointerBuffer properties) throws LWJGLException;
}
