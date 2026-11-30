package com.moon.client.util;

import com.moon.client.account.MoonClass_ah;
import com.sun.jna.Library;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.net.URI;

public class Shell32UrlOpener {
    private static final int Zb = 1;
    private static final String[] Zc = new String[]{"gio-2.0", "libgio-2.0.so.0"};
    private static final String[][] Zd = new String[][]{{"xdg-open"}, {"gio", "open"}, {"kde-open5"}, {"kde-open"}, {"gnome-open"}};
    private static Shell32UrlOpener.Inner_b Ze;
    private static Shell32UrlOpener.Inner_a Zf;
    private static boolean Zg;

    public static boolean cd(String url) {
        if (Platform.isWindows()) {
            return ce(url) || ch(url);
        } else {
            return Platform.isMac() ? a(new String[]{"open"}, url) || ch(url) : cf(url) || cg(url) || ch(url);
        }
    }

    private static boolean ce(String url) {
        try {
            if (Ze == null) {
                Ze = Native.loadLibrary("shell32", Shell32UrlOpener.Inner_b.class);
            }

            Pointer resultPtr = Ze.a(null, new WString("open"), new WString(url), null, null, 1);
            long resultCode = Pointer.nativeValue(resultPtr);
            if (resultCode > 32L) {
                return true;
            }

            MoonClass_ah.aJ().ai().warn("ShellExecuteW failed to open url with code " + resultCode);
        } catch (Throwable throwable) {
            MoonClass_ah.aJ().ai().warn(throwable, "Failed to open url through shell32");
        }

        return false;
    }

    private static boolean cf(String url) {
        Shell32UrlOpener.Inner_a gioLib = DP();
        if (gioLib == null) {
            return false;
        }

        try {
            Memory errorPtrPtr = new Memory(Native.POINTER_SIZE);
            errorPtrPtr.setPointer(0L, null);
            if (gioLib.a(url, null, errorPtrPtr)) {
                return true;
            }

            Pointer errorPtr = errorPtrPtr.getPointer(0L);
            if (errorPtr != null) {
                String errorMessage = errorPtr.getPointer(8L).getString(0L, "UTF-8");
                MoonClass_ah.aJ().ai().warn("GIO failed to open url: " + errorMessage);
                gioLib.a(errorPtr);
            }
        } catch (Throwable throwable) {
            MoonClass_ah.aJ().ai().warn(throwable, "Failed to open url through GIO");
        }

        return false;
    }

    private static Shell32UrlOpener.Inner_a DP() {
        if (Zg) {
            return Zf;
        }

        Zg = true;

        for (String libName : Zc) {
            try {
                Zf = Native.loadLibrary(libName, Shell32UrlOpener.Inner_a.class);
                return Zf;
            } catch (UnsatisfiedLinkError linkError) {
            }
        }

        MoonClass_ah.aJ().ai().warn("Could not load libgio-2.0, falling back to opener processes");
        return null;
    }

    private static boolean cg(String url) {
        for (String[] command : Zd) {
            if (a(command, url)) {
                return true;
            }
        }

        return false;
    }

    private static boolean a(String[] commandPrefix, String url) {
        String[] fullCommand = new String[commandPrefix.length + 1];
        System.arraycopy(commandPrefix, 0, fullCommand, 0, commandPrefix.length);
        fullCommand[commandPrefix.length] = url;

        try {
            new ProcessBuilder(fullCommand).redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start();
            return true;
        } catch (IOException ioException) {
            return false;
        }
    }

    private static boolean ch(String url) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
                return true;
            }
        } catch (Throwable throwable) {
            MoonClass_ah.aJ().ai().warn(throwable, "Failed to open url through AWT");
        }

        return false;
    }

    private interface Inner_a extends Library {
        boolean a(String uri, Pointer context, Pointer error);

        void a(Pointer error);
    }

    private interface Inner_b extends Library {
        Pointer a(Pointer hwnd, WString operation, WString file, WString parameters, WString directory, int showCmd);
    }
}
