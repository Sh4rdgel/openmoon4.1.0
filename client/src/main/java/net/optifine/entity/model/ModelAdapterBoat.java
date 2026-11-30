package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBoat;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityBoat;

public class ModelAdapterBoat extends ModelAdapter {
    public ModelAdapterBoat() {
        super(EntityBoat.class, "boat", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBoat();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelBoat var3) {
            return var2.equals("bottom")
                ? var3.boatSides[0]
                : (
                    var2.equals("back")
                        ? var3.boatSides[1]
                        : (
                            var2.equals("front")
                                ? var3.boatSides[2]
                                : (var2.equals("right") ? var3.boatSides[3] : (var2.equals("left") ? var3.boatSides[4] : null))
                        )
                );
        } else {
            return null;
        }
    }

    @Override
    public String[] getModelRendererNames() {
        return new String[]{"bottom", "back", "front", "right", "left"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderBoat var4 = new RenderBoat(var3);
        var4.modelBoat = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
