package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.boss.EntityDragon;

public class ModelAdapterDragon extends ModelAdapter {
    public ModelAdapterDragon() {
        super(EntityDragon.class, "dragon", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelDragon(0.0F);
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelDragon var3) {
            return var2.equals("head")
                ? var3.head
                : (
                    var2.equals("spine")
                        ? var3.spine
                        : (
                            var2.equals("jaw")
                                ? var3.jaw
                                : (
                                    var2.equals("body")
                                        ? var3.body
                                        : (
                                            var2.equals("rear_leg")
                                                ? var3.rearLeg
                                                : (
                                                    var2.equals("front_leg")
                                                        ? var3.frontLeg
                                                        : (
                                                            var2.equals("rear_leg_tip")
                                                                ? var3.rearLegTip
                                                                : (
                                                                    var2.equals("front_leg_tip")
                                                                        ? var3.frontLegTip
                                                                        : (
                                                                            var2.equals("rear_foot")
                                                                                ? var3.rearFoot
                                                                                : (
                                                                                    var2.equals("front_foot")
                                                                                        ? var3.frontFoot
                                                                                        : (
                                                                                            var2.equals("wing")
                                                                                                ? var3.wing
                                                                                                : (var2.equals("wing_tip") ? var3.wingTip : null)
                                                                                        )
                                                                                )
                                                                        )
                                                                )
                                                        )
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
        return new String[]{
            "head", "spine", "jaw", "body", "rear_leg", "front_leg", "rear_leg_tip", "front_leg_tip", "rear_foot", "front_foot", "wing", "wing_tip"
        };
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderDragon var4 = new RenderDragon(var3);
        var4.mainModel = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
