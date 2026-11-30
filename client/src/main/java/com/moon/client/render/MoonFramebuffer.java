package com.moon.client.render;

import com.moon.client.hud.MoonClass_pj;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.opengl.GL11;

public class MoonFramebuffer {
    public int framebufferTextureWidth;
    public int framebufferTextureHeight;
    public int framebufferWidth;
    public int framebufferHeight;
    public boolean useDepth;
    public int framebufferObject;
    public int Eb;
    public int Ec;
    public int framebufferFilter;
    public int Ed = 32859;
    public boolean Ee;

    public MoonFramebuffer(int width, int height, boolean useDepth, int internalFormat) {
        this(width, height, useDepth, internalFormat, false);
    }

    public MoonFramebuffer(int width, int height, boolean useDepth, int internalFormat, boolean useDepthTexture) {
        this.Ed = internalFormat;
        this.Ee = useDepthTexture;
        this.useDepth = useDepth;
        this.framebufferObject = -1;
        this.Eb = -1;
        this.Ec = -1;
        this.h(width, height);
    }

    public MoonFramebuffer(int width, int height, boolean useDepth) {
        this.useDepth = useDepth;
        this.framebufferObject = -1;
        this.Eb = -1;
        this.Ec = -1;
        this.h(width, height);
    }

    public void h(int width, int height) {
        if (!OpenGlHelper.useVbo()) {
            this.framebufferWidth = width;
            this.framebufferHeight = height;
        } else {
            GlStateManager.disableRescaleNormal();
            if (this.framebufferObject >= 0) {
                this.rV();
            }

            this.i(width, height);
            this.uC();
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, 0);
        }
    }

    public void rV() {
        if (OpenGlHelper.useVbo()) {
            GlStateManager.bindTexture(0);
            this.uE();
            if (this.Ec > -1) {
                if (this.Ee) {
                    TextureUtil.deleteTexture(this.Ec);
                } else {
                    OpenGlHelper.glDeleteRenderbuffers(this.Ec);
                }

                this.Ec = -1;
            }

            if (this.Eb > -1) {
                TextureUtil.deleteTexture(this.Eb);
                this.Eb = -1;
            }

            if (this.framebufferObject > -1) {
                OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, 0);
                OpenGlHelper.glDeleteFramebuffers(this.framebufferObject);
                this.framebufferObject = -1;
            }
        }
    }

    public void i(int width, int height) {
        this.framebufferWidth = width;
        this.framebufferHeight = height;
        this.framebufferTextureWidth = width;
        this.framebufferTextureHeight = height;
        if (!OpenGlHelper.useVbo()) {
            this.clear();
        } else {
            this.framebufferObject = OpenGlHelper.glGenFramebuffers();
            this.Eb = TextureUtil.glGenTextures();
            if (this.useDepth) {
                this.Ec = this.Ee ? TextureUtil.glGenTextures() : OpenGlHelper.glGenRenderbuffers();
            }

            this.X(9728);
            GlStateManager.bindTexture(this.Eb);
            GL11.glTexImage2D(3553, 0, this.Ed, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6408, 5121, (ByteBuffer)null);
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.framebufferObject);
            GlStateManager.bindTexture(this.Eb);
            MoonClass_rx.uy().g(36064, this.Eb);
            if (this.useDepth && this.Ee) {
                GlStateManager.bindTexture(this.Ec);
                GL11.glTexParameteri(3553, 10241, 9728);
                GL11.glTexParameteri(3553, 10240, 9728);
                GL11.glTexParameteri(3553, 10242, 33071);
                GL11.glTexParameteri(3553, 10243, 33071);
                GL11.glTexImage2D(3553, 0, 33190, this.framebufferTextureWidth, this.framebufferTextureHeight, 0, 6402, 5126, (ByteBuffer)null);
                MoonClass_rx.uy().g(OpenGlHelper.GL_DEPTH_ATTACHMENT, this.Ec);
                GlStateManager.bindTexture(this.Eb);
            } else if (this.useDepth) {
                OpenGlHelper.glBindRenderbuffer(OpenGlHelper.GL_RENDERBUFFER, this.Ec);
                OpenGlHelper.glRenderbufferStorage(OpenGlHelper.GL_RENDERBUFFER, 33190, this.framebufferTextureWidth, this.framebufferTextureHeight);
                OpenGlHelper.glFramebufferRenderbuffer(OpenGlHelper.GL_FRAMEBUFFER, OpenGlHelper.GL_DEPTH_ATTACHMENT, OpenGlHelper.GL_RENDERBUFFER, this.Ec);
            }

            this.clear();
            GlStateManager.bindTexture(0);
            this.uC();
        }
    }

    public void X(int filterMode) {
        if (OpenGlHelper.useVbo()) {
            this.framebufferFilter = filterMode;
            GlStateManager.bindTexture(this.Eb);
            GL11.glTexParameterf(3553, 10241, filterMode);
            GL11.glTexParameterf(3553, 10240, filterMode);
            GL11.glTexParameterf(3553, 10242, 10496.0F);
            GL11.glTexParameterf(3553, 10243, 10496.0F);
            GlStateManager.bindTexture(0);
        }
    }

    public void Y(int wrapMode) {
        if (OpenGlHelper.useVbo()) {
            GlStateManager.bindTexture(this.Eb);
            GL11.glTexParameterf(3553, 10242, wrapMode);
            GL11.glTexParameterf(3553, 10243, wrapMode);
            GlStateManager.bindTexture(0);
        }
    }

    public void uC() {
        int status = OpenGlHelper.glCheckFramebufferStatus(OpenGlHelper.GL_FRAMEBUFFER);

        try {
            if (status != OpenGlHelper.GL_FRAMEBUFFER_COMPLETE) {
                if (status == OpenGlHelper.GL_FB_INCOMPLETE_ATTACHMENT) {
                    throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT");
                }

                if (status == OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH) {
                    throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT");
                }

                if (status == OpenGlHelper.GL_FB_INCOMPLETE_DRAW_BUFFER) {
                    throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER");
                }

                if (status == OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER) {
                    throw new RuntimeException("GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER");
                }

                throw new RuntimeException("glCheckFramebufferStatus returned unknown status:" + status);
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void uD() {
        if (OpenGlHelper.useVbo()) {
            GlStateManager.bindTexture(this.Eb);
        }
    }

    public void S(boolean setViewport) {
        if (OpenGlHelper.useVbo()) {
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, this.framebufferObject);
            if (setViewport) {
                GlStateManager.glColorPointer(0, 0, this.framebufferWidth, this.framebufferHeight);
            }
        }
    }

    public void uE() {
        if (OpenGlHelper.useVbo()) {
            OpenGlHelper.glBindFramebuffer(OpenGlHelper.GL_FRAMEBUFFER, 0);
        }
    }

    public void clear() {
        GlStateManager.color(0.0F, 0.0F, 0.0F, 0.0F);
        short clearMask = 16384;
        if (this.useDepth) {
            GlStateManager.clearDepth(1.0);
            clearMask |= 256;
        }

        GlStateManager.matrixMode(clearMask);
    }

    public boolean j(int width, int height) {
        if (width <= 1 || height <= 1) {
            return false;
        }

        if (width == this.framebufferWidth && height == this.framebufferHeight) {
            return false;
        }

        this.rV();
        this.i(width, height);
        MoonClass_pj.a(width, height, this.useDepth);
        return true;
    }
}
