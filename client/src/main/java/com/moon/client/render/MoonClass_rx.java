package com.moon.client.render;

import java.util.Locale;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.Platform;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public final class MoonClass_rx {
    public static final String DM = "moon.renderer";
    private static final TaggedLogger DN = Logger.tag("engine/backend");
    private static MoonClass_rw DO;

    public static MoonClass_rw uy() {
        if (DO == null) {
            DO = uA();
            DN.info("Using {} render backend", new Object[]{DO.name()});
        }

        return DO;
    }

    public static boolean uz() {
        return uy() instanceof MoonClass_rwImpl_sa;
    }

    private static MoonClass_rw uA() {
        String rendererProperty = System.getProperty("moon.renderer");
        if (rendererProperty != null) {
            switch (rendererProperty.trim().toLowerCase(Locale.ROOT)) {
                case "core":
                    return new MoonClass_rwImpl_ry();
                case "legacy":
                    return new MoonClass_rwImpl_sa();
                default:
                    DN.warn("Unknown render backend '{}' in -D{}, detecting automatically", rendererProperty, "moon.renderer");
            }
        }

        if (Platform.get() == Platform.MACOSX) {
            return new MoonClass_rwImpl_sa();
        } else {
            GLCapabilities capabilities = GL.getCapabilities();
            if (!capabilities.OpenGL33) {
                DN.warn("Context does not support OpenGL 3.3, falling back to the legacy render backend");
                return new MoonClass_rwImpl_sa();
            } else {
                return new MoonClass_rwImpl_ry();
            }
        }
    }
}
