package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.hfEvent;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acy;
import com.moon.client.via.MoonClass_adq;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;

@RequiredArgsConstructor
public class MoonClass_hf {
    private static final Minecraft gr = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    private final KillAuraModule gs;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_ha gt = new MoonClass_ha();
    @Accessors(fluent = true)
    @Getter
    private double eF = Double.MAX_VALUE;
    @Accessors(fluent = true)
    @Getter
    private double eG = 0.0;
    @Accessors(fluent = true)
    @Getter
    private double eH;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int elapsedTicks;
    @Accessors(fluent = true)
    @Getter
    private final MoonClass_acy gu = new MoonClass_acy();
    @Accessors(fluent = true)
    @Getter
    private long eJ = MoonClass_acl.P(5000, 25000);
    @Accessors(fluent = true)
    @Getter
    private double eK = 0.0;
    @Accessors(fluent = true)
    @Getter
    private double eL = 0.0;
    @Accessors(fluent = true)
    @Getter
    private boolean gv;
    @Accessors(fluent = true)
    @Setter
    @Getter
    private boolean gw;

    public void fM() {
        MoonClass_yk_yp extraCpsSetting = this.gs.getFn();
        float configuredCps = this.gs.getEU().value().intValue();
        if (this.gu.v(this.eJ) || configuredCps != this.eL) {
            double minCps = Math.max(1.0F, configuredCps - 3.0F);
            double maxCps = Math.min(extraCpsSetting.value() ? 23.0F : 20.0F, configuredCps + 4.0F);
            this.eK = MoonClass_acl.c(minCps, maxCps);
            this.eL = configuredCps;
            this.eJ = MoonClass_acl.P(5000, 25000);
        }

        boolean canAttack = !this.gv && this.elapsedTicks >= this.eG;
        boolean shouldUnblock = this.gs.em() && canAttack;
        if (shouldUnblock) {
            this.gs.en().fG();
        }

        if (!this.gw) {
            if (this.gs.getEV().value() && gr.thePlayer.hurtResistantTime >= 17) {
                this.eG = 0.0;
            }

            boolean hurtTimeReady = false;
            boolean hurtTimeModeActive = false;
            if (this.gs.getFm().value() == KillAuraModule.BasicType.HURT_TIME) {
                EntityLivingBase target = this.gs.getFB_2().getTarget();
                boolean hasTarget = target != null;
                boolean tickOrHurtReady = target != null && target.hurtResistantTime != 0 || this.elapsedTicks >= this.eG;
                if (hasTarget && tickOrHurtReady && target.hurtResistantTime <= 14) {
                    hurtTimeReady = true;
                }

                hurtTimeModeActive = hasTarget;
            }

            while (this.elapsedTicks >= this.eG && !hurtTimeModeActive || hurtTimeReady) {
                if (!canAttack) {
                    this.gv = false;
                    break;
                }

                this.fN();
                this.eH = this.eG;
                boolean allowExtendedCps = extraCpsSetting.value() && this.eH > 0.0 && !hurtTimeReady;
                this.eG = this.a(this.eK, allowExtendedCps, this.gs.getFo().value());
                this.elapsedTicks = 0;
                hurtTimeReady = false;
            }
        }

        this.gw = false;
        if (shouldUnblock) {
            this.gs.en().fH();
        }

        this.elapsedTicks++;
    }

    public void fN() {
        if (this.gs.fq.value()) {
            this.fP();
        } else {
            EntityLivingBase target = this.gs.getFB_2().getTarget();
            if (target != null) {
                double distance = target.getDistanceToEntity(gr.thePlayer);
                int protocolVersion = MoonClass_adq.getAbp().getAbv();
                if (distance <= this.gs.getET().value().floatValue()) {
                    if (protocolVersion <= 47) {
                        gr.thePlayer.swingItem();
                    }

                    hfEvent attackEvent = new hfEvent(target);
                    MoonClass_ah.aJ().aj().publish(attackEvent);
                    if (!attackEvent.cP()) {
                        gr.playerController.attackEntity(gr.thePlayer, target);
                    }

                    if (protocolVersion > 47) {
                        gr.thePlayer.swingItem();
                    }
                } else {
                    gr.thePlayer.swingItem();
                }
            }
        }
    }

    public void fO() {
        this.gv = true;
    }

    private double a(double targetCps, boolean extendedRange, boolean avoidRepeat) {
        switch ((KillAuraModule.BasicType)this.gs.getFm().value()) {
            case LATEST:
                double attackSpeed = 4.0;
                if (gr.thePlayer.getHeldItem() != null) {
                    Item heldItem = gr.thePlayer.getHeldItem().getItem();
                    if (heldItem instanceof ItemSword) {
                        attackSpeed = 1.6;
                    } else if (heldItem instanceof ItemSpade) {
                        attackSpeed = 1.0;
                    } else if (heldItem instanceof ItemPickaxe) {
                        attackSpeed = 1.2;
                    } else if (heldItem instanceof ItemAxe axe) {
                        switch (axe.getToolMaterial()) {
                            case STONE:
                            case WOOD:
                                attackSpeed = 0.8;
                                break;
                            case IRON:
                                attackSpeed = 0.9;
                                break;
                            default:
                                attackSpeed = 1.0;
                        }
                    } else if (heldItem instanceof ItemHoe hoe) {
                        switch (hoe.als()) {
                            case STONE:
                                attackSpeed = 2.0;
                                break;
                            case WOOD:
                            case GOLD:
                                attackSpeed = 1.0;
                                break;
                            case IRON:
                                attackSpeed = 3.0;
                                break;
                            default:
                                attackSpeed = 4.0;
                        }
                    }
                }

                return Math.max(1.0, 1.0 / attackSpeed * 20.0);
            case BASIC:
                return Math.max(1L, Math.round(20.0 / this.gs.getEU().value().intValue()));
            case ADVANCED:
            case HURT_TIME:
                double minCps = Math.max(1.0, targetCps - 3.0);
                double maxCps = Math.min(extendedRange ? 23.0 : 20.0, targetCps + 4.0);
                double cps = MoonClass_acl.c(minCps, maxCps);
                if (avoidRepeat) {
                    double midpointCps = (minCps + maxCps) / 2.0;
                    double minDelta = Math.min(targetCps - 1.0, Math.min(23.0 - targetCps, midpointCps)) * 0.6;
                    byte maxAttempts = 50;
                    int attempts = 0;

                    while (Math.abs(cps - this.eF) <= minDelta) {
                        if (++attempts >= maxAttempts) {
                            break;
                        }

                        cps = MoonClass_acl.c(minCps, maxCps);
                    }

                    this.eF = cps;
                }

                double delayTicks = 20.0 / cps;
                delayTicks = this.gt.b(delayTicks, MoonClass_acl.c(0.2, 0.8));
                double spikeChance = 10.0;
                double roll = MoonClass_acl.P(0, 100);
                if (roll <= spikeChance && this.gt.getGj() >= 6.0) {
                    double spikeAmount = MoonClass_acl.c(1.5, 3.4);
                    delayTicks += this.gt.o(spikeAmount);
                }

                return delayTicks;
            default:
                return 0.0;
        }
    }

    private void fP() {
        if (gr.currentScreen == null) {
            int attackKeyCode = gr.gameSettings.keyBindAttack.getKeyCode();
            KeyBinding.setKeyBindState(attackKeyCode, true);
            KeyBinding.onTick(attackKeyCode);
            KeyBinding.setKeyBindState(attackKeyCode, false);
            KeyBinding.onTick(attackKeyCode);
        }
    }
}
