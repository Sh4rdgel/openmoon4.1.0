package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Sets;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.optifine.BlockPosM;
import net.optifine.CustomBlockLayers;
import net.optifine.override.ChunkCacheOF;
import net.optifine.render.AabbFrame;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;

public class RenderChunk {
    private final World world;
    private final RenderGlobal renderGlobal;
    public static int renderChunksUpdated;
    private BlockPos position;
    public CompiledChunk compiledChunk = CompiledChunk.DUMMY;
    private final ReentrantLock lockCompileTask = new ReentrantLock();
    private final ReentrantLock lockCompiledChunk = new ReentrantLock();
    private ChunkCompileTaskGenerator compileTask = null;
    private final Set<TileEntity> setTileEntities = Sets.newHashSet();
    private final int index;
    private final FloatBuffer modelviewMatrix = GLAllocation.createDirectFloatBuffer(16);
    private final VertexBuffer[] vertexBuffers = new VertexBuffer[EnumWorldBlockLayer.values().length];
    public AxisAlignedBB boundingBox;
    private int frameIndex = -1;
    private boolean needsUpdate = true;
    private final EnumMap<EnumFacing, BlockPos> mapEnumFacing = null;
    private final BlockPos[] positionOffsets16 = new BlockPos[EnumFacing.VALUES.length];
    public static final EnumWorldBlockLayer[] ENUM_WORLD_BLOCK_LAYERS = EnumWorldBlockLayer.values();
    private final EnumWorldBlockLayer[] blockLayersSingle = new EnumWorldBlockLayer[1];
    private final boolean isMipmaps = Config.isDynamicLightsFast();
    private boolean playerUpdate = false;
    public int regionX;
    public int regionZ;
    private final RenderChunk[] renderChunksOfset16 = new RenderChunk[6];
    private boolean renderChunksOffset16Updated = false;
    private Chunk chunk;
    private final RenderChunk[] renderChunkNeighbours = new RenderChunk[EnumFacing.VALUES.length];
    private final RenderChunk[] renderChunkNeighboursValid = new RenderChunk[EnumFacing.VALUES.length];
    private boolean renderChunkNeighboursUpated = false;
    private final RenderGlobal.ContainerLocalRenderInformation renderInfo = new RenderGlobal.ContainerLocalRenderInformation(this, null, 0);
    public AabbFrame boundingBoxParent;

    public RenderChunk(World worldIn, RenderGlobal renderGlobalIn, BlockPos blockPosIn, int indexIn) {
        this.world = worldIn;
        this.renderGlobal = renderGlobalIn;
        this.index = indexIn;
        if (!blockPosIn.equals(this.getPosition())) {
            this.setPosition(blockPosIn);
        }

        if (OpenGlHelper.isFramebufferEnabled()) {
            for (int i = 0; i < EnumWorldBlockLayer.values().length; i++) {
                this.vertexBuffers[i] = new VertexBuffer(DefaultVertexFormats.aqx);
            }
        }
    }

    public boolean setFrameIndex(int frameIndexIn) {
        if (this.frameIndex == frameIndexIn) {
            return false;
        }

        this.frameIndex = frameIndexIn;
        return true;
    }

    public VertexBuffer getVertexBufferByLayer(int layer) {
        return this.vertexBuffers[layer];
    }

    public void setPosition(BlockPos pos) {
        this.stopCompileTask();
        this.position = pos;
        byte shiftBits = 8;
        this.regionX = pos.getX() >> shiftBits << shiftBits;
        this.regionZ = pos.getZ() >> shiftBits << shiftBits;
        this.boundingBox = new AxisAlignedBB(pos, pos.add(16, 16, 16));
        this.initModelviewMatrix();
        Arrays.fill(this.positionOffsets16, null);
        this.renderChunksOffset16Updated = false;
        this.renderChunkNeighboursUpated = false;

        for (RenderChunk neighbor : this.renderChunkNeighbours) {
            if (neighbor != null) {
                neighbor.renderChunkNeighboursUpated = false;
            }
        }

        this.chunk = null;
        this.boundingBoxParent = null;
    }

    public void resortTransparency(float x, float y, float z, ChunkCompileTaskGenerator generator) {
        CompiledChunk compiledchunk = generator.getCompiledChunk();
        if (compiledchunk.getState() != null && !compiledchunk.isLayerEmpty(EnumWorldBlockLayer.TRANSLUCENT)) {
            WorldRenderer worldRenderer = generator.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT);
            this.preRenderBlocks(worldRenderer, this.position);
            worldRenderer.setVertexState(compiledchunk.getState());
            this.postRenderBlocks(EnumWorldBlockLayer.TRANSLUCENT, x, y, z, worldRenderer, compiledchunk);
        }
    }

    public void rebuildChunk(float x, float y, float z, ChunkCompileTaskGenerator generator) {
        CompiledChunk compiledchunk = new CompiledChunk();
        boolean unusedFlag = true;
        BlockPos blockpos = new BlockPos(this.position);
        BlockPos blockpos1 = blockpos.add(15, 15, 15);
        generator.getLock().lock();

        try {
            if (generator.getStatus() != ChunkCompileTaskGenerator.Status.COMPILING) {
                return;
            }

            generator.setCompiledChunk(compiledchunk);
        } finally {
            generator.getLock().unlock();
        }

        VisGraph lvt_10_1_ = new VisGraph();
        HashSet lvt_11_1_ = Sets.newHashSet();
        if (!this.isChunkRegionEmpty(blockpos)) {
            renderChunksUpdated++;
            ChunkCacheOF chunkCache = this.makeChunkCacheOF(blockpos);
            chunkCache.renderStart();
            boolean[] aboolean = new boolean[ENUM_WORLD_BLOCK_LAYERS.length];
            BlockRendererDispatcher blockrendererdispatcher = Minecraft.getMinecraft().getBlockRendererDispatcher();

            for (BlockPosM blockPosM : (Iterable<BlockPosM>)(Object)BlockPosM.getAllInBoxMutable(blockpos, blockpos1)) {
                IBlockState iblockstate = chunkCache.getBlockState(blockPosM);
                Block block = iblockstate.getBlock();
                if (block.isFullBlock()) {
                    lvt_10_1_.func_178606_a(blockPosM);
                }

                if (iblockstate.getBlock().isFlowerPot()) {
                    TileEntity tileentity = chunkCache.getTileEntity(new BlockPos(blockPosM));
                    TileEntitySpecialRenderer tileentityspecialrenderer = TileEntityRendererDispatcher.instance.getSpecialRenderer(tileentity);
                    if (tileentity != null && tileentityspecialrenderer != null) {
                        compiledchunk.addTileEntity(tileentity);
                        if (tileentityspecialrenderer.forceTileEntityRender()) {
                            lvt_11_1_.add(tileentity);
                        }
                    }
                }

                EnumWorldBlockLayer[] layers = this.blockLayersSingle;
                layers[0] = block.getBlockLayer();

                for (EnumWorldBlockLayer enumworldblocklayer : layers) {
                    EnumWorldBlockLayer enumworldblocklayer1 = enumworldblocklayer;
                    enumworldblocklayer1 = this.fixBlockLayer(iblockstate, enumworldblocklayer1);
                    int j = enumworldblocklayer1.ordinal();
                    if (block.getLightValue() != -1) {
                        WorldRenderer worldrenderer = generator.getRegionRenderCacheBuilder().getWorldRendererByLayerId(j);
                        worldrenderer.setBlockLayer(enumworldblocklayer1);
                        RenderEnv renderEnv = worldrenderer.getRenderEnv(iblockstate, blockPosM);
                        renderEnv.setRegionRenderCacheBuilder(generator.getRegionRenderCacheBuilder());
                        if (!compiledchunk.isLayerStarted(enumworldblocklayer1)) {
                            compiledchunk.setLayerUsed(enumworldblocklayer1);
                            this.preRenderBlocks(worldrenderer, blockpos);
                        }

                        aboolean[j] |= blockrendererdispatcher.renderBlock(iblockstate, blockPosM, chunkCache, worldrenderer);
                        if (renderEnv.isOverlaysRendered()) {
                            this.postRenderOverlays(generator.getRegionRenderCacheBuilder(), compiledchunk, aboolean);
                            renderEnv.setOverlaysRendered(false);
                        }
                    }
                }
            }

            for (EnumWorldBlockLayer layer : ENUM_WORLD_BLOCK_LAYERS) {
                if (aboolean[layer.ordinal()]) {
                    compiledchunk.setLayerStarted(layer);
                }

                if (compiledchunk.isLayerStarted(layer)) {
                    if (Config.isShowGlErrors()) {
                        SVertexBuilder.calcNormalChunkLayer(generator.getRegionRenderCacheBuilder().getWorldRendererByLayer(layer));
                    }

                    WorldRenderer layerRenderer = generator.getRegionRenderCacheBuilder().getWorldRendererByLayer(layer);
                    this.postRenderBlocks(layer, x, y, z, layerRenderer, compiledchunk);
                    if (layerRenderer.animatedSprites != null) {
                        compiledchunk.setAnimatedSprites(layer, (BitSet)layerRenderer.animatedSprites.clone());
                    }
                } else {
                    compiledchunk.setAnimatedSprites(layer, null);
                }
            }

            chunkCache.renderFinish();
        }

        compiledchunk.setVisibility(lvt_10_1_.computeVisibility());
        this.lockCompileTask.lock();

        try {
            HashSet newTileEntities = Sets.newHashSet(lvt_11_1_);
            HashSet oldTileEntities = Sets.newHashSet(this.setTileEntities);
            newTileEntities.removeAll(this.setTileEntities);
            oldTileEntities.removeAll(lvt_11_1_);
            this.setTileEntities.clear();
            this.setTileEntities.addAll(lvt_11_1_);
            this.renderGlobal.updateTileEntities(oldTileEntities, newTileEntities);
        } finally {
            this.lockCompileTask.unlock();
        }
    }

    protected void finishCompileTask() {
        this.lockCompileTask.lock();

        try {
            if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
                this.compileTask.finish();
                this.compileTask = null;
            }
        } finally {
            this.lockCompileTask.unlock();
        }
    }

    public ReentrantLock getLockCompileTask() {
        return this.lockCompileTask;
    }

    public ChunkCompileTaskGenerator makeCompileTaskChunk() {
        this.lockCompileTask.lock();

        ChunkCompileTaskGenerator chunkcompiletaskgenerator;
        try {
            this.finishCompileTask();
            this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.REBUILD_CHUNK);
            chunkcompiletaskgenerator = this.compileTask;
        } finally {
            this.lockCompileTask.unlock();
        }

        return chunkcompiletaskgenerator;
    }

    public ChunkCompileTaskGenerator makeCompileTaskTransparency() {
        this.lockCompileTask.lock();

        ChunkCompileTaskGenerator chunkcompiletaskgenerator;
        try {
            if (this.compileTask != null && this.compileTask.getStatus() == ChunkCompileTaskGenerator.Status.PENDING) {
                return null;
            }

            if (this.compileTask != null && this.compileTask.getStatus() != ChunkCompileTaskGenerator.Status.DONE) {
                this.compileTask.finish();
                this.compileTask = null;
            }

            this.compileTask = new ChunkCompileTaskGenerator(this, ChunkCompileTaskGenerator.Type.RESORT_TRANSPARENCY);
            this.compileTask.setCompiledChunk(this.compiledChunk);
            chunkcompiletaskgenerator = this.compileTask;
        } finally {
            this.lockCompileTask.unlock();
        }

        return chunkcompiletaskgenerator;
    }

    private void preRenderBlocks(WorldRenderer worldRendererIn, BlockPos pos) {
        worldRendererIn.begin(7, DefaultVertexFormats.aqx);
        if (Config.isLazyChunkLoading()) {
            byte shiftBits = 8;
            int regionOriginX = pos.getX() >> shiftBits << shiftBits;
            int regionOriginY = pos.getY() >> shiftBits << shiftBits;
            int regionOriginZ = pos.getZ() >> shiftBits << shiftBits;
            regionOriginX = this.regionX;
            regionOriginZ = this.regionZ;
            worldRendererIn.setTranslation(-regionOriginX, -regionOriginY, -regionOriginZ);
        } else {
            worldRendererIn.setTranslation(-pos.getX(), -pos.getY(), -pos.getZ());
        }
    }

    private void postRenderBlocks(EnumWorldBlockLayer layer, float x, float y, float z, WorldRenderer worldRendererIn, CompiledChunk compiledChunkIn) {
        if (layer == EnumWorldBlockLayer.TRANSLUCENT && !compiledChunkIn.isLayerEmpty(layer)) {
            worldRendererIn.sortVertexData(x, y, z);
            compiledChunkIn.setState(worldRendererIn.getVertexState());
        }

        worldRendererIn.finishDrawing();
    }

    private void initModelviewMatrix() {
        GlStateManager.pushMatrix();
        GlStateManager.loadIdentity();
        float f = 1.000001F;
        GlStateManager.translate(-8.0F, -8.0F, -8.0F);
        GlStateManager.scale(f, f, f);
        GlStateManager.translate(8.0F, 8.0F, 8.0F);
        GlStateManager.getFloat(2982, this.modelviewMatrix);
        GlStateManager.popMatrix();
    }

    public void multModelviewMatrix() {
        GlStateManager.multMatrix(this.modelviewMatrix);
    }

    public CompiledChunk getCompiledChunk() {
        return this.compiledChunk;
    }

    public void setCompiledChunk(CompiledChunk compiledChunkIn) {
        this.lockCompiledChunk.lock();

        try {
            this.compiledChunk = compiledChunkIn;
        } finally {
            this.lockCompiledChunk.unlock();
        }
    }

    public void stopCompileTask() {
        this.finishCompileTask();
        this.compiledChunk = CompiledChunk.DUMMY;
    }

    public void deleteGlResources() {
        this.stopCompileTask();

        for (int i = 0; i < EnumWorldBlockLayer.values().length; i++) {
            if (this.vertexBuffers[i] != null) {
                this.vertexBuffers[i].bindBuffer();
            }
        }
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public void setNeedsUpdate(boolean needsUpdateIn) {
        this.needsUpdate = needsUpdateIn;
        if (needsUpdateIn) {
            if (this.isWorldPlayerUpdate()) {
                this.playerUpdate = true;
            }
        } else {
            this.playerUpdate = false;
        }
    }

    public boolean isNeedsUpdate() {
        return this.needsUpdate;
    }

    public BlockPos getBlockPosOffset16(EnumFacing p_181701_1_) {
        return this.getPositionOffset16(p_181701_1_);
    }

    public BlockPos getPositionOffset16(EnumFacing facing) {
        int facingIndex = facing.getIndex();
        BlockPos offsetPos = this.positionOffsets16[facingIndex];
        if (offsetPos == null) {
            offsetPos = this.getPosition().offset(facing, 16);
            this.positionOffsets16[facingIndex] = offsetPos;
        }

        return offsetPos;
    }

    private boolean isWorldPlayerUpdate() {
        return this.world instanceof WorldClient worldClient ? worldClient.isPlayerUpdate() : false;
    }

    public boolean isPlayerUpdate() {
        return this.playerUpdate;
    }

    protected RegionRenderCache createRegionRenderCache(World worldIn, BlockPos from, BlockPos to, int subIn) {
        return new RegionRenderCache(worldIn, from, to, subIn);
    }

    private EnumWorldBlockLayer fixBlockLayer(IBlockState blockState, EnumWorldBlockLayer layer) {
        if (CustomBlockLayers.isActive()) {
            EnumWorldBlockLayer customLayer = CustomBlockLayers.getRenderLayer(blockState);
            if (customLayer != null) {
                return customLayer;
            }
        }

        if (this.isMipmaps) {
            if (layer == EnumWorldBlockLayer.CUTOUT) {
                Block block = blockState.getBlock();
                if (block instanceof BlockRedstoneWire) {
                    return layer;
                }

                if (block instanceof BlockCactus) {
                    return layer;
                }

                return EnumWorldBlockLayer.CUTOUT_MIPPED;
            }
        } else if (layer == EnumWorldBlockLayer.CUTOUT_MIPPED) {
            return EnumWorldBlockLayer.CUTOUT;
        }

        return layer;
    }

    private void postRenderOverlays(RegionRenderCacheBuilder cacheBuilder, CompiledChunk compiledChunkIn, boolean[] usedLayers) {
        this.postRenderOverlay(EnumWorldBlockLayer.CUTOUT, cacheBuilder, compiledChunkIn, usedLayers);
        this.postRenderOverlay(EnumWorldBlockLayer.CUTOUT_MIPPED, cacheBuilder, compiledChunkIn, usedLayers);
        this.postRenderOverlay(EnumWorldBlockLayer.TRANSLUCENT, cacheBuilder, compiledChunkIn, usedLayers);
    }

    private void postRenderOverlay(EnumWorldBlockLayer layer, RegionRenderCacheBuilder cacheBuilder, CompiledChunk compiledChunkIn, boolean[] usedLayers) {
        WorldRenderer worldRenderer = cacheBuilder.getWorldRendererByLayer(layer);
        if (worldRenderer.isDrawing()) {
            compiledChunkIn.setLayerUsed(layer);
            usedLayers[layer.ordinal()] = true;
        }
    }

    private ChunkCacheOF makeChunkCacheOF(BlockPos pos) {
        BlockPos minPos = pos.add(-1, -1, -1);
        BlockPos maxPos = pos.add(16, 16, 16);
        RegionRenderCache cache = this.createRegionRenderCache(this.world, minPos, maxPos, 1);
        return new ChunkCacheOF(cache, minPos, maxPos, 1);
    }

    public RenderChunk getRenderChunkOffset16(ViewFrustum viewFrustum, EnumFacing facing) {
        if (!this.renderChunksOffset16Updated) {
            for (int i = 0; i < EnumFacing.VALUES.length; i++) {
                EnumFacing dir = EnumFacing.VALUES[i];
                BlockPos offsetPos = this.getBlockPosOffset16(dir);
                this.renderChunksOfset16[i] = viewFrustum.getRenderChunk(offsetPos);
            }

            this.renderChunksOffset16Updated = true;
        }

        return this.renderChunksOfset16[facing.ordinal()];
    }

    public Chunk getChunk() {
        return this.getChunk(this.position);
    }

    private Chunk getChunk(BlockPos pos) {
        Chunk loadedChunk = this.chunk;
        if (loadedChunk == null || !loadedChunk.isLoaded()) {
            loadedChunk = this.world.getChunkFromBlockCoords(pos);
            this.chunk = loadedChunk;
        }

        return loadedChunk;
    }

    public boolean isChunkRegionEmpty() {
        return this.isChunkRegionEmpty(this.position);
    }

    private boolean isChunkRegionEmpty(BlockPos pos) {
        int minY = pos.getY();
        int maxY = minY + 15;
        return this.getChunk(pos).getAreLevelsEmpty(minY, maxY);
    }

    public void setRenderChunkNeighbour(EnumFacing facing, RenderChunk neighbour) {
        this.renderChunkNeighbours[facing.ordinal()] = neighbour;
        this.renderChunkNeighboursValid[facing.ordinal()] = neighbour;
    }

    public RenderChunk getRenderChunkNeighbour(EnumFacing facing) {
        if (!this.renderChunkNeighboursUpated) {
            this.updateRenderChunkNeighboursValid();
        }

        return this.renderChunkNeighboursValid[facing.ordinal()];
    }

    public RenderGlobal.ContainerLocalRenderInformation getRenderInfo() {
        return this.renderInfo;
    }

    private void updateRenderChunkNeighboursValid() {
        int posX = this.getPosition().getX();
        int posZ = this.getPosition().getZ();
        int northIdx = EnumFacing.NORTH.ordinal();
        int southIdx = EnumFacing.SOUTH.ordinal();
        int westIdx = EnumFacing.WEST.ordinal();
        int eastIdx = EnumFacing.EAST.ordinal();
        this.renderChunkNeighboursValid[northIdx] = this.renderChunkNeighbours[northIdx].getPosition().getZ() == posZ - 16 ? this.renderChunkNeighbours[northIdx] : null;
        this.renderChunkNeighboursValid[southIdx] = this.renderChunkNeighbours[southIdx].getPosition().getZ() == posZ + 16 ? this.renderChunkNeighbours[southIdx] : null;
        this.renderChunkNeighboursValid[westIdx] = this.renderChunkNeighbours[westIdx].getPosition().getX() == posX - 16 ? this.renderChunkNeighbours[westIdx] : null;
        this.renderChunkNeighboursValid[eastIdx] = this.renderChunkNeighbours[eastIdx].getPosition().getX() == posX + 16 ? this.renderChunkNeighbours[eastIdx] : null;
        this.renderChunkNeighboursUpated = true;
    }

    public boolean isBoundingBoxInFrustum(ICamera camera, int frameCount) {
        return this.getBoundingBoxParent().isBoundingBoxInFrustumFully(camera, frameCount) || camera.isBoundingBoxInFrustum(this.boundingBox);
    }

    public AabbFrame getBoundingBoxParent() {
        if (this.boundingBoxParent == null) {
            BlockPos pos = this.getPosition();
            int posX = pos.getX();
            int posY = pos.getY();
            int posZ = pos.getZ();
            byte shiftBits = 5;
            int parentX = posX >> shiftBits << shiftBits;
            int parentY = posY >> shiftBits << shiftBits;
            int parentZ = posZ >> shiftBits << shiftBits;
            if (parentX != posX || parentY != posY || parentZ != posZ) {
                AabbFrame parentFrame = this.renderGlobal.getRenderChunk(new BlockPos(parentX, parentY, parentZ)).getBoundingBoxParent();
                if (parentFrame != null && parentFrame.minX == parentX && parentFrame.minY == parentY && parentFrame.minZ == parentZ) {
                    this.boundingBoxParent = parentFrame;
                }
            }

            if (this.boundingBoxParent == null) {
                int size = 1 << shiftBits;
                this.boundingBoxParent = new AabbFrame(parentX, parentY, parentZ, parentX + size, parentY + size, parentZ + size);
            }
        }

        return this.boundingBoxParent;
    }

    @Override
    public String toString() {
        return "pos: " + this.getPosition() + ", frameIndex: " + this.frameIndex;
    }
}
