package net.minecraft.client.renderer;

import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.render.VboRegion;
import net.optifine.shaders.ShadersRender;
import org.lwjgl.opengl.GL11;

public class VboRenderList extends ChunkRenderContainer {
    private double viewEntityX;
    private double viewEntityY;
    private double viewEntityZ;

    @Override
    public void renderChunkLayer(EnumWorldBlockLayer layer) {
        if (this.initialized) {
            if (!Config.isLazyChunkLoading()) {
                for (RenderChunk renderchunk : this.renderChunks) {
                    VertexBuffer vertexbuffer = renderchunk.getVertexBufferByLayer(layer.ordinal());
                    GlStateManager.pushMatrix();
                    this.preRenderChunk(renderchunk);
                    renderchunk.multModelviewMatrix();
                    vertexbuffer.unbindBuffer();
                    this.setupArrayPointers();
                    vertexbuffer.drawArrays(7);
                    GlStateManager.popMatrix();
                }
            } else {
                int regionX = Integer.MIN_VALUE;
                int regionZ = Integer.MIN_VALUE;
                VboRegion currentVboRegion = null;

                for (RenderChunk chunk : this.renderChunks) {
                    VertexBuffer vbo = chunk.getVertexBufferByLayer(layer.ordinal());
                    VboRegion vboRegion = vbo.getVboRegion();
                    if (vboRegion != currentVboRegion || regionX != chunk.regionX || regionZ != chunk.regionZ) {
                        if (currentVboRegion != null) {
                            this.drawRegion(regionX, regionZ, currentVboRegion);
                        }

                        regionX = chunk.regionX;
                        regionZ = chunk.regionZ;
                        currentVboRegion = vboRegion;
                    }

                    vbo.drawArrays(7);
                }

                if (currentVboRegion != null) {
                    this.drawRegion(regionX, regionZ, currentVboRegion);
                }
            }

            OpenGlHelper.glBindBuffer(OpenGlHelper.GL_OPERAND2_ALPHA, 0);
            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
    }

    public void setupArrayPointers() {
        if (Config.isShowGlErrors()) {
            ShadersRender.setupArrayPointersVbo();
        } else {
            GL11.glVertexPointer(3, 5126, 28, 0L);
            GL11.glColorPointer(4, 5121, 28, 12L);
            GL11.glTexCoordPointer(2, 5126, 28, 16L);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.defaultTexUnit);
            GL11.glTexCoordPointer(2, 5122, 28, 24L);
            OpenGlHelper.setClientActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        }
    }

    @Override
    public void initialize(double viewEntityXIn, double viewEntityYIn, double viewEntityZIn) {
        this.viewEntityX = viewEntityXIn;
        this.viewEntityY = viewEntityYIn;
        this.viewEntityZ = viewEntityZIn;
        super.initialize(viewEntityXIn, viewEntityYIn, viewEntityZIn);
    }

    private void drawRegion(int regionX, int regionZ, VboRegion vboRegion) {
        GlStateManager.pushMatrix();
        this.preRenderRegion(regionX, 0, regionZ);
        vboRegion.finishDraw(this);
        GlStateManager.popMatrix();
    }

    public void preRenderRegion(int regionX, int regionY, int regionZ) {
        GlStateManager.translate((float)(regionX - this.viewEntityX), (float)(regionY - this.viewEntityY), (float)(regionZ - this.viewEntityZ));
    }
}
