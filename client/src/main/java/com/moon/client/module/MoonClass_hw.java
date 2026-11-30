package com.moon.client.module;

import com.moon.client.module.impl.combat.KillAuraModule;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

public class MoonClass_hw extends MoonClass_hz {
    private EntityLivingBase gS;

    public MoonClass_hw(KillAuraModule killAura) {
        super(killAura);
    }

    @Override
    public void dW() {
        this.gS = null;
    }

    @Override
    public EntityLivingBase b(List<EntityLivingBase> targets) {
        List<EntityLivingBase> hittableTargets = targets.stream().filter(candidate -> candidate.hurtResistantTime <= 16).toList();
        boolean needsNewTarget = this.gS == null || this.gS.isDead || this.gS.hurtResistantTime > 16;
        if (this.gS != null && (this.gS.isDead || this.gS.getDistanceToEntity(gV.thePlayer) > this.gW.getES().value())) {
            this.gS = null;
        }

        if (!hittableTargets.isEmpty() && needsNewTarget) {
            this.gS = hittableTargets.stream().min(Comparator.comparingDouble(this::b)).orElse(null);
        }

        return this.gS;
    }

    private double b(EntityLivingBase entity) {
        Vec3 delta = entity.getPositionVector()
            .addVector(0.0, entity.getEyeHeight() / 2.0F, 0.0)
            .subtract(gV.thePlayer.getPositionVector().addVector(0.0, gV.thePlayer.getEyeHeight(), 0.0));
        double yawDiff = Math.abs(gV.thePlayer.rotationYaw - (Math.toDegrees(Math.atan2(delta.zCoord, delta.xCoord)) - 90.0)) % 360.0;
        return yawDiff > 180.0 ? 360.0 - yawDiff : yawDiff;
    }
}
