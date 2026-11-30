package org.lwjgl.opengl;

import java.awt.Canvas;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.LWJGLException;
import org.lwjgl.LWJGLUtil;
import org.lwjgl.Sys;
import org.lwjgl.glfw.Callbacks;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWCharCallback;
import org.lwjgl.glfw.GLFWCursorEnterCallback;
import org.lwjgl.glfw.GLFWCursorPosCallback;
import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.glfw.GLFWMouseButtonCallback;
import org.lwjgl.glfw.GLFWScrollCallback;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWWindowFocusCallback;
import org.lwjgl.glfw.GLFWWindowIconifyCallback;
import org.lwjgl.glfw.GLFWWindowPosCallback;
import org.lwjgl.glfw.GLFWWindowRefreshCallback;
import org.lwjgl.glfw.GLFWWindowSizeCallback;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.input.Cursor;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class Display {
    private static final long bxL = System.currentTimeMillis();
    private static final int bAs = 1;
    private static String title = "Moon Client";
    private static GLContext bxN;
    private static DisplayImplementation display_impl;
    private static boolean bxP = false;
    private static boolean bxQ = true;
    private static boolean bxR = true;
    private static boolean bxS = false;
    private static boolean bxT = false;
    private static DisplayMode initial_mode;
    private static DisplayMode current_mode;
    private static int bvh = 0;
    private static int bxV = -1;
    private static int bxW = -1;
    private static boolean bxX = false;
    private static int displayWidth = 854;
    private static int displayHeight = 480;
    private static int bxY = 0;
    private static int bxZ = 0;
    private static boolean bya = false;
    private static int byb = 0;
    private static int byc = 0;
    private static boolean byd = false;
    private static boolean bye = false;
    private static float byf;
    private static boolean byg;
    private static DrawableLWJGL byh;
    private static Canvas parent;
    private static Buffer byj;
    private static int byk;
    private static boolean byl = false;

    public static void setSwapInterval(int value) {
        synchronized (GlobalLock.lock) {
            byk = value;
            if (isCreated()) {
                byh.setSwapInterval(byk);
            }
        }
    }

    private static void makeCurrentAndSetSwapInterval() throws LWJGLException {
        initContext();

        try {
            byh.makeCurrent();
        } catch (OpenGLException exception) {
            LWJGLUtil.log("OpenGL error during context creation: " + exception.getMessage());
        }

        setSwapInterval(byk);
    }

    private static void update() {
        byh.initContext(0.0F, 0.0F, 0.0F);
        reshape();
    }

    private static void initControls() {
        if (!Mouse.isCreated()) {
            try {
                Mouse.create();
            } catch (LWJGLException mouseException) {
                if (LWJGLUtil.DEBUG) {
                    mouseException.printStackTrace(System.err);
                } else {
                    LWJGLUtil.log("Failed to create Mouse: " + mouseException);
                }
            }
        }

        if (!Keyboard.isCreated()) {
            try {
                Keyboard.create();
            } catch (LWJGLException keyboardException) {
                if (LWJGLUtil.DEBUG) {
                    keyboardException.printStackTrace(System.err);
                } else {
                    LWJGLUtil.log("Failed to create Keyboard: " + keyboardException);
                }
            }
        }
    }

    private static void releaseDrawable() {
        try {
            Context currentContext = byh.getContext();
            if (currentContext != null && currentContext.isCurrent()) {
                currentContext.releaseCurrent();
                currentContext.releaseDrawable();
            }
        } catch (LWJGLException exception) {
            LWJGLUtil.log("Exception occurred while trying to release context: " + exception);
        }
    }

    private static void destroyWindow() {
        if (byg) {
            releaseDrawable();
            if (Mouse.isCreated()) {
                Mouse.destroy();
            }

            if (Keyboard.isCreated()) {
                Keyboard.destroy();
            }

            display_impl.destroyWindow();
            byg = false;
        }
    }

    private static void reset() {
        display_impl.resetDisplayMode();
    }

    private static void processMessages() throws LWJGLException {
        if (!byg) {
            DisplayMode mode = getDesktopDisplayMode();
            display_impl.a(byh, mode, null, 0, 0);
            byg = true;
            displayWidth = mode.getWidth();
            displayHeight = mode.getHeight();
            initControls();
            setIcon(new ByteBuffer[]{LWJGLUtil.LWJGLIcon32x32, LWJGLUtil.LWJGLIcon16x16});
        }
    }

    public static void a(PixelFormat pixelFormat, Drawable sharedDrawable) throws LWJGLException {
        create(pixelFormat);

        try {
            byh.setPixelFormat(pixelFormat, null);

            try {
                processMessages();

                try {
                    ((DrawableGL)byh).context = new ContextGL(((DrawableGL)byh).peer_info, null, sharedDrawable != null ? ((DrawableGL)sharedDrawable).getContext() : null);

                    try {
                        makeCurrentAndSetSwapInterval();
                        update();
                    } catch (LWJGLException makeCurrentEx) {
                        throw makeCurrentEx;
                    }
                } catch (LWJGLException contextEx) {
                    destroyWindow();
                    throw contextEx;
                }
            } catch (LWJGLException pixelFormatEx) {
                byh.destroy();
                throw pixelFormatEx;
            }
        } catch (LWJGLException displayModeEx) {
            display_impl.resetDisplayMode();
            throw displayModeEx;
        }
    }

    public static void create(PixelFormat pixelFormat, ContextAttribs attribs) throws LWJGLException {
        create(pixelFormat);
    }

    public static void create(PixelFormat pixelFormat) throws LWJGLException {
        GLFW.glfwWindowHint(135178, pixelFormat.getAccumulationBitsPerPixel());
        GLFW.glfwWindowHint(135172, pixelFormat.getAlphaBits());
        GLFW.glfwWindowHint(135179, pixelFormat.getAuxBuffers());
        GLFW.glfwWindowHint(135173, pixelFormat.getDepthBits());
        GLFW.glfwWindowHint(135181, pixelFormat.getSamples());
        GLFW.glfwWindowHint(135174, pixelFormat.getStencilBits());
        create();
    }

    public static void create() throws LWJGLException {
        if (!byl) {
            byl = true;
            if (Display.ShimA.bym != 0L) {
                GLFW.glfwDestroyWindow(Display.ShimA.bym);
            }

            long monitor = GLFW.glfwGetPrimaryMonitor();
            GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);
            int monitorWidth = vidMode.width();
            int monitorHeight = vidMode.height();
            int bpp = vidMode.redBits() + vidMode.greenBits() + vidMode.blueBits();
            int refreshRate = vidMode.refreshRate();
            current_mode = new DisplayMode(monitorWidth, monitorHeight, bpp, refreshRate);
            GLFW.glfwDefaultWindowHints();
            GLFW.glfwWindowHint(131076, 0);
            GLFW.glfwWindowHint(131075, bxT ? 1 : 0);
            GLFW.glfwWindowHint(139271, 1);
            GLFW.glfwWindowHint(143361, 0);
            GLFW.glfwWindowHint(208901, 1);
            Display.ShimA.bym = GLFW.glfwCreateWindow(854, 480, title, 0L, 0L);
            if (Display.ShimA.bym == 0L) {
                throw new LWJGLException("Failed to create Display window");
            }

            int[] monitorX = new int[1];
            int[] monitorY = new int[1];
            GLFW.glfwGetMonitorPos(monitor, monitorX, monitorY);
            Display.ShimA.byn = new GLFWKeyCallback() {
                @Override
                public void invoke(long window, int key, int scancode, int action, int mods) {
                    Display.bvh = key;
                    Keyboard.cy(key, action);
                }
            };
            Display.ShimA.byo = new GLFWCharCallback() {
                @Override
                public void invoke(long window, int codepoint) {
                    Keyboard.a(Display.bvh, (char)codepoint);
                }
            };
            Display.ShimA.byp = new GLFWCursorEnterCallback() {
                @Override
                public void invoke(long window, boolean entered) {
                    Mouse.setGrabbed(entered);
                }
            };
            Display.ShimA.byq = new GLFWCursorPosCallback() {
                @Override
                public void invoke(long window, double xpos, double ypos) {
                    Mouse.q(xpos, ypos);
                }
            };
            Display.ShimA.byr = new GLFWMouseButtonCallback() {
                @Override
                public void invoke(long window, int button, int action, int mods) {
                    Mouse.q(button, action == 1);
                }
            };
            Display.ShimA.bys = new GLFWWindowFocusCallback() {
                @Override
                public void invoke(long window, boolean focused) {
                    Display.bxQ = focused;
                }
            };
            Display.ShimA.byt = new GLFWWindowIconifyCallback() {
                @Override
                public void invoke(long window, boolean focused) {
                    Display.bxR = !focused;
                }
            };
            Display.ShimA.byu = new GLFWWindowSizeCallback() {
                @Override
                public void invoke(long window, int width, int height) {
                    Display.bya = true;
                    Display.byb = width;
                    Display.byc = height;
                }
            };
            Display.ShimA.byv = new GLFWWindowPosCallback() {
                @Override
                public void invoke(long window, int xpos, int ypos) {
                    Display.bxV = xpos;
                    Display.bxW = ypos;
                }
            };
            Display.ShimA.byw = new GLFWWindowRefreshCallback() {
                @Override
                public void invoke(long window) {
                    Display.bxS = true;
                }
            };
            Display.ShimA.byx = new GLFWFramebufferSizeCallback() {
                @Override
                public void invoke(long window, int xpos, int ypos) {
                    Display.bxY = xpos;
                    Display.bxZ = ypos;
                }
            };
            Display.ShimA.byy = new GLFWScrollCallback() {
                @Override
                public void invoke(long window, double xoffset, double yoffset) {
                    Mouse.kT((int)(yoffset * 120.0));
                }
            };
            Display.ShimA.aSW();
            displayWidth = initial_mode.getWidth();
            displayHeight = initial_mode.getHeight();
            IntBuffer fbWidth = BufferUtils.createIntBuffer(1);
            IntBuffer fbHeight = BufferUtils.createIntBuffer(1);
            GLFW.glfwGetFramebufferSize(Display.ShimA.bym, fbWidth, fbHeight);
            bxY = fbWidth.get(0);
            bxZ = fbHeight.get(0);
            GLFW.glfwSetWindowPos(Display.ShimA.bym, monitorX[0] + (monitorWidth - initial_mode.getWidth()) / 2, monitorY[0] + (monitorHeight - initial_mode.getHeight()) / 2);
            if (bxV == -1) {
                bxV = (monitorWidth - initial_mode.getWidth()) / 2;
            }

            if (bxW == -1) {
                bxW = (monitorHeight - initial_mode.getHeight()) / 2;
            }

            DrawableGL drawable = new DrawableGL() {
                @Override
                public void destroy() {
                    synchronized (GlobalLock.lock) {
                        if (Display.isCreated()) {
                            Display.releaseDrawable();
                            super.destroy();
                            Display.destroyWindow();
                            Display.reset();
                        }
                    }
                }
            };
            drawable.context = new ContextGL(null, null, null);
            drawable.context.makeCurrent();
            byh = drawable;
            bxN = GLContext.aTe();
            GLFW.glfwSwapInterval(0);
            GLFW.glfwShowWindow(Display.ShimA.bym);
            Mouse.create();
            Keyboard.create();
            display_impl = new DisplayImplementation() {
                @Override
                public void setNativeCursor(Object handle) throws LWJGLException {
                    try {
                        Mouse.setNativeCursor((Cursor)handle);
                    } catch (ClassCastException exception) {
                        throw new LWJGLException("Handle is not an instance of cursor");
                    }
                }

                @Override
                public void setCursorPosition(int x, int y) {
                    Mouse.setCursorPosition(x, y);
                }

                @Override
                public void readMouse(ByteBuffer buffer) {
                }

                @Override
                public void readKeyboard(ByteBuffer buffer) {
                }

                @Override
                public void pollMouse(IntBuffer coords, ByteBuffer buttons) {
                }

                @Override
                public void pollKeyboard(ByteBuffer keyDownBuffer) {
                }

                @Override
                public boolean isInsideWindow() {
                    return false;
                }

                @Override
                public boolean hasWheel() {
                    return false;
                }

                @Override
                public void grabMouse(boolean grab) {
                    Mouse.setClipMouseCoordinatesToWindow(grab);
                }

                @Override
                public int getNativeCursorCapabilities() {
                    return 0;
                }

                @Override
                public int getMinCursorSize() {
                    return 0;
                }

                @Override
                public int getMaxCursorSize() {
                    return 0;
                }

                @Override
                public int getButtonCount() {
                    return 0;
                }

                @Override
                public void destroyMouse() {
                }

                @Override
                public void destroyKeyboard() {
                }

                @Override
                public void destroyCursor(Object cursorHandle) {
                }

                @Override
                public void createMouse() throws LWJGLException {
                }

                @Override
                public void createKeyboard() throws LWJGLException {
                }

                @Override
                public Object createCursor(int width, int height, int xHotspot, int yHotspot, int numImages, IntBuffer images, IntBuffer delays) throws LWJGLException {
                    return null;
                }

                @Override
                public boolean wasResized() {
                    return false;
                }

                @Override
                public void update() {
                    Display.reshape();
                }

                @Override
                public void switchDisplayMode(DisplayMode mode) throws LWJGLException {
                    Display.setDisplayMode(mode);
                }

                @Override
                public void setTitle(String newTitle) {
                    Display.title = newTitle;
                }

                @Override
                public void setResizable(boolean resizable) {
                    Display.setVSyncEnabled(resizable);
                }

                @Override
                public void setPbufferAttrib(PeerInfo handle, int attrib, int value) {
                }

                @Override
                public int setIcon(ByteBuffer[] icons) {
                    Display.setIcon(icons);
                    return 0;
                }

                @Override
                public void setGammaRamp(FloatBuffer gammaRamp) throws LWJGLException {
                }

                @Override
                public void reshape(int x, int y, int width, int height) {
                }

                @Override
                public void resetDisplayMode() {
                    try {
                        Display.setDisplayMode(Display.current_mode);
                    } catch (LWJGLException ignored) {
                    }
                }

                @Override
                public void releaseTexImageFromPbuffer(PeerInfo handle, int buffer) {
                }

                @Override
                public boolean isVisible() {
                    return Display.bxR;
                }

                @Override
                public boolean isDirty() {
                    return Display.bxS;
                }

                @Override
                public boolean isCloseRequested() {
                    return GLFW.glfwWindowShouldClose(Display.ShimA.bym);
                }

                @Override
                public boolean isBufferLost(PeerInfo handle) {
                    return false;
                }

                @Override
                public boolean isActive() {
                    return Display.bxQ;
                }

                @Override
                public DisplayMode init() throws LWJGLException {
                    return Display.current_mode;
                }

                @Override
                public int getY() {
                    return Display.bxW;
                }

                @Override
                public int getX() {
                    return Display.bxV;
                }

                @Override
                public int getWidth() {
                    return Display.byb;
                }

                @Override
                public String getVersion() {
                    return Sys.getClipboard();
                }

                @Override
                public float getPixelScaleFactor() {
                    return 0.0F;
                }

                @Override
                public int getPbufferCapabilities() {
                    return 0;
                }

                @Override
                public int getHeight() {
                    return Display.byc;
                }

                @Override
                public int getGammaRampLength() {
                    return 0;
                }

                @Override
                public DisplayMode[] getAvailableDisplayModes() throws LWJGLException {
                    return Display.getAvailableDisplayModes();
                }

                @Override
                public String getAdapter() {
                    return Display.getAdapter();
                }

                @Override
                public void destroyWindow() {
                    Display.destroy();
                }

                @Override
                public void a(DrawableLWJGL drawable, DisplayMode mode, Canvas targetCanvas, int x, int y) throws LWJGLException {
                }

                @Override
                public PeerInfo createPeerInfo(PixelFormat pixelFormat, ContextAttribs attribs) throws LWJGLException {
                    return null;
                }

                @Override
                public PeerInfo createPbuffer(int width, int height, PixelFormat pixelFormat, ContextAttribs attribs, IntBuffer pixelFormatCaps, IntBuffer pBufferAttribs) throws LWJGLException {
                    return null;
                }

                @Override
                public void bindTexImageToPbuffer(PeerInfo handle, int buffer) {
                }
            };
            bxP = true;
        }
    }

    public static boolean isCreated() {
        return bxP;
    }

    public static boolean wasResized() {
        return bxQ;
    }

    public static boolean isFullscreen() {
        return bxR;
    }

    public static GLContext aSx() {
        return bxN;
    }

    public static void setLocation(int x, int y) {
        if (Display.ShimA.bym == 0L) {
            bxV = x;
            bxW = y;
        } else {
            GLFW.glfwSetWindowPos(Display.ShimA.bym, x, y);
        }
    }

    public static void setFullscreen(boolean fullscreen) {
        byd = fullscreen;
        GLFW.glfwSwapInterval(byd ? 1 : 0);
    }

    public static long aSy() {
        return Display.ShimA.bym;
    }

    public static void reshape() {
        setResizable(true);
    }

    public static void setResizable(boolean resizable) {
        try {
            releaseContext();
            bxS = false;
        } catch (LWJGLException exception) {
            throw new RuntimeException(exception);
        }

        if (resizable) {
            pollDevices();
        }
    }

    public static void pollDevices() {
        GLFW.glfwPollEvents();
        Keyboard.initialize();
        Mouse.updateCursor();
        if (bya) {
            bya = false;
            bxX = true;
            displayWidth = byb;
            displayHeight = byc;
        } else {
            bxX = false;
        }
    }

    public static Canvas getParent() {
        return parent;
    }

    public static void setParent(Canvas newParent) throws LWJGLException {
        if (parent != newParent) {
            parent = newParent;
        }
    }

    public static void releaseContext() throws LWJGLException {
        GLFW.glfwSwapBuffers(Display.ShimA.bym);
    }

    public static void destroy() {
        Display.ShimA.aSX();
        GLFW.glfwDestroyWindow(Display.ShimA.bym);
        bxP = false;
    }

    public static DisplayMode getDesktopDisplayMode() {
        return initial_mode;
    }

    public static void setDisplayMode(DisplayMode mode) throws LWJGLException {
        initial_mode = mode;
    }

    public static DisplayMode[] getAvailableDisplayModes() throws LWJGLException {
        org.lwjgl.glfw.GLFWVidMode.Buffer buffer = GLFW.glfwGetVideoModes(GLFW.glfwGetPrimaryMonitor());
        DisplayMode[] modes = new DisplayMode[buffer.capacity()];

        for (int i = 0; i < buffer.capacity(); i++) {
            buffer.position(i);
            int width = buffer.width();
            int height = buffer.height();
            int bpp = buffer.redBits() + buffer.greenBits() + buffer.blueBits();
            int refreshRate = buffer.refreshRate();
            modes[i] = new DisplayMode(width, height, bpp, refreshRate);
        }

        return modes;
    }

    public static DisplayMode getEffectiveMode() {
        long monitor = GLFW.glfwGetPrimaryMonitor();
        GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);
        return new DisplayMode(vidMode.width(), vidMode.height(), vidMode.redBits() + vidMode.greenBits() + vidMode.blueBits(), vidMode.refreshRate());
    }

    public static boolean isCloseRequested() {
        return bxX;
    }

    public static int getX() {
        return bxV;
    }

    public static int getY() {
        return bxW;
    }

    public static int getWidth() {
        return displayWidth;
    }

    public static int getHeight() {
        return displayHeight;
    }

    public static int getWindowX() {
        return bxY;
    }

    public static int getWindowY() {
        return bxZ;
    }

    public static void setTitle(String newTitle) {
        title = newTitle;
        if (Display.ShimA.bym != 0L) {
            GLFW.glfwSetWindowTitle(aSy(), title);
        }
    }

    public static String getTitle() {
        return title;
    }

    public static boolean isResizable() {
        return GLFW.glfwWindowShouldClose(Display.ShimA.bym);
    }

    public static boolean isVisible() {
        return bxS;
    }

    public static void setInitialBackground(float red, float green, float blue) {
        if (Display.ShimA.bym != 0L) {
            GL11.glClearColor(red, green, blue, 1.0F);
            GL11.glClear(16384);
        }
    }

    public static int setIcon(ByteBuffer[] icons) {
        try {
            if (Display.ShimA.bym == 0L) {
                byj = new Buffer(icons[1]);
            } else {
                GLFW.glfwSetWindowIcon(Display.ShimA.bym, new Buffer(icons[0]));
            }
        } catch (NullPointerException exception) {
            LWJGLUtil.log("Couldn't set icon");
            exception.printStackTrace();
        }

        return 0;
    }

    public static boolean isActive() {
        return bxT;
    }

    public static void setVSyncEnabled(boolean sync) {
        bxT = sync;
        if (bxT ^ sync && Display.ShimA.bym != 0L) {
            IntBuffer widthBuf = BufferUtils.createIntBuffer(1);
            IntBuffer heightBuf = BufferUtils.createIntBuffer(1);
            GLFW.glfwGetWindowSize(Display.ShimA.bym, widthBuf, heightBuf);
            widthBuf.rewind();
            heightBuf.rewind();
            GLFW.glfwDefaultWindowHints();
            GLFW.glfwWindowHint(131076, bxR ? 1 : 0);
            GLFW.glfwWindowHint(131075, bxT ? 1 : 0);
            GLFW.glfwWindowHint(139271, 1);
            GLFW.glfwSetWindowSize(Display.ShimA.bym, widthBuf.get(), heightBuf.get());
        }

        bxT = sync;
    }

    public static void setDisplayModeAndFullscreen(DisplayMode mode) throws LWJGLException {
        initial_mode = mode;
        ak(GLFW.glfwCreateWindow(mode.getWidth(), mode.getHeight(), title, mode.isFullscreenCapable() ? GLFW.glfwGetPrimaryMonitor() : 0L, 0L));
    }

    public static boolean isDirty() {
        return bye;
    }

    public static void update(boolean processMessages) throws LWJGLException {
        if (isDirty() || processMessages) {
            long window = aSy();
            DisplayMode mode = getDesktopDisplayMode();
            if (GLFW.glfwGetWindowAttrib(window, 131080) == 1) {
                GLFW.glfwRestoreWindow(window);
            }

            GLFW.glfwSetWindowAttrib(window, 131077, processMessages ? 0 : 1);
            if (processMessages) {
                int[] monitorX = new int[1];
                int[] monitorY = new int[1];
                GLFW.glfwGetMonitorPos(GLFW.glfwGetPrimaryMonitor(), monitorX, monitorY);
                GLFW.glfwSetWindowMonitor(window, 0L, monitorX[0], monitorY[0], mode.getWidth() + 1, mode.getHeight(), -1);
            } else {
                GLFW.glfwSetWindowMonitor(
                    window,
                    0L,
                    current_mode.getWidth() / 2 - mode.getWidth() / 2,
                    current_mode.getHeight() / 2 - mode.getHeight() / 2,
                    mode.getWidth(),
                    mode.getHeight(),
                    -1
                );
            }

            bye = processMessages;
        }
    }

    public static void makeCurrent() throws LWJGLException {
        GLFW.glfwMakeContextCurrent(0L);
    }

    public static boolean isCurrent() throws LWJGLException {
        return GLFW.glfwGetCurrentContext() == Display.ShimA.bym;
    }

    public static void initContext() throws LWJGLException {
        if (!isCurrent()) {
        }
    }

    public static String getAdapter() {
        return "GeNotSupportedAdapter";
    }

    public static String getVersion() {
        return "1.0 NOT SUPPORTED";
    }

    public static void sync(int fps) {
        Sync.sync(fps);
    }

    public static Drawable aSK() {
        return byh;
    }

    static DisplayImplementation getImplementation() {
        return display_impl;
    }

    private static void ak(long windowHandle) {
        if (Display.ShimA.bym != 0L) {
            GLFW.glfwDestroyWindow(Display.ShimA.bym);
        }

        Display.ShimA.bym = windowHandle;

        try {
            Mouse.setNativeCursor(Mouse.getNativeCursor());
        } catch (LWJGLException exception) {
            System.err.println("Failed to set new window cursor!");
            exception.printStackTrace();
        }

        GLFW.glfwSetWindowTitle(windowHandle, title);
        Display.ShimA.aSW();
        bxN = GLContext.aTe();
        GLFW.glfwSwapInterval(0);
        GLFW.glfwShowWindow(Display.ShimA.bym);
    }

    static {
        Sys.initialize();
        long monitor = GLFW.glfwGetPrimaryMonitor();
        GLFWVidMode vidMode = GLFW.glfwGetVideoMode(monitor);
        int width = displayWidth = bxY = vidMode.width();
        int height = displayHeight = bxZ = vidMode.height();
        bxV = width / 2 - 427;
        bxW = height / 2 - 240;
    }

    static class ShimA {
        static long bym;
        static GLFWKeyCallback byn;
        static GLFWCharCallback byo;
        static GLFWCursorEnterCallback byp;
        static GLFWCursorPosCallback byq;
        static GLFWMouseButtonCallback byr;
        static GLFWWindowFocusCallback bys;
        static GLFWWindowIconifyCallback byt;
        static GLFWWindowSizeCallback byu;
        static GLFWWindowPosCallback byv;
        static GLFWWindowRefreshCallback byw;
        static GLFWFramebufferSizeCallback byx;
        static GLFWScrollCallback byy;

        public static void aSW() {
            GLFW.glfwSetKeyCallback(bym, byn);
            GLFW.glfwSetCharCallback(bym, byo);
            GLFW.glfwSetCursorEnterCallback(bym, byp);
            GLFW.glfwSetCursorPosCallback(bym, byq);
            GLFW.glfwSetMouseButtonCallback(bym, byr);
            GLFW.glfwSetWindowFocusCallback(bym, bys);
            GLFW.glfwSetWindowIconifyCallback(bym, byt);
            GLFW.glfwSetWindowSizeCallback(bym, byu);
            GLFW.glfwSetWindowPosCallback(bym, byv);
            GLFW.glfwSetWindowRefreshCallback(bym, byw);
            GLFW.glfwSetFramebufferSizeCallback(bym, byx);
            GLFW.glfwSetScrollCallback(bym, byy);
        }

        public static void aSX() {
            Callbacks.glfwFreeCallbacks(bym);
            byn = null;
            byo = null;
            byp = null;
            byq = null;
            byr = null;
            bys = null;
            byt = null;
            byu = null;
            byv = null;
            byw = null;
            byx = null;
            byy = null;
        }
    }
}
