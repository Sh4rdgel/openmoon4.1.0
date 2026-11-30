package com.moon.client.render;

import com.moon.client.via.MoonClass_qg;
import org.lwjgl.util.vector.Matrix4f;

public abstract class MoonClass_ub {
    public abstract void a(MoonClass_qg batch, String text, float x, float y, int color, boolean ignoreColorCodes);

    public abstract void c(Matrix4f matrix);

    public abstract void d(Matrix4f matrix);

    public abstract float aL(String text);

    public abstract float height();
}
