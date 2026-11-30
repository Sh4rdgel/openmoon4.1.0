package com.moon.client.render;
import lombok.Getter;

import org.lwjgl.opengl.GL15;

public class MoonClass_vm {
    @Getter
    private final int KC = GL15.glGenBuffers();

    public void aw(int target) {
        GL15.glBindBuffer(target, this.KC);
    }

    public void a(int target, long size, int usage) {
        GL15.glBufferData(target, size, usage);
    }

    public void a(int target, long offset, MoonClass_sf bufferData) {
        GL15.nglBufferSubData(target, offset, bufferData.oq, bufferData.Ef);
    }

    public void rV() {
        GL15.glDeleteBuffers(this.KC);
    }
}
