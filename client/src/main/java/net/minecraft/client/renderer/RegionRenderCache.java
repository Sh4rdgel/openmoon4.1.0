package net.minecraft.client.renderer;

import java.util.ArrayDeque;
import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.optifine.DynamicLights;

public class RegionRenderCache extends ChunkCache {
    private static final IBlockState DEFAULT_STATE = Blocks.air.getDefaultState();
    private final BlockPos position;
    private final int[] combinedLights;
    private final IBlockState[] blockStates;
    private static final ArrayDeque<int[]> cacheLights = new ArrayDeque<>();
    private static final ArrayDeque<IBlockState[]> cacheStates = new ArrayDeque<>();
    private static final int maxCacheSize = Config.limit(Runtime.getRuntime().availableProcessors(), 1, 32);

    public RegionRenderCache(World worldIn, BlockPos posFromIn, BlockPos posToIn, int subIn) {
        super(worldIn, posFromIn, posToIn, subIn);
        this.position = posFromIn.crossProduct(new Vec3i(subIn, subIn, subIn));
        short arraySize = 8000;
        this.combinedLights = allocateLights(8000);
        Arrays.fill(this.combinedLights, -1);
        this.blockStates = allocateStates(8000);
    }

    @Override
    public TileEntity getTileEntity(BlockPos pos) {
        int i = (pos.getX() >> 4) - this.chunkX;
        int j = (pos.getZ() >> 4) - this.chunkZ;
        return this.chunkArray[i][j].getTileEntity(pos, Chunk.EnumCreateEntityType.QUEUED);
    }

    @Override
    public int getCombinedLight(BlockPos pos, int lightValue) {
        int i = this.getPositionIndex(pos);
        int j = this.combinedLights[i];
        if (j == -1) {
            j = super.getCombinedLight(pos, lightValue);
            if (Config.isConnectedTexturesFancy() && !this.getBlockState(pos).getBlock().isFullBlock()) {
                j = DynamicLights.getCombinedLight(pos, j);
            }

            this.combinedLights[i] = j;
        }

        return j;
    }

    @Override
    public IBlockState getBlockState(BlockPos pos) {
        int i = this.getPositionIndex(pos);
        IBlockState iblockstate = this.blockStates[i];
        if (iblockstate == null) {
            iblockstate = this.getBlockStateRaw(pos);
            this.blockStates[i] = iblockstate;
        }

        return iblockstate;
    }

    private IBlockState getBlockStateRaw(BlockPos pos) {
        return super.getBlockState(pos);
    }

    private int getPositionIndex(BlockPos p_175630_1_) {
        int i = p_175630_1_.getX() - this.position.getX();
        int j = p_175630_1_.getY() - this.position.getY();
        int k = p_175630_1_.getZ() - this.position.getZ();
        return i * 400 + k * 20 + j;
    }

    public void freeBuffers() {
        freeLights(this.combinedLights);
        freeStates(this.blockStates);
    }

    private static int[] allocateLights(int size) {
        synchronized (cacheLights) {
            int[] lights = cacheLights.pollLast();
            if (lights == null || lights.length < size) {
                lights = new int[size];
            }

            return lights;
        }
    }

    public static void freeLights(int[] lights) {
        synchronized (cacheLights) {
            if (cacheLights.size() < maxCacheSize) {
                cacheLights.add(lights);
            }
        }
    }

    private static IBlockState[] allocateStates(int size) {
        synchronized (cacheStates) {
            IBlockState[] aiblockstate = cacheStates.pollLast();
            if (aiblockstate != null && aiblockstate.length >= size) {
                Arrays.fill(aiblockstate, null);
            } else {
                aiblockstate = new IBlockState[size];
            }

            return aiblockstate;
        }
    }

    public static void freeStates(IBlockState[] states) {
        synchronized (cacheStates) {
            if (cacheStates.size() < maxCacheSize) {
                cacheStates.add(states);
            }
        }
    }
}
