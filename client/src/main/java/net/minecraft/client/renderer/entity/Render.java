package net.minecraft.client.renderer.entity;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.RenderRenderNameEvent;
import com.moon.client.event.impl.RenderRenderShadowEvent;
import com.moon.client.event.impl.puEvent;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.src.Config;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.optifine.entity.model.IEntityRenderer;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public abstract class Render<T extends Entity> implements IEntityRenderer {
    private static final ResourceLocation shadowTextures = new ResourceLocation("textures/misc/shadow.png");
    protected final RenderManager renderManager;
    public float shadowSize;
    protected float shadowOpaque = 1.0F;
    private Class entityClass = null;
    private final BlockPos.MutableBlockPos shadowPos = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos shadowBelowPos = new BlockPos.MutableBlockPos();
    private ResourceLocation locationTextureCustom = null;

    public Render(RenderManager renderManager) {
        this.renderManager = renderManager;
    }

    public static void renderOffsetAABB(AxisAlignedBB boundingBox, double x, double y, double z) {
        GlStateManager.disableLighting();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        worldrenderer.setTranslation(x, y, z);
        worldrenderer.begin(7, DefaultVertexFormats.aqG);
        worldrenderer.pos(boundingBox.minX, boundingBox.maxY, boundingBox.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.minY, boundingBox.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.minY, boundingBox.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.minY, boundingBox.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.minY, boundingBox.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.maxY, boundingBox.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.minY, boundingBox.minZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.minY, boundingBox.minZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.minY, boundingBox.maxZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.minY, boundingBox.maxZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.maxY, boundingBox.maxZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.minZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.maxY, boundingBox.minZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.minY, boundingBox.maxZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.maxY, boundingBox.maxZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.maxY, boundingBox.minZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.minX, boundingBox.minY, boundingBox.minZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.minY, boundingBox.minZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.minZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        worldrenderer.pos(boundingBox.maxX, boundingBox.minY, boundingBox.maxZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        tessellator.draw();
        worldrenderer.setTranslation(0.0, 0.0, 0.0);
        GlStateManager.enableLighting();
    }

    public static void setModelBipedMain(RenderBiped renderBiped, ModelBiped modelBiped) {
        renderBiped.modelBipedMain = modelBiped;
    }

    public boolean shouldRender(T livingEntity, ICamera camera, double camX, double camY, double camZ) {
        if (!livingEntity.isInRangeToRender3d(camX, camY, camZ)) {
            return false;
        }

        if (livingEntity.ignoreFrustumCheck) {
            return true;
        }

        AxisAlignedBB axisalignedbb = livingEntity.getCollisionBoundingBox();
        if (axisalignedbb.hasNaN() || axisalignedbb.getAverageEdgeLength() == 0.0) {
            axisalignedbb = new AxisAlignedBB(livingEntity.posX - 2.0, livingEntity.posY - 2.0, livingEntity.posZ - 2.0, livingEntity.posX + 2.0, livingEntity.posY + 2.0, livingEntity.posZ + 2.0);
        }

        return camera.isBoundingBoxInFrustum(axisalignedbb);
    }

    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        this.renderName((T)entity, x, y, z);
    }

    public void renderName(T entity, double x, double y, double z) {
        RenderRenderNameEvent event = new RenderRenderNameEvent(entity);
        MoonClass_ah.aJ().aj().publish(event);
        if (!event.cP()) {
            if (this.canRenderName((T)entity)) {
                this.renderLivingLabel((T)entity, entity.ach(), x, y, z, 64);
            }
        }
    }

    protected boolean canRenderName(T entity) {
        return entity.isEating() && entity.hasCustomName();
    }

    protected void renderOffsetLivingLabel(T entityIn, double x, double y, double z, String str, float p_177069_9_, double p_177069_10_) {
        this.renderLivingLabel((T)entityIn, str, x, y, z, 64);
    }

    public abstract ResourceLocation getEntityTexture(T entity);

    protected boolean bindEntityTexture(T entity) {
        ResourceLocation resourcelocation = this.getEntityTexture((T)entity);
        if (this.locationTextureCustom != null) {
            resourcelocation = this.locationTextureCustom;
        }

        if (resourcelocation == null) {
            return false;
        }

        this.bindTexture(resourcelocation);
        return true;
    }

    public void bindTexture(ResourceLocation location) {
        this.renderManager.renderEngine.bindTexture(location);
    }

    private void renderEntityOnFire(Entity entity, double x, double y, double z, float partialTicks) {
        GlStateManager.disablePolygonOffset();
        TextureMap texturemap = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite textureatlassprite = texturemap.getAtlasSprite("minecraft:blocks/fire_layer_0");
        TextureAtlasSprite textureatlassprite1 = texturemap.getAtlasSprite("minecraft:blocks/fire_layer_1");
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)x, (float)y, (float)z);
        float f = entity.width;
        if (entity instanceof EntityPlayer) {
            puEvent event = new puEvent(entity, false, false);
            MoonClass_ah.aJ().aj().publish(event);
            if (event.dT()) {
                f *= 0.5F;
            }
        }

        float f3 = f * 1.4F;
        GlStateManager.scale(f3, f3, f3);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        float f1 = 0.5F;
        float f2 = 0.0F;
        float f10 = entity.height / f3;
        float f4 = (float)(entity.posY - entity.getCollisionBoundingBox().minY);
        GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.translate(0.0F, 0.0F, -0.3F + (int)f10 * 0.02F);
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        float f5 = 0.0F;
        int i = 0;
        boolean antialiasing = Config.isAntialiasingConfigured();
        if (antialiasing) {
            worldrenderer.setBlockLayer(EnumWorldBlockLayer.SOLID);
        }

        this.bindTexture(TextureMap.locationBlocksTexture);
        worldrenderer.begin(7, DefaultVertexFormats.aqF);

        while (f10 > 0.0F) {
            TextureAtlasSprite textureatlassprite2 = i % 2 == 0 ? textureatlassprite : textureatlassprite1;
            worldrenderer.putSprite(textureatlassprite2);
            float f6 = textureatlassprite2.getMinU();
            float f7 = textureatlassprite2.getMinV();
            float f8 = textureatlassprite2.getMaxU();
            float f9 = textureatlassprite2.getMaxV();
            if (i / 2 % 2 == 0) {
                float tempU = f8;
                f8 = f6;
                f6 = tempU;
            }

            worldrenderer.pos(f1 - f2, 0.0F - f4, f5).tex(f8, f9).endVertex();
            worldrenderer.pos(-f1 - f2, 0.0F - f4, f5).tex(f6, f9).endVertex();
            worldrenderer.pos(-f1 - f2, 1.4F - f4, f5).tex(f6, f7).endVertex();
            worldrenderer.pos(f1 - f2, 1.4F - f4, f5).tex(f8, f7).endVertex();
            f10 -= 0.45F;
            f4 -= 0.45F;
            f1 *= 0.9F;
            f5 += 0.03F;
            i++;
        }

        tessellator.draw();
        if (antialiasing) {
            worldrenderer.setBlockLayer(null);
            GlStateManager.bindCurrentTexture();
        }

        GlStateManager.popMatrix();
        GlStateManager.enablePolygonOffset();
    }

    private void renderShadow(Entity entityIn, double x, double y, double z, float shadowAlpha, float partialTicks) {
        RenderRenderShadowEvent event = new RenderRenderShadowEvent(entityIn);
        MoonClass_ah.aJ().aj().publish(event);
        if (!event.cP()) {
            if (!Config.isShowGlErrors() || !Shaders.shouldSkipDefaultShadow) {
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(770, 771);
                this.renderManager.renderEngine.bindTexture(shadowTextures);
                World world = this.getWorldFromRenderManager();
                GlStateManager.depthMask(false);
                float f = this.shadowSize;
                if (entityIn instanceof EntityLiving entityliving) {
                    f *= entityliving.getRenderSizeModifier();
                    if (entityliving.isChild()) {
                        f *= 0.5F;
                    }
                }

                double d5 = entityIn.lastTickPosX + (entityIn.posX - entityIn.lastTickPosX) * partialTicks;
                double d0 = entityIn.lastTickPosY + (entityIn.posY - entityIn.lastTickPosY) * partialTicks;
                double d1 = entityIn.lastTickPosZ + (entityIn.posZ - entityIn.lastTickPosZ) * partialTicks;
                int i = MathHelper.func_154353_e(d5 - f);
                int j = MathHelper.func_154353_e(d5 + f);
                int k = MathHelper.func_154353_e(d0 - f);
                int l = MathHelper.func_154353_e(d0);
                int i1 = MathHelper.func_154353_e(d1 - f);
                int j1 = MathHelper.func_154353_e(d1 + f);
                double d2 = x - d5;
                double d3 = y - d0;
                double d4 = z - d1;
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                worldrenderer.begin(7, DefaultVertexFormats.aqH);
                BlockPos.MutableBlockPos pos = this.shadowPos;
                BlockPos.MutableBlockPos belowPos = this.shadowBelowPos;

                for (int zPos = i1; zPos <= j1; zPos++) {
                    for (int yPos = k; yPos <= l; yPos++) {
                        for (int xPos = i; xPos <= j; xPos++) {
                            Block block = world.getBlockState(belowPos.set(xPos, yPos - 1, zPos)).getBlock();
                            if (block.getLightValue() != -1 && world.getLightFromNeighbors(pos.set(xPos, yPos, zPos)) > 3) {
                                this.renderShadowBlock(block, x, y, z, pos, shadowAlpha, f, d2, d3, d4);
                            }
                        }
                    }
                }

                tessellator.draw();
                GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.disableBlend();
                GlStateManager.depthMask(true);
            }
        }
    }

    private World getWorldFromRenderManager() {
        return this.renderManager.worldObj;
    }

    private void renderShadowBlock(
        Block blockIn, double p_180549_2_, double p_180549_4_, double p_180549_6_, BlockPos pos, float p_180549_9_, float p_180549_10_, double p_180549_11_, double p_180549_13_, double p_180549_15_
    ) {
        if (blockIn.hasComparatorInputOverride()) {
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            double d0 = (p_180549_9_ - (p_180549_4_ - (pos.getY() + p_180549_13_)) / 2.0) * 0.5 * this.getWorldFromRenderManager().getLightBrightness(pos);
            if (d0 >= 0.0) {
                if (d0 > 1.0) {
                    d0 = 1.0;
                }

                double d1 = pos.getX() + blockIn.getBlockBoundsMinX() + p_180549_11_;
                double d2 = pos.getX() + blockIn.getBlockBoundsMaxX() + p_180549_11_;
                double d3 = pos.getY() + blockIn.getBlockBoundsMinY() + p_180549_13_ + 0.015625;
                double d4 = pos.getZ() + blockIn.getBlockBoundsMinZ() + p_180549_15_;
                double d5 = pos.getZ() + blockIn.getBlockBoundsMaxZ() + p_180549_15_;
                float f = (float)((p_180549_2_ - d1) / 2.0 / p_180549_10_ + 0.5);
                float f1 = (float)((p_180549_2_ - d2) / 2.0 / p_180549_10_ + 0.5);
                float f2 = (float)((p_180549_6_ - d4) / 2.0 / p_180549_10_ + 0.5);
                float f3 = (float)((p_180549_6_ - d5) / 2.0 / p_180549_10_ + 0.5);
                worldrenderer.pos(d1, d3, d4).tex(f, f2).color(1.0F, 1.0F, 1.0F, (float)d0).endVertex();
                worldrenderer.pos(d1, d3, d5).tex(f, f3).color(1.0F, 1.0F, 1.0F, (float)d0).endVertex();
                worldrenderer.pos(d2, d3, d5).tex(f1, f3).color(1.0F, 1.0F, 1.0F, (float)d0).endVertex();
                worldrenderer.pos(d2, d3, d4).tex(f1, f2).color(1.0F, 1.0F, 1.0F, (float)d0).endVertex();
            }
        }
    }

    public void doRenderShadowAndFire(Entity entityIn, double x, double y, double z, float yaw, float partialTicks) {
        if (this.renderManager.options != null) {
            if (this.renderManager.options.entityShadows && this.shadowSize > 0.0F && !entityIn.isSneaking() && this.renderManager.isRenderShadow()) {
                double d0 = this.renderManager.getDistanceToCamera(entityIn.posX, entityIn.posY, entityIn.posZ);
                float f = (float)((1.0 - d0 / 256.0) * this.shadowOpaque);
                if (f > 0.0F) {
                    this.renderShadow(entityIn, x, y, z, f, partialTicks);
                }
            }

            if (entityIn.isInvisible() && (!(entityIn instanceof EntityPlayer) || !((EntityPlayer)entityIn).isSpectator())) {
                this.renderEntityOnFire(entityIn, x, y, z, partialTicks);
            }
        }
    }

    public FontRenderer getFontRendererFromRenderManager() {
        return this.renderManager.getFontRenderer();
    }

    protected void renderLivingLabel(T entityIn, String str, double x, double y, double z, int maxDistance) {
        double d0 = entityIn.getDistanceSqToEntity(this.renderManager.livingPlayer);
        if (d0 <= maxDistance * maxDistance) {
            FontRenderer fontrenderer = this.getFontRendererFromRenderManager();
            float f = 1.6F;
            float f1 = 0.016666668F * f;
            GlStateManager.pushMatrix();
            GlStateManager.translate((float)x + 0.0F, (float)y + entityIn.height + 0.5F, (float)z);
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-f1, -f1, f1);
            GlStateManager.disablePolygonOffset();
            GlStateManager.depthMask(false);
            GlStateManager.enableRescaleNormal();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
            byte verticalOffset = 0;
            if (str.equals("deadmau5")) {
                verticalOffset = -10;
            }

            int i = fontrenderer.getStringWidth(str) / 2;
            GlStateManager.disableLighting();
            worldrenderer.begin(7, DefaultVertexFormats.aqE);
            worldrenderer.pos(-i - 1, -1 + verticalOffset, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            worldrenderer.pos(-i - 1, 8 + verticalOffset, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            worldrenderer.pos(i + 1, 8 + verticalOffset, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            worldrenderer.pos(i + 1, -1 + verticalOffset, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            tessellator.draw();
            GlStateManager.enableLighting();
            fontrenderer.b(str, -i, verticalOffset, 553648127);
            GlStateManager.disableRescaleNormal();
            GlStateManager.depthMask(true);
            fontrenderer.b(str, -i, verticalOffset, -1);
            GlStateManager.enablePolygonOffset();
            GlStateManager.disableBlend();
            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
        }
    }

    public RenderManager getRenderManager() {
        return this.renderManager;
    }

    public boolean isMultipass() {
        return false;
    }

    public void renderMultipass(T entityIn, double x, double y, double z, float entityYaw, float partialTicks) {
    }

    @Override
    public Class getEntityClass() {
        return this.entityClass;
    }

    @Override
    public void setEntityClass(Class entityClassIn) {
        this.entityClass = entityClassIn;
    }

    @Override
    public ResourceLocation getLocationTextureCustom() {
        return this.locationTextureCustom;
    }

    @Override
    public void setLocationTextureCustom(ResourceLocation locationTextureCustomIn) {
        this.locationTextureCustom = locationTextureCustomIn;
    }
}
