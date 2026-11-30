package org.lwjgl.input;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.LWJGLException;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;

public class Cursor {
    public static final int CURSOR_ONE_BIT_TRANSPARENCY = 1;
    public static final int CURSOR_8_BIT_ALPHA = 2;
    public static final int CURSOR_ANIMATION = 4;
    private final Cursor.CursorElement[] cursors;
    private int index;
    private boolean destroyed;

    public Cursor(int width, int height, int xHotspot, int yHotspot, int numImages, IntBuffer images, IntBuffer delays) throws LWJGLException {
        this.cursors = new Cursor.CursorElement[numImages];
        IntBuffer imagesCopy = BufferUtils.createIntBuffer(images.limit());
        flipImages(width, height, numImages, images, imagesCopy);
        ByteBuffer pixelBytes = b(width, height, imagesCopy);

        for (int i = 0; i < numImages; i++) {
            int pixelCount = width * height;
            ByteBuffer frameBuffer = BufferUtils.createByteBuffer(pixelCount);

            for (int j = 0; j < pixelCount; j++) {
                frameBuffer.put(pixelBytes.get());
            }

            GLFWImage glfwImage = GLFWImage.malloc();
            glfwImage.width(width);
            glfwImage.height(height);
            glfwImage.pixels(frameBuffer);
            long delay = delays != null ? delays.get(i) : 0L;
            long timeout = GLFW.glfwGetTimerValue();
            this.cursors[i] = new Cursor.CursorElement(xHotspot, yHotspot, delay, timeout, glfwImage);
        }
    }

    private static ByteBuffer b(int width, int height, IntBuffer images) {
        ByteBuffer buffer = BufferUtils.createByteBuffer(width * height * 4);

        for (int i = 0; i < images.limit(); i++) {
            int argb = images.get(i);
            byte alpha = (byte)(argb >>> 24);
            byte red = (byte)(argb >>> 16);
            byte green = (byte)(argb >>> 8);
            byte blue = (byte)argb;
            buffer.put(blue);
            buffer.put(green);
            buffer.put(red);
            buffer.put(alpha);
        }

        buffer.flip();
        return buffer;
    }

    public static int getMinCursorSize() {
        return 1;
    }

    public static int getMaxCursorSize() {
        return 512;
    }

    public static int getCapabilities() {
        return 6;
    }

    private static void flipImages(int width, int height, int numImages, IntBuffer images, IntBuffer imagesCopy) {
        for (int i = 0; i < numImages; i++) {
            int startIndex = i * width * height;
            flipImage(width, height, startIndex, images, imagesCopy);
        }
    }

    private static void flipImage(int width, int height, int startIndex, IntBuffer images, IntBuffer imagesCopy) {
        for (int y = 0; y < height >> 1; y++) {
            int topOffset = y * width + startIndex;
            int bottomOffset = (height - y - 1) * width + startIndex;

            for (int x = 0; x < width; x++) {
                int topIndex = topOffset + x;
                int bottomIndex = bottomOffset + x;
                int tempPixel = images.get(topIndex + images.position());
                imagesCopy.put(topIndex, images.get(bottomIndex + images.position()));
                imagesCopy.put(bottomIndex, tempPixel);
            }
        }
    }

    long aRf() {
        this.checkValid();
        return this.cursors[this.index].buW;
    }

    private void checkValid() {
        if (this.destroyed) {
            throw new IllegalStateException("The cursor is already destroyed");
        }
    }

    public void destroy() {
        for (Cursor.CursorElement cursor : this.cursors) {
            GLFW.glfwDestroyCursor(cursor.buW);
        }

        this.destroyed = true;
    }

    protected void nextCursor() {
        this.checkValid();
        this.cursors[this.index].buX = GLFW.glfwGetTimerValue() + this.cursors[this.index].Vi;
    }

    protected boolean hasTimedOut() {
        this.checkValid();
        return this.cursors.length > 1 && this.cursors[this.index].buX < GLFW.glfwGetTimerValue();
    }

    protected void setTimeout() {
        this.checkValid();
        this.index = ++this.index % this.cursors.length;
    }

    private static class CursorElement {
        final long buW;
        long Vi;
        long buX;

        CursorElement(int xHotspot, int yHotspot, long delay, long timeout, GLFWImage image) {
            this.Vi = delay;
            this.buX = timeout;
            this.buW = GLFW.glfwCreateCursor(image, xHotspot, yHotspot);
            if (this.buW == 0L) {
                throw new RuntimeException("Error creating GLFW cursor");
            }
        }
    }
}
