package net.optifine.render;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.VboRenderList;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.util.LinkedList;

public class VboRegion {
    private EnumWorldBlockLayer layer = null;
    private int glBufferId = OpenGlHelper.glGenBuffers();
    private int capacity = 4096;
    private int positionTop = 0;
    private int sizeUsed;
    private final LinkedList<VboRange> rangeList = new LinkedList<>();
    private VboRange compactRangeLast = null;
    private IntBuffer bufferIndexVertex = Config.createDirectIntBuffer(this.capacity);
    private IntBuffer bufferCountVertex = Config.createDirectIntBuffer(this.capacity);
    private int drawMode = 7;
    private final int vertexBytes = DefaultVertexFormats.aqx.getNextOffset();

    public VboRegion(EnumWorldBlockLayer var1) {
        this.layer = var1;
        this.unbindBuffer();
        long var2 = this.toBytes(this.capacity);
        OpenGlHelper.glBufferData(OpenGlHelper.GL_OPERAND2_ALPHA, var2, OpenGlHelper.GL_ARRAY_BUFFER);
        this.deleteGlBuffers();
    }

    public void bufferData(ByteBuffer var1, VboRange var2) {
        int var3 = var2.getPositionNext();
        int var4 = var2.getSize();
        int var5 = this.toVertex(var1.limit());
        if (var5 <= 0) {
            if (var3 >= 0) {
                var2.setPosition(-1);
                var2.setSize(0);
                this.rangeList.remove(var2.getNode());
                this.sizeUsed -= var4;
            }
        } else {
            if (var5 > var4) {
                var2.setPosition(this.positionTop);
                var2.setSize(var5);
                this.positionTop += var5;
                if (var3 >= 0) {
                    this.rangeList.remove(var2.getNode());
                }

                this.rangeList.addLast(var2.getNode());
            }

            var2.setSize(var5);
            this.sizeUsed += var5 - var4;
            this.checkVboSize(var2.getPosition());
            long var6 = this.toBytes(var2.getPositionNext());
            this.unbindBuffer();
            OpenGlHelper.glBufferSubData(OpenGlHelper.GL_OPERAND2_ALPHA, var6, var1);
            this.deleteGlBuffers();
            if (this.positionTop > this.sizeUsed * 11 / 10) {
                this.compactRanges(1);
            }
        }
    }

    private void compactRanges(int var1) {
        if (!this.rangeList.isEmpty()) {
            VboRange var2 = this.compactRangeLast;
            if (var2 == null || !this.rangeList.contains(var2.getNode())) {
                var2 = this.rangeList.getFirst().getItem();
            }

            int var3 = var2.getPositionNext();
            VboRange var4 = var2.getPrev();
            if (var4 == null) {
                var3 = 0;
            } else {
                var3 = var4.getPosition();
            }

            int var5 = 0;

            while (var2 != null && var5 < var1) {
                var5++;
                if (var2.getPositionNext() == var3) {
                    var3 += var2.getSize();
                    var2 = var2.getNext();
                } else {
                    int var6 = var2.getPositionNext() - var3;
                    if (var2.getSize() <= var6) {
                        this.copyVboData(var2.getPositionNext(), var3, var2.getSize());
                        var2.setPosition(var3);
                        var3 += var2.getSize();
                        var2 = var2.getNext();
                    } else {
                        this.checkVboSize(this.positionTop + var2.getSize());
                        this.copyVboData(var2.getPositionNext(), this.positionTop, var2.getSize());
                        var2.setPosition(this.positionTop);
                        this.positionTop = this.positionTop + var2.getSize();
                        VboRange var7 = var2.getNext();
                        this.rangeList.remove(var2.getNode());
                        this.rangeList.addLast(var2.getNode());
                        var2 = var7;
                    }
                }
            }

            if (var2 == null) {
                this.positionTop = this.rangeList.getLast().getItem().getPosition();
            }

            this.compactRangeLast = var2;
        }
    }

    private void checkRanges() {
        int var1 = 0;
        int var2 = 0;

        for (VboRange var3 = this.rangeList.getFirst().getItem(); var3 != null; var3 = var3.getNext()) {
            var1++;
            var2 += var3.getSize();
            if (var3.getPositionNext() < 0 || var3.getSize() <= 0 || var3.getPosition() > this.positionTop) {
                throw new RuntimeException("Invalid range: " + var3);
            }

            VboRange var4 = var3.getPrev();
            if (var4 != null && var3.getPositionNext() < var4.getPosition()) {
                throw new RuntimeException("Invalid range: " + var3);
            }

            VboRange var5 = var3.getNext();
            if (var5 != null && var3.getPosition() > var5.getPositionNext()) {
                throw new RuntimeException("Invalid range: " + var3);
            }
        }

        if (var1 != this.rangeList.getSize()) {
            throw new RuntimeException("Invalid count: " + var1 + " <> " + this.rangeList.getSize());
        }

        if (var2 != this.sizeUsed) {
            throw new RuntimeException("Invalid size: " + var2 + " <> " + this.sizeUsed);
        }
    }

    private void checkVboSize(int var1) {
        if (this.capacity < var1) {
            this.expandVbo(var1);
        }
    }

    private void copyVboData(int var1, int var2, int var3) {
        long var4 = this.toBytes(var1);
        long var6 = this.toBytes(var2);
        long var8 = this.toBytes(var3);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_STATIC_DRAW, this.glBufferId);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, this.glBufferId);
        OpenGlHelper.glCopyBufferSubData(OpenGlHelper.GL_STATIC_DRAW, OpenGlHelper.GL_COPY_READ_BUFFER, var4, var6, var8);
        Config.checkGlError("Copy VBO range");
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_STATIC_DRAW, 0);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, 0);
    }

    private void expandVbo(int var1) {
        int var2 = this.capacity * 6 / 4;

        while (var2 < var1) {
            var2 = var2 * 6 / 4;
        }

        long var3 = this.toBytes(this.capacity);
        long var5 = this.toBytes(var2);
        int var7 = OpenGlHelper.glGenBuffers();
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_OPERAND2_ALPHA, var7);
        OpenGlHelper.glBufferData(OpenGlHelper.GL_OPERAND2_ALPHA, var5, OpenGlHelper.GL_ARRAY_BUFFER);
        Config.checkGlError("Expand VBO");
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_OPERAND2_ALPHA, 0);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_STATIC_DRAW, this.glBufferId);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, var7);
        OpenGlHelper.glCopyBufferSubData(OpenGlHelper.GL_STATIC_DRAW, OpenGlHelper.GL_COPY_READ_BUFFER, 0L, 0L, var3);
        Config.checkGlError("Copy VBO: " + var5);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_STATIC_DRAW, 0);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, 0);
        OpenGlHelper.glDeleteBuffers(this.glBufferId);
        this.bufferIndexVertex = Config.createDirectIntBuffer(var2);
        this.bufferCountVertex = Config.createDirectIntBuffer(var2);
        this.glBufferId = var7;
        this.capacity = var2;
    }

    public void unbindBuffer() {
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_OPERAND2_ALPHA, this.glBufferId);
    }

    public void drawArrays(int mode, VboRange var2) {
        if (this.drawMode != mode) {
            if (this.bufferIndexVertex.position() > 0) {
                throw new IllegalArgumentException("Mixed region draw modes: " + this.drawMode + " != " + mode);
            }

            this.drawMode = mode;
        }

        this.bufferIndexVertex.put(var2.getPositionNext());
        this.bufferCountVertex.put(var2.getSize());
    }

    public void finishDraw(VboRenderList var1) {
        this.unbindBuffer();
        var1.setupArrayPointers();
        this.bufferIndexVertex.flip();
        this.bufferCountVertex.flip();
        GlStateManager.glMultiDrawArrays(this.drawMode, this.bufferIndexVertex, this.bufferCountVertex);
        this.bufferIndexVertex.limit(this.bufferIndexVertex.capacity());
        this.bufferCountVertex.limit(this.bufferCountVertex.capacity());
        if (this.positionTop > this.sizeUsed * 11 / 10) {
            this.compactRanges(1);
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

    private long toBytes(int var1) {
        return (long)var1 * this.vertexBytes;
    }

    private int toVertex(long var1) {
        return (int)(var1 / this.vertexBytes);
    }

    public int getPositionTop() {
        return this.positionTop;
    }
}
