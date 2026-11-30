package com.moon.client.render;

import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL20;

public class MoonClass_rwImpl_sa implements MoonClass_rw {
    private static final String DQ = "position";

    @Override
    public String name() {
        return "legacy (OpenGL 2.1)";
    }

    @Override
    public String a(int type, String source) {
        return MoonClass_sb.b(type, source);
    }

    @Override
    public void a(int programId, boolean hasOptionalColor) {
        GL20.glBindAttribLocation(programId, 0, "position");
    }

    @Override
    public MoonClass_vl ut() {
        return MoonClass_sc.DZ;
    }

    @Override
    public void uu() {
    }

    @Override
    public boolean uv() {
        return false;
    }

    @Override
    public void g(int attachment, int textureId) {
        OpenGlHelper.glFramebufferTexture2D(OpenGlHelper.GL_FRAMEBUFFER, attachment, 3553, textureId, 0);
    }

    @Override
    public int uw() {
        return 13;
    }

    @Override
    public String ux() {
        return "#version 120";
    }
}
