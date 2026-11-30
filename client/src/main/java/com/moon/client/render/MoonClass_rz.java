package com.moon.client.render;

import org.lwjgl.opengl.GL30;

public class MoonClass_rz implements MoonClass_vl {
    private final int DP = GL30.glGenVertexArrays();

    @Override
    public void uB() {
        GL30.glBindVertexArray(this.DP);
    }

    @Override
    public void rV() {
        GL30.glDeleteVertexArrays(this.DP);
    }
}
