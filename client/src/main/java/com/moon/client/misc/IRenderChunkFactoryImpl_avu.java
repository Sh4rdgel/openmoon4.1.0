package com.moon.client.misc;

import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.ListedRenderChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class IRenderChunkFactoryImpl_avu implements IRenderChunkFactory {
    @Override
    public RenderChunk makeRenderChunk(World worldIn, RenderGlobal renderGlobalIn, BlockPos pos, int index) {
        return new ListedRenderChunk(worldIn, renderGlobalIn, pos, index);
    }
}
