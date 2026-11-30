package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderArrow extends Render<EntityArrow> {
    private static final ResourceLocation arrowTextures = new ResourceLocation("textures/entity/arrow.png");
    private static int anK;

    public RenderArrow(RenderManager renderManagerIn) {
        super(renderManagerIn);
    }

    public void doRender(EntityArrow entity, double x, double y, double z, float entityYaw, float partialTicks) {
        this.bindEntityTexture(entity);
        GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)x, (float)y, (float)z);
        GlStateManager.rotate(entity.prevRotationYaw + (entity.rotationYaw - entity.prevRotationYaw) * partialTicks - 90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(entity.prevRotationPitch + (entity.rotationPitch - entity.prevRotationPitch) * partialTicks, 0.0F, 0.0F, 1.0F);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        byte textureRow = 0;
        float f = 0.0F;
        float f1 = 0.5F;
        float f2 = textureRow * 10 / 32.0F;
        float f3 = (5 + textureRow * 10) / 32.0F;
        float f4 = 0.0F;
        float f5 = 0.15625F;
        float f6 = (5 + textureRow * 10) / 32.0F;
        float f7 = (10 + textureRow * 10) / 32.0F;
        float f8 = 0.05625F;
        GlStateManager.enableTexture2D();
        float f9 = entity.arrowShake - partialTicks;
        if (f9 > 0.0F) {
            float f10 = -MathHelper.sin(f9 * 3.0F) * f9;
            GlStateManager.rotate(f10, 0.0F, 0.0F, 1.0F);
        }

        GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.scale(f8, f8, f8);
        GlStateManager.translate(-4.0F, 0.0F, 0.0F);
        if (Config.isShowGlErrors()) {
            a(tessellator, worldrenderer, f, f1, f2, f3, f4, f5, f6, f7, f8);
        } else {
            if (anK == 0) {
                anK = GLAllocation.generateDisplayLists(1);
                GL11.glNewList(anK, 4864);
                a(tessellator, worldrenderer, f, f1, f2, f3, f4, f5, f6, f7, f8);
                GL11.glEndList();
            }

            GlStateManager.callList(anK);
        }

        GlStateManager.disableTexture2D();
        GlStateManager.popMatrix();
        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    private static void a(
        Tessellator tessellator, WorldRenderer worldRenderer, float shaftMinU, float shaftMaxU, float shaftMinV, float shaftMaxV, float tailMinU, float tailMaxU, float tailMinV, float tailMaxV, float normalScale
    ) {
        GL11.glNormal3f(normalScale, 0.0F, 0.0F);
        worldRenderer.begin(7, DefaultVertexFormats.aqF);
        worldRenderer.pos(-7.0, -2.0, -2.0).tex(tailMinU, tailMinV).endVertex();
        worldRenderer.pos(-7.0, -2.0, 2.0).tex(tailMaxU, tailMinV).endVertex();
        worldRenderer.pos(-7.0, 2.0, 2.0).tex(tailMaxU, tailMaxV).endVertex();
        worldRenderer.pos(-7.0, 2.0, -2.0).tex(tailMinU, tailMaxV).endVertex();
        tessellator.draw();
        GL11.glNormal3f(-normalScale, 0.0F, 0.0F);
        worldRenderer.begin(7, DefaultVertexFormats.aqF);
        worldRenderer.pos(-7.0, 2.0, -2.0).tex(tailMinU, tailMinV).endVertex();
        worldRenderer.pos(-7.0, 2.0, 2.0).tex(tailMaxU, tailMinV).endVertex();
        worldRenderer.pos(-7.0, -2.0, 2.0).tex(tailMaxU, tailMaxV).endVertex();
        worldRenderer.pos(-7.0, -2.0, -2.0).tex(tailMinU, tailMaxV).endVertex();
        tessellator.draw();

        for (int finIndex = 0; finIndex < 4; finIndex++) {
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glNormal3f(0.0F, 0.0F, normalScale);
            worldRenderer.begin(7, DefaultVertexFormats.aqF);
            worldRenderer.pos(-8.0, -2.0, 0.0).tex(shaftMinU, shaftMinV).endVertex();
            worldRenderer.pos(8.0, -2.0, 0.0).tex(shaftMaxU, shaftMinV).endVertex();
            worldRenderer.pos(8.0, 2.0, 0.0).tex(shaftMaxU, shaftMaxV).endVertex();
            worldRenderer.pos(-8.0, 2.0, 0.0).tex(shaftMinU, shaftMaxV).endVertex();
            tessellator.draw();
        }
    }

    public ResourceLocation getEntityTexture(EntityArrow entity) {
        return arrowTextures;
    }
}
