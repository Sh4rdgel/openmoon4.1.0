package net.minecraft.potion;

import net.minecraft.util.ResourceLocation;

public class PotionHealth extends Potion {
    public PotionHealth(int potionID, ResourceLocation location, boolean badEffect, int potionColor) {
        super(potionID, location, badEffect, potionColor);
    }

    @Override
    public boolean isUsable() {
        return true;
    }

    @Override
    public boolean isReady(int p_76397_1_, int p_76397_2_) {
        return p_76397_1_ >= 1;
    }
}
