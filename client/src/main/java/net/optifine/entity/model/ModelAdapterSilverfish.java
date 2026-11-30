package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSilverfish;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.src.Config;

public class ModelAdapterSilverfish extends ModelAdapter {
    public ModelAdapterSilverfish() {
        super(EntitySilverfish.class, "silverfish", 0.3F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSilverfish();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (!(var1 instanceof ModelSilverfish var3)) {
            return null;
        } else {
            String var4 = "body";
            if (var2.startsWith(var4)) {
                ModelRenderer[] var9 = var3.silverfishBodyParts;
                if (var9 == null) {
                    return null;
                }

                String var10 = var2.substring(var4.length());
                int var11 = Config.parseInt(var10, -1);
                var11--;
                return var11 >= 0 && var11 < var9.length ? var9[var11] : null;
            } else {
                String var5 = "wing";
                if (var2.startsWith(var5)) {
                    ModelRenderer[] var6 = var3.silverfishWings;
                    if (var6 == null) {
                        return null;
                    }

                    String var7 = var2.substring(var5.length());
                    int var8 = Config.parseInt(var7, -1);
                    var8--;
                    return var8 >= 0 && var8 < var6.length ? var6[var8] : null;
                } else {
                    return null;
                }
            }
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"body1", "body2", "body3", "body4", "body5", "body6", "body7", "wing1", "wing2", "wing3"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderSilverfish var4 = new RenderSilverfish(var3);
        var4.mainModel = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
