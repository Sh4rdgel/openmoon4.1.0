package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelHumanoidHead;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntitySkull;

public class ModelAdapterHeadHumanoid extends ModelAdapter {
    public ModelAdapterHeadHumanoid() {
        super(TileEntitySkull.class, "head_humanoid", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelHumanoidHead();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelHumanoidHead var3) {
            return var2.equals("head") ? var3.skeletonHead : (var2.equals("head2") ? var3.head : null);
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"head"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntitySkull.class);
        if (!(var4 instanceof TileEntitySkullRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntitySkullRenderer();
            var4.setRendererDispatcher(var3);
        }

        ((TileEntitySkullRenderer)var4).humanoidHead = (ModelSkeletonHead)var1;
        return var4;
    }
}
