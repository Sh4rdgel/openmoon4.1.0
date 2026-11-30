package com.moon.client.mc;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;

public class Material_akd extends Material {
    public Material_akd(MapColor color) {
        super(color);
        this.setReplaceable();
        this.setNoPushMobility();
    }

    @Override
    public boolean blocksMovement() {
        return true;
    }

    @Override
    public boolean isToolNotRequired() {
        return false;
    }

    @Override
    public boolean getCanBurn() {
        return false;
    }
}
