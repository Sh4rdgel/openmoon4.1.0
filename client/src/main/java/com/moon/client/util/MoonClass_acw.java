package com.moon.client.util;

import net.minecraft.util.MathHelper;

public class MoonClass_acw {
    public static MoonClass_adg a(MoonClass_adg currentRotation, MoonClass_adg targetRotation) {
        MoonClass_adg delta = new MoonClass_adg(MathHelper.wrapAngleTo180_float(targetRotation.x() - currentRotation.x()), targetRotation.y() - currentRotation.y());
        MoonClass_acw.FirstData_a[] candidates = f(delta);
        return a(currentRotation, targetRotation, candidates);
    }

    private static MoonClass_adg a(MoonClass_adg currentRotation, MoonClass_adg targetRotation, MoonClass_acw.FirstData_a[] candidates) {
        float gcdFactor = MoonClass_acg.DR();
        float bestDistance = Float.MAX_VALUE;
        MoonClass_adg bestRotation = currentRotation;

        for (MoonClass_acw.FirstData_a candidate : candidates) {
            double deltaYaw = candidate.first * gcdFactor * 0.15F;
            double deltaPitch = candidate.second * gcdFactor * 0.15F;
            MoonClass_adg snapped = new MoonClass_adg((float)(currentRotation.x() + deltaYaw), (float)(currentRotation.y() + deltaPitch));
            snapped.cA(MathHelper.clamp_float(snapped.y(), -90.0F, 90.0F));
            float yawDiff = snapped.x() - targetRotation.x();
            float pitchDiff = snapped.y() - targetRotation.y();
            float distance = (float)Math.sqrt(yawDiff * yawDiff + pitchDiff * pitchDiff);
            if (distance < bestDistance) {
                bestRotation = snapped;
                bestDistance = distance;
            }
        }

        return bestRotation;
    }

    private static MoonClass_acw.FirstData_a[] f(MoonClass_adg delta) {
        float gcdStep = MoonClass_acg.DR() * 0.15F;
        float stepsX = delta.x() / gcdStep;
        float stepsY = delta.y() / gcdStep;
        return new MoonClass_acw.FirstData_a[]{
            new MoonClass_acw.FirstData_a(Math.floor(stepsX), Math.floor(stepsY)),
            new MoonClass_acw.FirstData_a(Math.ceil(stepsX), Math.floor(stepsY)),
            new MoonClass_acw.FirstData_a(Math.ceil(stepsX), Math.ceil(stepsY)),
            new MoonClass_acw.FirstData_a(Math.floor(stepsX), Math.ceil(stepsY))
        };
    }

    private record FirstData_a(double first, double second) {
    }
}
