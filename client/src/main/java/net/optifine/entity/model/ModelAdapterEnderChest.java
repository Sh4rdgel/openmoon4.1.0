package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnderChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnderChest;

public class ModelAdapterEnderChest extends ModelAdapter {
    public ModelAdapterEnderChest() {
        super(TileEntityEnderChest.class, "ender_chest", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelChest();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelChest var3) {
            return var2.equals("lid") ? var3.chestLid : (var2.equals("base") ? var3.chestBelow : (var2.equals("knob") ? var3.chestKnob : null));
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"lid", "base", "knob"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntityEnderChest.class);
        if (!(var4 instanceof TileEntityEnderChestRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntityEnderChestRenderer();
            var4.setRendererDispatcher(var3);
        }

        ((TileEntityEnderChestRenderer)var4).field_147521_c = (ModelChest)var1;
        return var4;
    }
}
