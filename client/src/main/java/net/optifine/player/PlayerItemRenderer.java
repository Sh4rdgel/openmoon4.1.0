package net.optifine.player;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class PlayerItemRenderer {
    private int attachTo = 0;
    private ModelRenderer modelRenderer = null;

    public PlayerItemRenderer(int var1, ModelRenderer var2) {
        this.attachTo = var1;
        this.modelRenderer = var2;
    }

    public ModelRenderer getModelRenderer() {
        return this.modelRenderer;
    }

    public void render(ModelBiped var1, float scale) {
        ModelRenderer var3 = PlayerItemModel.getAttachModel(var1, this.attachTo);
        if (var3 != null) {
            var3.postRender(scale);
        }

        this.modelRenderer.render(scale);
    }
}
