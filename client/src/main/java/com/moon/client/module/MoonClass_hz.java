package com.moon.client.module;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.combat.KillAuraModule;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;

@RequiredArgsConstructor
public abstract class MoonClass_hz {
    protected static final Minecraft gV = Minecraft.getMinecraft();
    protected final KillAuraModule gW;

    public void dW() {
    }

    public void disable() {
    }

    public abstract EntityLivingBase b(List<EntityLivingBase> targets);
}
