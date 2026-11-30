package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntitySign;

public class ModelAdapterSign extends ModelAdapter {
    public ModelAdapterSign() {
        super(TileEntitySign.class, "sign", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelSign();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelSign var3) {
            return var2.equals("board") ? var3.signBoard : (var2.equals("stick") ? var3.signStick : null);
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"board", "stick"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntitySign.class);
        if (!(var4 instanceof TileEntitySignRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntitySignRenderer();
            var4.setRendererDispatcher(var3);
        }

        ((TileEntitySignRenderer)var4).model = (ModelSign)var1;
        return var4;
    }
}
