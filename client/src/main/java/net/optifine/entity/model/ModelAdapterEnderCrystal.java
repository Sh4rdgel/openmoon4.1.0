package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.src.Config;

public class ModelAdapterEnderCrystal extends ModelAdapter {
    public ModelAdapterEnderCrystal() {
        this("end_crystal");
    }

    protected ModelAdapterEnderCrystal(String var1) {
        super(EntityEnderCrystal.class, var1, 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelEnderCrystal(0.0F, true);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelEnderCrystal var3) {
            return var2.equals("cube") ? var3.cube : (var2.equals("glass") ? var3.glass : (var2.equals("base") ? var3.base : null));
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"cube", "glass", "base"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        Render var4 = var3.getEntityRenderMap().get(EntityEnderCrystal.class);
        if (var4 instanceof RenderEnderCrystal var5) {
            var5.modelEnderCrystal = var1;
            var5.shadowSize = var2;
            return var5;
        } else {
            Config.error("Not an instance of RenderEnderCrystal: " + var4);
            return null;
        }
    }
}
