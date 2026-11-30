package net.minecraft.client.renderer;

import java.nio.IntBuffer;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import org.lwjgl.opengl.GL11;

public class RenderList extends ChunkRenderContainer {
    private double viewEntityX;
    private double viewEntityY;
    private double viewEntityZ;
    IntBuffer bufferLists = GLAllocation.createDirectIntBuffer(16);

    @Override
    public void renderChunkLayer(EnumWorldBlockLayer layer) {
        if (this.initialized) {
            if (!Config.isLazyChunkLoading()) {
                for (RenderChunk renderchunk : this.renderChunks) {
                    ListedRenderChunk listedrenderchunk = (ListedRenderChunk)renderchunk;
                    GlStateManager.pushMatrix();
                    this.preRenderChunk(renderchunk);
                    GL11.glCallList(listedrenderchunk.getDisplayList(layer, listedrenderchunk.getCompiledChunk()));
                    GlStateManager.popMatrix();
                }
            } else {
                int regionX = Integer.MIN_VALUE;
                int regionZ = Integer.MIN_VALUE;

                for (RenderChunk chunk : this.renderChunks) {
                    ListedRenderChunk listedChunk = (ListedRenderChunk)chunk;
                    if (regionX != chunk.regionX || regionZ != chunk.regionZ) {
                        if (this.bufferLists.position() > 0) {
                            this.drawRegion(regionX, regionZ, this.bufferLists);
                        }

                        regionX = chunk.regionX;
                        regionZ = chunk.regionZ;
                    }

                    if (this.bufferLists.position() >= this.bufferLists.capacity()) {
                        IntBuffer newBufferLists = GLAllocation.createDirectIntBuffer(this.bufferLists.capacity() * 2);
                        this.bufferLists.flip();
                        newBufferLists.put(this.bufferLists);
                        this.bufferLists = newBufferLists;
                    }

                    this.bufferLists.put(listedChunk.getDisplayList(layer, listedChunk.getCompiledChunk()));
                }

                if (this.bufferLists.position() > 0) {
                    this.drawRegion(regionX, regionZ, this.bufferLists);
                }
            }

            if (Config.isAntialiasingConfigured()) {
                GlStateManager.bindCurrentTexture();
            }

            GlStateManager.resetColor();
            this.renderChunks.clear();
        }
    }

    @Override
    public void initialize(double viewEntityXIn, double viewEntityYIn, double viewEntityZIn) {
        this.viewEntityX = viewEntityXIn;
        this.viewEntityY = viewEntityYIn;
        this.viewEntityZ = viewEntityZIn;
        super.initialize(viewEntityXIn, viewEntityYIn, viewEntityZIn);
    }

    private void drawRegion(int regionX, int regionZ, IntBuffer displayLists) {
        GlStateManager.pushMatrix();
        this.preRenderRegion(regionX, 0, regionZ);
        displayLists.flip();
        GlStateManager.callLists(displayLists);
        displayLists.clear();
        GlStateManager.popMatrix();
    }

    public void preRenderRegion(int regionX, int regionY, int regionZ) {
        GlStateManager.translate((float)(regionX - this.viewEntityX), (float)(regionY - this.viewEntityY), (float)(regionZ - this.viewEntityZ));
    }
}
