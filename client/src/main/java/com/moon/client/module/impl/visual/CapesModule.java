package com.moon.client.module.impl.visual;

import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import net.minecraft.entity.player.EntityPlayer;

public class CapesModule extends Module {
    public CapesModule(String name, String label, String description, CombatEnum_gk category) {
        super(name, label, description, category);
    }

    public boolean g(EntityPlayer player) {
        return player == eb.thePlayer;
    }
}
