package com.moon.client.module.impl.player;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.gtEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yq;
import com.moon.client.setting.MoonClass_yk_ys;
import com.moon.client.setting.MoonClass_yk_yu;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.setting.MoonClass_yk_yz;
import com.moon.client.setting.MoonClass_ym;
import com.moon.client.target.SwordEnum_ze;
import com.moon.client.ui.MoonClass_abl;
import com.moon.client.util.MoonClass_ack;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import lombok.Generated;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class InventoryManagerModule extends Module {
    public final MoonClass_yk_ys<InventoryManagerModule.NoneType> lY = MoonClass_yk_ys.b("inventory-mode", InventoryManagerModule.NoneType.class)
        .a("Required Inventory State", InventoryManagerModule.NoneType.NONE)
        .yO();
    public final MoonClass_yk_yz<InventoryManagerModule.AutoCleanType> lZ = MoonClass_yk_yz.c("features", InventoryManagerModule.AutoCleanType.class)
        .a(
            "Features",
            InventoryManagerModule.AutoCleanType.AUTO_CLEAN,
            InventoryManagerModule.AutoCleanType.AUTO_ARMOR,
            InventoryManagerModule.AutoCleanType.SORT_ITEMS,
            InventoryManagerModule.AutoCleanType.AUTO_SOUP,
            InventoryManagerModule.AutoCleanType.AUTO_POTION
        )
        .zi();
    private final MoonClass_yk_yq ma = MoonClass_yk_yq.bl("edit-layout")
        .bm("Edit inventory layout")
        .bn("Choose which slots items get sorted into, shared with Scaffold")
        .f(() -> this.lZ.b(InventoryManagerModule.AutoCleanType.SORT_ITEMS))
        .d((oldValue, newValue) -> this.hJ())
        .yL();
    public final MoonClass_yk_yv mb = MoonClass_yk_yv.bu("delay").a("Delay", 150, 1, 300, 50).yY();
    public final MoonClass_yk_yv md = MoonClass_yk_yv.bu("delay-randomization").a("Delay randomization", 50, 0, 500, 50).yY();
    public final MoonClass_yk_yp me = MoonClass_yk_yp.bj("ignore-custom-display-names")
        .b("Ignore custom names", true)
        .bk("Leaves renamed items alone when cleaning and sorting")
        .e(() -> this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_CLEAN) || this.lZ.b(InventoryManagerModule.AutoCleanType.SORT_ITEMS))
        .yK();
    public final MoonClass_yk_yv mf = MoonClass_yk_yv.bu("potion-throw-delay")
        .a("Potion throw delay", 500, 50, 2500, 50)
        .k(() -> this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_POTION))
        .yY();
    public final MoonClass_yk_yz<InventoryManagerModule.InstantHealType> mg = MoonClass_yk_yz.c("allowed-potions", InventoryManagerModule.InstantHealType.class)
        .a(
            "Allowed Potions",
            InventoryManagerModule.InstantHealType.INSTANT_HEAL,
            InventoryManagerModule.InstantHealType.SPEED,
            InventoryManagerModule.InstantHealType.REGENERATION,
            InventoryManagerModule.InstantHealType.RESISTANCE
        )
        .zi();
    private final MoonClass_yk_yv mh = MoonClass_yk_yv.bu("activation-health")
        .a("Activation health", 15, 1, 20, 1)
        .k(() -> this.mg.b(InventoryManagerModule.InstantHealType.INSTANT_HEAL))
        .yY();
    private final MoonClass_yk_yu mi = MoonClass_yk_yu.yT()
        .a("Potion Options", this.mg, this.mh, this.mf)
        .j(() -> this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_POTION))
        .yU();
    private final MoonClass_acy mj = new MoonClass_acy();
    private final MoonClass_acy mk = new MoonClass_acy();
    private final MoonClass_acy ml = new MoonClass_acy();
    private MoonClass_ack mm;
    private Integer mn;
    private long lR;
    private KillAuraModule mo;
    private boolean mp;

    public InventoryManagerModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void a(gtEvent event) {
        if (this.mn != null) {
            event.cP(true);
        }
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (this.mm == null) {
            this.mm = new MoonClass_ack(this);
        }

        if (this.mo == null) {
            this.mo = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }

        this.ag(String.valueOf(this.mb.value()));
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            boolean noTarget = this.mo.getFB_2().getTarget() == null;
            boolean canThrowPotion = noTarget && eb.thePlayer.onGround && eb.currentScreen == null;
            if (this.mp && canThrowPotion) {
                if (eb.thePlayer.lastReportedPitch != 90.0F) {
                    event.pitch(90.0F);
                } else {
                    int previousSlot = eb.thePlayer.inventory.currentItem;
                    this.t(this.mn);
                    eb.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(eb.thePlayer.getHeldItem()));
                    this.t(previousSlot);
                    this.mn = null;
                    this.mp = false;
                    this.mj.si();
                    this.ml.si();
                }
            } else if (eb.currentScreen == null || eb.currentScreen instanceof GuiInventory) {
                if (eb.currentScreen == null && this.lY.value() == InventoryManagerModule.NoneType.OPEN) {
                    this.mj.si();
                } else if (this.mn != null) {
                    event.pitch(90.0F);
                    if (this.mk.v(this.mf.value().intValue())) {
                        this.mp = true;
                    }
                } else {
                    if (this.mj.v(this.lR - 5L)) {
                        this.lR = this.hI();
                        if (this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_ARMOR)) {
                            for (int armorType = 0; armorType < 4; armorType++) {
                                int bestArmorSlot = this.mm.aS(armorType);
                                if (bestArmorSlot != -1) {
                                    if (eb.thePlayer.inventoryContainer.getSlot(armorType + 5).getStack() == null) {
                                        this.mm.shift(bestArmorSlot);
                                        return;
                                    }

                                    if (eb.thePlayer.inventory.getFirstEmptyStack() != -1) {
                                        this.mm.shift(armorType + 5);
                                        return;
                                    }
                                    break;
                                }
                            }
                        }

                        if (this.lZ.b(InventoryManagerModule.AutoCleanType.SORT_ITEMS) && this.mm.DU()) {
                            return;
                        }

                        if (this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_POTION)
                            && noTarget
                            && eb.thePlayer.onGround
                            && this.mn == null
                            && this.ml.u(this.mf.value().intValue() + 2500L)) {
                            int healPotionSlot = this.mm.aR(Potion.heal.getId());
                            int regenPotionSlot = this.mm.aR(Potion.regeneration.getId());
                            int speedPotionSlot = this.mm.aR(Potion.moveSpeed.getId());
                            int resistancePotionSlot = this.mm.aR(Potion.resistance.getId());
                            if (this.mg.b(InventoryManagerModule.InstantHealType.INSTANT_HEAL)
                                && healPotionSlot != -1
                                && eb.thePlayer.getHealth() <= this.mh.value().intValue()) {
                                this.mn = healPotionSlot;
                            } else if (this.mg.b(InventoryManagerModule.InstantHealType.REGENERATION)
                                && regenPotionSlot != -1
                                && !eb.thePlayer.isPotionActive(Potion.regeneration)
                                && eb.thePlayer.getHealth() <= this.mh.value().intValue()) {
                                this.mn = regenPotionSlot;
                            } else if (this.mg.b(InventoryManagerModule.InstantHealType.SPEED) && speedPotionSlot != -1 && !eb.thePlayer.isPotionActive(Potion.moveSpeed)) {
                                this.mn = speedPotionSlot;
                            } else if (this.mg.b(InventoryManagerModule.InstantHealType.RESISTANCE)
                                && resistancePotionSlot != -1
                                && !eb.thePlayer.isPotionActive(Potion.resistance)) {
                                this.mn = resistancePotionSlot;
                            }

                            if (this.mn != null) {
                                if (this.mn > 8) {
                                    int potionHotbarSlot = this.mm.e(SwordEnum_ze.POTION);
                                    this.mm.swap(potionHotbarSlot, this.mn);
                                    this.mn = potionHotbarSlot;
                                }

                                return;
                            }
                        }

                        if (this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_SOUP)) {
                            int soupSlot = this.mm.DV();
                            if (soupSlot != -1 && eb.thePlayer.getHealth() + 1.0F <= this.mh.value().intValue() && this.mk.u(100L)) {
                                if (soupSlot > 8) {
                                    int soupHotbarSlot = this.mm.e(SwordEnum_ze.SOUP);
                                    this.mm.swap(soupHotbarSlot, soupSlot);
                                    soupSlot = soupHotbarSlot;
                                }

                                int savedSlot = eb.thePlayer.inventory.currentItem;
                                this.t(soupSlot);
                                eb.thePlayer.sendQueue.l(new C08PacketPlayerBlockPlacement(eb.thePlayer.getHeldItem()));
                                this.t(savedSlot);
                                eb.thePlayer.sendQueue.l(new C07PacketPlayerDigging(C07PacketPlayerDigging.Action.DROP_ITEM, BlockPos.ORIGIN, EnumFacing.DOWN));
                                this.mk.si();
                                this.ml.si();
                            }
                        }

                        if (this.lZ.b(InventoryManagerModule.AutoCleanType.AUTO_CLEAN)) {
                            int trashSlot = this.mm.DW();
                            if (trashSlot != -1) {
                                this.mm.drop(trashSlot, true);
                            }
                        }
                    }
                }
            }
        }
    }

    private void hJ() {
        ClickGUIModule clickGui = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
        if (clickGui != null && clickGui.qn() != null) {
            clickGui.qn().a(new MoonClass_abl());
        }
    }

    private void t(int slot) {
        eb.thePlayer.inventory.currentItem = slot;
        eb.thePlayer.sendQueue.l(new C09PacketHeldItemChange(slot));
    }

    private long hI() {
        int randomOffset = MoonClass_acl.P(0, this.md.value()) + 25;
        randomOffset -= randomOffset % 50;
        return this.mb.value() + randomOffset;
    }

    @Override
    public void dW() {
        this.lR = this.hI();
    }

    public enum AutoCleanType implements MoonClass_ym {
        AUTO_CLEAN("Auto Clean"),
        AUTO_ARMOR("Auto Armor"),
        SORT_ITEMS("Sort Items"),
        AUTO_SOUP("Auto Soup"),
        AUTO_POTION("Auto Potion");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        AutoCleanType(String name) {
            this.name = name;
        }
    }

    public enum InstantHealType implements MoonClass_ym {
        INSTANT_HEAL("Instant Heal"),
        RESISTANCE("Resistance"),
        REGENERATION("Regeneration"),
        SPEED("Speed");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        InstantHealType(String name) {
            this.name = name;
        }
    }

    public enum NoneType implements MoonClass_ym {
        NONE("None"),
        OPEN("Open Only"),
        SPOOF("Spoof");

        private final String name;

        @Override
        public String displayName() {
            return this.name;
        }

        @Generated
        NoneType(String name) {
            this.name = name;
        }
    }
}
