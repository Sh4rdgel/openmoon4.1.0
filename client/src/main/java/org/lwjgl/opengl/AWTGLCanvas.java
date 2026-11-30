package org.lwjgl.opengl;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GraphicsDevice;
import java.awt.Point;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.HierarchyEvent;
import java.awt.event.HierarchyListener;
import org.lwjgl.LWJGLException;
import org.lwjgl.PointerBuffer;

public class AWTGLCanvas extends Canvas implements ComponentListener, HierarchyListener, Drawable {
    private static final long serialVersionUID = 1L;
    private ContextGL context;
    private PixelFormatLWJGL bxA;
    private ContextAttribs attribs;

    public void setPixelFormat(PixelFormatLWJGL pixelFormat) throws LWJGLException {
        this.bxA = pixelFormat;
    }

    public void setPixelFormat(PixelFormatLWJGL pixelFormat, ContextAttribs contextAttribs) throws LWJGLException {
        this.bxA = pixelFormat;
        this.attribs = contextAttribs;
    }

    public PixelFormatLWJGL getPixelFormat() {
        return this.bxA;
    }

    public ContextGL getContext() {
        return this.context;
    }

    public ContextGL createSharedContext() throws LWJGLException {
        this.context = new ContextGL(this.getContext().getPeerInfo(), this.attribs, null);
        return this.context;
    }

    public void initGL() {
    }

    public void initContext(float red, float green, float blue) {
        Display.setInitialBackground(red, green, blue);
    }

    public AWTGLCanvas() throws LWJGLException {
        Display.create();
    }

    public AWTGLCanvas(PixelFormat pixelFormat) throws LWJGLException {
        Display.create(pixelFormat);
    }

    public AWTGLCanvas(GraphicsDevice device, PixelFormat pixelFormat) throws LWJGLException {
        this(pixelFormat);
    }

    public AWTGLCanvas(GraphicsDevice device, PixelFormat pixelFormat, Drawable drawable) throws LWJGLException {
        this(pixelFormat);
    }

    public AWTGLCanvas(GraphicsDevice device, PixelFormat pixelFormat, Drawable drawable, ContextAttribs contextAttribs) throws LWJGLException {
        this(pixelFormat);
    }

    @Override
    public void addNotify() {
    }

    @Override
    public void removeNotify() {
    }

    public void setSwapInterval(int swapInterval) {
        ContextGL.setSwapInterval(swapInterval);
    }

    public void setVSyncEnabled(boolean enabled) {
        ContextGL.setSwapInterval(enabled ? 1 : 0);
    }

    public void swapBuffersCanvas() throws LWJGLException {
        ContextGL.swapBuffers();
    }

    @Override
    public boolean isCurrent() throws LWJGLException {
        return this.context.isCurrent();
    }

    public void checkGLError() throws LWJGLException {
        this.context.makeCurrent();
    }

    public void swapBuffers() throws LWJGLException {
        this.context.releaseCurrent();
    }

    @Override
    public final void destroy() {
        try {
            this.context.destroy();
        } catch (LWJGLException exception) {
            throw new RuntimeException(exception);
        }
    }

    @Override
    public final void setCLSharingProperties(PointerBuffer properties) throws LWJGLException {
        this.context.setCLSharingProperties(properties);
    }

    protected void setUpdate() {
    }

    protected void makeCurrent() {
    }

    @Override
    public final void paint(Graphics g) {
    }

    protected void exceptionOccurred(LWJGLException exception) {
    }

    @Override
    public void update(Graphics g) {
    }

    @Override
    public void componentShown(ComponentEvent e) {
    }

    @Override
    public void componentHidden(ComponentEvent e) {
    }

    @Override
    public void componentResized(ComponentEvent e) {
    }

    @Override
    public void componentMoved(ComponentEvent e) {
    }

    @Override
    public void setLocation(int x, int y) {
    }

    @Override
    public void setLocation(Point p) {
    }

    @Override
    public void setSize(Dimension d) {
    }

    @Override
    public void setSize(int width, int height) {
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
    }

    @Override
    public void hierarchyChanged(HierarchyEvent e) {
    }
}
