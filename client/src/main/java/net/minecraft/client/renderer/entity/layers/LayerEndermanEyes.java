package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.shaders.Shaders;

public class LayerEndermanEyes implements LayerRenderer<EntityEnderman> {
    private static final ResourceLocation RES_ENDERMAN_EYES = new ResourceLocation("textures/entity/enderman/enderman_eyes.png");
    private final RenderEnderman endermanRenderer;

    public LayerEndermanEyes(RenderEnderman endermanRendererIn) {
        this.endermanRenderer = endermanRendererIn;
    }

    public void doRenderLayer(EntityEnderman entitylivingbaseIn, float p_177141_2_, float p_177141_3_, float partialTicks, float p_177141_5_, float p_177141_6_, float p_177141_7_, float scale) {
        if (!Minecraft.getMinecraft().getRenderManager().colorEntities()) {
            this.endermanRenderer.bindTexture(RES_ENDERMAN_EYES);
            GlStateManager.enableBlend();
            GlStateManager.disableAlpha();
            GlStateManager.blendFunc(1, 1);
            GlStateManager.disablePolygonOffset();
            GlStateManager.depthMask(!entitylivingbaseIn.isSneaking());
            char k = '\uf0f0';
            int i = k % 65536;
            int j = k / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.defaultTexUnit, i, j);
            GlStateManager.enablePolygonOffset();
            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
            if (Config.isShowGlErrors()) {
                Shaders.beginSpiderEyes();
            }

            Config.getRenderGlobal().renderOverlayEyes = true;
            this.endermanRenderer.getMainModel().render(entitylivingbaseIn, p_177141_2_, p_177141_3_, p_177141_5_, p_177141_6_, p_177141_7_, scale);
            Config.getRenderGlobal().renderOverlayEyes = false;
            if (Config.isShowGlErrors()) {
                Shaders.endSpiderEyes();
            }

            this.endermanRenderer.setLightmap(entitylivingbaseIn, partialTicks);
            GlStateManager.depthMask(true);
            GlStateManager.disableBlend();
            GlStateManager.enableAlpha();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}
