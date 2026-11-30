package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelWitch;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderWitch;
import net.minecraft.entity.monster.EntityWitch;

public class ModelAdapterWitch extends ModelAdapter {
    public ModelAdapterWitch() {
        super(EntityWitch.class, "witch", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelWitch(0.0F);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelWitch var3) {
            return var2.equals("mole")
                ? var3.field_82901_h
                : (
                    var2.equals("hat")
                        ? var3.witchHat
                        : (
                            var2.equals("head")
                                ? var3.villagerHead
                                : (
                                    var2.equals("body")
                                        ? var3.villagerBody
                                        : (
                                            var2.equals("arms")
                                                ? var3.villagerArms
                                                : (
                                                    var2.equals("left_leg")
                                                        ? var3.leftVillagerLeg
                                                        : (var2.equals("right_leg") ? var3.rightVillagerLeg : (var2.equals("nose") ? var3.villagerNose : null))
                                                )
                                        )
                                )
                        )
                );
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"mole", "head", "body", "arms", "right_leg", "left_leg", "nose"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderWitch var4 = new RenderWitch(var3);
        var4.mainModel = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
