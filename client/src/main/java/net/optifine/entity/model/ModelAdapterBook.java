package net.optifine.entity.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBook;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnchantmentTableRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityEnchantmentTable;

public class ModelAdapterBook extends ModelAdapter {
    public ModelAdapterBook() {
        super(TileEntityEnchantmentTable.class, "book", 0.0F);
    }

    @Override
    public ModelBase makeModel() {
        return new ModelBook();
    }

    @Override
    public ModelRenderer getModelRenderer(ModelBase var1, String var2) {
        if (var1 instanceof ModelBook var3) {
            return var2.equals("cover_right")
                ? var3.coverRight
                : (
                    var2.equals("cover_left")
                        ? var3.coverLeft
                        : (
                            var2.equals("pages_right")
                                ? var3.pagesRight
                                : (
                                    var2.equals("pages_left")
                                        ? var3.pagesLeft
                                        : (
                                            var2.equals("flipping_page_right")
                                                ? var3.flippingPageRight
                                                : (
                                                    var2.equals("flipping_page_left")
                                                        ? var3.flippingPageLeft
                                                        : (var2.equals("book_spine") ? var3.bookSpine : null)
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
        return new String[]{"cover_right", "cover_left", "pages_right", "pages_left", "flipping_page_right", "flipping_page_left", "book_spine"};
    }

    @Override
    public IEntityRenderer makeEntityRender(ModelBase var1, float var2) {
        TileEntityRendererDispatcher var3 = TileEntityRendererDispatcher.instance;
        TileEntitySpecialRenderer var4 = var3.getSpecialRendererByClass(TileEntityEnchantmentTable.class);
        if (!(var4 instanceof TileEntityEnchantmentTableRenderer)) {
            return null;
        }

        if (var4.getEntityClass() == null) {
            var4 = new TileEntityEnchantmentTableRenderer();
            var4.setRendererDispatcher(var3);
        }

        ((TileEntityEnchantmentTableRenderer)var4).field_147541_c = (ModelBook)var1;
        return var4;
    }
}
