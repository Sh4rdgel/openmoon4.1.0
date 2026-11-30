package net.optifine.player;

import java.util.Map;
import java.util.Set;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.src.Config;

public class PlayerItemsLayer implements LayerRenderer {
    private RenderPlayer renderPlayer = null;

    public PlayerItemsLayer(RenderPlayer var1) {
        this.renderPlayer = var1;
    }

    @Override
    public void doRenderLayer(EntityLivingBase entitylivingbaseIn, float var2, float var3, float partialTicks, float var5, float var6, float var7, float scale) {
        this.renderEquippedItems(entitylivingbaseIn, scale, partialTicks);
    }

    protected void renderEquippedItems(EntityLivingBase var1, float var2, float var3) {
        if (Config.isRandomEntities() && var1 instanceof AbstractClientPlayer var4) {
            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableTexture2D();
            GlStateManager.disableDepth();
            ModelPlayer var5 = this.renderPlayer.getMainModel();
            PlayerConfigurations.renderPlayerItems(var5, var4, var2, var3);
            GlStateManager.enableDepth();
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    public static void register(Map var0) {
        Set var1 = var0.keySet();
        boolean var2 = false;

        for (Object var4 : var1) {
            if (var0.get(var4) instanceof RenderPlayer var6) {
                var6.addLayer(new PlayerItemsLayer(var6));
                var2 = true;
            }
        }

        if (!var2) {
            Config.error("PlayerItemsLayer not registered");
        }
    }
}
