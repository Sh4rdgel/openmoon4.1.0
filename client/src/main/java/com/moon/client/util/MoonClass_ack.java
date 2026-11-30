package com.moon.client.util;

import com.moon.client.module.impl.player.InventoryManagerModule;
import com.moon.client.setting.InventoryLayoutSetting;
import com.moon.client.setting.MoonClass_zc;
import com.moon.client.target.SwordEnum_ze;
import java.util.ArrayList;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemExpBottle;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;

public class MoonClass_ack {
    private static final int Zn = 36;
    private final InventoryManagerModule Zo;
    private final Minecraft Zp;

    public MoonClass_ack(InventoryManagerModule module) {
        this.Zo = module;
        this.Zp = Minecraft.getMinecraft();
    }

    public int aR(int amplifier) {
        for (int i = 0; i <= 35; i++) {
            ItemStack[] mainInventory = this.Zp.thePlayer.inventory.mainInventory;
            if (mainInventory[i] != null) {
                ItemStack stack = mainInventory[i];
                if (stack.getItem() instanceof ItemPotion potion && potion.getEffects(stack) != null) {
                    for (PotionEffect effect : potion.getEffects(stack)) {
                        if (effect.getAmplifier() == amplifier) {
                            return i;
                        }
                    }
                }
            }
        }

        return -1;
    }

    public int e(SwordEnum_ze itemType) {
        InventoryLayoutSetting layout = this.zF();
        int slot = layout.c(itemType);
        if (slot == -1) {
            slot = layout.yZ();
        }

        return slot == -1 ? 8 : slot;
    }

    public double a(SwordEnum_ze itemType, ItemStack stack) {
        Item item = stack.getItem();

        return switch (itemType) {
            case SWORD -> (item instanceof ItemSword sword ? sword.getDamageVsEntity() : 0.0F) + this.c(stack);
            case PICKAXE, AXE, SHOVEL -> (item instanceof ItemTool tool ? tool.getToolMaterial().getHarvestLevel() : 0) + this.c(stack);
            case BOW, FISHING_ROD -> this.c(stack);
            default -> stack.stackSize;
        };
    }

    public Slot f(SwordEnum_ze itemType) {
        Slot bestSlot = null;
        double bestScore = 0.0;

        for (Slot slot : this.DX()) {
            ItemStack stack = slot.getStack();
            if (itemType.matches(stack) && !this.d(stack)) {
                double score = this.a(itemType, stack);
                if (bestSlot == null || score > bestScore || score == bestScore && this.a(slot, itemType) && !this.a(bestSlot, itemType)) {
                    bestSlot = slot;
                    bestScore = score;
                }
            }
        }

        return bestSlot;
    }

    public boolean DU() {
        InventoryLayoutSetting layout = this.zF();
        InventoryPlayer inventory = this.Zp.thePlayer.inventory;

        for (int slotIndex = 0; slotIndex < 36; slotIndex++) {
            SwordEnum_ze targetType = layout.aB(slotIndex);
            if (targetType != null) {
                ItemStack currentStack = inventory.getStackInSlot(slotIndex);
                if (!this.d(currentStack)) {
                    int bestSlot = targetType.unique() ? this.g(targetType) : this.a(targetType, slotIndex);
                    if (bestSlot != -1 && bestSlot != slotIndex && (!targetType.matches(currentStack) || !(this.a(targetType, currentStack) >= this.a(targetType, inventory.getStackInSlot(bestSlot))))) {
                        this.N(bestSlot, slotIndex);
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private int g(SwordEnum_ze itemType) {
        InventoryLayoutSetting layout = this.zF();
        InventoryPlayer inventory = this.Zp.thePlayer.inventory;
        int bestSlot = -1;
        double bestScore = 0.0;

        for (int i = 0; i < 36; i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (itemType.matches(stack) && !this.d(stack)) {
                double score = this.a(itemType, stack);
                if (bestSlot == -1 || score > bestScore || score == bestScore && layout.aB(i) == itemType && layout.aB(bestSlot) != itemType) {
                    bestSlot = i;
                    bestScore = score;
                }
            }
        }

        return bestSlot;
    }

    private int a(SwordEnum_ze itemType, int targetSlot) {
        InventoryLayoutSetting layout = this.zF();
        InventoryPlayer inventory = this.Zp.thePlayer.inventory;
        int bestSlot = -1;
        double bestScore = 0.0;
        boolean isHotbarTarget = targetSlot < 9;

        for (int i = 0; i < 36; i++) {
            boolean matchesLayout = layout.aB(i) == itemType;
            if (i != targetSlot && (!matchesLayout || isHotbarTarget && i >= 9)) {
                ItemStack stack = inventory.getStackInSlot(i);
                if (itemType.matches(stack) && !this.d(stack)) {
                    double score = this.a(itemType, stack);
                    if (bestSlot == -1 || score > bestScore || score == bestScore && !matchesLayout && layout.aB(bestSlot) == itemType) {
                        bestSlot = i;
                        bestScore = score;
                    }
                }
            }
        }

        return bestSlot;
    }

    private boolean d(ItemStack stack) {
        return stack != null && this.Zo.me.value() && stack.hasDisplayName() && !(stack.getItem() instanceof ItemPotion);
    }

    private boolean a(Slot slot, SwordEnum_ze itemType) {
        return slot.inventory == this.Zp.thePlayer.inventory && slot.akZ() < 36 && this.zF().aB(slot.akZ()) == itemType;
    }

    private InventoryLayoutSetting zF() {
        return MoonClass_zc.zp().getLayout();
    }

    public int aS(int armorType) {
        double bestScore = Double.NaN;
        byte bestSlot = -1;

        for (Slot slot : this.DX()) {
            ItemStack stack = slot.getStack();
            if (stack != null && stack.getItem() instanceof ItemArmor armor && armor.armorType == armorType) {
                double score = this.e(stack);
                if (Double.isNaN(bestScore) || !(score <= bestScore) || score == bestScore && slot.slotNumber == armorType + 5) {
                    bestSlot = (byte)(slot.slotNumber != armorType + 5 ? slot.slotNumber : -1);
                    bestScore = score;
                }
            }
        }

        return bestSlot;
    }

    private double e(ItemStack stack) {
        if (!(stack.getItem() instanceof ItemArmor)) {
            return -1.0;
        }

        float protection = ((ItemArmor)stack.getItem()).damageReduceAmount;
        Map enchantments = EnchantmentHelper.getEnchantments(stack);
        if (enchantments.containsKey(Enchantment.protection.effectId)) {
            int level = (Integer)enchantments.get(Enchantment.protection.effectId);
            protection += Enchantment.protection.calcModifierDamage(level, DamageSource.generic);
        }

        return protection;
    }

    public int DV() {
        for (int i = 0; i <= 35; i++) {
            if (this.Zp.thePlayer != null && this.Zp.theWorld != null && this.Zp.thePlayer.inventory.mainInventory[i] != null) {
                ItemStack stack = this.Zp.thePlayer.inventory.mainInventory[i];
                Item item = stack.getItem();
                if (item instanceof ItemSoup) {
                    return i;
                }
            }
        }

        return -1;
    }

    private int h(SwordEnum_ze itemType) {
        int totalCount = 0;

        for (int i = 0; i < 36; i++) {
            ItemStack stack = this.Zp.thePlayer.inventory.getStackInSlot(i);
            if (itemType.matches(stack) && !this.d(stack)) {
                totalCount += stack.stackSize;
            }
        }

        return totalCount;
    }

    private boolean a(Slot slot, SwordEnum_ze itemType, int maxPerSlot) {
        return this.h(itemType) > this.zF().d(itemType).size() * maxPerSlot && !this.a(slot, itemType);
    }

    public int DW() {
        for (Slot slot : this.DX()) {
            if (this.a(slot)) {
                return slot.slotNumber;
            }
        }

        return -1;
    }

    public boolean a(Slot slot) {
        ItemStack stack = slot.getStack();
        if (stack == null) {
            return false;
        } else if (this.d(stack)) {
            return false;
        } else {
            Item item = stack.getItem();
            SwordEnum_ze itemType = SwordEnum_ze.of(stack);
            if (itemType != null && this.i(itemType)) {
                return slot != this.f(itemType);
            } else if (item instanceof ItemArmor armor) {
                int bestSlot = this.aS(armor.armorType);
                return slot.slotNumber != bestSlot && (bestSlot != -1 || slot.slotNumber != armor.armorType + 5);
            } else if (!(item instanceof ItemPotion potion)) {
                if (itemType == SwordEnum_ze.BLOCKS) {
                    return this.a(slot, itemType, 64);
                }

                if (itemType == SwordEnum_ze.WATER_BUCKET || itemType == SwordEnum_ze.LAVA_BUCKET) {
                    return this.a(slot, itemType, 1);
                }

                if (item instanceof ItemBlock && ((ItemBlock)item).getBlock().isFullCube()) {
                    return false;
                }

                if (!(item instanceof ItemFood) && !(item instanceof ItemExpBottle)) {
                    switch (Item.getIdFromItem(item)) {
                        case 262:
                        case 263:
                        case 264:
                        case 265:
                        case 266:
                        case 280:
                        case 325:
                        case 368:
                        case 369:
                        case 370:
                        case 378:
                        case 388:
                        case 399:
                            return false;
                        default:
                            return true;
                    }
                } else {
                    return false;
                }
            } else {
                for (PotionEffect effect : potion.getEffects(stack)) {
                    if (effect != null && (Potion.potionTypes[effect.getAmplifier()].isInstant() || effect.getAmplifier() == 12)) {
                        return true;
                    }
                }

                return false;
            }
        }
    }

    private boolean i(SwordEnum_ze itemType) {
        return switch (itemType) {
            case SWORD -> true;
            case PICKAXE, AXE, SHOVEL, BOW, FISHING_ROD -> this.zF().a(itemType);
            default -> false;
        };
    }

    private ArrayList<Slot> DX() {
        ArrayList slots = new ArrayList<>(this.Zp.thePlayer.inventoryContainer.inventorySlots);
        if (this.Zp.thePlayer.openContainer != null) {
            slots.removeIf(slot -> this.Zp.thePlayer.openContainer.inventorySlots.contains(slot));
            slots.addAll(this.Zp.thePlayer.openContainer.inventorySlots);
        }

        return slots;
    }

    private double c(ItemStack stack) {
        if (stack != null && stack.isItemEnchanted()) {
            NBTTagList enchantments = stack.getEnchantmentTagList();
            if (enchantments == null) {
                return 0.0;
            }

            double bonus = 0.0;

            for (int i = 0; i < enchantments.tagCount(); i++) {
                NBTTagCompound tag = enchantments.getCompoundTagAt(i);
                short level = tag.getShort("lvl");
                switch (tag.getShort("id")) {
                    case 0:
                        bonus += level;
                        break;
                    case 16:
                        bonus += 1.25 * level;
                        break;
                    case 20:
                        bonus += 0.5 * level;
                        break;
                    default:
                        bonus += 0.2 * level;
                }
            }

            return bonus;
        } else {
            return 0.0;
        }
    }

    private static int aT(int slotIndex) {
        return slotIndex < 9 ? 36 + slotIndex : slotIndex;
    }

    public void N(int sourceSlot, int targetSlot) {
        int windowId = this.Zp.thePlayer.inventoryContainer.windowId;
        this.DY();
        if (targetSlot < 9) {
            this.b(windowId, aT(sourceSlot), targetSlot, 2);
        } else if (sourceSlot < 9) {
            this.b(windowId, aT(targetSlot), sourceSlot, 2);
        } else {
            this.b(windowId, sourceSlot, 0, 0);
            this.b(windowId, targetSlot, 0, 0);
            if (this.Zp.thePlayer.inventory.getItemStack() != null) {
                this.b(windowId, sourceSlot, 0, 0);
            }
        }

        this.DZ();
    }

    private void b(int windowId, int slotId, int clickedButton, int mode) {
        this.Zp.playerController.windowClick(windowId, slotId, clickedButton, mode, this.Zp.thePlayer);
    }

    public void swap(int hotbarSlot, int slotId) {
        this.r(this.Zp.thePlayer.inventoryContainer.windowId, hotbarSlot, slotId);
    }

    public void shift(int slotId) {
        this.O(this.Zp.thePlayer.inventoryContainer.windowId, slotId);
    }

    public void drop(int slotId, boolean dropAll) {
        this.b(this.Zp.thePlayer.inventoryContainer.windowId, slotId, dropAll);
    }

    public void b(int windowId, int slotId, boolean dropAll) {
        this.DY();
        this.Zp.playerController.windowClick(windowId, slotId, dropAll ? 1 : 0, 4, this.Zp.thePlayer);
        this.DZ();
    }

    public void O(int windowId, int slotId) {
        this.DY();
        this.Zp.playerController.windowClick(windowId, slotId, 0, 1, this.Zp.thePlayer);
        this.DZ();
    }

    public void r(int windowId, int hotbarSlot, int slotId) {
        this.DY();
        this.Zp.playerController.windowClick(windowId, slotId, hotbarSlot, 2, this.Zp.thePlayer);
        this.DZ();
    }

    private void DY() {
        if (this.Zo.lY.value() == InventoryManagerModule.NoneType.SPOOF) {
            this.Zp.thePlayer.sendQueue.l(new C16PacketClientStatus(C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT));
        }
    }

    private void DZ() {
        if (this.Zo.lY.value() == InventoryManagerModule.NoneType.SPOOF) {
            this.Zp.thePlayer.sendQueue.l(new C0DPacketCloseWindow(this.Zp.thePlayer.inventoryContainer.windowId));
        }
    }
}
