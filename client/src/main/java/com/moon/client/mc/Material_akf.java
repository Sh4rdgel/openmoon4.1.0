package com.moon.client.mc;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class Material_akf extends Material {
    public Material_akf(MapColor color) {
        super(color);
    }

    @Override
    public boolean getCanBurn() {
        return false;
    }

    @Override
    public boolean isReplaceable() {
        return false;
    }

    @Override
    public boolean isToolNotRequired() {
        return false;
    }
}
