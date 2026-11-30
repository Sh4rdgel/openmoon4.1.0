package com.moon.client.module;

import java.util.Comparator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class MoonClass_hsImpl_hv implements MoonClass_hs {
    @Override
    public Comparator<Entity> gq() {
        return Comparator.comparingDouble(entity -> ((EntityLivingBase)entity).getHealth());
    }
}
