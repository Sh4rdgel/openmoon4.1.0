package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.Matches;
import net.optifine.model.BlockModelUtils;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.render.RenderEnv;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.TileEntityUtils;

public class ConnectedTextures {
    private static Map[] spriteQuadMaps = null;
    private static Map[] spriteQuadFullMaps = null;
    private static Map[][] spriteQuadCompactMaps = null;
    private static ConnectedProperties[][] blockProperties = null;
    private static ConnectedProperties[][] tileProperties = null;
    private static boolean multipass = false;
    protected static final int UNKNOWN = -1;
    protected static final int Y_NEG_DOWN = 0;
    protected static final int Y_POS_UP = 1;
    protected static final int Z_NEG_NORTH = 2;
    protected static final int Z_POS_SOUTH = 3;
    protected static final int X_NEG_WEST = 4;
    protected static final int X_POS_EAST = 5;
    private static final int Y_AXIS = 0;
    private static final int Z_AXIS = 1;
    private static final int X_AXIS = 2;
    public static final IBlockState AIR_DEFAULT_STATE = Blocks.air.getDefaultState();
    private static TextureAtlasSprite emptySprite = null;
    private static final BlockDir[] SIDES_Y_NEG_DOWN = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.NORTH, BlockDir.SOUTH};
    private static final BlockDir[] SIDES_Y_POS_UP = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.SOUTH, BlockDir.NORTH};
    private static final BlockDir[] SIDES_Z_NEG_NORTH = new BlockDir[]{BlockDir.EAST, BlockDir.WEST, BlockDir.DOWN, BlockDir.UP};
    private static final BlockDir[] SIDES_Z_POS_SOUTH = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.DOWN, BlockDir.UP};
    private static final BlockDir[] SIDES_X_NEG_WEST = new BlockDir[]{BlockDir.NORTH, BlockDir.SOUTH, BlockDir.DOWN, BlockDir.UP};
    private static final BlockDir[] SIDES_X_POS_EAST = new BlockDir[]{BlockDir.SOUTH, BlockDir.NORTH, BlockDir.DOWN, BlockDir.UP};
    private static final BlockDir[] SIDES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.UP, BlockDir.DOWN};
    private static final BlockDir[] SIDES_X_POS_EAST_X_AXIS = new BlockDir[]{BlockDir.NORTH, BlockDir.SOUTH, BlockDir.UP, BlockDir.DOWN};
    private static final BlockDir[] EDGES_Y_NEG_DOWN = new BlockDir[]{BlockDir.NORTH_EAST, BlockDir.NORTH_WEST, BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST};
    private static final BlockDir[] EDGES_Y_POS_UP = new BlockDir[]{BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST, BlockDir.NORTH_EAST, BlockDir.NORTH_WEST};
    private static final BlockDir[] EDGES_Z_NEG_NORTH = new BlockDir[]{BlockDir.DOWN_WEST, BlockDir.DOWN_EAST, BlockDir.UP_WEST, BlockDir.UP_EAST};
    private static final BlockDir[] EDGES_Z_POS_SOUTH = new BlockDir[]{BlockDir.DOWN_EAST, BlockDir.DOWN_WEST, BlockDir.UP_EAST, BlockDir.UP_WEST};
    private static final BlockDir[] EDGES_X_NEG_WEST = new BlockDir[]{BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH, BlockDir.UP_SOUTH, BlockDir.UP_NORTH};
    private static final BlockDir[] EDGES_X_POS_EAST = new BlockDir[]{BlockDir.DOWN_NORTH, BlockDir.DOWN_SOUTH, BlockDir.UP_NORTH, BlockDir.UP_SOUTH};
    private static final BlockDir[] EDGES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{BlockDir.UP_EAST, BlockDir.UP_WEST, BlockDir.DOWN_EAST, BlockDir.DOWN_WEST};
    private static final BlockDir[] EDGES_X_POS_EAST_X_AXIS = new BlockDir[]{BlockDir.UP_SOUTH, BlockDir.UP_NORTH, BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH};
    public static final TextureAtlasSprite SPRITE_DEFAULT = new TextureAtlasSprite("<default>");

    public static BakedQuad[] getConnectedTexture(IBlockAccess var0, IBlockState var1, BlockPos var2, BakedQuad var3, RenderEnv var4) {
        TextureAtlasSprite var5 = var3.getSprite();
        if (var5 == null) {
            return var4.getArrayQuadsCtm(var3);
        } else {
            Block var6 = var1.getBlock();
            if (skipConnectedTexture(var0, var1, var2, var3, var4)) {
                var3 = getQuad(emptySprite, var3);
                return var4.getArrayQuadsCtm(var3);
            } else {
                EnumFacing var7 = var3.getFace();
                return getConnectedTextureMultiPass(var0, var1, var2, var7, var3, var4);
            }
        }
    }

    private static boolean skipConnectedTexture(IBlockAccess var0, IBlockState var1, BlockPos var2, BakedQuad var3, RenderEnv var4) {
        Block var5 = var1.getBlock();
        if (var5 instanceof BlockPane) {
            TextureAtlasSprite var6 = var3.getSprite();
            if (var6.getIconName().startsWith("minecraft:blocks/glass_pane_top")) {
                IBlockState var14 = var0.getBlockState(var2.offset(var3.getFace()));
                return var14 == var1;
            }
        }

        if (var5 instanceof BlockPane) {
            EnumFacing var13 = var3.getFace();
            if (var13 != EnumFacing.UP && var13 != EnumFacing.DOWN) {
                return false;
            } else if (!var3.isFaceQuad()) {
                return false;
            } else {
                BlockPos var7 = var2.offset(var3.getFace());
                IBlockState var8 = var0.getBlockState(var7);
                if (var8.getBlock() != var5) {
                    return false;
                } else if (var5 == Blocks.stained_glass_pane && var8.getValue(BlockStainedGlassPane.COLOR) != var1.getValue(BlockStainedGlassPane.COLOR)) {
                    return false;
                } else {
                    var8 = var8.getBlock().getActualState(var8, var0, var7);
                    double var9 = var3.getMidX();
                    if (var9 < 0.4) {
                        return var8.getValue(BlockPane.WEST);
                    } else if (var9 > 0.6) {
                        return var8.getValue(BlockPane.EAST);
                    } else {
                        double var11 = var3.getMidZ();
                        if (var11 < 0.4) {
                            return var8.getValue(BlockPane.NORTH);
                        } else {
                            return var11 <= 0.6 ? true : var8.getValue(BlockPane.SOUTH);
                        }
                    }
                }
            }
        } else {
            return false;
        }
    }

    protected static BakedQuad[] getQuads(TextureAtlasSprite var0, BakedQuad var1, RenderEnv var2) {
        if (var0 == null) {
            return null;
        }

        if (var0 == SPRITE_DEFAULT) {
            return var2.getArrayQuadsCtm(var1);
        }

        BakedQuad var3 = getQuad(var0, var1);
        return var2.getArrayQuadsCtm(var3);
    }

    private static synchronized BakedQuad getQuad(TextureAtlasSprite var0, BakedQuad var1) {
        if (spriteQuadMaps == null) {
            return var1;
        }

        int var2 = var0.getIndexInMap();
        if (var2 >= 0 && var2 < spriteQuadMaps.length) {
            Map var3 = spriteQuadMaps[var2];
            if (var3 == null) {
                var3 = new IdentityHashMap(1);
                spriteQuadMaps[var2] = var3;
            }

            BakedQuad var4 = (BakedQuad)var3.get(var1);
            if (var4 == null) {
                var4 = makeSpriteQuad(var1, var0);
                var3.put(var1, var4);
            }

            return var4;
        } else {
            return var1;
        }
    }

    private static synchronized BakedQuad getQuadFull(TextureAtlasSprite var0, BakedQuad var1, int var2) {
        if (spriteQuadFullMaps == null) {
            return null;
        }

        if (var0 == null) {
            return null;
        }

        int var3 = var0.getIndexInMap();
        if (var3 >= 0 && var3 < spriteQuadFullMaps.length) {
            Map var4 = spriteQuadFullMaps[var3];
            if (var4 == null) {
                var4 = new EnumMap<>(EnumFacing.class);
                spriteQuadFullMaps[var3] = var4;
            }

            EnumFacing var5 = var1.getFace();
            BakedQuad var6 = (BakedQuad)var4.get(var5);
            if (var6 == null) {
                var6 = BlockModelUtils.makeBakedQuad(var5, var0, var2);
                var4.put(var5, var6);
            }

            return var6;
        } else {
            return null;
        }
    }

    private static BakedQuad makeSpriteQuad(BakedQuad var0, TextureAtlasSprite var1) {
        int[] var2 = (int[])var0.getVertexData().clone();
        TextureAtlasSprite var3 = var0.getSprite();

        for (int var4 = 0; var4 < 4; var4++) {
            fixVertex(var2, var4, var3, var1);
        }

        return new BakedQuad(var2, var0.getTintIndex(), var0.getFace(), var1);
    }

    private static void fixVertex(int[] var0, int var1, TextureAtlasSprite var2, TextureAtlasSprite var3) {
        int var4 = var0.length / 4;
        int var5 = var4 * var1;
        float var6 = Float.intBitsToFloat(var0[var5 + 4]);
        float var7 = Float.intBitsToFloat(var0[var5 + 4 + 1]);
        double var8 = var2.getSpriteU16(var6);
        double var10 = var2.getSpriteV16(var7);
        var0[var5 + 4] = Float.floatToRawIntBits(var3.getInterpolatedU(var8));
        var0[var5 + 4 + 1] = Float.floatToRawIntBits(var3.getInterpolatedV(var10));
    }

    private static BakedQuad[] getConnectedTextureMultiPass(IBlockAccess var0, IBlockState var1, BlockPos var2, EnumFacing var3, BakedQuad var4, RenderEnv var5) {
        BakedQuad[] var6 = getConnectedTextureSingle(var0, var1, var2, var3, var4, true, 0, var5);
        if (!multipass) {
            return var6;
        }

        if (var6.length == 1 && var6[0] == var4) {
            return var6;
        }

        List var7 = var5.getListQuadsCtmMultipass(var6);

        for (int var8 = 0; var8 < var7.size(); var8++) {
            BakedQuad var9 = (BakedQuad)var7.get(var8);

            for (int var10 = 0; var10 < 3; var10++) {
                BakedQuad[] var11 = getConnectedTextureSingle(var0, var1, var2, var3, var9, false, var10 + 1, var5);
                if (var11.length != 1 || var11[0] == var9) {
                    break;
                }

                var9 = var11[0];
            }

            var7.set(var8, var9);
        }

        for (int var12 = 0; var12 < var6.length; var12++) {
            var6[var12] = (BakedQuad)var7.get(var12);
        }

        return var6;
    }

    public static BakedQuad[] getConnectedTextureSingle(
        IBlockAccess var0, IBlockState var1, BlockPos var2, EnumFacing var3, BakedQuad var4, boolean var5, int var6, RenderEnv var7
    ) {
        Block var8 = var1.getBlock();
        if (!(var1 instanceof BlockStateBase var9)) {
            return var7.getArrayQuadsCtm(var4);
        } else {
            TextureAtlasSprite var10 = var4.getSprite();
            if (tileProperties != null) {
                int var11 = var10.getIndexInMap();
                if (var11 >= 0 && var11 < tileProperties.length) {
                    ConnectedProperties[] var12 = tileProperties[var11];
                    if (var12 != null) {
                        int var13 = getSide(var3);

                        for (ConnectedProperties var17 : var12) {
                            if (var17 != null && var17.matchesBlockId(var9.getBlockId())) {
                                BakedQuad[] var18 = getConnectedTexture(var17, var0, var9, var2, var13, var4, var6, var7);
                                if (var18 != null) {
                                    return var18;
                                }
                            }
                        }
                    }
                }
            }

            if (blockProperties != null && var5) {
                int var19 = var7.getBlockId();
                if (var19 >= 0 && var19 < blockProperties.length) {
                    ConnectedProperties[] var20 = blockProperties[var19];
                    if (var20 != null) {
                        int var21 = getSide(var3);

                        for (ConnectedProperties var25 : var20) {
                            if (var25 != null && var25.matchesIcon(var10)) {
                                BakedQuad[] var26 = getConnectedTexture(var25, var0, var9, var2, var21, var4, var6, var7);
                                if (var26 != null) {
                                    return var26;
                                }
                            }
                        }
                    }
                }
            }

            return var7.getArrayQuadsCtm(var4);
        }
    }

    public static int getSide(EnumFacing var0) {
        if (var0 == null) {
            return -1;
        }

        switch (var0) {
            case DOWN:
                return 0;
            case UP:
                return 1;
            case EAST:
                return 5;
            case WEST:
                return 4;
            case NORTH:
                return 2;
            case SOUTH:
                return 3;
            default:
                return -1;
        }
    }

    private static EnumFacing getFacing(int var0) {
        switch (var0) {
            case 0:
                return EnumFacing.DOWN;
            case 1:
            default:
                return EnumFacing.UP;
            case 2:
                return EnumFacing.NORTH;
            case 3:
                return EnumFacing.SOUTH;
            case 4:
                return EnumFacing.WEST;
            case 5:
                return EnumFacing.EAST;
        }
    }

    private static BakedQuad[] getConnectedTexture(
        ConnectedProperties var0, IBlockAccess var1, BlockStateBase var2, BlockPos var3, int var4, BakedQuad var5, int var6, RenderEnv var7
    ) {
        int var8 = 0;
        int var9 = var2.getMetadata();
        int var10 = var9;
        Block var11 = var2.getBlock();
        if (var11 instanceof BlockRotatedPillar) {
            var8 = getWoodAxis(var4, var9);
            if (var0.getMetadataMax() <= 3) {
                var10 = var9 & 3;
            }
        }

        if (var11 instanceof BlockQuartz) {
            var8 = getQuartzAxis(var4, var9);
            if (var0.getMetadataMax() <= 2 && var10 > 2) {
                var10 = 2;
            }
        }

        if (!var0.matchesBlock(var2.getBlockId(), var10)) {
            return null;
        }

        if (var4 >= 0 && var0.faces != 63) {
            int var12 = var4;
            if (var8 != 0) {
                var12 = fixSideByAxis(var4, var8);
            }

            if ((1 << var12 & var0.faces) == 0) {
                return null;
            }
        }

        int var14 = var3.getY();
        if (var0.heights != null && !var0.heights.isInRange(var14)) {
            return null;
        }

        if (var0.biomes != null) {
            BiomeGenBase var13 = var1.getBiomeGenForCoords(var3);
            if (!var0.matchesBiome(var13)) {
                return null;
            }
        }

        if (var0.nbtName != null) {
            String var15 = TileEntityUtils.getTileEntityName(var1, var3);
            if (!var0.nbtName.matchesValue(var15)) {
                return null;
            }
        }

        TextureAtlasSprite var16 = var5.getSprite();
        switch (var0.method) {
            case 1:
                return getQuads(getConnectedTextureCtm(var0, var1, var2, var3, var8, var4, var16, var9, var7), var5, var7);
            case 2:
                return getQuads(getConnectedTextureVertical(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
            case 3:
                return getQuads(getConnectedTextureTop(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
            case 4:
                return getQuads(getConnectedTextureRandom(var0, var1, var2, var3, var4), var5, var7);
            case 5:
                return getQuads(getConnectedTextureRepeat(var0, var3, var4), var5, var7);
            case 6:
                return getQuads(getConnectedTextureHorizontal(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
            case 7:
                return getQuads(getConnectedTextureFixed(var0), var5, var7);
            case 8:
                return getQuads(getConnectedTextureHorizontalVertical(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
            case 9:
                return getQuads(getConnectedTextureVerticalHorizontal(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
            case 10:
                if (var6 == 0) {
                    return getConnectedTextureCtmCompact(var0, var1, var2, var3, var8, var4, var5, var9, var7);
                }
            default:
                return null;
            case 11:
                return getConnectedTextureOverlay(var0, var1, var2, var3, var8, var4, var5, var9, var7);
            case 12:
                return getConnectedTextureOverlayFixed(var0, var5, var7);
            case 13:
                return getConnectedTextureOverlayRandom(var0, var1, var2, var3, var4, var5, var7);
            case 14:
                return getConnectedTextureOverlayRepeat(var0, var3, var4, var5, var7);
            case 15:
                return getConnectedTextureOverlayCtm(var0, var1, var2, var3, var8, var4, var5, var9, var7);
        }
    }

    private static int fixSideByAxis(int var0, int var1) {
        switch (var1) {
            case 1:
                switch (var0) {
                    case 0:
                        return 2;
                    case 1:
                        return 3;
                    case 2:
                        return 1;
                    case 3:
                        return 0;
                    default:
                        return var0;
                }
            case 2:
                switch (var0) {
                    case 0:
                        return 4;
                    case 1:
                        return 5;
                    case 2:
                    case 3:
                    default:
                        return var0;
                    case 4:
                        return 1;
                    case 5:
                        return 0;
                }
            default:
                return var0;
        }
    }

    private static int getWoodAxis(int var0, int var1) {
        int var2 = (var1 & 12) >> 2;
        switch (var2) {
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    private static int getQuartzAxis(int var0, int var1) {
        switch (var1) {
            case 3:
                return 2;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    private static TextureAtlasSprite getConnectedTextureRandom(ConnectedProperties var0, IBlockAccess var1, BlockStateBase var2, BlockPos var3, int var4) {
        if (var0.tileIcons.length == 1) {
            return var0.tileIcons[0];
        }

        int var5 = var4 / var0.symmetry * var0.symmetry;
        if (var0.linked) {
            BlockPos var6 = var3.down();

            for (IBlockState var7 = var1.getBlockState(var6); var7.getBlock() == var2.getBlock(); var7 = var1.getBlockState(var6)) {
                var3 = var6;
                var6 = var6.down();
                if (var6.getY() < 0) {
                    break;
                }
            }
        }

        int var11 = Config.getRandom(var3, var5) & 2147483647;

        for (int var12 = 0; var12 < var0.randomLoops; var12++) {
            var11 = Config.intHash(var11);
        }

        int var13 = 0;
        if (var0.weights == null) {
            var13 = var11 % var0.tileIcons.length;
        } else {
            int var8 = var11 % var0.sumAllWeights;
            int[] var9 = var0.sumWeights;

            for (int var10 = 0; var10 < var9.length; var10++) {
                if (var8 < var9[var10]) {
                    var13 = var10;
                    break;
                }
            }
        }

        return var0.tileIcons[var13];
    }

    private static TextureAtlasSprite getConnectedTextureFixed(ConnectedProperties var0) {
        return var0.tileIcons[0];
    }

    private static TextureAtlasSprite getConnectedTextureRepeat(ConnectedProperties var0, BlockPos var1, int var2) {
        if (var0.tileIcons.length == 1) {
            return var0.tileIcons[0];
        }

        int var3 = var1.getX();
        int var4 = var1.getY();
        int var5 = var1.getZ();
        int var6 = 0;
        int var7 = 0;
        switch (var2) {
            case 0:
                var6 = var3;
                var7 = -var5 - 1;
                break;
            case 1:
                var6 = var3;
                var7 = var5;
                break;
            case 2:
                var6 = -var3 - 1;
                var7 = -var4;
                break;
            case 3:
                var6 = var3;
                var7 = -var4;
                break;
            case 4:
                var6 = var5;
                var7 = -var4;
                break;
            case 5:
                var6 = -var5 - 1;
                var7 = -var4;
        }

        var6 %= var0.width;
        var7 %= var0.height;
        if (var6 < 0) {
            var6 += var0.width;
        }

        if (var7 < 0) {
            var7 += var0.height;
        }

        int var8 = var7 * var0.width + var6;
        return var0.tileIcons[var8];
    }

    private static TextureAtlasSprite getConnectedTextureCtm(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7, RenderEnv var8
    ) {
        int var9 = getConnectedTextureCtmIndex(var0, var1, var2, var3, var4, var5, var6, var7, var8);
        return var0.tileIcons[var9];
    }

    private static synchronized BakedQuad[] getConnectedTextureCtmCompact(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, BakedQuad var6, int var7, RenderEnv var8
    ) {
        TextureAtlasSprite var9 = var6.getSprite();
        int var10 = getConnectedTextureCtmIndex(var0, var1, var2, var3, var4, var5, var9, var7, var8);
        return ConnectedTexturesCompact.getConnectedTextureCtmCompact(var10, var0, var5, var6, var8);
    }

    private static BakedQuad[] getConnectedTextureOverlay(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, BakedQuad var6, int var7, RenderEnv var8
    ) {
        if (!var6.isFullQuad()) {
            return null;
        }

        TextureAtlasSprite var9 = var6.getSprite();
        BlockDir[] var10 = getSideDirections(var5, var4);
        boolean[] var11 = var8.getBorderFlags();

        for (int var12 = 0; var12 < 4; var12++) {
            var11[var12] = isNeighbourOverlay(var0, var1, var2, var10[var12].offset(var3), var5, var9, var7);
        }

        ListQuadsOverlay var22 = var8.getListQuadsOverlay(var0.layer);

        Object var13;
        try {
            if (!var11[0] || !var11[1] || !var11[2] || !var11[3]) {
                if (var11[0] && var11[1] && var11[2]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[5], var6, var0.tintIndex), var0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                if (var11[0] && var11[2] && var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[6], var6, var0.tintIndex), var0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                if (var11[1] && var11[2] && var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[12], var6, var0.tintIndex), var0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                if (var11[0] && var11[1] && var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[13], var6, var0.tintIndex), var0.tintBlockState);
                    var13 = null;
                    return (BakedQuad[])var13;
                }

                BlockDir[] var14 = getEdgeDirections(var5, var4);
                boolean[] var15 = var8.getBorderFlags2();

                for (int var16 = 0; var16 < 4; var16++) {
                    var15[var16] = isNeighbourOverlay(var0, var1, var2, var14[var16].offset(var3), var5, var9, var7);
                }

                if (var11[1] && var11[2]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[3], var6, var0.tintIndex), var0.tintBlockState);
                    if (var15[3]) {
                        var22.addQuad(getQuadFull(var0.tileIcons[16], var6, var0.tintIndex), var0.tintBlockState);
                    }

                    Object var31 = null;
                    return (BakedQuad[])var31;
                }

                if (var11[0] && var11[2]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[4], var6, var0.tintIndex), var0.tintBlockState);
                    if (var15[2]) {
                        var22.addQuad(getQuadFull(var0.tileIcons[14], var6, var0.tintIndex), var0.tintBlockState);
                    }

                    Object var30 = null;
                    return (BakedQuad[])var30;
                }

                if (var11[1] && var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[10], var6, var0.tintIndex), var0.tintBlockState);
                    if (var15[1]) {
                        var22.addQuad(getQuadFull(var0.tileIcons[2], var6, var0.tintIndex), var0.tintBlockState);
                    }

                    Object var29 = null;
                    return (BakedQuad[])var29;
                }

                if (var11[0] && var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[11], var6, var0.tintIndex), var0.tintBlockState);
                    if (var15[0]) {
                        var22.addQuad(getQuadFull(var0.tileIcons[0], var6, var0.tintIndex), var0.tintBlockState);
                    }

                    Object var28 = null;
                    return (BakedQuad[])var28;
                }

                boolean[] var27 = var8.getBorderFlags3();

                for (int var17 = 0; var17 < 4; var17++) {
                    var27[var17] = isNeighbourMatching(var0, var1, var2, var10[var17].offset(var3), var5, var9, var7);
                }

                if (var11[0]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[9], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var11[1]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[7], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var11[2]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[1], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[15], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var15[0] && (var27[1] || var27[2]) && !var11[1] && !var11[2]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[0], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var15[1] && (var27[0] || var27[2]) && !var11[0] && !var11[2]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[2], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var15[2] && (var27[1] || var27[3]) && !var11[1] && !var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[14], var6, var0.tintIndex), var0.tintBlockState);
                }

                if (var15[3] && (var27[0] || var27[3]) && !var11[0] && !var11[3]) {
                    var22.addQuad(getQuadFull(var0.tileIcons[16], var6, var0.tintIndex), var0.tintBlockState);
                }

                Object var32 = null;
                return (BakedQuad[])var32;
            }

            var22.addQuad(getQuadFull(var0.tileIcons[8], var6, var0.tintIndex), var0.tintBlockState);
            var13 = null;
        } finally {
            if (var22.size() > 0) {
                var8.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var13;
    }

    private static BakedQuad[] getConnectedTextureOverlayFixed(ConnectedProperties var0, BakedQuad var1, RenderEnv var2) {
        if (!var1.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var3 = var2.getListQuadsOverlay(var0.layer);

        Object var4;
        try {
            TextureAtlasSprite var5 = getConnectedTextureFixed(var0);
            if (var5 != null) {
                var3.addQuad(getQuadFull(var5, var1, var0.tintIndex), var0.tintBlockState);
            }

            var4 = null;
        } finally {
            if (var3.size() > 0) {
                var2.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var4;
    }

    private static BakedQuad[] getConnectedTextureOverlayRandom(
        ConnectedProperties var0, IBlockAccess var1, BlockStateBase var2, BlockPos var3, int var4, BakedQuad var5, RenderEnv var6
    ) {
        if (!var5.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var7 = var6.getListQuadsOverlay(var0.layer);

        Object var8;
        try {
            TextureAtlasSprite var9 = getConnectedTextureRandom(var0, var1, var2, var3, var4);
            if (var9 != null) {
                var7.addQuad(getQuadFull(var9, var5, var0.tintIndex), var0.tintBlockState);
            }

            var8 = null;
        } finally {
            if (var7.size() > 0) {
                var6.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var8;
    }

    private static BakedQuad[] getConnectedTextureOverlayRepeat(ConnectedProperties var0, BlockPos var1, int var2, BakedQuad var3, RenderEnv var4) {
        if (!var3.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var5 = var4.getListQuadsOverlay(var0.layer);

        Object var6;
        try {
            TextureAtlasSprite var7 = getConnectedTextureRepeat(var0, var1, var2);
            if (var7 != null) {
                var5.addQuad(getQuadFull(var7, var3, var0.tintIndex), var0.tintBlockState);
            }

            var6 = null;
        } finally {
            if (var5.size() > 0) {
                var4.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var6;
    }

    private static BakedQuad[] getConnectedTextureOverlayCtm(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, BakedQuad var6, int var7, RenderEnv var8
    ) {
        if (!var6.isFullQuad()) {
            return null;
        }

        ListQuadsOverlay var9 = var8.getListQuadsOverlay(var0.layer);

        Object var10;
        try {
            TextureAtlasSprite var11 = getConnectedTextureCtm(var0, var1, var2, var3, var4, var5, var6.getSprite(), var7, var8);
            if (var11 != null) {
                var9.addQuad(getQuadFull(var11, var6, var0.tintIndex), var0.tintBlockState);
            }

            var10 = null;
        } finally {
            if (var9.size() > 0) {
                var8.setOverlaysRendered(true);
            }
        }

        return (BakedQuad[])var10;
    }

    private static BlockDir[] getSideDirections(int var0, int var1) {
        switch (var0) {
            case 0:
                return SIDES_Y_NEG_DOWN;
            case 1:
                return SIDES_Y_POS_UP;
            case 2:
                if (var1 == 1) {
                    return SIDES_Z_NEG_NORTH_Z_AXIS;
                }

                return SIDES_Z_NEG_NORTH;
            case 3:
                return SIDES_Z_POS_SOUTH;
            case 4:
                return SIDES_X_NEG_WEST;
            case 5:
                if (var1 == 2) {
                    return SIDES_X_POS_EAST_X_AXIS;
                }

                return SIDES_X_POS_EAST;
            default:
                throw new IllegalArgumentException("Unknown side: " + var0);
        }
    }

    private static BlockDir[] getEdgeDirections(int var0, int var1) {
        switch (var0) {
            case 0:
                return EDGES_Y_NEG_DOWN;
            case 1:
                return EDGES_Y_POS_UP;
            case 2:
                if (var1 == 1) {
                    return EDGES_Z_NEG_NORTH_Z_AXIS;
                }

                return EDGES_Z_NEG_NORTH;
            case 3:
                return EDGES_Z_POS_SOUTH;
            case 4:
                return EDGES_X_NEG_WEST;
            case 5:
                if (var1 == 2) {
                    return EDGES_X_POS_EAST_X_AXIS;
                }

                return EDGES_X_POS_EAST;
            default:
                throw new IllegalArgumentException("Unknown side: " + var0);
        }
    }

    protected static Map[][] getSpriteQuadCompactMaps() {
        return spriteQuadCompactMaps;
    }

    private static int getConnectedTextureCtmIndex(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7, RenderEnv var8
    ) {
        boolean[] var9 = var8.getBorderFlags();
        switch (var5) {
            case 0:
                var9[0] = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                var9[1] = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                var9[2] = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                var9[3] = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var16 = var3.down();
                    var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var16.west(), var5, var6, var7);
                    var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var16.east(), var5, var6, var7);
                    var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var16.north(), var5, var6, var7);
                    var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var16.south(), var5, var6, var7);
                }
                break;
            case 1:
                var9[0] = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                var9[1] = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                var9[2] = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                var9[3] = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var15 = var3.up();
                    var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var15.west(), var5, var6, var7);
                    var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var15.east(), var5, var6, var7);
                    var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var15.south(), var5, var6, var7);
                    var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var15.north(), var5, var6, var7);
                }
                break;
            case 2:
                var9[0] = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                var9[1] = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                var9[2] = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                var9[3] = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var14 = var3.north();
                    var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var14.east(), var5, var6, var7);
                    var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var14.west(), var5, var6, var7);
                    var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var14.down(), var5, var6, var7);
                    var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var14.up(), var5, var6, var7);
                }

                if (var4 == 1) {
                    switchValues(0, 1, var9);
                    switchValues(2, 3, var9);
                }
                break;
            case 3:
                var9[0] = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                var9[1] = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                var9[2] = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                var9[3] = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var13 = var3.south();
                    var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var13.west(), var5, var6, var7);
                    var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var13.east(), var5, var6, var7);
                    var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var13.down(), var5, var6, var7);
                    var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var13.up(), var5, var6, var7);
                }
                break;
            case 4:
                var9[0] = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                var9[1] = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                var9[2] = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                var9[3] = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var12 = var3.west();
                    var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var12.north(), var5, var6, var7);
                    var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var12.south(), var5, var6, var7);
                    var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var12.down(), var5, var6, var7);
                    var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var12.up(), var5, var6, var7);
                }
                break;
            case 5:
                var9[0] = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                var9[1] = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                var9[2] = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                var9[3] = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var10 = var3.east();
                    var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var10.south(), var5, var6, var7);
                    var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var10.north(), var5, var6, var7);
                    var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var10.down(), var5, var6, var7);
                    var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var10.up(), var5, var6, var7);
                }

                if (var4 == 2) {
                    switchValues(0, 1, var9);
                    switchValues(2, 3, var9);
                }
        }

        byte var17 = 0;
        if (var9[0] & !var9[1] & !var9[2] & !var9[3]) {
            var17 = 3;
        } else if (!var9[0] & var9[1] & !var9[2] & !var9[3]) {
            var17 = 1;
        } else if (!var9[0] & !var9[1] & var9[2] & !var9[3]) {
            var17 = 12;
        } else if (!var9[0] & !var9[1] & !var9[2] & var9[3]) {
            var17 = 36;
        } else if (var9[0] & var9[1] & !var9[2] & !var9[3]) {
            var17 = 2;
        } else if (!var9[0] & !var9[1] & var9[2] & var9[3]) {
            var17 = 24;
        } else if (var9[0] & !var9[1] & var9[2] & !var9[3]) {
            var17 = 15;
        } else if (var9[0] & !var9[1] & !var9[2] & var9[3]) {
            var17 = 39;
        } else if (!var9[0] & var9[1] & var9[2] & !var9[3]) {
            var17 = 13;
        } else if (!var9[0] & var9[1] & !var9[2] & var9[3]) {
            var17 = 37;
        } else if (!var9[0] & var9[1] & var9[2] & var9[3]) {
            var17 = 25;
        } else if (var9[0] & !var9[1] & var9[2] & var9[3]) {
            var17 = 27;
        } else if (var9[0] & var9[1] & !var9[2] & var9[3]) {
            var17 = 38;
        } else if (var9[0] & var9[1] & var9[2] & !var9[3]) {
            var17 = 14;
        } else if (var9[0] & var9[1] & var9[2] & var9[3]) {
            var17 = 26;
        }

        if (var17 == 0) {
            return var17;
        }

        if (!Config.isConnectedTextures()) {
            return var17;
        }

        switch (var5) {
            case 0:
                var9[0] = !isNeighbour(var0, var1, var2, var3.east().north(), var5, var6, var7);
                var9[1] = !isNeighbour(var0, var1, var2, var3.west().north(), var5, var6, var7);
                var9[2] = !isNeighbour(var0, var1, var2, var3.east().south(), var5, var6, var7);
                var9[3] = !isNeighbour(var0, var1, var2, var3.west().south(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var22 = var3.down();
                    var9[0] = var9[0] || isNeighbour(var0, var1, var2, var22.east().north(), var5, var6, var7);
                    var9[1] = var9[1] || isNeighbour(var0, var1, var2, var22.west().north(), var5, var6, var7);
                    var9[2] = var9[2] || isNeighbour(var0, var1, var2, var22.east().south(), var5, var6, var7);
                    var9[3] = var9[3] || isNeighbour(var0, var1, var2, var22.west().south(), var5, var6, var7);
                }
                break;
            case 1:
                var9[0] = !isNeighbour(var0, var1, var2, var3.east().south(), var5, var6, var7);
                var9[1] = !isNeighbour(var0, var1, var2, var3.west().south(), var5, var6, var7);
                var9[2] = !isNeighbour(var0, var1, var2, var3.east().north(), var5, var6, var7);
                var9[3] = !isNeighbour(var0, var1, var2, var3.west().north(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var21 = var3.up();
                    var9[0] = var9[0] || isNeighbour(var0, var1, var2, var21.east().south(), var5, var6, var7);
                    var9[1] = var9[1] || isNeighbour(var0, var1, var2, var21.west().south(), var5, var6, var7);
                    var9[2] = var9[2] || isNeighbour(var0, var1, var2, var21.east().north(), var5, var6, var7);
                    var9[3] = var9[3] || isNeighbour(var0, var1, var2, var21.west().north(), var5, var6, var7);
                }
                break;
            case 2:
                var9[0] = !isNeighbour(var0, var1, var2, var3.west().down(), var5, var6, var7);
                var9[1] = !isNeighbour(var0, var1, var2, var3.east().down(), var5, var6, var7);
                var9[2] = !isNeighbour(var0, var1, var2, var3.west().up(), var5, var6, var7);
                var9[3] = !isNeighbour(var0, var1, var2, var3.east().up(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var20 = var3.north();
                    var9[0] = var9[0] || isNeighbour(var0, var1, var2, var20.west().down(), var5, var6, var7);
                    var9[1] = var9[1] || isNeighbour(var0, var1, var2, var20.east().down(), var5, var6, var7);
                    var9[2] = var9[2] || isNeighbour(var0, var1, var2, var20.west().up(), var5, var6, var7);
                    var9[3] = var9[3] || isNeighbour(var0, var1, var2, var20.east().up(), var5, var6, var7);
                }

                if (var4 == 1) {
                    switchValues(0, 3, var9);
                    switchValues(1, 2, var9);
                }
                break;
            case 3:
                var9[0] = !isNeighbour(var0, var1, var2, var3.east().down(), var5, var6, var7);
                var9[1] = !isNeighbour(var0, var1, var2, var3.west().down(), var5, var6, var7);
                var9[2] = !isNeighbour(var0, var1, var2, var3.east().up(), var5, var6, var7);
                var9[3] = !isNeighbour(var0, var1, var2, var3.west().up(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var19 = var3.south();
                    var9[0] = var9[0] || isNeighbour(var0, var1, var2, var19.east().down(), var5, var6, var7);
                    var9[1] = var9[1] || isNeighbour(var0, var1, var2, var19.west().down(), var5, var6, var7);
                    var9[2] = var9[2] || isNeighbour(var0, var1, var2, var19.east().up(), var5, var6, var7);
                    var9[3] = var9[3] || isNeighbour(var0, var1, var2, var19.west().up(), var5, var6, var7);
                }
                break;
            case 4:
                var9[0] = !isNeighbour(var0, var1, var2, var3.down().south(), var5, var6, var7);
                var9[1] = !isNeighbour(var0, var1, var2, var3.down().north(), var5, var6, var7);
                var9[2] = !isNeighbour(var0, var1, var2, var3.up().south(), var5, var6, var7);
                var9[3] = !isNeighbour(var0, var1, var2, var3.up().north(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var18 = var3.west();
                    var9[0] = var9[0] || isNeighbour(var0, var1, var2, var18.down().south(), var5, var6, var7);
                    var9[1] = var9[1] || isNeighbour(var0, var1, var2, var18.down().north(), var5, var6, var7);
                    var9[2] = var9[2] || isNeighbour(var0, var1, var2, var18.up().south(), var5, var6, var7);
                    var9[3] = var9[3] || isNeighbour(var0, var1, var2, var18.up().north(), var5, var6, var7);
                }
                break;
            case 5:
                var9[0] = !isNeighbour(var0, var1, var2, var3.down().north(), var5, var6, var7);
                var9[1] = !isNeighbour(var0, var1, var2, var3.down().south(), var5, var6, var7);
                var9[2] = !isNeighbour(var0, var1, var2, var3.up().north(), var5, var6, var7);
                var9[3] = !isNeighbour(var0, var1, var2, var3.up().south(), var5, var6, var7);
                if (var0.innerSeams) {
                    BlockPos var11 = var3.east();
                    var9[0] = var9[0] || isNeighbour(var0, var1, var2, var11.down().north(), var5, var6, var7);
                    var9[1] = var9[1] || isNeighbour(var0, var1, var2, var11.down().south(), var5, var6, var7);
                    var9[2] = var9[2] || isNeighbour(var0, var1, var2, var11.up().north(), var5, var6, var7);
                    var9[3] = var9[3] || isNeighbour(var0, var1, var2, var11.up().south(), var5, var6, var7);
                }

                if (var4 == 2) {
                    switchValues(0, 3, var9);
                    switchValues(1, 2, var9);
                }
        }

        if (var17 == 13 && var9[0]) {
            var17 = 4;
        } else if (var17 == 15 && var9[1]) {
            var17 = 5;
        } else if (var17 == 37 && var9[2]) {
            var17 = 16;
        } else if (var17 == 39 && var9[3]) {
            var17 = 17;
        } else if (var17 == 14 && var9[0] && var9[1]) {
            var17 = 7;
        } else if (var17 == 25 && var9[0] && var9[2]) {
            var17 = 6;
        } else if (var17 == 27 && var9[3] && var9[1]) {
            var17 = 19;
        } else if (var17 == 38 && var9[3] && var9[2]) {
            var17 = 18;
        } else if (var17 == 14 && !var9[0] && var9[1]) {
            var17 = 31;
        } else if (var17 == 25 && var9[0] && !var9[2]) {
            var17 = 30;
        } else if (var17 == 27 && !var9[3] && var9[1]) {
            var17 = 41;
        } else if (var17 == 38 && var9[3] && !var9[2]) {
            var17 = 40;
        } else if (var17 == 14 && var9[0] && !var9[1]) {
            var17 = 29;
        } else if (var17 == 25 && !var9[0] && var9[2]) {
            var17 = 28;
        } else if (var17 == 27 && var9[3] && !var9[1]) {
            var17 = 43;
        } else if (var17 == 38 && !var9[3] && var9[2]) {
            var17 = 42;
        } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 46;
        } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 9;
        } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 21;
        } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 8;
        } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 20;
        } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 11;
        } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 22;
        } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 23;
        } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 10;
        } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 34;
        } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 35;
        } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && !var9[3]) {
            var17 = 32;
        } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 33;
        } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 44;
        } else if (var17 == 26 && !var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 45;
        }

        return var17;
    }

    private static void switchValues(int var0, int var1, boolean[] var2) {
        boolean var3 = var2[var0];
        var2[var0] = var2[var1];
        var2[var1] = var3;
    }

    private static boolean isNeighbourOverlay(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, TextureAtlasSprite var5, int var6
    ) {
        IBlockState var7 = var1.getBlockState(var3);
        if (!isFullCubeModel(var7)) {
            return false;
        }

        if (var0.connectBlocks != null) {
            BlockStateBase var8 = (BlockStateBase)var7;
            if (!Matches.block(var8.getBlockId(), var8.getMetadata(), var0.connectBlocks)) {
                return false;
            }
        }

        if (var0.connectTileIcons != null) {
            TextureAtlasSprite var9 = getNeighbourIcon(var1, var2, var3, var7, var4);
            if (!Config.isSameOne(var9, var0.connectTileIcons)) {
                return false;
            }
        }

        IBlockState var10 = var1.getBlockState(var3.offset(getFacing(var4)));
        return !var10.getBlock().isFullBlock()
            && (var4 != 1 || var10.getBlock() != Blocks.snow_layer)
            && !isNeighbour(var0, var1, var2, var3, var7, var4, var5, var6);
    }

    private static boolean isFullCubeModel(IBlockState var0) {
        if (var0.getBlock().hasComparatorInputOverride()) {
            return true;
        }

        Block var1 = var0.getBlock();
        return var1 instanceof BlockGlass || var1 instanceof BlockStainedGlass;
    }

    private static boolean isNeighbourMatching(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, TextureAtlasSprite var5, int var6
    ) {
        IBlockState var7 = var1.getBlockState(var3);
        if (var7 == AIR_DEFAULT_STATE) {
            return false;
        } else if (var0.matchBlocks != null && var7 instanceof BlockStateBase var8 && !var0.matchesBlock(var8.getBlockId(), var8.getMetadata())) {
            return false;
        } else {
            if (var0.matchTileIcons != null) {
                TextureAtlasSprite var9 = getNeighbourIcon(var1, var2, var3, var7, var4);
                if (var9 != var5) {
                    return false;
                }
            }

            IBlockState var10 = var1.getBlockState(var3.offset(getFacing(var4)));
            return !var10.getBlock().isFullBlock() && (var4 != 1 || var10.getBlock() != Blocks.snow_layer);
        }
    }

    private static boolean isNeighbour(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, TextureAtlasSprite var5, int var6
    ) {
        IBlockState var7 = var1.getBlockState(var3);
        return isNeighbour(var0, var1, var2, var3, var7, var4, var5, var6);
    }

    private static boolean isNeighbour(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, IBlockState var4, int var5, TextureAtlasSprite var6, int var7
    ) {
        if (var2 == var4) {
            return true;
        }

        if (var0.connect == 2) {
            if (var4 == null) {
                return false;
            }

            if (var4 == AIR_DEFAULT_STATE) {
                return false;
            }

            TextureAtlasSprite var11 = getNeighbourIcon(var1, var2, var3, var4, var5);
            return var11 == var6;
        } else if (var0.connect == 3) {
            return var4 != null && var4 != AIR_DEFAULT_STATE && var4.getBlock().getMaterial() == var2.getBlock().getMaterial();
        } else if (!(var4 instanceof BlockStateBase var8)) {
            return false;
        } else {
            Block var9 = var8.getBlock();
            int var10 = var8.getMetadata();
            return var9 == var2.getBlock() && var10 == var7;
        }
    }

    private static TextureAtlasSprite getNeighbourIcon(IBlockAccess var0, IBlockState var1, BlockPos var2, IBlockState var3, int var4) {
        var3 = var3.getBlock().getActualState(var3, var0, var2);
        IBakedModel var5 = Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getModelForState(var3);
        if (var5 == null) {
            return null;
        }

        EnumFacing var6 = getFacing(var4);
        List var7 = var5.getFaceQuads(var6);
        if (var7 == null) {
            return null;
        }

        if (Config.isGeneratedLava()) {
            var7 = BetterGrass.getFaceQuads(var0, var3, var2, var6, var7);
        }

        if (var7.size() > 0) {
            BakedQuad var13 = (BakedQuad)var7.get(0);
            return var13.getSprite();
        }

        List var8 = var5.getGeneralQuads();
        if (var8 != null) {
            for (Object var10 : var8) {
                BakedQuad var11 = (BakedQuad)var10;
                if (var11.getFace() == var6) {
                    return var11.getSprite();
                }
            }
        }

        return null;
    }

    private static TextureAtlasSprite getConnectedTextureVertical(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7
    ) {
        boolean var8;
        boolean var9;
        var8 = false;
        var9 = false;
        label40:
        switch (var4) {
            case 0:
                switch (var5) {
                    case 0:
                    case 1:
                    case 3:
                        var8 = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                        break label40;
                    case 2:
                        var8 = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                        break label40;
                    case 4:
                        var8 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                        break label40;
                    case 5:
                        var8 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                    default:
                        break label40;
                }
            case 1:
                switch (var5) {
                    case 0:
                        var8 = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                        break label40;
                    case 1:
                    case 2:
                    case 3:
                        var8 = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                        break label40;
                    case 4:
                        var8 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                        break label40;
                    case 5:
                        var8 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                    default:
                        break label40;
                }
            case 2:
                switch (var5) {
                    case 0:
                        var8 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                        break;
                    case 1:
                    case 4:
                    case 5:
                        var8 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                        break;
                    case 2:
                        var8 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                        break;
                    case 3:
                        var8 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                        var9 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                }
        }

        byte var10 = 3;
        if (var8) {
            if (var9) {
                var10 = 1;
            } else {
                var10 = 2;
            }
        } else if (var9) {
            var10 = 0;
        } else {
            var10 = 3;
        }

        return var0.tileIcons[var10];
    }

    private static TextureAtlasSprite getConnectedTextureHorizontal(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7
    ) {
        boolean var8 = false;
        boolean var9 = false;
        switch (var4) {
            case 0:
                if (var5 == 1) {
                    var8 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                } else if (var5 == 0) {
                    var8 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                } else {
                    var8 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                }
                break;
            case 1:
                if (var5 == 3) {
                    var8 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                } else if (var5 == 2) {
                    var8 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                } else {
                    var8 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.north(), var5, var6, var7);
                }
                break;
            case 2:
                if (var5 == 5) {
                    var8 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                } else if (var5 == 4) {
                    var8 = isNeighbour(var0, var1, var2, var3.down(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                } else {
                    var8 = isNeighbour(var0, var1, var2, var3.west(), var5, var6, var7);
                    var9 = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
                }
        }

        byte var10 = 3;
        if (var8) {
            if (var9) {
                var10 = 1;
            } else {
                var10 = 2;
            }
        } else if (var9) {
            var10 = 0;
        } else {
            var10 = 3;
        }

        return var0.tileIcons[var10];
    }

    private static TextureAtlasSprite getConnectedTextureHorizontalVertical(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7
    ) {
        TextureAtlasSprite[] var8 = var0.tileIcons;
        TextureAtlasSprite var9 = getConnectedTextureVertical(var0, var1, var2, var3, var4, var5, var6, var7);
        if (var9 != null && var9 != var6 && var9 != var8[3]) {
            return var9;
        }

        TextureAtlasSprite var10 = getConnectedTextureHorizontal(var0, var1, var2, var3, var4, var5, var6, var7);
        return var10 == var8[0] ? var8[4] : (var10 == var8[1] ? var8[5] : (var10 == var8[2] ? var8[6] : var10));
    }

    private static TextureAtlasSprite getConnectedTextureVerticalHorizontal(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7
    ) {
        TextureAtlasSprite[] var8 = var0.tileIcons;
        TextureAtlasSprite var9 = getConnectedTextureHorizontal(var0, var1, var2, var3, var4, var5, var6, var7);
        if (var9 != null && var9 != var6 && var9 != var8[3]) {
            return var9;
        }

        TextureAtlasSprite var10 = getConnectedTextureVertical(var0, var1, var2, var3, var4, var5, var6, var7);
        return var10 == var8[0] ? var8[4] : (var10 == var8[1] ? var8[5] : (var10 == var8[2] ? var8[6] : var10));
    }

    private static TextureAtlasSprite getConnectedTextureTop(
        ConnectedProperties var0, IBlockAccess var1, IBlockState var2, BlockPos var3, int var4, int var5, TextureAtlasSprite var6, int var7
    ) {
        boolean var8 = false;
        switch (var4) {
            case 0:
                if (var5 == 1 || var5 == 0) {
                    return null;
                }

                var8 = isNeighbour(var0, var1, var2, var3.up(), var5, var6, var7);
                break;
            case 1:
                if (var5 == 3 || var5 == 2) {
                    return null;
                }

                var8 = isNeighbour(var0, var1, var2, var3.south(), var5, var6, var7);
                break;
            case 2:
                if (var5 == 5 || var5 == 4) {
                    return null;
                }

                var8 = isNeighbour(var0, var1, var2, var3.east(), var5, var6, var7);
        }

        return var8 ? var0.tileIcons[0] : null;
    }

    public static void updateIcons(TextureMap var0) {
        blockProperties = null;
        tileProperties = null;
        spriteQuadMaps = null;
        spriteQuadCompactMaps = null;
        if (Config.isTimeNightOnly()) {
            IResourcePack[] var1 = Config.getResourcePacks();

            for (int var2 = var1.length - 1; var2 >= 0; var2--) {
                IResourcePack var3 = var1[var2];
                updateIcons(var0, var3);
            }

            updateIcons(var0, Config.getDefaultResourcePack());
            ResourceLocation var4 = new ResourceLocation("mcpatcher/ctm/default/empty");
            emptySprite = var0.registerSprite(var4);
            spriteQuadMaps = new Map[var0.getCountRegisteredSprites() + 1];
            spriteQuadFullMaps = new Map[var0.getCountRegisteredSprites() + 1];
            spriteQuadCompactMaps = new Map[var0.getCountRegisteredSprites() + 1][];
            if (blockProperties.length == 0) {
                blockProperties = null;
            }

            if (tileProperties.length == 0) {
                tileProperties = null;
            }
        }
    }

    private static void updateIconEmpty(TextureMap var0) {
    }

    public static void updateIcons(TextureMap var0, IResourcePack var1) {
        String[] var2 = ResUtils.collectFiles(var1, "mcpatcher/ctm/", ".properties", getDefaultCtmPaths());
        Arrays.sort(var2);
        List var3 = makePropertyList(tileProperties);
        List var4 = makePropertyList(blockProperties);

        for (String var8 : var2) {
            Config.warn("ConnectedTextures: " + var8);

            try {
                ResourceLocation var9 = new ResourceLocation(var8);
                InputStream var10 = var1.getInputStream(var9);
                if (var10 == null) {
                    Config.error("ConnectedTextures file not found: " + var8);
                } else {
                    PropertiesOrdered var11 = new PropertiesOrdered();
                    var11.load(var10);
                    var10.close();
                    ConnectedProperties var12 = new ConnectedProperties(var11, var8);
                    if (var12.isValid(var8)) {
                        var12.updateIcons(var0);
                        addToTileList(var12, var3);
                        addToBlockList(var12, var4);
                    }
                }
            } catch (FileNotFoundException var13) {
                Config.error("ConnectedTextures file not found: " + var8);
            } catch (Exception var14) {
                var14.printStackTrace();
            }
        }

        blockProperties = propertyListToArray(var4);
        tileProperties = propertyListToArray(var3);
        multipass = detectMultipass();
        Config.warn("Multipass connected textures: " + multipass);
    }

    private static List makePropertyList(ConnectedProperties[][] var0) {
        ArrayList var1 = new ArrayList();
        if (var0 != null) {
            for (ConnectedProperties[] var5 : var0) {
                ArrayList var6 = null;
                if (var5 != null) {
                    var6 = new ArrayList<>(Arrays.asList(var5));
                }

                var1.add(var6);
            }
        }

        return var1;
    }

    private static boolean detectMultipass() {
        ArrayList var0 = new ArrayList();

        for (ConnectedProperties[] var4 : tileProperties) {
            if (var4 != null) {
                var0.addAll(Arrays.asList(var4));
            }
        }

        for (ConnectedProperties[] var14 : blockProperties) {
            if (var14 != null) {
                var0.addAll(Arrays.asList(var14));
            }
        }

        ConnectedProperties[] var9 = (ConnectedProperties[])var0.toArray(new ConnectedProperties[0]);
        HashSet var11 = new HashSet();
        HashSet var13 = new HashSet();

        for (ConnectedProperties var7 : var9) {
            if (var7.matchTileIcons != null) {
                var11.addAll(Arrays.asList(var7.matchTileIcons));
            }

            if (var7.tileIcons != null) {
                var13.addAll(Arrays.asList(var7.tileIcons));
            }
        }

        var11.retainAll(var13);
        return !var11.isEmpty();
    }

    private static ConnectedProperties[][] propertyListToArray(List var0) {
        ConnectedProperties[][] var1 = new ConnectedProperties[var0.size()][];

        for (int var2 = 0; var2 < var0.size(); var2++) {
            List var3 = (List)var0.get(var2);
            if (var3 != null) {
                ConnectedProperties[] var4 = (ConnectedProperties[])var3.toArray(new ConnectedProperties[0]);
                var1[var2] = var4;
            }
        }

        return var1;
    }

    private static void addToTileList(ConnectedProperties var0, List var1) {
        if (var0.matchTileIcons != null) {
            for (int var2 = 0; var2 < var0.matchTileIcons.length; var2++) {
                TextureAtlasSprite var3 = var0.matchTileIcons[var2];
                if (!(var3 instanceof TextureAtlasSprite)) {
                    Config.error("TextureAtlasSprite is not TextureAtlasSprite: " + var3 + ", name: " + var3.getIconName());
                } else {
                    int var4 = var3.getIndexInMap();
                    if (var4 < 0) {
                        Config.error("Invalid tile ID: " + var4 + ", icon: " + var3.getIconName());
                    } else {
                        addToList(var0, var1, var4);
                    }
                }
            }
        }
    }

    private static void addToBlockList(ConnectedProperties var0, List var1) {
        if (var0.matchBlocks != null) {
            for (int var2 = 0; var2 < var0.matchBlocks.length; var2++) {
                int var3 = var0.matchBlocks[var2].getBlockId();
                if (var3 < 0) {
                    Config.error("Invalid block ID: " + var3);
                } else {
                    addToList(var0, var1, var3);
                }
            }
        }
    }

    private static void addToList(ConnectedProperties var0, List var1, int var2) {
        while (var2 >= var1.size()) {
            var1.add(null);
        }

        List var3 = (List)var1.get(var2);
        if (var3 == null) {
            var3 = new ArrayList();
            var1.set(var2, var3);
        }

        var3.add(var0);
    }

    private static String[] getDefaultCtmPaths() {
        ArrayList var0 = new ArrayList();
        String var1 = "mcpatcher/ctm/default/";
        if (Config.hasResource(new ResourceLocation("textures/blocks/glass.png"))) {
            var0.add(var1 + "glass.properties");
            var0.add(var1 + "glasspane.properties");
        }

        if (Config.hasResource(new ResourceLocation("textures/blocks/bookshelf.png"))) {
            var0.add(var1 + "bookshelf.properties");
        }

        if (Config.hasResource(new ResourceLocation("textures/blocks/sandstone_normal.png"))) {
            var0.add(var1 + "sandstone.properties");
        }

        String[] var2 = new String[]{
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "silver", "cyan", "purple", "blue", "brown", "green", "red", "black"
        };

        for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            if (Config.hasResource(new ResourceLocation("textures/blocks/glass_" + var4 + ".png"))) {
                var0.add(var1 + var3 + "_glass_" + var4 + "/glass_" + var4 + ".properties");
                var0.add(var1 + var3 + "_glass_" + var4 + "/glass_pane_" + var4 + ".properties");
            }
        }

        return (String[])var0.toArray(new String[0]);
    }
}
