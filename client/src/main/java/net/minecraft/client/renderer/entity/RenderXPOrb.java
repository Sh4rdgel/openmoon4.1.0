package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomColors;

public class RenderXPOrb extends Render<EntityXPOrb> {
    private static final ResourceLocation experienceOrbTextures = new ResourceLocation("textures/entity/experience_orb.png");

    public RenderXPOrb(RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.shadowSize = 0.15F;
        this.shadowOpaque = 0.75F;
    }

    public void doRender(EntityXPOrb entity, double x, double y, double z, float entityYaw, float partialTicks) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)x, (float)y, (float)z);
        this.bindEntityTexture(entity);
        int i = entity.getTextureByXP();
        float f = i % 4 * 16 / 64.0F;
        float f1 = (i % 4 * 16 + 16) / 64.0F;
        float f2 = i / 4 * 16 / 64.0F;
        float f3 = (i / 4 * 16 + 16) / 64.0F;
        float f4 = 1.0F;
        float f5 = 0.5F;
        float f6 = 0.25F;
        int j = entity.getBrightnessForRender(partialTicks);
        int k = j % 65536;
        int l = j / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.defaultTexUnit, k, l);
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        float f8 = 255.0F;
        float f9 = (entity.xpColor + partialTicks) / 2.0F;
        if (Config.isAnimatedTerrain()) {
            f9 = CustomColors.getXpOrbTimer(f9);
        }

        l = (int)((MathHelper.sin(f9 + 0.0F) + 1.0F) * 0.5F * 255.0F);
        short k1 = 255;
        int j1 = (int)((MathHelper.sin(f9 + (float) (Math.PI * 4.0 / 3.0)) + 1.0F) * 0.1F * 255.0F);
        GlStateManager.rotate(180.0F - this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
        float f7 = 0.3F;
        GlStateManager.scale(0.3F, 0.3F, 0.3F);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        worldrenderer.begin(7, DefaultVertexFormats.aqK);
        int red = l;
        int i1 = 255;
        int blue = j1;
        if (Config.isAnimatedTerrain()) {
            int customColor = CustomColors.getXpOrbColor(f9);
            if (customColor >= 0) {
                red = customColor >> 16 & 0xFF;
                i1 = customColor >> 8 & 0xFF;
                blue = customColor & 0xFF;
            }
        }

        worldrenderer.pos(0.0F - f5, 0.0F - f6, 0.0).tex(f, f3).color(red, i1, blue, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(f4 - f5, 0.0F - f6, 0.0).tex(f1, f3).color(red, i1, blue, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(f4 - f5, 1.0F - f6, 0.0).tex(f1, f2).color(red, i1, blue, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
        worldrenderer.pos(0.0F - f5, 1.0F - f6, 0.0).tex(f, f2).color(red, i1, blue, 128).normal(0.0F, 1.0F, 0.0F).endVertex();
        tessellator.draw();
        GlStateManager.disableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.popMatrix();
        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    public ResourceLocation getEntityTexture(EntityXPOrb entity) {
        return experienceOrbTextures;
    }
}
