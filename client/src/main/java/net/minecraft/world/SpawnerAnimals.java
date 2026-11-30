package net.minecraft.world;

import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.optifine.BlockPosM;

public final class SpawnerAnimals {
    private static final int MOB_COUNT_DIV = (int)Math.pow(17.0, 2.0);
    private final Set<ChunkCoordIntPair> eligibleChunksForSpawning = Sets.newHashSet();
    private final Map<Class, EntityLiving> mapSampleEntitiesByClass = new HashMap<>();
    private int lastPlayerChunkX = Integer.MAX_VALUE;
    private int lastPlayerChunkZ = Integer.MAX_VALUE;
    private int countChunkPos;

    public int findChunksForSpawning(WorldServer worldServerIn, boolean spawnHostileMobs, boolean spawnPeacefulMobs, boolean p_77192_4_) {
        if (!spawnHostileMobs && !spawnPeacefulMobs) {
            return 0;
        }

        boolean flag = true;
        EntityPlayer singlePlayer = null;
        if (worldServerIn.playerEntities.size() == 1) {
            singlePlayer = worldServerIn.playerEntities.get(0);
            if (this.eligibleChunksForSpawning.size() > 0
                && singlePlayer != null
                && singlePlayer.chunkCoordX == this.lastPlayerChunkX
                && singlePlayer.chunkCoordZ == this.lastPlayerChunkZ) {
                flag = false;
            }
        }

        if (flag) {
            this.eligibleChunksForSpawning.clear();
            int i = 0;

            for (EntityPlayer entityplayer : worldServerIn.playerEntities) {
                if (!entityplayer.isSpectator()) {
                    int k4 = MathHelper.func_154353_e(entityplayer.posX / 16.0);
                    int l2 = MathHelper.func_154353_e(entityplayer.posZ / 16.0);
                    byte chunkRadius = 8;

                    for (int j = -chunkRadius; j <= chunkRadius; j++) {
                        for (int k = -chunkRadius; k <= chunkRadius; k++) {
                            boolean isEdgeChunk = j == -chunkRadius || j == chunkRadius || k == -chunkRadius || k == chunkRadius;
                            ChunkCoordIntPair chunkcoordintpair = new ChunkCoordIntPair(j + k4, k + l2);
                            if (!this.eligibleChunksForSpawning.contains(chunkcoordintpair)) {
                                i++;
                                if (!isEdgeChunk && worldServerIn.getWorldBorder().contains(chunkcoordintpair)) {
                                    this.eligibleChunksForSpawning.add(chunkcoordintpair);
                                }
                            }
                        }
                    }
                }
            }

            this.countChunkPos = i;
            if (singlePlayer != null) {
                this.lastPlayerChunkX = singlePlayer.chunkCoordX;
                this.lastPlayerChunkZ = singlePlayer.chunkCoordZ;
            }
        }

        int i4 = 0;
        BlockPos blockpos2 = worldServerIn.getSpawnPoint();
        BlockPosM mutableBlockPos = new BlockPosM(0, 0, 0);
        new BlockPos.MutableBlockPos();

        for (EnumCreatureType enumcreaturetype : EnumCreatureType.values()) {
            if ((!enumcreaturetype.getPeacefulCreature() || spawnPeacefulMobs) && (enumcreaturetype.getPeacefulCreature() || spawnHostileMobs) && (!enumcreaturetype.getAnimal() || p_77192_4_)) {
                int j4 = worldServerIn.countEntities(enumcreaturetype.getCreatureClass());
                int i3 = enumcreaturetype.getMaxNumberOfCreature() * this.countChunkPos / MOB_COUNT_DIV;
                if (j4 <= i3) {
                    label144:
                    for (ChunkCoordIntPair chunkcoordintpair1 : this.eligibleChunksForSpawning) {
                        BlockPosM spawnPos = getRandomChunkPosition(worldServerIn, chunkcoordintpair1.chunkXPos, chunkcoordintpair1.chunkZPos, mutableBlockPos);
                        int k1 = spawnPos.getX();
                        int l1 = spawnPos.getY();
                        int i2 = spawnPos.getZ();
                        Block block = worldServerIn.getBlockState(spawnPos).getBlock();
                        if (!block.isBlockNormalCube()) {
                            int j2 = 0;

                            for (int k2 = 0; k2 < 3; k2++) {
                                int j3 = k1;
                                int k3 = l1;
                                int l = i2;
                                byte packSpread = 6;
                                BiomeGenBase.SpawnListEntry biomegenbase$spawnlistentry = null;
                                IEntityLivingData ientitylivingdata = null;

                                for (int l3 = 0; l3 < 4; l3++) {
                                    j3 += worldServerIn.rand.nextInt(packSpread) - worldServerIn.rand.nextInt(packSpread);
                                    k3 += worldServerIn.rand.nextInt(1) - worldServerIn.rand.nextInt(1);
                                    l += worldServerIn.rand.nextInt(packSpread) - worldServerIn.rand.nextInt(packSpread);
                                    BlockPos blockpos1 = new BlockPos(j3, k3, l);
                                    float f = j3 + 0.5F;
                                    float f1 = l + 0.5F;
                                    if (!worldServerIn.isAnyPlayerWithinRangeAt(f, k3, f1, 24.0) && blockpos2.distanceSq(f, k3, f1) >= 576.0) {
                                        if (biomegenbase$spawnlistentry == null) {
                                            biomegenbase$spawnlistentry = worldServerIn.getSpawnListEntryForTypeAt(enumcreaturetype, blockpos1);
                                            if (biomegenbase$spawnlistentry == null) {
                                                break;
                                            }
                                        }

                                        if (worldServerIn.canCreatureTypeSpawnHere(enumcreaturetype, biomegenbase$spawnlistentry, blockpos1)
                                            && canCreatureTypeSpawnAtLocation(
                                                EntitySpawnPlacementRegistry.getPlacementForEntity(biomegenbase$spawnlistentry.entityClass), worldServerIn, blockpos1
                                            )) {
                                            EntityLiving entityliving;
                                            try {
                                                entityliving = this.mapSampleEntitiesByClass.get(biomegenbase$spawnlistentry.entityClass);
                                                if (entityliving == null) {
                                                    entityliving = biomegenbase$spawnlistentry.entityClass.getConstructor(World.class).newInstance(worldServerIn);
                                                    this.mapSampleEntitiesByClass.put(biomegenbase$spawnlistentry.entityClass, entityliving);
                                                }
                                            } catch (Exception exception) {
                                                exception.printStackTrace();
                                                return i4;
                                            }

                                            entityliving.setLocationAndAngles(f, k3, f1, worldServerIn.rand.nextFloat() * 360.0F, 0.0F);
                                            boolean canSpawn = entityliving.isNoDespawnRequired() && entityliving.isNotColliding();
                                            if (canSpawn) {
                                                this.mapSampleEntitiesByClass.remove(biomegenbase$spawnlistentry.entityClass);
                                                ientitylivingdata = entityliving.onInitialSpawn(worldServerIn.getDifficultyForLocation(new BlockPos(entityliving)), ientitylivingdata);
                                                if (entityliving.isNotColliding()) {
                                                    j2++;
                                                    worldServerIn.spawnEntityInWorld(entityliving);
                                                }

                                                int i1 = entityliving.getMaxSpawnedInChunk();
                                                if (j2 >= i1) {
                                                    continue label144;
                                                }
                                            }

                                            i4 += j2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return i4;
    }

    private static BlockPos getRandomChunkPosition(World worldIn, int x, int z) {
        Chunk chunk = worldIn.getChunkFromChunkCoords(x, z);
        int i = x * 16 + worldIn.rand.nextInt(16);
        int j = z * 16 + worldIn.rand.nextInt(16);
        int k = MathHelper.roundUp(chunk.getBlockMetadata(new BlockPos(i, 0, j)) + 1, 16);
        int l = worldIn.rand.nextInt(k > 0 ? k : chunk.getTopFilledSegment() + 16 - 1);
        return new BlockPos(i, l, j);
    }

    private static BlockPosM getRandomChunkPosition(World worldIn, int x, int z, BlockPosM posOut) {
        Chunk chunk = worldIn.getChunkFromChunkCoords(x, z);
        int posX = x * 16 + worldIn.rand.nextInt(16);
        int posZ = z * 16 + worldIn.rand.nextInt(16);
        int maxY = MathHelper.roundUp(chunk.getHeightValue(posX & 15, posZ & 15) + 1, 16);
        int posY = worldIn.rand.nextInt(maxY > 0 ? maxY : chunk.getTopFilledSegment() + 16 - 1);
        posOut.setXyz(posX, posY, posZ);
        return posOut;
    }

    public static boolean canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType spawnPlacementTypeIn, World worldIn, BlockPos pos) {
        if (!worldIn.getWorldBorder().contains(pos)) {
            return false;
        }

        if (spawnPlacementTypeIn == null) {
            return false;
        }

        Block block = worldIn.getBlockState(pos).getBlock();
        if (spawnPlacementTypeIn == EntityLiving.SpawnPlacementType.IN_WATER) {
            return block.getMaterial().blocksMovement()
                && worldIn.getBlockState(pos.down()).getBlock().getMaterial().blocksMovement()
                && !worldIn.getBlockState(pos.up()).getBlock().isBlockNormalCube();
        }

        BlockPos blockpos = pos.down();
        IBlockState belowState = worldIn.getBlockState(blockpos);
        boolean flag = World.doesBlockHaveSolidTopSurface(worldIn, blockpos);
        if (!flag) {
            return false;
        }

        Block block1 = worldIn.getBlockState(blockpos).getBlock();
        boolean validBaseBlock = block1 != Blocks.bedrock && block1 != Blocks.barrier;
        return validBaseBlock && !block.isBlockNormalCube() && !block.getMaterial().blocksMovement() && !worldIn.getBlockState(pos.up()).getBlock().isBlockNormalCube();
    }

    public static void performWorldGenSpawning(World worldIn, BiomeGenBase biomeIn, int p_77191_2_, int p_77191_3_, int p_77191_4_, int p_77191_5_, Random randomIn) {
        List<BiomeGenBase.SpawnListEntry> list = biomeIn.getSpawnableList(EnumCreatureType.CREATURE);
        if (!list.isEmpty()) {
            while (randomIn.nextFloat() < biomeIn.getSpawningChance()) {
                BiomeGenBase.SpawnListEntry biomegenbase$spawnlistentry = WeightedRandom.getRandomItem(worldIn.rand, list);
                int i = biomegenbase$spawnlistentry.minGroupCount + randomIn.nextInt(1 + biomegenbase$spawnlistentry.maxGroupCount - biomegenbase$spawnlistentry.minGroupCount);
                IEntityLivingData ientitylivingdata = null;
                int j = p_77191_2_ + randomIn.nextInt(p_77191_4_);
                int k = p_77191_3_ + randomIn.nextInt(p_77191_5_);
                int l = j;
                int i1 = k;

                for (int j1 = 0; j1 < i; j1++) {
                    boolean flag = false;

                    for (int k1 = 0; !flag && k1 < 4; k1++) {
                        BlockPos blockpos = worldIn.getTopSolidOrLiquidBlock(new BlockPos(j, 0, k));
                        if (canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType.ON_GROUND, worldIn, blockpos)) {
                            EntityLiving entityliving;
                            try {
                                entityliving = biomegenbase$spawnlistentry.entityClass.getConstructor(World.class).newInstance(worldIn);
                            } catch (Exception exception) {
                                exception.printStackTrace();
                                continue;
                            }

                            entityliving.setLocationAndAngles(j + 0.5F, blockpos.getY(), k + 0.5F, randomIn.nextFloat() * 360.0F, 0.0F);
                            worldIn.spawnEntityInWorld(entityliving);
                            ientitylivingdata = entityliving.onInitialSpawn(worldIn.getDifficultyForLocation(new BlockPos(entityliving)), ientitylivingdata);
                            flag = true;
                        }

                        j += randomIn.nextInt(5) - randomIn.nextInt(5);

                        for (k += randomIn.nextInt(5) - randomIn.nextInt(5);
                            j < p_77191_2_ || j >= p_77191_2_ + p_77191_4_ || k < p_77191_3_ || k >= p_77191_3_ + p_77191_4_;
                            k = i1 + randomIn.nextInt(5) - randomIn.nextInt(5)
                        ) {
                            j = l + randomIn.nextInt(5) - randomIn.nextInt(5);
                        }
                    }
                }
            }
        }
    }
}
