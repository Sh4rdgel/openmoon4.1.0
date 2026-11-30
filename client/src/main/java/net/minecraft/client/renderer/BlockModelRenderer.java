package net.minecraft.client.renderer;

import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.optifine.BetterSnow;
import net.optifine.CustomColors;
import net.optifine.model.BlockModelCustomizer;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;
import net.optifine.shaders.Shaders;

public class BlockModelRenderer {
    private static float aoLightValueOpaque = 0.2F;
    private static boolean separateAoLightValue = false;
    private static final EnumWorldBlockLayer[] OVERLAY_LAYERS = new EnumWorldBlockLayer[]{
        EnumWorldBlockLayer.CUTOUT, EnumWorldBlockLayer.CUTOUT_MIPPED, EnumWorldBlockLayer.TRANSLUCENT
    };

    public boolean renderModel(IBlockAccess blockAccessIn, IBakedModel modelIn, IBlockState blockStateIn, BlockPos blockPosIn, WorldRenderer worldRendererIn) {
        Block block = blockStateIn.getBlock();
        block.setBlockBoundsBasedOnState(blockAccessIn, blockPosIn);
        return this.renderModel(blockAccessIn, modelIn, blockStateIn, blockPosIn, worldRendererIn, true);
    }

    public boolean renderModel(IBlockAccess blockAccessIn, IBakedModel modelIn, IBlockState blockStateIn, BlockPos blockPosIn, WorldRenderer worldRendererIn, boolean checkSides) {
        boolean flag = Minecraft.isGuiEnabled() && blockStateIn.getBlock().getLightOpacity() == 0 && modelIn.isAmbientOcclusion();

        try {
            if (Config.isShowGlErrors()) {
                SVertexBuilder.pushEntity(blockStateIn, blockPosIn, blockAccessIn, worldRendererIn);
            }

            RenderEnv renderenv = worldRendererIn.getRenderEnv(blockStateIn, blockPosIn);
            modelIn = BlockModelCustomizer.getRenderModel(modelIn, blockStateIn, renderenv);
            boolean flag1 = flag ? this.renderModelFlat(blockAccessIn, modelIn, blockStateIn, blockPosIn, worldRendererIn, checkSides) : this.renderModelSmooth(blockAccessIn, modelIn, blockStateIn, blockPosIn, worldRendererIn, checkSides);
            if (flag1) {
                this.renderOverlayModels(blockAccessIn, modelIn, blockStateIn, blockPosIn, worldRendererIn, checkSides, 0L, renderenv, flag);
            }

            if (Config.isShowGlErrors()) {
                SVertexBuilder.beginAddVertex(worldRendererIn);
            }

            return flag1;
        } catch (Throwable throwable) {
            CrashReport crashreport = CrashReport.makeCrashReport(throwable, "Tesselating block model");
            CrashReportCategory crashreportcategory = crashreport.makeCategory("Block model being tesselated");
            CrashReportCategory.addBlockInfo(crashreportcategory, blockPosIn, blockStateIn);
            crashreportcategory.addCrashSection("Using AO", flag);
            throw new ReportedException(crashreport);
        }
    }

    public boolean renderModelAmbientOcclusion(IBlockAccess blockAccessIn, IBakedModel modelIn, Block blockIn, BlockPos blockPosIn, WorldRenderer worldRendererIn, boolean checkSides) {
        IBlockState iblockstate = blockAccessIn.getBlockState(blockPosIn);
        return this.renderModelFlat(blockAccessIn, modelIn, iblockstate, blockPosIn, worldRendererIn, checkSides);
    }

    private boolean renderModelFlat(IBlockAccess blockAccessIn, IBakedModel modelIn, IBlockState blockStateIn, BlockPos blockPosIn, WorldRenderer worldRendererIn, boolean checkSides) {
        boolean flag = false;
        Block block = blockStateIn.getBlock();
        RenderEnv renderenv = worldRendererIn.getRenderEnv(blockStateIn, blockPosIn);
        EnumWorldBlockLayer blockLayer = worldRendererIn.getBlockLayer();

        for (EnumFacing enumfacing : EnumFacing.VALUES) {
            List list = modelIn.getFaceQuads(enumfacing);
            if (!list.isEmpty()) {
                BlockPos blockpos = blockPosIn.offset(enumfacing);
                if (!checkSides || block.shouldSideBeRendered(blockAccessIn, blockpos, enumfacing)) {
                    list = BlockModelCustomizer.getRenderQuads(list, blockAccessIn, blockStateIn, blockPosIn, enumfacing, blockLayer, 0L, renderenv);
                    this.renderQuadsSmooth(blockAccessIn, blockStateIn, blockPosIn, worldRendererIn, list, renderenv);
                    flag = true;
                }
            }
        }

        List list1 = modelIn.getGeneralQuads();
        if (list1.size() > 0) {
            list1 = BlockModelCustomizer.getRenderQuads(list1, blockAccessIn, blockStateIn, blockPosIn, null, blockLayer, 0L, renderenv);
            this.renderQuadsSmooth(blockAccessIn, blockStateIn, blockPosIn, worldRendererIn, list1, renderenv);
            flag = true;
        }

        return flag;
    }

    public boolean renderModelStandard(IBlockAccess blockAccessIn, IBakedModel modelIn, Block blockIn, BlockPos blockPosIn, WorldRenderer worldRendererIn, boolean checkSides) {
        IBlockState iblockstate = blockAccessIn.getBlockState(blockPosIn);
        return this.renderModelSmooth(blockAccessIn, modelIn, iblockstate, blockPosIn, worldRendererIn, checkSides);
    }

    public boolean renderModelSmooth(IBlockAccess blockAccessIn, IBakedModel modelIn, IBlockState blockStateIn, BlockPos blockPosIn, WorldRenderer worldRendererIn, boolean checkSides) {
        boolean flag = false;
        Block block = blockStateIn.getBlock();
        RenderEnv renderenv = worldRendererIn.getRenderEnv(blockStateIn, blockPosIn);
        EnumWorldBlockLayer blockLayer = worldRendererIn.getBlockLayer();

        for (EnumFacing enumfacing : EnumFacing.VALUES) {
            List list = modelIn.getFaceQuads(enumfacing);
            if (!list.isEmpty()) {
                BlockPos blockpos = blockPosIn.offset(enumfacing);
                if (!checkSides || block.shouldSideBeRendered(blockAccessIn, blockpos, enumfacing)) {
                    int i = block.getMixedBrightnessForBlock(blockAccessIn, blockpos);
                    list = BlockModelCustomizer.getRenderQuads(list, blockAccessIn, blockStateIn, blockPosIn, enumfacing, blockLayer, 0L, renderenv);
                    this.renderQuadsFlat(blockAccessIn, blockStateIn, blockPosIn, enumfacing, i, false, worldRendererIn, list, renderenv);
                    flag = true;
                }
            }
        }

        List list1 = modelIn.getGeneralQuads();
        if (list1.size() > 0) {
            list1 = BlockModelCustomizer.getRenderQuads(list1, blockAccessIn, blockStateIn, blockPosIn, null, blockLayer, 0L, renderenv);
            this.renderQuadsFlat(blockAccessIn, blockStateIn, blockPosIn, null, -1, true, worldRendererIn, list1, renderenv);
            flag = true;
        }

        return flag;
    }

    private void renderQuadsSmooth(IBlockAccess blockAccessIn, IBlockState stateIn, BlockPos posIn, WorldRenderer worldRendererIn, List<BakedQuad> listQuads, RenderEnv renderEnv) {
        Block block = stateIn.getBlock();
        float[] bounds = renderEnv.getQuadBounds();
        BitSet boundsFlags = renderEnv.getBoundsFlags();
        BlockModelRenderer.AmbientOcclusionFace aoFace = renderEnv.getAoFace();
        double d0 = posIn.getX();
        double d1 = posIn.getY();
        double d2 = posIn.getZ();
        Block.EnumOffsetType enumoffsettype = block.getOffsetType();
        if (enumoffsettype != Block.EnumOffsetType.NONE) {
            long randPos = MathHelper.getPositionRandom(posIn);
            d0 += ((float)(randPos >> 16 & 15L) / 15.0F - 0.5) * 0.5;
            d2 += ((float)(randPos >> 24 & 15L) / 15.0F - 0.5) * 0.5;
            if (enumoffsettype == Block.EnumOffsetType.XYZ) {
                d1 += ((float)(randPos >> 20 & 15L) / 15.0F - 1.0) * 0.2;
            }
        }

        for (BakedQuad bakedquad : listQuads) {
            this.fillQuadBounds(block, bakedquad.getVertexData(), bakedquad.getFace(), bounds, boundsFlags);
            aoFace.updateVertexBrightness(blockAccessIn, block, posIn, bakedquad.getFace(), bounds, boundsFlags);
            if (bakedquad.getSprite().isEmissive) {
                aoFace.setMaxBlockLight();
            }

            if (worldRendererIn.isMultiTexture()) {
                worldRendererIn.addVertexData(bakedquad.getVertexDataSingle());
            } else {
                worldRendererIn.addVertexData(bakedquad.getVertexData());
            }

            worldRendererIn.setSprite(bakedquad.getSprite());
            worldRendererIn.putBrightness4(aoFace.vertexBrightness[0], aoFace.vertexBrightness[1], aoFace.vertexBrightness[2], aoFace.vertexBrightness[3]);
            int colorMult = CustomColors.getColorMultiplier(bakedquad, stateIn, blockAccessIn, posIn, renderEnv);
            if (!bakedquad.hasTintIndex() && colorMult == -1) {
                if (separateAoLightValue) {
                    worldRendererIn.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, aoFace.vertexColorMultiplier[0], 4);
                    worldRendererIn.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, aoFace.vertexColorMultiplier[1], 3);
                    worldRendererIn.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, aoFace.vertexColorMultiplier[2], 2);
                    worldRendererIn.putColorMultiplierRgba(1.0F, 1.0F, 1.0F, aoFace.vertexColorMultiplier[3], 1);
                } else {
                    worldRendererIn.putColorMultiplier(aoFace.vertexColorMultiplier[0], aoFace.vertexColorMultiplier[0], aoFace.vertexColorMultiplier[0], 4);
                    worldRendererIn.putColorMultiplier(aoFace.vertexColorMultiplier[1], aoFace.vertexColorMultiplier[1], aoFace.vertexColorMultiplier[1], 3);
                    worldRendererIn.putColorMultiplier(aoFace.vertexColorMultiplier[2], aoFace.vertexColorMultiplier[2], aoFace.vertexColorMultiplier[2], 2);
                    worldRendererIn.putColorMultiplier(aoFace.vertexColorMultiplier[3], aoFace.vertexColorMultiplier[3], aoFace.vertexColorMultiplier[3], 1);
                }
            } else {
                int j;
                if (colorMult != -1) {
                    j = colorMult;
                } else {
                    j = block.colorMultiplier(blockAccessIn, posIn, bakedquad.getTintIndex());
                }

                if (EntityRenderer.anaglyphEnable) {
                    j = TextureUtil.anaglyphColor(j);
                }

                float f = (j >> 16 & 0xFF) / 255.0F;
                float f1 = (j >> 8 & 0xFF) / 255.0F;
                float f2 = (j & 0xFF) / 255.0F;
                if (separateAoLightValue) {
                    worldRendererIn.putColorMultiplierRgba(f, f1, f2, aoFace.vertexColorMultiplier[0], 4);
                    worldRendererIn.putColorMultiplierRgba(f, f1, f2, aoFace.vertexColorMultiplier[1], 3);
                    worldRendererIn.putColorMultiplierRgba(f, f1, f2, aoFace.vertexColorMultiplier[2], 2);
                    worldRendererIn.putColorMultiplierRgba(f, f1, f2, aoFace.vertexColorMultiplier[3], 1);
                } else {
                    worldRendererIn.putColorMultiplier(
                        aoFace.vertexColorMultiplier[0] * f, aoFace.vertexColorMultiplier[0] * f1, aoFace.vertexColorMultiplier[0] * f2, 4
                    );
                    worldRendererIn.putColorMultiplier(
                        aoFace.vertexColorMultiplier[1] * f, aoFace.vertexColorMultiplier[1] * f1, aoFace.vertexColorMultiplier[1] * f2, 3
                    );
                    worldRendererIn.putColorMultiplier(
                        aoFace.vertexColorMultiplier[2] * f, aoFace.vertexColorMultiplier[2] * f1, aoFace.vertexColorMultiplier[2] * f2, 2
                    );
                    worldRendererIn.putColorMultiplier(
                        aoFace.vertexColorMultiplier[3] * f, aoFace.vertexColorMultiplier[3] * f1, aoFace.vertexColorMultiplier[3] * f2, 1
                    );
                }
            }

            worldRendererIn.putPosition(d0, d1, d2);
        }
    }

    private void fillQuadBounds(Block blockIn, int[] vertexData, EnumFacing facingIn, float[] quadBounds, BitSet boundsFlags) {
        float f = 32.0F;
        float f1 = 32.0F;
        float f2 = 32.0F;
        float f3 = -32.0F;
        float f4 = -32.0F;
        float f5 = -32.0F;
        int vertexSize = vertexData.length / 4;

        for (int i = 0; i < 4; i++) {
            float f6 = Float.intBitsToFloat(vertexData[i * vertexSize]);
            float f7 = Float.intBitsToFloat(vertexData[i * vertexSize + 1]);
            float f8 = Float.intBitsToFloat(vertexData[i * vertexSize + 2]);
            f = Math.min(f, f6);
            f1 = Math.min(f1, f7);
            f2 = Math.min(f2, f8);
            f3 = Math.max(f3, f6);
            f4 = Math.max(f4, f7);
            f5 = Math.max(f5, f8);
        }

        if (quadBounds != null) {
            quadBounds[EnumFacing.WEST.getIndex()] = f;
            quadBounds[EnumFacing.EAST.getIndex()] = f3;
            quadBounds[EnumFacing.DOWN.getIndex()] = f1;
            quadBounds[EnumFacing.UP.getIndex()] = f4;
            quadBounds[EnumFacing.NORTH.getIndex()] = f2;
            quadBounds[EnumFacing.SOUTH.getIndex()] = f5;
            int facingCount = EnumFacing.VALUES.length;
            quadBounds[EnumFacing.WEST.getIndex() + facingCount] = 1.0F - f;
            quadBounds[EnumFacing.EAST.getIndex() + facingCount] = 1.0F - f3;
            quadBounds[EnumFacing.DOWN.getIndex() + facingCount] = 1.0F - f1;
            quadBounds[EnumFacing.UP.getIndex() + facingCount] = 1.0F - f4;
            quadBounds[EnumFacing.NORTH.getIndex() + facingCount] = 1.0F - f2;
            quadBounds[EnumFacing.SOUTH.getIndex() + facingCount] = 1.0F - f5;
        }

        float f9 = 1.0E-4F;
        float f10 = 0.9999F;
        switch (facingIn) {
            case DOWN:
                boundsFlags.set(1, f >= 1.0E-4F || f2 >= 1.0E-4F || f3 <= 0.9999F || f5 <= 0.9999F);
                boundsFlags.set(0, (f1 < 1.0E-4F || blockIn.hasComparatorInputOverride()) && f1 == f4);
                break;
            case UP:
                boundsFlags.set(1, f >= 1.0E-4F || f2 >= 1.0E-4F || f3 <= 0.9999F || f5 <= 0.9999F);
                boundsFlags.set(0, (f4 > 0.9999F || blockIn.hasComparatorInputOverride()) && f1 == f4);
                break;
            case NORTH:
                boundsFlags.set(1, f >= 1.0E-4F || f1 >= 1.0E-4F || f3 <= 0.9999F || f4 <= 0.9999F);
                boundsFlags.set(0, (f2 < 1.0E-4F || blockIn.hasComparatorInputOverride()) && f2 == f5);
                break;
            case SOUTH:
                boundsFlags.set(1, f >= 1.0E-4F || f1 >= 1.0E-4F || f3 <= 0.9999F || f4 <= 0.9999F);
                boundsFlags.set(0, (f5 > 0.9999F || blockIn.hasComparatorInputOverride()) && f2 == f5);
                break;
            case WEST:
                boundsFlags.set(1, f1 >= 1.0E-4F || f2 >= 1.0E-4F || f4 <= 0.9999F || f5 <= 0.9999F);
                boundsFlags.set(0, (f < 1.0E-4F || blockIn.hasComparatorInputOverride()) && f == f3);
                break;
            case EAST:
                boundsFlags.set(1, f1 >= 1.0E-4F || f2 >= 1.0E-4F || f4 <= 0.9999F || f5 <= 0.9999F);
                boundsFlags.set(0, (f3 > 0.9999F || blockIn.hasComparatorInputOverride()) && f == f3);
        }
    }

    private void renderQuadsFlat(
        IBlockAccess blockAccessIn, IBlockState stateIn, BlockPos posIn, EnumFacing facingIn, int brightnessIn, boolean ownBrightness, WorldRenderer worldRendererIn, List<BakedQuad> list, RenderEnv renderEnv
    ) {
        Block block = stateIn.getBlock();
        BitSet bitset = renderEnv.getBoundsFlags();
        double d0 = posIn.getX();
        double d1 = posIn.getY();
        double d2 = posIn.getZ();
        Block.EnumOffsetType offsetType = block.getOffsetType();
        if (offsetType != Block.EnumOffsetType.NONE) {
            int posX = posIn.getX();
            int posZ = posIn.getZ();
            long seed = posX * 3129871L ^ posZ * 116129781L;
            seed = seed * seed * 42317861L + seed * 11L;
            d0 += ((float)(seed >> 16 & 15L) / 15.0F - 0.5) * 0.5;
            d2 += ((float)(seed >> 24 & 15L) / 15.0F - 0.5) * 0.5;
            if (offsetType == Block.EnumOffsetType.XYZ) {
                d1 += ((float)(seed >> 20 & 15L) / 15.0F - 1.0) * 0.2;
            }
        }

        for (BakedQuad bakedquad : list) {
            if (ownBrightness) {
                this.fillQuadBounds(block, bakedquad.getVertexData(), bakedquad.getFace(), null, bitset);
                brightnessIn = bitset.get(0) ? block.getMixedBrightnessForBlock(blockAccessIn, posIn.offset(bakedquad.getFace())) : block.getMixedBrightnessForBlock(blockAccessIn, posIn);
            }

            if (bakedquad.getSprite().isEmissive) {
                brightnessIn |= 240;
            }

            if (worldRendererIn.isMultiTexture()) {
                worldRendererIn.addVertexData(bakedquad.getVertexDataSingle());
            } else {
                worldRendererIn.addVertexData(bakedquad.getVertexData());
            }

            worldRendererIn.setSprite(bakedquad.getSprite());
            worldRendererIn.putBrightness4(brightnessIn, brightnessIn, brightnessIn, brightnessIn);
            int customColor = CustomColors.getColorMultiplier(bakedquad, stateIn, blockAccessIn, posIn, renderEnv);
            if (bakedquad.hasTintIndex() || customColor != -1) {
                int colorMultiplier;
                if (customColor != -1) {
                    colorMultiplier = customColor;
                } else {
                    colorMultiplier = block.colorMultiplier(blockAccessIn, posIn, bakedquad.getTintIndex());
                }

                if (EntityRenderer.anaglyphEnable) {
                    colorMultiplier = TextureUtil.anaglyphColor(colorMultiplier);
                }

                float f = (colorMultiplier >> 16 & 0xFF) / 255.0F;
                float f1 = (colorMultiplier >> 8 & 0xFF) / 255.0F;
                float f2 = (colorMultiplier & 0xFF) / 255.0F;
                worldRendererIn.putColorMultiplier(f, f1, f2, 4);
                worldRendererIn.putColorMultiplier(f, f1, f2, 3);
                worldRendererIn.putColorMultiplier(f, f1, f2, 2);
                worldRendererIn.putColorMultiplier(f, f1, f2, 1);
            }

            worldRendererIn.putPosition(d0, d1, d2);
        }
    }

    public void renderModelBrightnessColor(IBakedModel bakedModel, float p_178262_2_, float red, float green, float blue) {
        for (EnumFacing enumfacing : EnumFacing.VALUES) {
            this.renderModelBrightnessColorQuads(p_178262_2_, red, green, blue, bakedModel.getFaceQuads(enumfacing));
        }

        this.renderModelBrightnessColorQuads(p_178262_2_, red, green, blue, bakedModel.getGeneralQuads());
    }

    public void renderModelBrightness(IBakedModel model, IBlockState p_178266_2_, float brightness, boolean p_178266_4_) {
        Block block = p_178266_2_.getBlock();
        block.setBlockBoundsForItemRender();
        GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
        int i = block.getRenderColor(block.getStateForEntityRender(p_178266_2_));
        if (EntityRenderer.anaglyphEnable) {
            i = TextureUtil.anaglyphColor(i);
        }

        float f = (i >> 16 & 0xFF) / 255.0F;
        float f1 = (i >> 8 & 0xFF) / 255.0F;
        float f2 = (i & 0xFF) / 255.0F;
        if (!p_178266_4_) {
            GlStateManager.clearColor(brightness, brightness, brightness, 1.0F);
        }

        this.renderModelBrightnessColor(model, brightness, f, f1, f2);
    }

    private void renderModelBrightnessColorQuads(float brightness, float red, float green, float blue, List<BakedQuad> listQuads) {
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();

        for (BakedQuad bakedquad : listQuads) {
            worldrenderer.begin(7, DefaultVertexFormats.aqy);
            worldrenderer.addVertexData(bakedquad.getVertexData());
            worldrenderer.setSprite(bakedquad.getSprite());
            if (bakedquad.hasTintIndex()) {
                worldrenderer.putColorRGB_F4(red * brightness, green * brightness, blue * brightness);
            } else {
                worldrenderer.putColorRGB_F4(brightness, brightness, brightness);
            }

            Vec3i vec3i = bakedquad.getFace().getDirectionVec();
            worldrenderer.putNormal(vec3i.getX(), vec3i.getY(), vec3i.getZ());
            tessellator.draw();
        }
    }

    public static float fixAoLightValue(float lightValue) {
        return lightValue == 0.2F ? aoLightValueOpaque : lightValue;
    }

    public static void updateAoLightValue() {
        aoLightValueOpaque = 1.0F - Config.getAmbientOcclusionLevel() * 0.8F;
        separateAoLightValue = Config.isShowGlErrors() && Shaders.isSeparateAo();
    }

    private void renderOverlayModels(
        IBlockAccess blockAccess, IBakedModel model, IBlockState state, BlockPos pos, WorldRenderer worldRenderer, boolean checkSides, long rand, RenderEnv renderEnv, boolean renderSmooth
    ) {
        if (renderEnv.isOverlaysRendered()) {
            for (EnumWorldBlockLayer layer : OVERLAY_LAYERS) {
                ListQuadsOverlay overlayQuads = renderEnv.getListQuadsOverlay(layer);
                if (overlayQuads.size() > 0) {
                    RegionRenderCacheBuilder regionBuilder = renderEnv.getRegionRenderCacheBuilder();
                    if (regionBuilder != null) {
                        WorldRenderer layerRenderer = regionBuilder.getWorldRendererByLayer(layer);
                        if (!layerRenderer.isDrawing()) {
                            layerRenderer.begin(7, DefaultVertexFormats.aqx);
                            layerRenderer.setTranslation(worldRenderer.getXOffset(), worldRenderer.getYOffset(), worldRenderer.getZOffset());
                        }

                        for (int i = 0; i < overlayQuads.size(); i++) {
                            BakedQuad quad = overlayQuads.getQuad(i);
                            List quadList = overlayQuads.getListQuadsSingle(quad);
                            IBlockState quadState = overlayQuads.getBlockState(i);
                            if (quad.getQuadEmissive() != null) {
                                overlayQuads.addQuad(quad.getQuadEmissive(), quadState);
                            }

                            renderEnv.reset(quadState, pos);
                            if (renderSmooth) {
                                this.renderQuadsSmooth(blockAccess, quadState, pos, layerRenderer, quadList, renderEnv);
                            } else {
                                int brightness = quadState.getBlock().getMixedBrightnessForBlock(blockAccess, pos.offset(quad.getFace()));
                                this.renderQuadsFlat(blockAccess, quadState, pos, quad.getFace(), brightness, false, layerRenderer, quadList, renderEnv);
                            }
                        }
                    }

                    overlayQuads.clear();
                }
            }
        }

        if (Config.isSkyEnabled() && !renderEnv.isBreakingAnimation() && BetterSnow.shouldRender(blockAccess, state, pos)) {
            IBakedModel snowModel = BetterSnow.getModelSnowLayer();
            IBlockState snowState = BetterSnow.getStateSnowLayer();
            this.renderModel(blockAccess, snowModel, snowState, pos, worldRenderer, checkSides);
        }
    }

    public static class AmbientOcclusionFace {
        private final float[] vertexColorMultiplier = new float[4];
        private final int[] vertexBrightness = new int[4];

        public AmbientOcclusionFace() {
            this(null);
        }

        public AmbientOcclusionFace(BlockModelRenderer blockModelRenderer) {
        }

        public void setMaxBlockLight() {
            short maxLight = 240;
            this.vertexBrightness[0] = this.vertexBrightness[0] | maxLight;
            this.vertexBrightness[1] = this.vertexBrightness[1] | maxLight;
            this.vertexBrightness[2] = this.vertexBrightness[2] | maxLight;
            this.vertexBrightness[3] = this.vertexBrightness[3] | maxLight;
            this.vertexColorMultiplier[0] = 1.0F;
            this.vertexColorMultiplier[1] = 1.0F;
            this.vertexColorMultiplier[2] = 1.0F;
            this.vertexColorMultiplier[3] = 1.0F;
        }

        public void updateVertexBrightness(IBlockAccess blockAccessIn, Block blockIn, BlockPos blockPosIn, EnumFacing facingIn, float[] quadBounds, BitSet boundsFlags) {
            BlockPos blockpos = boundsFlags.get(0) ? blockPosIn.offset(facingIn) : blockPosIn;
            BlockModelRenderer.EnumNeighborInfo blockmodelrenderer$enumneighborinfo = BlockModelRenderer.EnumNeighborInfo.getNeighbourInfo(facingIn);
            BlockPos blockpos1 = blockpos.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[0]);
            BlockPos blockpos2 = blockpos.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[1]);
            BlockPos blockpos3 = blockpos.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[2]);
            BlockPos blockpos4 = blockpos.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[3]);
            int i = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos1);
            int j = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos2);
            int k = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos3);
            int l = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos4);
            float f = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos1).getBlock().getAmbientOcclusionLightValue());
            float f1 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos2).getBlock().getAmbientOcclusionLightValue());
            float f2 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos3).getBlock().getAmbientOcclusionLightValue());
            float f3 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos4).getBlock().getAmbientOcclusionLightValue());
            boolean flag = blockAccessIn.getBlockState(blockpos1.offset(facingIn)).getBlock().isOpaqueCube();
            boolean flag1 = blockAccessIn.getBlockState(blockpos2.offset(facingIn)).getBlock().isOpaqueCube();
            boolean flag2 = blockAccessIn.getBlockState(blockpos3.offset(facingIn)).getBlock().isOpaqueCube();
            boolean flag3 = blockAccessIn.getBlockState(blockpos4.offset(facingIn)).getBlock().isOpaqueCube();
            float f4;
            int i1;
            if (!flag2 && !flag) {
                f4 = f;
                i1 = i;
            } else {
                BlockPos blockpos5 = blockpos1.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[2]);
                f4 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos5).getBlock().getAmbientOcclusionLightValue());
                i1 = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos5);
            }

            float f5;
            int j1;
            if (!flag3 && !flag) {
                f5 = f;
                j1 = i;
            } else {
                BlockPos blockpos6 = blockpos1.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[3]);
                f5 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos6).getBlock().getAmbientOcclusionLightValue());
                j1 = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos6);
            }

            float f6;
            int k1;
            if (!flag2 && !flag1) {
                f6 = f1;
                k1 = j;
            } else {
                BlockPos blockpos7 = blockpos2.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[2]);
                f6 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos7).getBlock().getAmbientOcclusionLightValue());
                k1 = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos7);
            }

            float f7;
            int l1;
            if (!flag3 && !flag1) {
                f7 = f1;
                l1 = j;
            } else {
                BlockPos blockpos8 = blockpos2.offset(blockmodelrenderer$enumneighborinfo.field_178276_g[3]);
                f7 = BlockModelRenderer.fixAoLightValue(blockAccessIn.getBlockState(blockpos8).getBlock().getAmbientOcclusionLightValue());
                l1 = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockpos8);
            }

            int i3 = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockPosIn);
            if (boundsFlags.get(0) || !blockAccessIn.getBlockState(blockPosIn.offset(facingIn)).getBlock().isFullBlock()) {
                i3 = blockIn.getMixedBrightnessForBlock(blockAccessIn, blockPosIn.offset(facingIn));
            }

            float f8 = boundsFlags.get(0)
                ? blockAccessIn.getBlockState(blockpos).getBlock().getAmbientOcclusionLightValue()
                : blockAccessIn.getBlockState(blockPosIn).getBlock().getAmbientOcclusionLightValue();
            f8 = BlockModelRenderer.fixAoLightValue(f8);
            BlockModelRenderer.VertexTranslations blockmodelrenderer$vertextranslations = BlockModelRenderer.VertexTranslations.getVertexTranslations(facingIn);
            if (boundsFlags.get(1) && blockmodelrenderer$enumneighborinfo.field_178289_i) {
                float f29 = (f3 + f + f5 + f8) * 0.25F;
                float f30 = (f2 + f + f4 + f8) * 0.25F;
                float f31 = (f2 + f1 + f6 + f8) * 0.25F;
                float f32 = (f3 + f1 + f7 + f8) * 0.25F;
                float f13 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[0].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[1].field_178229_m];
                float f14 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[2].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[3].field_178229_m];
                float f15 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[4].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[5].field_178229_m];
                float f16 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[6].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178286_j[7].field_178229_m];
                float f17 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[0].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[1].field_178229_m];
                float f18 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[2].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[3].field_178229_m];
                float f19 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[4].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[5].field_178229_m];
                float f20 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[6].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178287_k[7].field_178229_m];
                float f21 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[0].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[1].field_178229_m];
                float f22 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[2].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[3].field_178229_m];
                float f23 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[4].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[5].field_178229_m];
                float f24 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[6].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178284_l[7].field_178229_m];
                float f25 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[0].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[1].field_178229_m];
                float f26 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[2].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[3].field_178229_m];
                float f27 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[4].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[5].field_178229_m];
                float f28 = quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[6].field_178229_m] * quadBounds[blockmodelrenderer$enumneighborinfo.field_178285_m[7].field_178229_m];
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178191_g] = f29 * f13 + f30 * f14 + f31 * f15 + f32 * f16;
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178200_h] = f29 * f17 + f30 * f18 + f31 * f19 + f32 * f20;
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178201_i] = f29 * f21 + f30 * f22 + f31 * f23 + f32 * f24;
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178198_j] = f29 * f25 + f30 * f26 + f31 * f27 + f32 * f28;
                int i2 = this.getAoBrightness(l, i, j1, i3);
                int j2 = this.getAoBrightness(k, i, i1, i3);
                int k2 = this.getAoBrightness(k, j, k1, i3);
                int l2 = this.getAoBrightness(l, j, l1, i3);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178191_g] = this.getVertexBrightness(i2, j2, k2, l2, f13, f14, f15, f16);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178200_h] = this.getVertexBrightness(i2, j2, k2, l2, f17, f18, f19, f20);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178201_i] = this.getVertexBrightness(i2, j2, k2, l2, f21, f22, f23, f24);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178198_j] = this.getVertexBrightness(i2, j2, k2, l2, f25, f26, f27, f28);
            } else {
                float f9 = (f3 + f + f5 + f8) * 0.25F;
                float f10 = (f2 + f + f4 + f8) * 0.25F;
                float f11 = (f2 + f1 + f6 + f8) * 0.25F;
                float f12 = (f3 + f1 + f7 + f8) * 0.25F;
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178191_g] = this.getAoBrightness(l, i, j1, i3);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178200_h] = this.getAoBrightness(k, i, i1, i3);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178201_i] = this.getAoBrightness(k, j, k1, i3);
                this.vertexBrightness[blockmodelrenderer$vertextranslations.field_178198_j] = this.getAoBrightness(l, j, l1, i3);
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178191_g] = f9;
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178200_h] = f10;
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178201_i] = f11;
                this.vertexColorMultiplier[blockmodelrenderer$vertextranslations.field_178198_j] = f12;
            }
        }

        private int getAoBrightness(int br1, int br2, int br3, int br4) {
            if (br1 == 0) {
                br1 = br4;
            }

            if (br2 == 0) {
                br2 = br4;
            }

            if (br3 == 0) {
                br3 = br4;
            }

            return br1 + br2 + br3 + br4 >> 2 & 16711935;
        }

        private int getVertexBrightness(int p_178203_1_, int p_178203_2_, int p_178203_3_, int p_178203_4_, float p_178203_5_, float p_178203_6_, float p_178203_7_, float p_178203_8_) {
            int i = (int)((p_178203_1_ >> 16 & 0xFF) * p_178203_5_ + (p_178203_2_ >> 16 & 0xFF) * p_178203_6_ + (p_178203_3_ >> 16 & 0xFF) * p_178203_7_ + (p_178203_4_ >> 16 & 0xFF) * p_178203_8_) & 0xFF;
            int j = (int)((p_178203_1_ & 0xFF) * p_178203_5_ + (p_178203_2_ & 0xFF) * p_178203_6_ + (p_178203_3_ & 0xFF) * p_178203_7_ + (p_178203_4_ & 0xFF) * p_178203_8_) & 0xFF;
            return i << 16 | j;
        }
    }

    public enum EnumNeighborInfo {
        DOWN(
            new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH},
            0.5F,
            false,
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0]
        ),
        UP(
            new EnumFacing[]{EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH},
            1.0F,
            false,
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0],
            new BlockModelRenderer.Orientation[0]
        ),
        NORTH(
            new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.WEST},
            0.8F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_WEST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_EAST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST
            }
        ),
        SOUTH(
            new EnumFacing[]{EnumFacing.WEST, EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.UP},
            0.8F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.WEST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_WEST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.WEST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.WEST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.EAST
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_EAST,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.EAST,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.EAST
            }
        ),
        WEST(
            new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.SOUTH},
            0.6F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.SOUTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.SOUTH
            }
        ),
        EAST(
            new EnumFacing[]{EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH},
            0.6F,
            true,
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.SOUTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.FLIP_DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.DOWN,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.NORTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_NORTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.NORTH
            },
            new BlockModelRenderer.Orientation[]{
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.SOUTH,
                BlockModelRenderer.Orientation.FLIP_UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.FLIP_SOUTH,
                BlockModelRenderer.Orientation.UP,
                BlockModelRenderer.Orientation.SOUTH
            }
        );

        private final EnumFacing[] field_178276_g;
        private final float field_178288_h;
        private final boolean field_178289_i;
        private final BlockModelRenderer.Orientation[] field_178286_j;
        private final BlockModelRenderer.Orientation[] field_178287_k;
        private final BlockModelRenderer.Orientation[] field_178284_l;
        private final BlockModelRenderer.Orientation[] field_178285_m;
        private static final BlockModelRenderer.EnumNeighborInfo[] VALUES = new BlockModelRenderer.EnumNeighborInfo[6];

        EnumNeighborInfo(
            EnumFacing[] p_i46236_3_,
            float p_i46236_4_,
            boolean p_i46236_5_,
            BlockModelRenderer.Orientation[] p_i46236_6_,
            BlockModelRenderer.Orientation[] p_i46236_7_,
            BlockModelRenderer.Orientation[] p_i46236_8_,
            BlockModelRenderer.Orientation[] p_i46236_9_
        ) {
            this.field_178276_g = p_i46236_3_;
            this.field_178288_h = p_i46236_4_;
            this.field_178289_i = p_i46236_5_;
            this.field_178286_j = p_i46236_6_;
            this.field_178287_k = p_i46236_7_;
            this.field_178284_l = p_i46236_8_;
            this.field_178285_m = p_i46236_9_;
        }

        public static BlockModelRenderer.EnumNeighborInfo getNeighbourInfo(EnumFacing p_178273_0_) {
            return VALUES[p_178273_0_.getIndex()];
        }

        static {
            VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
            VALUES[EnumFacing.UP.getIndex()] = UP;
            VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
            VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
            VALUES[EnumFacing.WEST.getIndex()] = WEST;
            VALUES[EnumFacing.EAST.getIndex()] = EAST;
        }
    }

    public enum Orientation {
        DOWN(EnumFacing.DOWN, false),
        UP(EnumFacing.UP, false),
        NORTH(EnumFacing.NORTH, false),
        SOUTH(EnumFacing.SOUTH, false),
        WEST(EnumFacing.WEST, false),
        EAST(EnumFacing.EAST, false),
        FLIP_DOWN(EnumFacing.DOWN, true),
        FLIP_UP(EnumFacing.UP, true),
        FLIP_NORTH(EnumFacing.NORTH, true),
        FLIP_SOUTH(EnumFacing.SOUTH, true),
        FLIP_WEST(EnumFacing.WEST, true),
        FLIP_EAST(EnumFacing.EAST, true);

        private final int field_178229_m;

        Orientation(EnumFacing p_i46233_3_, boolean p_i46233_4_) {
            this.field_178229_m = p_i46233_3_.getIndex() + (p_i46233_4_ ? EnumFacing.values().length : 0);
        }
    }

    enum VertexTranslations {
        DOWN(0, 1, 2, 3),
        UP(2, 3, 0, 1),
        NORTH(3, 0, 1, 2),
        SOUTH(0, 1, 2, 3),
        WEST(3, 0, 1, 2),
        EAST(1, 2, 3, 0);

        private final int field_178191_g;
        private final int field_178200_h;
        private final int field_178201_i;
        private final int field_178198_j;
        private static final BlockModelRenderer.VertexTranslations[] VALUES = new BlockModelRenderer.VertexTranslations[6];

        VertexTranslations(int p_i46234_3_, int p_i46234_4_, int p_i46234_5_, int p_i46234_6_) {
            this.field_178191_g = p_i46234_3_;
            this.field_178200_h = p_i46234_4_;
            this.field_178201_i = p_i46234_5_;
            this.field_178198_j = p_i46234_6_;
        }

        public static BlockModelRenderer.VertexTranslations getVertexTranslations(EnumFacing p_178184_0_) {
            return VALUES[p_178184_0_.getIndex()];
        }

        static {
            VALUES[EnumFacing.DOWN.getIndex()] = DOWN;
            VALUES[EnumFacing.UP.getIndex()] = UP;
            VALUES[EnumFacing.NORTH.getIndex()] = NORTH;
            VALUES[EnumFacing.SOUTH.getIndex()] = SOUTH;
            VALUES[EnumFacing.WEST.getIndex()] = WEST;
            VALUES[EnumFacing.EAST.getIndex()] = EAST;
        }
    }
}
