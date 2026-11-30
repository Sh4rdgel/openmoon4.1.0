package net.optifine;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.optifine.model.ModelUtils;

public class SmartLeaves {
    private static IBakedModel modelLeavesCullAcacia = null;
    private static IBakedModel modelLeavesCullBirch = null;
    private static IBakedModel modelLeavesCullDarkOak = null;
    private static IBakedModel modelLeavesCullJungle = null;
    private static IBakedModel modelLeavesCullOak = null;
    private static IBakedModel modelLeavesCullSpruce = null;
    private static List generalQuadsCullAcacia = null;
    private static List generalQuadsCullBirch = null;
    private static List generalQuadsCullDarkOak = null;
    private static List generalQuadsCullJungle = null;
    private static List generalQuadsCullOak = null;
    private static List generalQuadsCullSpruce = null;
    private static IBakedModel modelLeavesDoubleAcacia = null;
    private static IBakedModel modelLeavesDoubleBirch = null;
    private static IBakedModel modelLeavesDoubleDarkOak = null;
    private static IBakedModel modelLeavesDoubleJungle = null;
    private static IBakedModel modelLeavesDoubleOak = null;
    private static IBakedModel modelLeavesDoubleSpruce = null;

    public static IBakedModel getLeavesModel(IBakedModel var0, IBlockState var1) {
        if (!Config.isRainOff()) {
            return var0;
        }

        List var2 = var0.getGeneralQuads();
        return var2 == generalQuadsCullAcacia
            ? modelLeavesDoubleAcacia
            : (
                var2 == generalQuadsCullBirch
                    ? modelLeavesDoubleBirch
                    : (
                        var2 == generalQuadsCullDarkOak
                            ? modelLeavesDoubleDarkOak
                            : (
                                var2 == generalQuadsCullJungle
                                    ? modelLeavesDoubleJungle
                                    : (var2 == generalQuadsCullOak ? modelLeavesDoubleOak : (var2 == generalQuadsCullSpruce ? modelLeavesDoubleSpruce : var0))
                            )
                    )
            );
    }

    public static boolean isSameLeaves(IBlockState var0, IBlockState var1) {
        if (var0 == var1) {
            return true;
        }

        Block var2 = var0.getBlock();
        Block var3 = var1.getBlock();
        return var2 == var3
            && (
                var2 instanceof BlockOldLeaf
                    ? var0.getValue(BlockOldLeaf.VARIANT).equals(var1.getValue(BlockOldLeaf.VARIANT))
                    : var2 instanceof BlockNewLeaf && var0.getValue(BlockNewLeaf.VARIANT).equals(var1.getValue(BlockNewLeaf.VARIANT))
            );
    }

    public static void updateLeavesModels() {
        ArrayList var0 = new ArrayList();
        modelLeavesCullAcacia = getModelCull("acacia", var0);
        modelLeavesCullBirch = getModelCull("birch", var0);
        modelLeavesCullDarkOak = getModelCull("dark_oak", var0);
        modelLeavesCullJungle = getModelCull("jungle", var0);
        modelLeavesCullOak = getModelCull("oak", var0);
        modelLeavesCullSpruce = getModelCull("spruce", var0);
        generalQuadsCullAcacia = getGeneralQuadsSafe(modelLeavesCullAcacia);
        generalQuadsCullBirch = getGeneralQuadsSafe(modelLeavesCullBirch);
        generalQuadsCullDarkOak = getGeneralQuadsSafe(modelLeavesCullDarkOak);
        generalQuadsCullJungle = getGeneralQuadsSafe(modelLeavesCullJungle);
        generalQuadsCullOak = getGeneralQuadsSafe(modelLeavesCullOak);
        generalQuadsCullSpruce = getGeneralQuadsSafe(modelLeavesCullSpruce);
        modelLeavesDoubleAcacia = getModelDoubleFace(modelLeavesCullAcacia);
        modelLeavesDoubleBirch = getModelDoubleFace(modelLeavesCullBirch);
        modelLeavesDoubleDarkOak = getModelDoubleFace(modelLeavesCullDarkOak);
        modelLeavesDoubleJungle = getModelDoubleFace(modelLeavesCullJungle);
        modelLeavesDoubleOak = getModelDoubleFace(modelLeavesCullOak);
        modelLeavesDoubleSpruce = getModelDoubleFace(modelLeavesCullSpruce);
        if (var0.size() > 0) {
            Config.warn("Enable face culling: " + Config.arrayToString(var0.toArray()));
        }
    }

    private static List getGeneralQuadsSafe(IBakedModel var0) {
        return var0 == null ? null : var0.getGeneralQuads();
    }

    static IBakedModel getModelCull(String var0, List var1) {
        ModelManager var2 = Config.getModelManager();
        if (var2 == null) {
            return null;
        }

        ResourceLocation var3 = new ResourceLocation("blockstates/" + var0 + "_leaves.json");
        if (Config.getDefiningResourcePack(var3) != Config.getDefaultResourcePack()) {
            return null;
        }

        ResourceLocation var4 = new ResourceLocation("models/block/" + var0 + "_leaves.json");
        if (Config.getDefiningResourcePack(var4) != Config.getDefaultResourcePack()) {
            return null;
        }

        ModelResourceLocation var5 = new ModelResourceLocation(var0 + "_leaves", "normal");
        IBakedModel var6 = var2.getModel(var5);
        if (var6 != null && var6 != var2.getMissingModel()) {
            List var7 = var6.getGeneralQuads();
            if (var7.size() == 0) {
                return var6;
            }

            if (var7.size() != 6) {
                return null;
            }

            for (BakedQuad var9 : (Iterable<BakedQuad>)(Object)var7) {
                List var10 = var6.getFaceQuads(var9.getFace());
                if (var10.size() > 0) {
                    return null;
                }

                var10.add(var9);
            }

            var7.clear();
            var1.add(var0 + "_leaves");
            return var6;
        } else {
            return null;
        }
    }

    private static IBakedModel getModelDoubleFace(IBakedModel var0) {
        if (var0 == null) {
            return null;
        }

        if (var0.getGeneralQuads().size() > 0) {
            Config.error("SmartLeaves: Model is not cube, general quads: " + var0.getGeneralQuads().size() + ", model: " + var0);
            return var0;
        }

        EnumFacing[] var1 = EnumFacing.VALUES;

        for (EnumFacing var5 : var1) {
            List var6 = var0.getFaceQuads(var5);
            if (var6.size() != 1) {
                Config.error("SmartLeaves: Model is not cube, side: " + var5 + ", quads: " + var6.size() + ", model: " + var0);
                return var0;
            }
        }

        IBakedModel var14 = ModelUtils.duplicateModel(var0);
        List[] var15 = new List[var1.length];

        for (EnumFacing var7 : var1) {
            List var8 = var14.getFaceQuads(var7);
            BakedQuad var9 = (BakedQuad)var8.get(0);
            BakedQuad var10 = new BakedQuad((int[])var9.getVertexData().clone(), var9.getTintIndex(), var9.getFace(), var9.getSprite());
            int[] var11 = var10.getVertexData();
            int[] var12 = (int[])var11.clone();
            int var13 = var11.length / 4;
            System.arraycopy(var11, 0, var12, 3 * var13, var13);
            System.arraycopy(var11, var13, var12, 2 * var13, var13);
            System.arraycopy(var11, 2 * var13, var12, var13, var13);
            System.arraycopy(var11, 3 * var13, var12, 0, var13);
            System.arraycopy(var12, 0, var11, 0, var12.length);
            var8.add(var10);
        }

        return var14;
    }
}
