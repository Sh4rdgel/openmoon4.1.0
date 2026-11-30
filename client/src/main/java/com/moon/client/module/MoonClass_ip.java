package com.moon.client.module;
import lombok.Getter;

import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.Nullable;

public class MoonClass_ip {
    @Getter
    @Nullable
    private EntityPlayer iu;

    public void f(EntityPlayer player) {
        this.iu = player;
    }

    public void clear() {
        this.iu = null;
    }
}
