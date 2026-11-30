package net.optifine.config;

import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;

public class ItemLocator implements IObjectLocator {
    @Override
    public Object getObject(ResourceLocation name) {
        return Item.getByNameOrId(name.toString());
    }
}
