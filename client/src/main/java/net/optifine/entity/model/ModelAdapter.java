package net.optifine.entity.model;

import java.util.ArrayList;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public abstract class ModelAdapter {
    private final Class entityClass;
    private final String name;
    private final float shadowSize;
    private String[] aliases;

    public ModelAdapter(Class var1, String var2, float var3) {
        this.entityClass = var1;
        this.name = var2;
        this.shadowSize = var3;
    }

    public ModelAdapter(Class var1, String var2, float var3, String[] var4) {
        this.entityClass = var1;
        this.name = var2;
        this.shadowSize = var3;
        this.aliases = var4;
    }

    public Class getEntityClass() {
        return this.entityClass;
    }

    public String getName() {
        return this.name;
    }

    public String[] getAliases() {
        return this.aliases;
    }

    public float getShadowSize() {
        return this.shadowSize;
    }

    public abstract ModelBase makeModel();

    public abstract ModelRenderer getModelRenderer(ModelBase var1, String var2);

    public abstract String[] getModelRendererNames();

    public abstract IEntityRenderer makeEntityRender(ModelBase var1, float var2);

    public ModelRenderer[] getModelRenderers(ModelBase var1) {
        String[] var2 = this.getModelRendererNames();
        ArrayList var3 = new ArrayList();

        for (String var7 : var2) {
            ModelRenderer var8 = this.getModelRenderer(var1, var7);
            if (var8 != null) {
                var3.add(var8);
            }
        }

        return (ModelRenderer[])var3.toArray(new ModelRenderer[0]);
    }
}
