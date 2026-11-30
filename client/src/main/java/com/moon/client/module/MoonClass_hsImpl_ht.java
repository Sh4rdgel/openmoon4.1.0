package com.moon.client.module;

import java.util.Comparator;
import net.minecraft.entity.Entity;

public class MoonClass_hsImpl_ht implements MoonClass_hs {
    @Override
    public Comparator<Entity> gq() {
        return Comparator.comparingDouble(entity -> gR.thePlayer.getDistanceToEntity(entity));
    }
}
