package com.moon.client.hud;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.setting.MoonClass_yk_yz;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;

@RequiredArgsConstructor
public abstract class MoonClass_nt {
    protected static final Minecraft wZ = Minecraft.getMinecraft();
    @Getter
    private final ESPModule xa;

    public abstract void render();

    public abstract void oC();

    public abstract void pV();

    public abstract boolean pW();

    public boolean j(Entity entity) {
        MoonClass_yk_yz targets = this.getXa().getQK();
        this.xa.eo();
        if (entity == wZ.thePlayer) {
            return targets.b(ESPModule.PlayerType.SELF) && wZ.gameSettings.thirdPersonView != 0;
        }

        if (entity.projected() == null) {
            return false;
        }

        if (entity.getMaxFallHeight() == -84 || entity.getMaxFallHeight() == -42) {
            return false;
        }

        if (entity.isSneaking() && !targets.b(ESPModule.PlayerType.INVISIBLE)) {
            return false;
        }

        if (entity instanceof EntityMob && targets.b(ESPModule.PlayerType.MOB)) {
            return true;
        }

        if ((entity instanceof EntityAnimal || entity instanceof EntityVillager || entity instanceof EntitySquid) && targets.b(ESPModule.PlayerType.ANIMAL)) {
            return true;
        }

        if (entity instanceof EntityPlayer player && targets.b(ESPModule.PlayerType.PLAYER)) {
            boolean filterEnabled = this.xa.getSb().cT() && this.xa.getSb().getOe().value();
            NetworkPlayerInfo playerInfo = wZ.getNetHandler().getPlayerInfo(player.getUniqueID());
            if (playerInfo == null) {
                return true;
            }

            IChatComponent displayName = playerInfo.getDisplayName();
            if (displayName == null) {
                return true;
            }

            boolean noAsteriskPrefix = !playerInfo.Ql().startsWith("*");
            return !filterEnabled || !noAsteriskPrefix;
        } else {
            return false;
        }
    }
}
