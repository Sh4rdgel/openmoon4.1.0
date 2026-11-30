package org.lwjgl.input;

import java.util.function.Consumer;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.Display;

public class Mouse {
    private static final OpenGLPackageAccess bvk = new OpenGLPackageAccess(32);
    private static final int[] bvl = new int[bvk.aRl()];
    private static final boolean[] bvm = new boolean[bvk.aRl()];
    private static final int[] bvn = new int[bvk.aRl()];
    private static final boolean[] bvo = new boolean[bvk.aRl()];
    private static final boolean[] bvp = new boolean[bvk.aRl()];
    private static final int[] bvq = new int[bvk.aRl()];
    private static final int[] bvr = new int[bvk.aRl()];
    private static final int[] bvs = new int[bvk.aRl()];
    private static final int[] bvt = new int[bvk.aRl()];
    private static final long[] bvu = new long[bvk.aRl()];
    private static boolean bvv = false;
    private static int bvw = 0;
    private static int bvx = 0;
    private static int bvy = 0;
    private static int bvz = 0;
    private static int x = 0;
    private static int y = 0;
    private static int deltaX = 0;
    private static int deltaY = 0;
    private static int bvA = 0;
    private static boolean bvB = true;
    private static boolean bvC = true;
    private static Cursor currentCursor = null;
    private static int bvE;
    private static boolean bvF;
    public static Consumer<Runnable> bvG;

    public static void q(double xpos, double ypos) {
        bvy = (int)xpos;
        bvz = Display.getHeight() - (int)ypos;
        bvs[bvk.aRn()] = bvq[bvk.aRn()];
        bvt[bvk.aRn()] = bvr[bvk.aRn()];
        bvq[bvk.aRn()] = bvy;
        bvr[bvk.aRn()] = bvz;
        if (bvm[bvk.aRn()]) {
            bvl[bvk.aRn()] = -1;
        }

        if (bvp[bvk.aRn()]) {
            bvo[bvk.aRn()] = false;
        }

        bvn[bvk.aRn()] = 0;
        bvu[bvk.aRn()] = Sys.aRa();
        bvk.aRj();
    }

    public static void q(int button, boolean pressed) {
        bvs[bvk.aRn()] = bvq[bvk.aRn()];
        bvt[bvk.aRn()] = bvr[bvk.aRn()];
        bvq[bvk.aRn()] = bvy;
        bvr[bvk.aRn()] = bvz;
        bvl[bvk.aRn()] = button;
        bvo[bvk.aRn()] = pressed;
        bvm[bvk.aRn()] = false;
        bvp[bvk.aRn()] = false;
        bvn[bvk.aRn()] = 0;
        bvu[bvk.aRn()] = Sys.aRa();
        bvk.aRj();
    }

    public static void kT(int wheelDelta) {
        bvs[bvk.aRn()] = bvq[bvk.aRn()];
        bvt[bvk.aRn()] = bvr[bvk.aRn()];
        bvq[bvk.aRn()] = bvy;
        bvr[bvk.aRn()] = bvz;
        bvl[bvk.aRn()] = -1;
        bvo[bvk.aRn()] = false;
        bvn[bvk.aRn()] = wheelDelta;
        bvA = wheelDelta;
        bvu[bvk.aRn()] = Sys.aRa();
        bvk.aRj();
    }

    public static void setGrabbed(boolean grab) {
        bvC = grab;
    }

    public static void updateCursor() {
        bvw = x;
        bvx = y;
        if (!bvv && bvB) {
            if (bvy < 0) {
                bvy = 0;
            }

            if (bvz < 0) {
                bvz = 0;
            }

            if (bvy > Display.getWidth() - 1) {
                bvy = Display.getWidth() - 1;
            }

            if (bvz > Display.getHeight() - 1) {
                bvz = Display.getHeight() - 1;
            }
        }

        x = bvy;
        y = bvz;
        deltaX = x - bvw;
        deltaY = y - bvx;
    }

    public static void create() throws LWJGLException {
    }

    public static boolean isCreated() {
        return Display.isCreated();
    }

    public static boolean getEventButtonState() {
        return bvv;
    }

    public static void setClipMouseCoordinatesToWindow(boolean clip) {
        bvG.accept(() -> {
            GLFW.glfwSetInputMode(Display.aSy(), 208897, clip ? 212995 : 212993);
            if (clip) {
                bvF = true;
            }

            bvv = clip;
        });
    }

    public static boolean isButtonDown(int button) {
        return GLFW.glfwGetMouseButton(Display.aSy(), button) == 1;
    }

    public static boolean isClipMouseCoordinatesToWindow() {
        return bvk.aRk();
    }

    public static int getEventY() {
        return bvq[bvk.aRm()];
    }

    public static int getEventDWheel() {
        return bvr[bvk.aRm()];
    }

    public static int getEventButton() {
        return bvq[bvk.aRm()] - bvs[bvk.aRm()];
    }

    public static int getEventDX() {
        return bvr[bvk.aRm()] - bvt[bvk.aRm()];
    }

    public static long getEventNanoseconds() {
        return bvu[bvk.aRm()];
    }

    public static int getEventDY() {
        bvm[bvk.aRm()] = true;
        return bvl[bvk.aRm()];
    }

    public static boolean isInsideWindow() {
        bvp[bvk.aRm()] = true;
        return bvo[bvk.aRm()];
    }

    public static int getX() {
        return bvn[bvk.aRm()];
    }

    public static int getY() {
        return x;
    }

    public static int getButtonCount() {
        return y;
    }

    public static int getDX() {
        return deltaX;
    }

    public static int getDY() {
        return deltaY;
    }

    public static int getEventX() {
        int wheelDelta = bvA;
        bvA = 0;
        return wheelDelta;
    }

    public static int getDWheel() {
        return 8;
    }

    public static boolean hasWheel() {
        return bvC;
    }

    public static void eu(boolean clip) {
        bvB = clip;
    }

    public static void setCursorPosition(int newX, int newY) {
        bvG.accept(() -> GLFW.glfwSetCursorPos(Display.aSy(), newX, newY));
    }

    public static Cursor setNativeCursor(Cursor cursor) throws LWJGLException {
        if (cursor == null) {
            GLFW.glfwSetCursor(Display.aSy(), 0L);
            return null;
        } else {
            GLFW.glfwSetCursor(Display.aSy(), cursor.aRf());
            currentCursor = cursor;
            return cursor;
        }
    }

    public static Cursor getNativeCursor() {
        return currentCursor;
    }

    public static Cursor aRI() {
        return currentCursor;
    }

    public static boolean isGrabbed() {
        return true;
    }

    public static void destroy() {
    }

    public static boolean next() {
        return bvF;
    }

    public static void ev(boolean flag) {
        bvF = flag;
    }
}
