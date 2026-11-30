package com.moon.client.module.impl.combat;

import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_ha;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import org.lwjgl.input.Mouse;

public class AutoClickerModule extends Module {
    public final MoonClass_yk_yt ey = MoonClass_yk_yt.br("cps").a("Click per second", 14.0F, 1.0F, 20.0F, 0.1F).yS();
    public final MoonClass_yk_yp ez = MoonClass_yk_yp.bj("auto-block").b("Auto-block", true).yK();
    public final MoonClass_yk_yp eA = MoonClass_yk_yp.bj("target-hurt-time-sync").b("Target hurt-time sync", true).yK();
    public final MoonClass_yk_yp eB = MoonClass_yk_yp.bj("remove-air-swing-delay").b("Remove 1.8 swing delay", true).yK();
    public final MoonClass_yk_yp eC = MoonClass_yk_yp.bj("double").b("Double clicks", true).yK();
    public final MoonClass_yk_yp eD = MoonClass_yk_yp.bj("force-balanced-deviation").b("Force balanced deviation", true).yK();
    private final MoonClass_ha eE = new MoonClass_ha();
    private double eF = Double.MAX_VALUE;
    private double eG = this.a(this.ey.value().floatValue(), this.eC.value(), this.eD.value());
    private double eH;
    private int elapsedTicks;
    private final MoonClass_acy eI = new MoonClass_acy();
    private long eJ = MoonClass_acl.P(5000, 25000);
    private double eK = this.ey.value().floatValue();
    private double eL = this.ey.value().floatValue();
    private Entity eM;

    public AutoClickerModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    private double a(double baseSpread, double minSpread) {
        double cpsMargin = 20.0F - this.ey.value();
        return Math.max(minSpread, baseSpread - cpsMargin / 4.0);
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && eb.thePlayer != null && eb.theWorld != null) {
            this.ag(String.format(MoonClass_acl.a(this.ey.value().floatValue(), 1) + "c/s"));
            if (this.eI.v(this.eJ) || this.ey.value().floatValue() != this.eL) {
                double deviation = this.a(4.5, 1.0);
                double minCps = Math.max(1.0, this.ey.value().floatValue() - deviation);
                double maxCps = Math.min(this.eC.value() ? 22.0F : 20.0F, this.ey.value() + 2.0F);
                this.eK = MoonClass_acl.c(minCps, maxCps);
                this.eL = this.ey.value().floatValue();
                this.eJ = MoonClass_acl.P(5000, 25000);
            }

            int attackButton = eb.gameSettings.keyBindAttack.getKeyCode() + 100;
            int clicksThisTick = 0;

            while (this.elapsedTicks >= this.eG) {
                if (Mouse.isButtonDown(attackButton) && eb.currentScreen == null && eb.objectMouseOver != null && eb.objectMouseOver.typeOfHit != null) {
                    switch (eb.objectMouseOver.typeOfHit) {
                        case MISS:
                        case ENTITY:
                            this.ej();
                        default:
                            if (eb.objectMouseOver.entityHit != null) {
                                this.eM = eb.objectMouseOver.entityHit;
                            }

                            clicksThisTick++;
                    }
                }

                this.eH = this.eG;
                boolean doubleClick = this.eC.value() && this.eH > 0.0;
                this.eG = this.a(this.eK, doubleClick, this.eD.value());
                this.elapsedTicks = 0;
            }

            if (Mouse.isButtonDown(attackButton) && this.ez.value()) {
                if (this.elapsedTicks + 1 < this.eG && this.elapsedTicks <= 2) {
                    this.t(Mouse.isButtonDown(1));
                } else {
                    this.t(false);
                }
            }

            this.elapsedTicks++;
        }
    }

    private void ej() {
        int attackKeyCode = eb.gameSettings.keyBindAttack.getKeyCode();
        KeyBinding.setKeyBindState(attackKeyCode, true);
        KeyBinding.onTick(attackKeyCode);
        KeyBinding.setKeyBindState(attackKeyCode, false);
        KeyBinding.onTick(attackKeyCode);
    }

    private void t(boolean pressed) {
        int useKeyCode = eb.gameSettings.keyBindUseItem.getKeyCode();
        KeyBinding.setKeyBindState(useKeyCode, pressed);
    }

    private double a(double targetCps, boolean allowDouble, boolean balancedDeviation) {
        double deviation = this.a(6.0, 2.0);
        double minCps = Math.max(1.0, targetCps - deviation);
        double maxCps = Math.min(allowDouble ? 22.0 : 20.0, targetCps + 6.0);
        double sampledCps = MoonClass_acl.c(minCps, maxCps);
        if (balancedDeviation) {
            double midCps = (minCps + maxCps) / 2.0;
            double minDelta = Math.min(targetCps - 1.0, Math.min(22.0 - targetCps, midCps)) * 0.6;
            byte maxAttempts = 50;
            int attempts = 0;

            while (Math.abs(sampledCps - this.eF) <= minDelta) {
                if (++attempts >= maxAttempts) {
                    break;
                }

                sampledCps = MoonClass_acl.c(minCps, maxCps);
            }

            this.eF = sampledCps;
        }

        double delayTicks = 20.0 / sampledCps;
        double smoothing = MoonClass_acl.c(0.15, 0.75);
        boolean syncHurtTime = this.eA.value() && this.eM != null && this.eM.hurtResistantTime >= 6 && this.eM.hurtResistantTime <= 12;
        if (syncHurtTime) {
            smoothing = 1.0;
        }

        delayTicks = this.eE.b(delayTicks, smoothing);
        double spikeChance = this.eE.getGj() >= 50.0 ? 40.0 : 15.0;
        double roll = MoonClass_acl.P(0, 100);
        if (roll <= spikeChance && this.eE.getGj() >= 6.0) {
            boolean longPause = roll <= spikeChance * (0.05 + targetCps * 0.01);
            double extraDelay = longPause ? MoonClass_acl.c(3.5, 11.0) : MoonClass_acl.c(1.5, 3.4);
            double hurtThreshold = 12.0;
            if (this.eA.value() && this.eM != null && this.eM.hurtResistantTime >= hurtThreshold) {
                extraDelay = Math.min(this.eM.hurtResistantTime - hurtThreshold, extraDelay);
            }

            delayTicks += this.eE.o(extraDelay);
        }

        return delayTicks;
    }
}
