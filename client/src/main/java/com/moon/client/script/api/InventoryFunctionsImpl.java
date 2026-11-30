package com.moon.client.script.api;

import com.moon.scripting.api.functions.InventoryFunctions;
import com.moon.scripting.api.types.Enchantment;
import com.moon.scripting.api.types.Item;
import com.moon.scripting.api.types.Potion;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;

public class InventoryFunctionsImpl implements InventoryFunctions {
    private static final Minecraft Ot = Minecraft.getMinecraft();

    @Override
    public void drop(int slot, boolean fullStack) {
        Ot.playerController.windowClick(Ot.thePlayer.inventoryContainer.windowId, slot, fullStack ? 1 : 0, 4, Ot.thePlayer);
    }

    @Override
    public void shift(int slot) {
        Ot.playerController.windowClick(Ot.thePlayer.inventoryContainer.windowId, slot, 0, 1, Ot.thePlayer);
    }

    @Override
    public void swap(int slot, int hotbarSlot) {
        Ot.playerController.windowClick(Ot.thePlayer.inventoryContainer.windowId, slot, hotbarSlot, 2, Ot.thePlayer);
    }

    @Override
    public void window_click(int windowId, int slot, int mouseButton, int mode) {
        Ot.playerController.windowClick(windowId, slot, mouseButton, mode, Ot.thePlayer);
    }

    @Override
    public Item get_item_in_window(int windowId, int slot) {
        if (Ot.thePlayer == null) {
            return null;
        }

        Object container = null;
        if (windowId == Ot.thePlayer.inventoryContainer.windowId) {
            return this.get_item(slot);
        }

        if (windowId == this.upper_container_id()) {
            if (!(Ot.currentScreen instanceof GuiChest chestGui)) {
                return null;
            } else {
                container = chestGui.inventorySlots;
                if (container == null) {
                    return null;
                }

                ItemStack itemStack = ((Container)container).inventoryItemStacks.get(slot);
                if (itemStack == null) {
                    return null;
                }

                net.minecraft.item.Item mcItem = itemStack.getItem();
                Item scriptItem = new Item();
                scriptItem.name = mcItem.getUnlocalizedName();
                scriptItem.display_name = itemStack.getDisplayName();
                scriptItem.max_stack_size = mcItem.getItemEnchantability();
                scriptItem.max_damage = mcItem.getItemStackLimit();
                scriptItem.stack_size = itemStack.stackSize;
                scriptItem.damage = itemStack.getItemDamage();
                scriptItem.potions = new Potion[0];
                scriptItem.solid = false;
                if (itemStack.getItem() != null) {
                    if (itemStack.getItem() instanceof ItemBlock itemBlock) {
                        scriptItem.solid = itemBlock.getBlock().getMaterial().getCanBurn();
                    }

                    if (itemStack.getItem() instanceof ItemPotion itemPotion) {
                        List effects = itemPotion.getEffects(itemStack);
                        ArrayList potionList = new ArrayList();

                        for (PotionEffect effect : (Iterable<PotionEffect>)(Object)effects) {
                            net.minecraft.potion.Potion mcPotion = net.minecraft.potion.Potion.potionTypes[effect.getAmplifier()];
                            Potion scriptPotion = new Potion();
                            scriptPotion.id = effect.getAmplifier();
                            scriptPotion.amplifier = effect.deincrementDuration();
                            scriptPotion.duration = effect.getDuration();
                            scriptPotion.color = mcPotion.getLiquidColor();
                            scriptPotion.name = mcPotion.getName();
                            scriptPotion.bad_effect = mcPotion.isInstant();
                            potionList.add(scriptPotion);
                        }

                        scriptItem.potions = (Potion[])potionList.toArray(new Potion[0]);
                    }
                }

                NBTTagList enchantsTag = itemStack.getEnchantmentTagList();
                if (enchantsTag != null) {
                    int enchantCount = enchantsTag.tagCount();
                    Enchantment[] enchantments = new Enchantment[enchantCount];

                    for (int i = 0; i < enchantCount; i++) {
                        Enchantment enchantment = new Enchantment();
                        NBTTagCompound tag = enchantsTag.getCompoundTagAt(i);
                        short enchantId = tag.getShort("id");
                        short enchantLevel = tag.getShort("lvl");
                        enchantment.id = enchantId;
                        enchantment.level = enchantLevel;
                        enchantments[i] = enchantment;
                    }

                    scriptItem.enchantments = enchantments;
                }

                return scriptItem;
            }
        } else {
            return this.get_item(slot);
        }
    }

    @Override
    public Item get_item(int slot) {
        if (Ot.thePlayer != null && Ot.thePlayer.inventory != null) {
            ItemStack itemStack = Ot.thePlayer.inventory.getStackInSlot(slot);
            if (itemStack == null) {
                return null;
            }

            net.minecraft.item.Item mcItem = itemStack.getItem();
            Item scriptItem = new Item();
            scriptItem.name = mcItem.getUnlocalizedName();
            scriptItem.display_name = itemStack.getDisplayName();
            scriptItem.max_stack_size = mcItem.getItemEnchantability();
            scriptItem.max_damage = mcItem.getItemStackLimit();
            scriptItem.stack_size = itemStack.stackSize;
            scriptItem.damage = itemStack.getItemDamage();
            scriptItem.potions = new Potion[0];
            scriptItem.solid = false;
            if (itemStack.getItem() != null) {
                if (itemStack.getItem() instanceof ItemBlock itemBlock) {
                    scriptItem.solid = itemBlock.getBlock().getMaterial().getCanBurn();
                }

                if (itemStack.getItem() instanceof ItemPotion itemPotion) {
                    List effects = itemPotion.getEffects(itemStack);
                    ArrayList potionList = new ArrayList();

                    for (PotionEffect effect : (Iterable<PotionEffect>)(Object)effects) {
                        net.minecraft.potion.Potion mcPotion = net.minecraft.potion.Potion.potionTypes[effect.getAmplifier()];
                        Potion scriptPotion = new Potion();
                        scriptPotion.id = effect.getAmplifier();
                        scriptPotion.amplifier = effect.deincrementDuration();
                        scriptPotion.duration = effect.getDuration();
                        scriptPotion.color = mcPotion.getLiquidColor();
                        scriptPotion.name = mcPotion.getName();
                        scriptPotion.bad_effect = mcPotion.isInstant();
                        potionList.add(scriptPotion);
                    }

                    scriptItem.potions = (Potion[])potionList.toArray(new Potion[0]);
                }
            }

            NBTTagList enchantsTag = itemStack.getEnchantmentTagList();
            if (enchantsTag != null) {
                int enchantCount = enchantsTag.tagCount();
                Enchantment[] enchantments = new Enchantment[enchantCount];

                for (int i = 0; i < enchantCount; i++) {
                    Enchantment enchantment = new Enchantment();
                    NBTTagCompound tag = enchantsTag.getCompoundTagAt(i);
                    short enchantId = tag.getShort("id");
                    short enchantLevel = tag.getShort("lvl");
                    enchantment.id = enchantId;
                    enchantment.level = enchantLevel;
                    enchantments[i] = enchantment;
                }

                scriptItem.enchantments = enchantments;
            }

            return scriptItem;
        } else {
            return null;
        }
    }

    @Override
    public double get_damage_reduction(int slot) {
        if (Ot.thePlayer != null && Ot.thePlayer.inventory != null) {
            ItemStack itemStack = Ot.thePlayer.inventory.getStackInSlot(slot);
            if (itemStack == null) {
                return 0.0;
            }

            if (!(itemStack.getItem() instanceof ItemArmor)) {
                return -1.0;
            }

            float reduction = ((ItemArmor)itemStack.getItem()).damageReduceAmount;
            Map enchantments = EnchantmentHelper.getEnchantments(itemStack);
            if (enchantments.containsKey(net.minecraft.enchantment.Enchantment.protection.effectId)) {
                int protectionLevel = (Integer)enchantments.get(net.minecraft.enchantment.Enchantment.protection.effectId);
                reduction += net.minecraft.enchantment.Enchantment.protection.calcModifierDamage(protectionLevel, DamageSource.generic);
            }

            return reduction;
        } else {
            return 0.0;
        }
    }

    @Override
    public double get_damage_amount(int slot) {
        if (Ot.thePlayer != null && Ot.thePlayer.inventory != null) {
            ItemStack itemStack = Ot.thePlayer.inventory.getStackInSlot(slot);
            if (itemStack == null) {
                return 0.0;
            } else {
                return itemStack.getItem() instanceof ItemTool tool ? tool.getToolMaterial().getDamageVsEntity() + this.c(itemStack) : 0.0;
            }
        } else {
            return 0.0;
        }
    }

    @Override
    public double get_harvest_level(int slot) {
        if (Ot.thePlayer != null && Ot.thePlayer.inventory != null) {
            ItemStack itemStack = Ot.thePlayer.inventory.getStackInSlot(slot);
            if (itemStack == null) {
                return 0.0;
            } else {
                return itemStack.getItem() instanceof ItemTool tool ? tool.getToolMaterial().getHarvestLevel() + this.c(itemStack) : 0.0;
            }
        } else {
            return 0.0;
        }
    }

    @Override
    public int upper_container_id() {
        return Ot.currentScreen instanceof GuiChest chestGui ? chestGui.inventorySlots.windowId : 0;
    }

    @Override
    public int lower_container_id() {
        return this.player_inventory_id();
    }

    @Override
    public int player_inventory_id() {
        return Ot.thePlayer != null && Ot.thePlayer.inventoryContainer != null ? Ot.thePlayer.inventoryContainer.windowId : 0;
    }

    @Override
    public String current_inventory() {
        GuiScreen screen = Ot.currentScreen;
        if (screen == null) {
            return null;
        }

        if (screen instanceof GuiChest) {
            return "chest";
        }

        if (screen instanceof GuiBeacon) {
            return "beacon";
        }

        if (screen instanceof GuiMerchant) {
            return "merchant";
        }

        if (screen instanceof GuiHopper) {
            return "hopper";
        }

        if (screen instanceof GuiFurnace) {
            return "furnace";
        }

        if (screen instanceof GuiDispenser) {
            return "dispenser";
        }

        if (screen instanceof GuiCrafting) {
            return "crafting";
        }

        if (screen instanceof GuiContainer guiContainer) {
            Container container = guiContainer.inventorySlots;
            if (container instanceof ContainerRepair) {
                return "anvil";
            }

            if (container instanceof ContainerPlayer) {
                return "inventory";
            }
        }

        return null;
    }

    private double c(ItemStack itemStack) {
        if (itemStack != null && itemStack.isItemEnchanted()) {
            NBTTagList enchantsTag = itemStack.getEnchantmentTagList();
            if (enchantsTag == null) {
                return 0.0;
            }

            double bonus = 0.0;

            for (int i = 0; i < enchantsTag.tagCount(); i++) {
                NBTTagCompound tag = enchantsTag.getCompoundTagAt(i);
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
}
