package com.moon.client.mc;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class Material_akg extends Material {
    public Material_akg(MapColor color) {
        super(color);
        this.setReplaceable();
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
