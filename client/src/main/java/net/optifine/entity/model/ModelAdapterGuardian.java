package net.optifine.entity.model;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelGuardian;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderGuardian;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.src.Config;

public class ModelAdapterGuardian extends ModelAdapter {
    public ModelAdapterGuardian() {
        super(EntityGuardian.class, "guardian", 0.5F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelGuardian();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (!(var1 instanceof ModelGuardian var3)) {
            return null;
        } else {
            if (var2.equals("body")) {
                return var3.guardianBody;
            }

            if (var2.equals("eye")) {
                return var3.guardianEye;
            }

            String var4 = "spine";
            if (var2.startsWith(var4)) {
                ModelRenderer[] var9 = var3.guardianSpines;
                if (var9 == null) {
                    return null;
                }

                String var10 = var2.substring(var4.length());
                int var11 = Config.parseInt(var10, -1);
                var11--;
                return var11 >= 0 && var11 < var9.length ? var9[var11] : null;
            } else {
                String var5 = "tail";
                if (var2.startsWith(var5)) {
                    ModelRenderer[] var6 = var3.guardianTail;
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
        return new String[]{
            "body",
            "eye",
            "spine1",
            "spine2",
            "spine3",
            "spine4",
            "spine5",
            "spine6",
            "spine7",
            "spine8",
            "spine9",
            "spine10",
            "spine11",
            "spine12",
            "tail1",
            "tail2",
            "tail3"
        };
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        RenderManager var3 = Minecraft.getMinecraft().getRenderManager();
        RenderGuardian var4 = new RenderGuardian(var3);
        var4.mainModel = var1;
        var4.shadowSize = var2;
        return var4;
    }
}
