package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.optifine.entity.model.CustomModelRenderer;
import net.optifine.entity.model.ModelAdapter;
import net.optifine.expr.IExpression;

public class ModelResolver implements IModelResolver {
    private final ModelAdapter modelAdapter;
    private final ModelBase model;
    private final CustomModelRenderer[] customModelRenderers;
    private ModelRenderer thisModelRenderer;
    private ModelRenderer partModelRenderer;
    private final IRenderResolver renderResolver;

    public ModelResolver(ModelAdapter var1, ModelBase var2, CustomModelRenderer[] var3) {
        this.modelAdapter = var1;
        this.model = var2;
        this.customModelRenderers = var3;
        Class var4 = var1.getEntityClass();
        if (TileEntity.class.isAssignableFrom(var4)) {
            this.renderResolver = new RenderResolverTileEntity();
        } else {
            this.renderResolver = new RenderResolverEntity();
        }
    }

    @Override
    public IExpression getExpression(String var1) {
        ModelVariableFloat var2 = this.getModelVariable(var1);
        return var2 != null ? var2 : this.renderResolver.getParameter(var1);
    }

    @Override
    public ModelRenderer getModelRenderer(String var1) {
        if (var1 == null) {
            return null;
        }

        if (var1.contains(":")) {
            String[] var9 = Config.tokenize(var1, ":");
            ModelRenderer var10 = this.getModelRenderer(var9[0]);

            for (int var11 = 1; var11 < var9.length; var11++) {
                String var12 = var9[var11];
                ModelRenderer var13 = var10.getChildDeep(var12);
                if (var13 == null) {
                    return null;
                }

                var10 = var13;
            }

            return var10;
        } else {
            if (this.thisModelRenderer != null && var1.equals("this")) {
                return this.thisModelRenderer;
            }

            if (this.partModelRenderer != null && var1.equals("part")) {
                return this.partModelRenderer;
            }

            ModelRenderer var2 = this.modelAdapter.getModelRenderer(this.model, var1);
            if (var2 != null) {
                return var2;
            }

            for (CustomModelRenderer var6 : this.customModelRenderers) {
                ModelRenderer var7 = var6.getModelRenderer();
                if (var1.equals(var7.getId())) {
                    return var7;
                }

                ModelRenderer var8 = var7.getChildDeep(var1);
                if (var8 != null) {
                    return var8;
                }
            }

            return null;
        }
    }

    @Override
    public ModelVariableFloat getModelVariable(String var1) {
        String[] var2 = Config.tokenize(var1, ".");
        if (var2.length != 2) {
            return null;
        }

        String var3 = var2[0];
        String var4 = var2[1];
        ModelRenderer var5 = this.getModelRenderer(var3);
        if (var5 == null) {
            return null;
        }

        ModelVariableType var6 = ModelVariableType.parse(var4);
        return var6 == null ? null : new ModelVariableFloat(var1, var5, var6);
    }

    public void setPartModelRenderer(ModelRenderer var1) {
        this.partModelRenderer = var1;
    }

    public void setThisModelRenderer(ModelRenderer var1) {
        this.thisModelRenderer = var1;
    }
}
