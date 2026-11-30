package com.moon.client.module.impl.player;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.util.MoonClass_ack;
import com.moon.client.util.MoonClass_acl;
import com.moon.client.util.MoonClass_acy;
import com.moon.events.subscription.Subscribe;
import java.util.Collections;
import java.util.LinkedList;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;

public class ChestStealerModule extends Module {
    private static final String[] lD = new String[]{
        "menu",
        "selector",
        "game",
        "gui",
        "server",
        "inventory",
        "play",
        "teleporter",
        "shop",
        "melee",
        "armor",
        "block",
        "castle",
        "mini",
        "warp",
        "teleport",
        "user",
        "team",
        "tool",
        "sure",
        "trade",
        "cancel",
        "accept",
        "soul",
        "book",
        "recipe",
        "profile",
        "tele",
        "port",
        "map",
        "kit",
        "select",
        "lobby",
        "vault",
        "lock",
        "quick",
        "travel",
        "cake",
        "war",
        "pvp",
        "choose",
        "collectibles",
        "modos",
        "jogo",
        "clique"
    };
    private static final String[] lE = new String[]{"    gui"};
    public final MoonClass_yk_yp lF = MoonClass_yk_yp.bj("ignore-trash").b("Ignore trash", true).yK();
    public final MoonClass_yk_yp lG = MoonClass_yk_yp.bj("shuffle").b("Shuffle", false).yK();
    public final MoonClass_yk_yp lH = MoonClass_yk_yp.bj("miss").b("Miss", false).yK();
    public final MoonClass_yk_yp lI = MoonClass_yk_yp.bj("silent").b("Silent steal", true).yK();
    public final MoonClass_yk_yp lJ = MoonClass_yk_yp.bj("render-gui").b("Render gui", true).e(this.lI::value).yK();
    public final MoonClass_yk_yp lK = MoonClass_yk_yp.bj("game-gui").b("Game GUI", false).yK();
    public final MoonClass_yk_yp lL = MoonClass_yk_yp.bj("custom-inventory").b("Custom inventories", false).yK();
    public final MoonClass_yk_yv lM = MoonClass_yk_yv.bu("delay").a("Delay", 150, 0, 300, 50).yY();
    public final MoonClass_yk_yv lN = MoonClass_yk_yv.bu("delay-randomization").a("Delay randomization", 50, 0, 500, 50).yY();
    public final MoonClass_yk_yv lO = MoonClass_yk_yv.bu("miss-chance").a("Miss Chance", 20, 0, 100, 1).k(this.lH::value).yY();
    private final MoonClass_acy lP = new MoonClass_acy();
    private MoonClass_ack lQ = null;
    private long lR;
    private boolean lS;

    public ChestStealerModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (this.lQ == null) {
                this.lQ = new MoonClass_ack((InventoryManagerModule)MoonClass_ah.aJ().ak().ah("InventoryManager"));
            }

            if (!(eb.currentScreen instanceof GuiChest chestGui)) {
                this.lP.si();
                return;
            }

            if (!this.lL.value() && chestGui.upperChestInventory.hasCustomName()) {
                return;
            }

            if (!this.lK.value()) {
                String chestTitle = chestGui.lowerChestInventory.getDisplayName().getUnformattedText().toLowerCase();

                for (String blockedKeyword : lD) {
                    for (String exceptionKeyword : lE) {
                        if (chestTitle.contains(blockedKeyword) && !chestTitle.contains(exceptionKeyword)) {
                            return;
                        }
                    }
                }
            }

            if (this.lP.u(this.lR - 5L)) {
                if (this.lS) {
                    eb.thePlayer.respawnPlayer();
                    this.lS = false;
                    if (this.lI.value() && !this.lJ.value()) {
                    }

                    return;
                }

                int chestSize = chestGui.getInventoryRows() * 9;
                LinkedList slotIndices = new LinkedList();

                for (int i = 0; i < chestSize; i++) {
                    slotIndices.add(i);
                }

                if (this.lG.value()) {
                    Collections.shuffle(slotIndices);
                }

                boolean shouldMiss = this.lH.value() && this.lO.value() >= MoonClass_acl.P(0, 100);
                int missSlot = MoonClass_acl.P(0, chestSize - 1);
                Container container = chestGui.inventorySlots;
                boolean acted = false;

                for (int slotIndex : (Iterable<Integer>)(Object)slotIndices) {
                    Slot slot = container.getSlot(slotIndex);
                    if (shouldMiss) {
                        if (missSlot == slot.slotNumber) {
                            if (slot.getHasStack()) {
                                acted = true;
                                if (slotIndices.size() - 1 > slotIndex) {
                                    missSlot = (Integer)slotIndices.get(slotIndex + 1);
                                }
                            } else if (!this.lF.value() || !this.lQ.a(slot)) {
                                this.d(container.windowId, slot.slotNumber);
                                acted = true;
                                if (this.lM.value() != 0 || this.lN.value() != 0) {
                                    break;
                                }
                            }
                        }
                    } else if (slot.getHasStack() && (!this.lF.value() || !this.lQ.a(slot))) {
                        this.d(container.windowId, slot.slotNumber);
                        acted = true;
                        if (this.lM.value() != 0 || this.lN.value() != 0) {
                            break;
                        }
                    }
                }

                if (!acted) {
                    this.lS = true;
                }
            }
        }
    }

    public void d(int windowId, int slotNumber) {
        eb.playerController.windowClick(windowId, slotNumber, 0, 1, eb.thePlayer);
        this.lP.si();
        this.lR = this.hI();
    }

    private long hI() {
        int randomOffset = MoonClass_acl.P(0, this.lN.value()) + 25;
        randomOffset -= randomOffset % 50;
        return this.lM.value() + randomOffset;
    }
}
