package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBat;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityBat;

public class ModelAdapterBat extends ModelAdapter {
    public ModelAdapterBat() {
        super(EntityBat.class, "bat", 0.25F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBat();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelBat var3) {
            return var2.equals("head")
                ? var3.batHead
                : (
                    var2.equals("body")
                        ? var3.batBody
                        : (
                            var2.equals("right_wing")
                                ? var3.batRightWing
                                : (
                                    var2.equals("left_wing")
                                        ? var3.batLeftWing
                                        : (
                                            var2.equals("outer_right_wing")
                                                ? var3.batOuterRightWing
                                                : (var2.equals("outer_left_wing") ? var3.batOuterLeftWing : null)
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
        return new String[]{"head", "body", "right_wing", "left_wing", "outer_right_wing", "outer_left_wing"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderBat var4 = new RenderBat(var3);
        var4.mainModel = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
