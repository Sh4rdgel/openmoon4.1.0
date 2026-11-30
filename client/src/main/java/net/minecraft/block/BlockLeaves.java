package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public abstract class BlockLeaves extends BlockLeavesBase {
    public static final PropertyBool DECAYABLE = PropertyBool.create("decayable");
    public static final PropertyBool CHECK_DECAY = PropertyBool.create("check_decay");
    int[] surroundings;
    protected int iconIndex;
    protected boolean isTransparent;

    public BlockLeaves() {
        super(Material.leaves, false);
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setHardness(0.2F);
        this.setLightOpacity(1);
        this.setStepSound(soundTypeGrass);
    }

    @Override
    public int getBlockColor() {
        return ColorizerFoliage.getFoliageColor(0.5, 1.0);
    }

    @Override
    public int getRenderColor(IBlockState state) {
        return ColorizerFoliage.getFoliageColorBasic();
    }

    @Override
    public int colorMultiplier(IBlockAccess worldIn, BlockPos pos, int renderPass) {
        return BiomeColorHelper.getFoliageColorAtPos(worldIn, pos);
    }

    @Override
    public void breakBlock(World worldIn, BlockPos pos, IBlockState state) {
        byte radius = 1;
        int i = radius + 1;
        int k = pos.getX();
        int l = pos.getY();
        int i1 = pos.getZ();
        if (worldIn.isAreaLoaded(new BlockPos(k - i, l - i, i1 - i), new BlockPos(k + i, l + i, i1 + i))) {
            for (int j1 = -radius; j1 <= radius; j1++) {
                for (int k1 = -radius; k1 <= radius; k1++) {
                    for (int l1 = -radius; l1 <= radius; l1++) {
                        BlockPos blockpos = pos.add(j1, k1, l1);
                        IBlockState iblockstate = worldIn.getBlockState(blockpos);
                        if (iblockstate.getBlock().getMaterial() == Material.leaves && !iblockstate.getValue(CHECK_DECAY)) {
                            worldIn.setBlockState(blockpos, iblockstate.withProperty(CHECK_DECAY, Boolean.TRUE), 4);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
        if (!worldIn.isRemote && state.getValue(CHECK_DECAY) && state.getValue(DECAYABLE)) {
            byte checkRadius = 4;
            int i = checkRadius + 1;
            int k = pos.getX();
            int l = pos.getY();
            int i1 = pos.getZ();
            byte gridSize = 32;
            int j = gridSize * gridSize;
            int j1 = gridSize / 2;
            if (this.surroundings == null) {
                this.surroundings = new int[gridSize * gridSize * gridSize];
            }

            if (worldIn.isAreaLoaded(new BlockPos(k - i, l - i, i1 - i), new BlockPos(k + i, l + i, i1 + i))) {
                BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

                for (int i2 = -checkRadius; i2 <= checkRadius; i2++) {
                    for (int j2 = -checkRadius; j2 <= checkRadius; j2++) {
                        for (int k2 = -checkRadius; k2 <= checkRadius; k2++) {
                            Block block = worldIn.getBlockState(blockpos$mutableblockpos.set(k + i2, l + j2, i1 + k2)).getBlock();
                            if (block != Blocks.log && block != Blocks.log2) {
                                if (block.getMaterial() == Material.leaves) {
                                    this.surroundings[(i2 + j1) * j + (j2 + j1) * gridSize + k2 + j1] = -2;
                                } else {
                                    this.surroundings[(i2 + j1) * j + (j2 + j1) * gridSize + k2 + j1] = -1;
                                }
                            } else {
                                this.surroundings[(i2 + j1) * j + (j2 + j1) * gridSize + k2 + j1] = 0;
                            }
                        }
                    }
                }

                for (int i3 = 1; i3 <= 4; i3++) {
                    for (int j3 = -checkRadius; j3 <= checkRadius; j3++) {
                        for (int k3 = -checkRadius; k3 <= checkRadius; k3++) {
                            for (int l3 = -checkRadius; l3 <= checkRadius; l3++) {
                                if (this.surroundings[(j3 + j1) * j + (k3 + j1) * gridSize + l3 + j1] == i3 - 1) {
                                    if (this.surroundings[(j3 + j1 - 1) * j + (k3 + j1) * gridSize + l3 + j1] == -2) {
                                        this.surroundings[(j3 + j1 - 1) * j + (k3 + j1) * gridSize + l3 + j1] = i3;
                                    }

                                    if (this.surroundings[(j3 + j1 + 1) * j + (k3 + j1) * gridSize + l3 + j1] == -2) {
                                        this.surroundings[(j3 + j1 + 1) * j + (k3 + j1) * gridSize + l3 + j1] = i3;
                                    }

                                    if (this.surroundings[(j3 + j1) * j + (k3 + j1 - 1) * gridSize + l3 + j1] == -2) {
                                        this.surroundings[(j3 + j1) * j + (k3 + j1 - 1) * gridSize + l3 + j1] = i3;
                                    }

                                    if (this.surroundings[(j3 + j1) * j + (k3 + j1 + 1) * gridSize + l3 + j1] == -2) {
                                        this.surroundings[(j3 + j1) * j + (k3 + j1 + 1) * gridSize + l3 + j1] = i3;
                                    }

                                    if (this.surroundings[(j3 + j1) * j + (k3 + j1) * gridSize + (l3 + j1 - 1)] == -2) {
                                        this.surroundings[(j3 + j1) * j + (k3 + j1) * gridSize + (l3 + j1 - 1)] = i3;
                                    }

                                    if (this.surroundings[(j3 + j1) * j + (k3 + j1) * gridSize + l3 + j1 + 1] == -2) {
                                        this.surroundings[(j3 + j1) * j + (k3 + j1) * gridSize + l3 + j1 + 1] = i3;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            int l2 = this.surroundings[j1 * j + j1 * gridSize + j1];
            if (l2 >= 0) {
                worldIn.setBlockState(pos, state.withProperty(CHECK_DECAY, Boolean.FALSE), 4);
            } else {
                this.destroy(worldIn, pos);
            }
        }
    }

    @Override
    public void randomDisplayTick(World worldIn, BlockPos pos, IBlockState state, Random rand) {
        if (worldIn.isRainingAt(pos.up()) && !World.doesBlockHaveSolidTopSurface(worldIn, pos.down()) && rand.nextInt(15) == 1) {
            double d0 = pos.getX() + rand.nextFloat();
            double d1 = pos.getY() - 0.05;
            double d2 = pos.getZ() + rand.nextFloat();
            worldIn.spawnParticle(EnumParticleTypes.DRIP_WATER, d0, d1, d2, 0.0, 0.0, 0.0);
        }
    }

    private void destroy(World worldIn, BlockPos pos) {
        this.dropBlockAsItem(worldIn, pos, worldIn.getBlockState(pos), 0);
        worldIn.setBlockToAir(pos);
    }

    @Override
    public int quantityDropped(Random random) {
        return random.nextInt(20) == 0 ? 1 : 0;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return Item.getItemFromBlock(Blocks.sapling);
    }

    @Override
    public void dropBlockAsItemWithChance(World worldIn, BlockPos pos, IBlockState state, float chance, int fortune) {
        if (!worldIn.isRemote) {
            int i = this.getSaplingDropChance(state);
            if (fortune > 0) {
                i -= 2 << fortune;
                if (i < 10) {
                    i = 10;
                }
            }

            if (worldIn.rand.nextInt(i) == 0) {
                Item item = this.getItemDropped(state, worldIn.rand, fortune);
                spawnAsEntity(worldIn, pos, new ItemStack(item, 1, this.damageDropped(state)));
            }

            i = 200;
            if (fortune > 0) {
                i -= 10 << fortune;
                if (i < 40) {
                    i = 40;
                }
            }

            this.dropApple(worldIn, pos, state, i);
        }
    }

    protected void dropApple(World worldIn, BlockPos pos, IBlockState state, int chance) {
    }

    protected int getSaplingDropChance(IBlockState state) {
        return 20;
    }

    @Override
    public boolean isFullBlock() {
        return !this.fancyGraphics;
    }

    public void setGraphicsLevel(boolean fancy) {
        this.isTransparent = fancy;
        this.fancyGraphics = fancy;
        this.iconIndex = fancy ? 0 : 1;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return this.isTransparent ? EnumWorldBlockLayer.CUTOUT_MIPPED : EnumWorldBlockLayer.SOLID;
    }

    @Override
    public boolean isNormalCube() {
        return false;
    }

    public abstract BlockPlanks.EnumType getWoodType(int meta);
}
