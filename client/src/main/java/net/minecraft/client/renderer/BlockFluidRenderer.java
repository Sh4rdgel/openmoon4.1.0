package net.minecraft.client.renderer;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.optifine.CustomColors;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;

public class BlockFluidRenderer {
    private final TextureAtlasSprite[] atlasSpritesLava = new TextureAtlasSprite[2];
    private final TextureAtlasSprite[] atlasSpritesWater = new TextureAtlasSprite[2];

    public BlockFluidRenderer() {
        this.initAtlasSprites();
    }

    protected void initAtlasSprites() {
        TextureMap texturemap = Minecraft.getMinecraft().getTextureMapBlocks();
        this.atlasSpritesLava[0] = texturemap.getAtlasSprite("minecraft:blocks/lava_still");
        this.atlasSpritesLava[1] = texturemap.getAtlasSprite("minecraft:blocks/lava_flow");
        this.atlasSpritesWater[0] = texturemap.getAtlasSprite("minecraft:blocks/water_still");
        this.atlasSpritesWater[1] = texturemap.getAtlasSprite("minecraft:blocks/water_flow");
    }

    public boolean renderFluid(IBlockAccess blockAccess, IBlockState blockStateIn, BlockPos blockPosIn, WorldRenderer worldRendererIn) {
        boolean flag2;
        try {
            if (Config.isShowGlErrors()) {
                SVertexBuilder.pushEntity(blockStateIn, blockPosIn, blockAccess, worldRendererIn);
            }

            BlockLiquid blockliquid = (BlockLiquid)blockStateIn.getBlock();
            blockliquid.setBlockBoundsBasedOnState(blockAccess, blockPosIn);
            TextureAtlasSprite[] atextureatlassprite = blockliquid.getMaterial() == Material.lava ? this.atlasSpritesLava : this.atlasSpritesWater;
            RenderEnv renderenv = worldRendererIn.getRenderEnv(blockStateIn, blockPosIn);
            int l2 = CustomColors.getFluidColor(blockAccess, blockStateIn, blockPosIn, renderenv);
            float f24 = (l2 >> 16 & 0xFF) / 255.0F;
            float f25 = (l2 >> 8 & 0xFF) / 255.0F;
            float f26 = (l2 & 0xFF) / 255.0F;
            boolean flag = blockliquid.shouldSideBeRendered(blockAccess, blockPosIn.up(), EnumFacing.UP);
            boolean flag1 = blockliquid.shouldSideBeRendered(blockAccess, blockPosIn.down(), EnumFacing.DOWN);
            boolean[] aboolean = renderenv.getBorderFlags();
            aboolean[0] = blockliquid.shouldSideBeRendered(blockAccess, blockPosIn.north(), EnumFacing.NORTH);
            aboolean[1] = blockliquid.shouldSideBeRendered(blockAccess, blockPosIn.south(), EnumFacing.SOUTH);
            aboolean[2] = blockliquid.shouldSideBeRendered(blockAccess, blockPosIn.west(), EnumFacing.WEST);
            aboolean[3] = blockliquid.shouldSideBeRendered(blockAccess, blockPosIn.east(), EnumFacing.EAST);
            if (flag || flag1 || aboolean[0] || aboolean[1] || aboolean[2] || aboolean[3]) {
                flag2 = false;
                float f3 = 0.5F;
                float f4 = 1.0F;
                float f5 = 0.8F;
                float f6 = 0.6F;
                Material material = blockliquid.getMaterial();
                float f7 = this.getFluidHeight(blockAccess, blockPosIn, material);
                float f8 = this.getFluidHeight(blockAccess, blockPosIn.south(), material);
                float f9 = this.getFluidHeight(blockAccess, blockPosIn.east().south(), material);
                float f10 = this.getFluidHeight(blockAccess, blockPosIn.east(), material);
                double d3 = blockPosIn.getX();
                double d4 = blockPosIn.getY();
                double d5 = blockPosIn.getZ();
                float f11 = 0.001F;
                if (flag) {
                    flag2 = true;
                    TextureAtlasSprite textureatlassprite = atextureatlassprite[0];
                    float f12 = (float)BlockLiquid.getFlowDirection(blockAccess, blockPosIn, material);
                    if (f12 > -999.0F) {
                        textureatlassprite = atextureatlassprite[1];
                    }

                    worldRendererIn.putSprite(textureatlassprite);
                    f7 -= f11;
                    f8 -= f11;
                    f9 -= f11;
                    f10 -= f11;
                    float f31;
                    float f32;
                    float f33;
                    float f34;
                    float f13;
                    float f14;
                    float f15;
                    float f16;
                    if (f12 < -999.0F) {
                        f31 = textureatlassprite.getInterpolatedU(0.0);
                        f13 = textureatlassprite.getInterpolatedV(0.0);
                        f32 = f31;
                        f14 = textureatlassprite.getInterpolatedV(16.0);
                        f33 = textureatlassprite.getInterpolatedU(16.0);
                        f15 = f14;
                        f34 = f33;
                        f16 = f13;
                    } else {
                        float f17 = MathHelper.sin(f12) * 0.25F;
                        float f18 = MathHelper.cos(f12) * 0.25F;
                        float f23 = 8.0F;
                        f31 = textureatlassprite.getInterpolatedU(8.0F + (-f18 - f17) * 16.0F);
                        f13 = textureatlassprite.getInterpolatedV(8.0F + (-f18 + f17) * 16.0F);
                        f32 = textureatlassprite.getInterpolatedU(8.0F + (-f18 + f17) * 16.0F);
                        f14 = textureatlassprite.getInterpolatedV(8.0F + (f18 + f17) * 16.0F);
                        f33 = textureatlassprite.getInterpolatedU(8.0F + (f18 + f17) * 16.0F);
                        f15 = textureatlassprite.getInterpolatedV(8.0F + (f18 - f17) * 16.0F);
                        f34 = textureatlassprite.getInterpolatedU(8.0F + (f18 - f17) * 16.0F);
                        f16 = textureatlassprite.getInterpolatedV(8.0F + (-f18 - f17) * 16.0F);
                    }

                    int k2 = blockliquid.getMixedBrightnessForBlock(blockAccess, blockPosIn);
                    int i3 = k2 >> 16 & 65535;
                    int i2 = k2 & 65535;
                    float f39 = f4 * f24;
                    float f40 = f4 * f25;
                    float topBlue = f4 * f26;
                    worldRendererIn.pos(d3 + 0.0, d4 + f7, d5 + 0.0).color(f39, f40, topBlue, 1.0F).tex(f31, f13).lightmap(i3, i2).endVertex();
                    worldRendererIn.pos(d3 + 0.0, d4 + f8, d5 + 1.0).color(f39, f40, topBlue, 1.0F).tex(f32, f14).lightmap(i3, i2).endVertex();
                    worldRendererIn.pos(d3 + 1.0, d4 + f9, d5 + 1.0).color(f39, f40, topBlue, 1.0F).tex(f33, f15).lightmap(i3, i2).endVertex();
                    worldRendererIn.pos(d3 + 1.0, d4 + f10, d5 + 0.0).color(f39, f40, topBlue, 1.0F).tex(f34, f16).lightmap(i3, i2).endVertex();
                    if (blockliquid.shouldRenderSides(blockAccess, blockPosIn.up())) {
                        worldRendererIn.pos(d3 + 0.0, d4 + f7, d5 + 0.0).color(f39, f40, topBlue, 1.0F).tex(f31, f13).lightmap(i3, i2).endVertex();
                        worldRendererIn.pos(d3 + 1.0, d4 + f10, d5 + 0.0).color(f39, f40, topBlue, 1.0F).tex(f34, f16).lightmap(i3, i2).endVertex();
                        worldRendererIn.pos(d3 + 1.0, d4 + f9, d5 + 1.0).color(f39, f40, topBlue, 1.0F).tex(f33, f15).lightmap(i3, i2).endVertex();
                        worldRendererIn.pos(d3 + 0.0, d4 + f8, d5 + 1.0).color(f39, f40, topBlue, 1.0F).tex(f32, f14).lightmap(i3, i2).endVertex();
                    }
                }

                if (flag1) {
                    worldRendererIn.putSprite(atextureatlassprite[0]);
                    float f35 = atextureatlassprite[0].getMinU();
                    float f36 = atextureatlassprite[0].getMaxU();
                    float f37 = atextureatlassprite[0].getMinV();
                    float f38 = atextureatlassprite[0].getMaxV();
                    int l1 = blockliquid.getMixedBrightnessForBlock(blockAccess, blockPosIn.down());
                    int k = l1 >> 16 & 65535;
                    int l = l1 & 65535;
                    float faceBrightness = FaceBakery.getFaceBrightness(EnumFacing.DOWN);
                    worldRendererIn.pos(d3, d4, d5 + 1.0)
                        .color(f24 * faceBrightness, f25 * faceBrightness, f26 * faceBrightness, 1.0F)
                        .tex(f35, f38)
                        .lightmap(k, l)
                        .endVertex();
                    worldRendererIn.pos(d3, d4, d5).color(f24 * faceBrightness, f25 * faceBrightness, f26 * faceBrightness, 1.0F).tex(f35, f37).lightmap(k, l).endVertex();
                    worldRendererIn.pos(d3 + 1.0, d4, d5)
                        .color(f24 * faceBrightness, f25 * faceBrightness, f26 * faceBrightness, 1.0F)
                        .tex(f36, f37)
                        .lightmap(k, l)
                        .endVertex();
                    worldRendererIn.pos(d3 + 1.0, d4, d5 + 1.0)
                        .color(f24 * faceBrightness, f25 * faceBrightness, f26 * faceBrightness, 1.0F)
                        .tex(f36, f38)
                        .lightmap(k, l)
                        .endVertex();
                    flag2 = true;
                }

                for (int i1 = 0; i1 < 4; i1++) {
                    int j1 = 0;
                    int k1 = 0;
                    if (i1 == 0) {
                        k1--;
                    }

                    if (i1 == 1) {
                        k1++;
                    }

                    if (i1 == 2) {
                        j1--;
                    }

                    if (i1 == 3) {
                        j1++;
                    }

                    BlockPos blockpos = blockPosIn.add(j1, 0, k1);
                    TextureAtlasSprite sideSprite = atextureatlassprite[1];
                    worldRendererIn.putSprite(sideSprite);
                    if (aboolean[i1]) {
                        float heightStart;
                        float heightEnd;
                        double xStart;
                        double zStart;
                        double xEnd;
                        double zEnd;
                        if (i1 == 0) {
                            heightStart = f7;
                            heightEnd = f10;
                            xStart = d3;
                            xEnd = d3 + 1.0;
                            zStart = d5 + f11;
                            zEnd = d5 + f11;
                        } else if (i1 == 1) {
                            heightStart = f9;
                            heightEnd = f8;
                            xStart = d3 + 1.0;
                            xEnd = d3;
                            zStart = d5 + 1.0 - f11;
                            zEnd = d5 + 1.0 - f11;
                        } else if (i1 == 2) {
                            heightStart = f8;
                            heightEnd = f7;
                            xStart = d3 + f11;
                            xEnd = d3 + f11;
                            zStart = d5 + 1.0;
                            zEnd = d5;
                        } else {
                            heightStart = f10;
                            heightEnd = f9;
                            xStart = d3 + 1.0 - f11;
                            xEnd = d3 + 1.0 - f11;
                            zStart = d5;
                            zEnd = d5 + 1.0;
                        }

                        flag2 = true;
                        float f41 = sideSprite.getInterpolatedU(0.0);
                        float f27 = sideSprite.getInterpolatedU(8.0);
                        float f28 = sideSprite.getInterpolatedV((1.0F - heightStart) * 16.0F * 0.5F);
                        float f29 = sideSprite.getInterpolatedV((1.0F - heightEnd) * 16.0F * 0.5F);
                        float f30 = sideSprite.getInterpolatedV(8.0);
                        int j = blockliquid.getMixedBrightnessForBlock(blockAccess, blockpos);
                        int skyLight = j >> 16 & 65535;
                        int blockLight = j & 65535;
                        float sideBrightness = i1 < 2 ? FaceBakery.getFaceBrightness(EnumFacing.NORTH) : FaceBakery.getFaceBrightness(EnumFacing.WEST);
                        float sideRed = f4 * sideBrightness * f24;
                        float sideGreen = f4 * sideBrightness * f25;
                        float sideBlue = f4 * sideBrightness * f26;
                        worldRendererIn.pos(xStart, d4 + heightStart, zStart).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f41, f28).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xEnd, d4 + heightEnd, zEnd).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f27, f29).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xEnd, d4 + 0.0, zEnd).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f27, f30).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xStart, d4 + 0.0, zStart).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f41, f30).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xStart, d4 + 0.0, zStart).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f41, f30).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xEnd, d4 + 0.0, zEnd).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f27, f30).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xEnd, d4 + heightEnd, zEnd).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f27, f29).lightmap(skyLight, blockLight).endVertex();
                        worldRendererIn.pos(xStart, d4 + heightStart, zStart).color(sideRed, sideGreen, sideBlue, 1.0F).tex(f41, f28).lightmap(skyLight, blockLight).endVertex();
                    }
                }

                worldRendererIn.putSprite(null);
                return flag2;
            }

            flag2 = false;
        } finally {
            if (Config.isShowGlErrors()) {
                SVertexBuilder.beginAddVertex(worldRendererIn);
            }
        }

        return flag2;
    }

    private float getFluidHeight(IBlockAccess blockAccess, BlockPos blockPosIn, Material blockMaterial) {
        int i = 0;
        float f = 0.0F;

        for (int j = 0; j < 4; j++) {
            BlockPos blockpos = blockPosIn.add(-(j & 1), 0, -(j >> 1 & 1));
            if (blockAccess.getBlockState(blockpos.up()).getBlock().getMaterial() == blockMaterial) {
                return 1.0F;
            }

            IBlockState iblockstate = blockAccess.getBlockState(blockpos);
            Material material = iblockstate.getBlock().getMaterial();
            if (material != blockMaterial) {
                if (!material.getCanBurn()) {
                    f++;
                    i++;
                }
            } else {
                int k = iblockstate.getValue(BlockLiquid.LEVEL);
                if (k >= 8 || k == 0) {
                    f += BlockLiquid.getLiquidHeightPercent(k) * 10.0F;
                    i += 10;
                }

                f += BlockLiquid.getLiquidHeightPercent(k);
                i++;
            }
        }

        return 1.0F - f / i;
    }
}
