package com.moon.client.mc;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class Material_ake extends Material {
    public Material_ake(MapColor color) {
        super(color);
        this.setAdventureModeExempt();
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
