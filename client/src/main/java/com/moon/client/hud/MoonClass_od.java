package com.moon.client.hud;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;

@RequiredArgsConstructor
public abstract class MoonClass_od {
    protected static final Minecraft yh = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    private final ESPModule yi;
    @Accessors(fluent = true)
    @Setter
    @Getter
    protected MoonClass_qg yj;
    @Accessors(fluent = true)
    @Setter
    @Getter
    protected MoonClass_qg yk;
    @Accessors(fluent = true)
    @Setter
    @Getter
    protected MoonClass_qg yl;
    @Accessors(fluent = true)
    @Setter
    @Getter
    protected MoonClass_qg ym;
    @Accessors(fluent = true)
    @Setter
    @Getter
    protected float yn = 0.5F;

    public abstract void o(Entity entity);

    public abstract boolean p(Entity entity);
}
