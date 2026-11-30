package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.RenderRenderNameEvent;
import com.moon.client.event.impl.RendererLivingEntityDoRenderEvent;
import com.moon.client.event.impl.RendererLivingEntityRenderModelEvent;
import com.moon.client.event.impl.puEvent;
import com.moon.client.misc.MoonClass_ayx;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.profiler.Profiler;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.src.Config;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.optifine.EmissiveTextures;
import net.optifine.entity.model.CustomEntityModels;
import net.optifine.shaders.Shaders;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class RendererLivingEntity<T extends EntityLivingBase> extends Render<T> {
    public static final boolean animateModelLiving = Boolean.getBoolean("animate.model.living");
    private static final Logger logger = LogManager.getLogger();
    private static final DynamicTexture textureBrightness = new DynamicTexture(16, 16);
    public static float NAME_TAG_RANGE = 64.0F;
    public static float NAME_TAG_RANGE_SNEAK = 32.0F;
    public ModelBase mainModel;
    public EntityLivingBase renderEntity;
    public float renderLimbSwing;
    public float renderLimbSwingAmount;
    public float renderAgeInTicks;
    public float renderHeadYaw;
    public float renderHeadPitch;
    public float renderScaleFactor;
    public float renderPartialTicks;
    protected FloatBuffer brightnessBuffer = GLAllocation.createDirectFloatBuffer(4);
    protected List<LayerRenderer<T>> layerRenderers = Lists.newArrayList();
    protected boolean renderOutlines = false;
    private boolean renderModelPushMatrix;
    private boolean renderLayersPushMatrix;
    private boolean brightnessCacheActive;
    private EntityLivingBase brightnessCacheEntity;
    private float brightnessCachePartialTicks;
    private float brightnessCacheValue;

    public RendererLivingEntity(RenderManager renderManagerIn, ModelBase modelBaseIn, float shadowSizeIn) {
        super(renderManagerIn);
        this.mainModel = modelBaseIn;
        this.shadowSize = shadowSizeIn;
        this.renderModelPushMatrix = this.mainModel instanceof ModelSpider;
    }

    public <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean addLayer(U layer) {
        return this.layerRenderers.add((LayerRenderer<T>)layer);
    }

    protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean removeLayer(U layer) {
        return this.layerRenderers.remove(layer);
    }

    public ModelBase getMainModel() {
        return this.mainModel;
    }

    protected float interpolateRotation(float par1, float par2, float par3) {
        float f = par2 - par1;

        while (f < -180.0F) {
            f += 360.0F;
        }

        while (f >= 180.0F) {
            f -= 360.0F;
        }

        return par1 + par3 * f;
    }

    public void transformHeldFull3DItemLayer() {
    }

    public void doRender(T entity, double x, double y, double z, float entityYaw, float partialTicks) {
        puEvent preEvent = new puEvent(entity, entity.isRiding(), entity.isChild());
        MoonClass_ah.aJ().aj().publish(preEvent);
        if (!preEvent.cP()) {
            if (animateModelLiving) {
                entity.limbSwingAmount = 1.0F;
            }

            this.brightnessCacheEntity = null;
            this.brightnessCacheActive = true;
            GlStateManager.pushMatrix();
            GlStateManager.enableDepth();
            this.mainModel.swingProgress = this.getSwingProgress((T)entity, partialTicks);
            this.mainModel.isRiding = preEvent.dS();
            this.mainModel.isChild = preEvent.dT();

            try {
                float f = this.interpolateRotation(entity.prevRenderYawOffset, entity.renderYawOffset, partialTicks);
                float f1 = this.interpolateRotation(entity.prevRotationYawHead, entity.rotationYawHead, partialTicks);
                float f2 = f1 - f;
                if (this.mainModel.isRiding && entity.ridingEntity instanceof EntityLivingBase entitylivingbase) {
                    f = this.interpolateRotation(entitylivingbase.prevRenderYawOffset, entitylivingbase.renderYawOffset, partialTicks);
                    f2 = f1 - f;
                    float f3 = MathHelper.wrapAngleTo180_float(f2);
                    if (f3 < -85.0F) {
                        f3 = -85.0F;
                    }

                    if (f3 >= 85.0F) {
                        f3 = 85.0F;
                    }

                    f = f1 - f3;
                    if (f3 * f3 > 2500.0F) {
                        f += f3 * 0.2F;
                    }

                    f2 = f1 - f;
                }

                float f7 = entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks;
                if (entity == Minecraft.getMinecraft().thePlayer) {
                    f7 = Minecraft.getMinecraft().thePlayer.lastRenderPitch
                        + (Minecraft.getMinecraft().thePlayer.renderPitch - Minecraft.getMinecraft().thePlayer.lastRenderPitch) * partialTicks;
                }

                this.renderLivingAt((T)entity, x, y, z);
                float f8 = this.handleRotationFloat((T)entity, partialTicks);
                this.rotateCorpse((T)entity, f8, f, partialTicks);
                GlStateManager.enableTexture2D();
                GlStateManager.scale(-1.0F, -1.0F, 1.0F);
                this.preRenderCallback((T)entity, partialTicks);
                float f4 = 0.0625F;
                GlStateManager.translate(0.0F, -1.5078125F, 0.0F);
                float f5 = entity.prevLimbSwingAmount + (entity.limbSwingAmount - entity.prevLimbSwingAmount) * partialTicks;
                float f6 = entity.limbSwing - entity.limbSwingAmount * (1.0F - partialTicks);
                if (entity.isChild()) {
                    f6 *= 3.0F;
                }

                if (f5 > 1.0F) {
                    f5 = 1.0F;
                }

                GlStateManager.enableAlpha();
                this.mainModel.setLivingAnimations(entity, f6, f5, partialTicks);
                this.mainModel.setRotationAngles(f6, f5, f8, f2, f7, 0.0625F, entity);
                if (CustomEntityModels.isActive()) {
                    this.renderEntity = entity;
                    this.renderLimbSwing = f6;
                    this.renderLimbSwingAmount = f5;
                    this.renderAgeInTicks = f8;
                    this.renderHeadYaw = f2;
                    this.renderHeadPitch = f7;
                    this.renderScaleFactor = f4;
                    this.renderPartialTicks = partialTicks;
                }

                if (this.renderOutlines) {
                    boolean flag1 = this.setScoreTeamColor((T)entity);
                    this.renderModel((T)entity, f6, f5, f8, f2, f7, 0.0625F);
                    if (flag1) {
                        this.unsetScoreTeamColor();
                    }
                } else {
                    boolean flag = this.setDoRenderBrightness((T)entity, partialTicks);
                    if (EmissiveTextures.isActive()) {
                        EmissiveTextures.beginRender();
                    }

                    if (this.renderModelPushMatrix) {
                        GlStateManager.pushMatrix();
                    }

                    this.renderModel((T)entity, f6, f5, f8, f2, f7, 0.0625F);
                    if (this.renderModelPushMatrix) {
                        GlStateManager.popMatrix();
                    }

                    if (EmissiveTextures.isActive()) {
                        if (EmissiveTextures.hasEmissive()) {
                            this.renderModelPushMatrix = true;
                            EmissiveTextures.beginRenderEmissive();
                            GlStateManager.pushMatrix();
                            this.renderModel((T)entity, f6, f5, f8, f2, f7, f4);
                            GlStateManager.popMatrix();
                            EmissiveTextures.endRenderEmissive();
                        }

                        EmissiveTextures.endRender();
                    }

                    if (flag) {
                        this.unsetBrightness();
                    }

                    GlStateManager.depthMask(true);
                    RendererLivingEntityDoRenderEvent doRenderEvent = new RendererLivingEntityDoRenderEvent(entity);
                    MoonClass_ah.aJ().aj().publish(doRenderEvent);
                    if (!doRenderEvent.cP() && (!(entity instanceof EntityPlayer) || !((EntityPlayer)entity).isSpectator())) {
                        this.renderLayers((T)entity, f6, f5, partialTicks, f8, f2, f7, 0.0625F);
                    }
                }

                if (CustomEntityModels.isActive()) {
                    this.renderEntity = null;
                }

                GlStateManager.disableTexture2D();
            } catch (Exception exception) {
                logger.error("Couldn't render entity", exception);
            }

            this.brightnessCacheActive = false;
            this.brightnessCacheEntity = null;
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            GlStateManager.enableLighting();
            GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
            GlStateManager.disableDepth();
            GlStateManager.popMatrix();
            if (!this.renderOutlines) {
                super.doRender((T)entity, x, y, z, entityYaw, partialTicks);
            }
        }
    }

    protected boolean setScoreTeamColor(T entityLivingBaseIn) {
        int i = 16777215;
        if (entityLivingBaseIn instanceof EntityPlayer) {
            ScorePlayerTeam scoreplayerteam = (ScorePlayerTeam)entityLivingBaseIn.getTeam();
            if (scoreplayerteam != null) {
                String s = FontRenderer.getFormatFromString(scoreplayerteam.getColorPrefix());
                if (s.length() >= 2) {
                    i = this.getFontRendererFromRenderManager().getColorCode(s.charAt(1));
                }
            }
        }

        float f1 = (i >> 16 & 0xFF) / 255.0F;
        float f2 = (i >> 8 & 0xFF) / 255.0F;
        float f = (i & 0xFF) / 255.0F;
        GlStateManager.disablePolygonOffset();
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        GlStateManager.clearColor(f1, f2, f, 1.0F);
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        return true;
    }

    protected void unsetScoreTeamColor() {
        GlStateManager.enablePolygonOffset();
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        GlStateManager.enableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
    }

    protected void renderModel(T entitylivingbaseIn, float p_77036_2_, float p_77036_3_, float p_77036_4_, float p_77036_5_, float p_77036_6_, float scaleFactor) {
        boolean flag = !entitylivingbaseIn.isSneaking();
        boolean flag1 = !flag && !entitylivingbaseIn.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
        if (flag || flag1) {
            if (!this.bindEntityTexture((T)entitylivingbaseIn)) {
                return;
            }

            if (flag1) {
                GlStateManager.pushMatrix();
                GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 0.15F);
                GlStateManager.depthMask(false);
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(770, 771);
                GlStateManager.alphaFunc(516, 0.003921569F);
            }

            RendererLivingEntityRenderModelEvent preEvent = new RendererLivingEntityRenderModelEvent(
                entitylivingbaseIn, this.mainModel, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor, true
            );
            MoonClass_ah.aJ().aj().publish(preEvent);
            if (!preEvent.cP()) {
                this.mainModel.render(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
            }

            RendererLivingEntityRenderModelEvent postEvent = new RendererLivingEntityRenderModelEvent(
                entitylivingbaseIn, this.mainModel, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor, false
            );
            MoonClass_ah.aJ().aj().publish(postEvent);
            if (flag1) {
                GlStateManager.disableBlend();
                GlStateManager.alphaFunc(516, 0.1F);
                GlStateManager.popMatrix();
                GlStateManager.depthMask(true);
            }
        }
    }

    protected boolean setDoRenderBrightness(T entityLivingBaseIn, float partialTicks) {
        return this.setBrightness((T)entityLivingBaseIn, partialTicks, true);
    }

    protected boolean setBrightness(T entitylivingbaseIn, float partialTicks, boolean combineTextures) {
        if (Minecraft.getMinecraft().getRenderManager().colorEntities()) {
            return false;
        }

        float f;
        if (entitylivingbaseIn == this.brightnessCacheEntity && partialTicks == this.brightnessCachePartialTicks) {
            f = this.brightnessCacheValue;
        } else {
            f = entitylivingbaseIn.getBrightness(partialTicks);
            if (this.brightnessCacheActive) {
                this.brightnessCacheEntity = entitylivingbaseIn;
                this.brightnessCachePartialTicks = partialTicks;
                this.brightnessCacheValue = f;
            }
        }

        int i = this.getColorMultiplier((T)entitylivingbaseIn, f, partialTicks);
        boolean flag = (i >> 24 & 0xFF) > 0;
        boolean flag1 = entitylivingbaseIn.hurtTime > 0 && !Minecraft.getMinecraft().getRenderManager().colorEntities()
            || entitylivingbaseIn.deathTime > 0 && !Minecraft.getMinecraft().getRenderManager().colorEntities();
        if (!flag && !flag1) {
            return false;
        }

        if (!flag && !combineTextures) {
            return false;
        }

        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        GlStateManager.enableLighting();
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_FRAGMENT_SHADER);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_INTERPOLATE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 7681);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, OpenGlHelper.GL_FRAGMENT_SHADER);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_ALPHA, 770);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableLighting();
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 7681);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_ALPHA, 770);
        this.brightnessBuffer.position(0);
        if (flag1) {
            this.brightnessBuffer.put(1.0F);
            this.brightnessBuffer.put(0.0F);
            this.brightnessBuffer.put(0.0F);
            this.brightnessBuffer.put(0.3F);
            if (Config.isShowGlErrors()) {
                Shaders.setEntityColor(1.0F, 0.0F, 0.0F, 0.3F);
            }
        } else {
            float f1 = (i >> 24 & 0xFF) / 255.0F;
            float f2 = (i >> 16 & 0xFF) / 255.0F;
            float f3 = (i >> 8 & 0xFF) / 255.0F;
            float f4 = (i & 0xFF) / 255.0F;
            this.brightnessBuffer.put(f2);
            this.brightnessBuffer.put(f3);
            this.brightnessBuffer.put(f4);
            this.brightnessBuffer.put(1.0F - f1);
            if (Config.isShowGlErrors()) {
                Shaders.setEntityColor(f2, f3, f4, 1.0F - f1);
            }
        }

        this.brightnessBuffer.flip();
        GL11.glTexEnv(8960, 8705, this.brightnessBuffer);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableLighting();
        GlStateManager.bindTexture(textureBrightness.getGlTextureId());
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 7681);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_ALPHA, 770);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        return true;
    }

    protected void unsetBrightness() {
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        GlStateManager.enableLighting();
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_FRAGMENT_SHADER);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_INTERPOLATE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, OpenGlHelper.GL_FRAGMENT_SHADER);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.GL_INTERPOLATE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_ALPHA, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 5890);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_ALPHA, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 5890);
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableLighting();
        GlStateManager.bindTexture(0);
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_PREVIOUS, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 5890);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_ALPHA, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 5890);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_FRAGMENT_SHADER);
        if (Config.isShowGlErrors()) {
            Shaders.setEntityColor(0.0F, 0.0F, 0.0F, 0.0F);
        }
    }

    protected void renderLivingAt(T entityLivingBaseIn, double x, double y, double z) {
        GlStateManager.translate((float)x, (float)y, (float)z);
    }

    protected void rotateCorpse(T bat, float p_77043_2_, float p_77043_3_, float partialTicks) {
        GlStateManager.rotate(180.0F - p_77043_3_, 0.0F, 1.0F, 0.0F);
        if (bat.deathTime > 0) {
            float f = (bat.deathTime + partialTicks - 1.0F) / 20.0F * 1.6F;
            f = MathHelper.sqrt_float(f);
            if (f > 1.0F) {
                f = 1.0F;
            }

            GlStateManager.rotate(f * this.getDeathMaxRotation((T)bat), 0.0F, 0.0F, 1.0F);
        } else if (dq(bat.getName()) && (!(bat instanceof EntityPlayer) || ((EntityPlayer)bat).isWearing(EnumPlayerModelParts.CAPE))) {
            GlStateManager.translate(0.0F, bat.height + 0.1F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
        }
    }

    private static boolean dq(String name) {
        if (name == null) {
            return false;
        }

        if (name.indexOf(167) >= 0) {
            name = EnumChatFormatting.getTextWithoutFormattingCodes(name);
            if (name == null) {
                return false;
            }
        }

        return name.equals("Dinnerbone") || name.equals("Grumm");
    }

    protected float getSwingProgress(T livingBase, float partialTickTime) {
        return livingBase.getSwingProgress(partialTickTime);
    }

    protected float handleRotationFloat(T livingBase, float partialTicks) {
        return livingBase.ticksExisted + partialTicks;
    }

    protected void renderLayers(T entitylivingbaseIn, float p_177093_2_, float p_177093_3_, float partialTicks, float p_177093_5_, float p_177093_6_, float p_177093_7_, float p_177093_8_) {
        Profiler profiler = Minecraft.getMinecraft().mcProfiler;
        boolean flag = MoonClass_ayx.p(entitylivingbaseIn);

        for (LayerRenderer layerrenderer : this.layerRenderers) {
            if (!flag || !MoonClass_ayx.c(layerrenderer)) {
                profiler.startSection(layerrenderer.getClass());

                try {
                    this.a(layerrenderer, (T)entitylivingbaseIn, p_177093_2_, p_177093_3_, partialTicks, p_177093_5_, p_177093_6_, p_177093_7_, p_177093_8_);
                } finally {
                    profiler.endSection();
                }
            }
        }
    }

    private void a(LayerRenderer<T> layerrenderer, T entitylivingbaseIn, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        boolean flag = this.setBrightness((T)entitylivingbaseIn, partialTicks, layerrenderer.shouldCombineTextures());
        if (EmissiveTextures.isActive()) {
            EmissiveTextures.beginRender();
        }

        if (this.renderLayersPushMatrix) {
            GlStateManager.pushMatrix();
        }

        layerrenderer.doRenderLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
        if (this.renderLayersPushMatrix) {
            GlStateManager.popMatrix();
        }

        if (EmissiveTextures.isActive()) {
            if (EmissiveTextures.hasEmissive()) {
                this.renderLayersPushMatrix = true;
                EmissiveTextures.beginRenderEmissive();
                GlStateManager.pushMatrix();
                layerrenderer.doRenderLayer(entitylivingbaseIn, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                GlStateManager.popMatrix();
                EmissiveTextures.endRenderEmissive();
            }

            EmissiveTextures.endRender();
        }

        if (flag) {
            this.unsetBrightness();
        }
    }

    protected float getDeathMaxRotation(T entityLivingBaseIn) {
        return 90.0F;
    }

    protected int getColorMultiplier(T entitylivingbaseIn, float lightBrightness, float partialTickTime) {
        return 0;
    }

    protected void preRenderCallback(T entitylivingbaseIn, float partialTickTime) {
    }

    public void renderName(T entity, double x, double y, double z) {
        if (Minecraft.getMinecraft().getRenderManager().renderNameTags()) {
            RenderRenderNameEvent event = new RenderRenderNameEvent(entity);
            MoonClass_ah.aJ().aj().publish(event);
            if (!event.cP()) {
                if (this.canRenderName((T)entity)) {
                    double d0 = entity.getDistanceSqToEntity(this.renderManager.livingPlayer);
                    float f = entity.canRenderOnFire() ? NAME_TAG_RANGE_SNEAK : NAME_TAG_RANGE;
                    if (d0 < f * f) {
                        String s = entity.ach();
                        float f1 = 0.02666667F;
                        GlStateManager.alphaFunc(516, 0.1F);
                        if (entity.canRenderOnFire()) {
                            FontRenderer fontrenderer = this.getFontRendererFromRenderManager();
                            GlStateManager.pushMatrix();
                            GlStateManager.translate((float)x, (float)y + entity.height + 0.5F - (entity.isChild() ? entity.height / 2.0F : 0.0F), (float)z);
                            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                            GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
                            GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
                            GlStateManager.scale(-0.02666667F, -0.02666667F, 0.02666667F);
                            GlStateManager.translate(0.0F, 9.374999F, 0.0F);
                            GlStateManager.disablePolygonOffset();
                            GlStateManager.depthMask(false);
                            GlStateManager.enableBlend();
                            GlStateManager.disableLighting();
                            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                            int i = fontrenderer.getStringWidth(s) / 2;
                            Tessellator tessellator = Tessellator.getInstance();
                            WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                            worldrenderer.begin(7, DefaultVertexFormats.aqE);
                            worldrenderer.pos(-i - 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                            worldrenderer.pos(-i - 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                            worldrenderer.pos(i + 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                            worldrenderer.pos(i + 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                            tessellator.draw();
                            GlStateManager.enableLighting();
                            GlStateManager.depthMask(true);
                            fontrenderer.b(s, -i, 0.0F, 553648127);
                            GlStateManager.enablePolygonOffset();
                            GlStateManager.disableBlend();
                            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
                            GlStateManager.popMatrix();
                        } else {
                            this.renderOffsetLivingLabel((T)entity, x, y - (entity.isChild() ? entity.height / 2.0F : 0.0), z, s, 0.02666667F, d0);
                        }
                    }
                }
            }
        }
    }

    protected boolean canRenderName(T entity) {
        EntityPlayerSP entityplayersp = Minecraft.getMinecraft().thePlayer;
        if (entity instanceof EntityPlayer && entity != entityplayersp) {
            Team team = entity.getTeam();
            Team team1 = entityplayersp.getTeam();
            if (team != null) {
                Team.EnumVisible team$enumvisible = team.getNameTagVisibility();
                switch (team$enumvisible) {
                    case NEVER:
                        return false;
                    case HIDE_FOR_OTHER_TEAMS:
                        return team1 == null || team.isSameTeam(team1);
                    case HIDE_FOR_OWN_TEAM:
                        return team1 == null || !team.isSameTeam(team1);
                    default:
                        return true;
                }
            }
        }

        return Minecraft.isFancyGraphicsEnabled() && entity != this.renderManager.livingPlayer && !entity.isInvisibleToPlayer(entityplayersp) && entity.riddenByEntity == null;
    }

    public void setRenderOutlines(boolean renderOutlinesIn) {
        this.renderOutlines = renderOutlinesIn;
    }

    public List<LayerRenderer<T>> getLayerRenderers() {
        return this.layerRenderers;
    }

    static {
        int[] aint = textureBrightness.getTextureData();

        for (int i = 0; i < 256; i++) {
            aint[i] = -1;
        }

        textureBrightness.updateDynamicTexture();
    }
}
