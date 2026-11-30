package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderMite;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderEndermite;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.src.Config;

public class ModelAdapterEndermite extends ModelAdapter {
    public ModelAdapterEndermite() {
        super(EntityEndermite.class, "endermite", 0.3F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelEnderMite();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (!(var1 instanceof ModelEnderMite var3)) {
            return null;
        } else {
            String var4 = "body";
            if (var2.startsWith(var4)) {
                ModelRenderer[] var5 = var3.field_178713_d;
                if (var5 == null) {
                    return null;
                }

                String var6 = var2.substring(var4.length());
                int var7 = Config.parseInt(var6, -1);
                var7--;
                return var7 >= 0 && var7 < var5.length ? var5[var7] : null;
            } else {
                return null;
            }
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"body1", "body2", "body3", "body4"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderEndermite var4 = new RenderEndermite(var3);
        var4.mainModel = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
