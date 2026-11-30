package net.minecraft.client.renderer.vertex;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.optifine.render.VboRange;
import net.optifine.render.VboRegion;
import org.lwjgl.opengl.GL11;

public class VertexBuffer {
    private int glBufferId;
    private final VertexFormat vertexFormat;
    private int count;
    private VboRegion vboRegion;
    private VboRange vboRange;
    private int drawMode;

    public VertexBuffer(VertexFormat vertexFormatIn) {
        this.vertexFormat = vertexFormatIn;
        this.glBufferId = OpenGlHelper.glGenBuffers();
    }

    public void unbindBuffer() {
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_OPERAND2_ALPHA, this.glBufferId);
    }

    public void bufferData(ByteBuffer p_181722_1_) {
        if (this.vboRegion != null) {
            this.vboRegion.bufferData(p_181722_1_, this.vboRange);
        } else {
            this.unbindBuffer();
            OpenGlHelper.glBufferData(OpenGlHelper.GL_OPERAND2_ALPHA, p_181722_1_, 35044);
            this.deleteGlBuffers();
            this.count = p_181722_1_.limit() / this.vertexFormat.getNextOffset();
        }
    }

    public void drawArrays(int mode) {
        if (this.drawMode > 0) {
            mode = this.drawMode;
        }

        if (this.vboRegion != null) {
            this.vboRegion.drawArrays(mode, this.vboRange);
        } else {
            GL11.glDrawArrays(mode, 0, this.count);
        }
    }

    public void deleteGlBuffers() {
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_OPERAND2_ALPHA, 0);
    }

    public void bindBuffer() {
        if (this.glBufferId >= 0) {
            OpenGlHelper.glDeleteBuffers(this.glBufferId);
            this.glBufferId = -1;
        }
    }

    public void setVboRegion(VboRegion region) {
        if (region != null) {
            this.bindBuffer();
            this.vboRegion = region;
            this.vboRange = new VboRange();
        }
    }

    public VboRegion getVboRegion() {
        return this.vboRegion;
    }

    public VboRange getVboRange() {
        return this.vboRange;
    }

    public int getDrawMode() {
        return this.drawMode;
    }

    public void setDrawMode(int mode) {
        this.drawMode = mode;
    }
}
