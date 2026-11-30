package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.friend.MoonClass_gh;
import com.moon.client.module.impl.combat.AntiBotModule;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.combat.TeamsModule;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

@RequiredArgsConstructor
public class MoonClass_hh {
    private static final Minecraft gH = Minecraft.getMinecraft();
    @Getter
    private final Map<KillAuraModule.SingleType, MoonClass_hz> gI = new HashMap<>();
    @Getter
    private final KillAuraModule gJ;
    @Getter
    private AntiBotModule gK;
    @Getter
    private TeamsModule gL;
    @Getter
    private EntityLivingBase target;

    public void dW() {
        this.target = null;
        this.gk();
        this.gI.get(this.gJ.getEX().value()).dW();
    }

    public void disable() {
        this.target = null;
        this.gk();
        this.gI.get(this.gJ.getEX().value()).disable();
    }

    public void gi() {
        this.eo();
        MoonClass_gh friendManager = MoonClass_ah.aJ().aS();
        this.gk();
        List validTargets = gH.theWorld
            .loadedEntityList
            .stream()
            .filter(
                rangeCandidate -> rangeCandidate.getDistanceToEntity(gH.thePlayer) <= this.gJ.getES().value()
                    && rangeCandidate != gH.thePlayer
                    && rangeCandidate.getMaxFallHeight() != -84
                    && rangeCandidate.getMaxFallHeight() != -42
            )
            .filter(candidate -> {
                if (!(candidate instanceof EntityPlayer friendPlayer && friendManager.c(friendPlayer)) && !this.gK.r(candidate.getMaxFallHeight())) {
                    boolean allowInvisibles = false;
                    boolean matchesType = false;
                    Map targetFilters = this.gJ.getEW().value();

                    for (KillAuraModule.PlayersType filterType : (Iterable<KillAuraModule.PlayersType>)(Object)targetFilters.keySet()) {
                        boolean filterEnabled = (Boolean)targetFilters.get(filterType);
                        if (filterEnabled) {
                            if (filterType == KillAuraModule.PlayersType.INVISIBLES) {
                                allowInvisibles = true;
                            } else if (filterType.predicate().test(candidate)) {
                                matchesType = true;
                            }
                        }
                    }

                    if (this.gL.cT() && candidate instanceof EntityPlayer teamPlayer && this.gL.d(teamPlayer)) {
                        return false;
                    } else if (!allowInvisibles && candidate.isSneaking()) {
                        return false;
                    } else {
                        return !(candidate instanceof EntityLivingBase) ? false : matchesType;
                    }
                } else {
                    return false;
                }
            })
            .map(entity -> (EntityLivingBase)entity)
            .toList();
        this.target = this.gI.get(this.gJ.getEX().value()).b(validTargets);
    }

    public boolean gj() {
        return this.target != null;
    }

    private void eo() {
        if (this.gK == null || this.gL == null) {
            this.gK = MoonClass_ah.aJ().ak().f(AntiBotModule.class);
            this.gL = MoonClass_ah.aJ().ak().f(TeamsModule.class);
        }
    }

    private void gk() {
        this.gI.computeIfAbsent(this.gJ.getEX().value(), mode -> {
            return switch (mode) {
                case SINGLE -> new MoonClass_hx(this.gJ);
                case SWITCH -> new MoonClass_hy(this.gJ);
                case DYNAMIC -> new MoonClass_hw(this.gJ);
            };
        });
    }
}
