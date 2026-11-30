package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.target.MoonClass_zl;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class MoonClass_hx extends MoonClass_hz {
    public MoonClass_hx(KillAuraModule killAura) {
        super(killAura);
    }

    @Override
    public EntityLivingBase b(List<EntityLivingBase> targets) {
        MoonClass_zl targetManager = MoonClass_ah.aJ().aT();
        boolean hasPriorityTarget = targets.stream().anyMatch(candidate -> candidate instanceof EntityPlayer player && targetManager.i(player));
        return hasPriorityTarget
            ? (EntityLivingBase)targets.stream()
                .filter(candidate2 -> candidate2 instanceof EntityPlayer player2 && targetManager.i(player2))
                .min(this.gW.getEZ().value().sorter().gq())
                .orElse(null)
            : (EntityLivingBase)targets.stream()
                .sorted(Comparator.comparingInt(candidate3 -> candidate3 instanceof EntityPlayer player3 && targetManager.i(player3) ? 1 : 0))
                .min(this.gW.getEZ().value().sorter().gq())
                .orElse(null);
    }
}
