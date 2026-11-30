package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.target.MoonClass_zl;
import com.moon.client.util.MoonClass_acy;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class MoonClass_hy extends MoonClass_hz {
    private final MoonClass_acy gT = new MoonClass_acy();
    private int gU;

    public MoonClass_hy(KillAuraModule killAura) {
        super(killAura);
    }

    @Override
    public EntityLivingBase b(List<EntityLivingBase> targets) {
        MoonClass_zl targetManager = MoonClass_ah.aJ().aT();
        boolean hasPriorityTarget = targets.stream().anyMatch(candidate -> candidate instanceof EntityPlayer player && targetManager.i(player));
        List filteredTargets = targets;
        if (hasPriorityTarget) {
            filteredTargets = filteredTargets.stream().filter(candidate2 -> candidate2 instanceof EntityPlayer player2 && targetManager.i(player2)).toList();
        }

        if (this.gT.v(this.gW.getEY().value().intValue()) && !filteredTargets.isEmpty()) {
            this.gU++;
            if (this.gU > filteredTargets.size() - 1) {
                this.gU = 0;
            }
        }

        return filteredTargets.isEmpty() ? null : (EntityLivingBase)filteredTargets.get(Math.min(this.gU, filteredTargets.size() - 1));
    }
}
