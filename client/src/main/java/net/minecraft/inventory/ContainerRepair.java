package net.minecraft.inventory;

import java.util.Map;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ContainerRepair extends Container {
    private static final Logger logger = LogManager.getLogger();
    private final IInventory outputSlot = new InventoryCraftResult();
    private final IInventory inputSlots = new InventoryBasic("Repair", true, 2) {
        @Override
        public void markDirty() {
            super.markDirty();
            ContainerRepair.this.onCraftMatrixChanged(this);
        }
    };
    private final World theWorld;
    private final BlockPos selfPosition;
    public int maximumCost;
    private int materialCost;
    private String repairedItemName;
    private final EntityPlayer thePlayer;

    public ContainerRepair(InventoryPlayer playerInventory, World worldIn, EntityPlayer player) {
        this(playerInventory, worldIn, BlockPos.ORIGIN, player);
    }

    public ContainerRepair(InventoryPlayer playerInventory, final World worldIn, final BlockPos blockPosIn, EntityPlayer player) {
        this.selfPosition = blockPosIn;
        this.theWorld = worldIn;
        this.thePlayer = player;
        this.addSlotToContainer(new Slot(this.inputSlots, 0, 27, 47));
        this.addSlotToContainer(new Slot(this.inputSlots, 1, 76, 47));
        this.addSlotToContainer(
            new Slot(this.outputSlot, 2, 134, 47) {
                @Override
                public boolean isItemValid(ItemStack stack) {
                    return false;
                }

                @Override
                public boolean canTakeStack(EntityPlayer playerIn) {
                    return (playerIn.capabilities.isCreativeMode || playerIn.experienceLevel >= ContainerRepair.this.maximumCost)
                        && ContainerRepair.this.maximumCost > 0
                        && this.getHasStack();
                }

                @Override
                public void onPickupFromSlot(EntityPlayer playerIn, ItemStack stack) {
                    if (!playerIn.capabilities.isCreativeMode) {
                        playerIn.addExperienceLevel(-ContainerRepair.this.maximumCost);
                    }

                    ContainerRepair.this.inputSlots.setInventorySlotContents(0, null);
                    if (ContainerRepair.this.materialCost > 0) {
                        ItemStack itemstack = ContainerRepair.this.inputSlots.getStackInSlot(1);
                        if (itemstack != null && itemstack.stackSize > ContainerRepair.this.materialCost) {
                            itemstack.stackSize = itemstack.stackSize - ContainerRepair.this.materialCost;
                            ContainerRepair.this.inputSlots.setInventorySlotContents(1, itemstack);
                        } else {
                            ContainerRepair.this.inputSlots.setInventorySlotContents(1, null);
                        }
                    } else {
                        ContainerRepair.this.inputSlots.setInventorySlotContents(1, null);
                    }

                    ContainerRepair.this.maximumCost = 0;
                    IBlockState iblockstate = worldIn.getBlockState(blockPosIn);
                    if (!playerIn.capabilities.isCreativeMode && !worldIn.isRemote && iblockstate.getBlock() == Blocks.anvil && playerIn.getRNG().nextFloat() < 0.12F) {
                        int l = iblockstate.getValue(BlockAnvil.DAMAGE);
                        if (++l > 2) {
                            worldIn.setBlockToAir(blockPosIn);
                            worldIn.playAuxSFX(1020, blockPosIn, 0);
                        } else {
                            worldIn.setBlockState(blockPosIn, iblockstate.withProperty(BlockAnvil.DAMAGE, l), 2);
                            worldIn.playAuxSFX(1021, blockPosIn, 0);
                        }
                    } else if (!worldIn.isRemote) {
                        worldIn.playAuxSFX(1021, blockPosIn, 0);
                    }
                }
            }
        );

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                this.addSlotToContainer(new Slot(playerInventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }

        for (int k = 0; k < 9; k++) {
            this.addSlotToContainer(new Slot(playerInventory, k, 8 + k * 18, 142));
        }
    }

    @Override
    public void onCraftMatrixChanged(IInventory inventoryIn) {
        super.onCraftMatrixChanged(inventoryIn);
        if (inventoryIn == this.inputSlots) {
            this.updateRepairOutput();
        }
    }

    public void updateRepairOutput() {
        boolean flag = false;
        boolean flag2 = true;
        boolean flag3 = true;
        boolean flag4 = true;
        byte byteValue = 2;
        boolean flag5 = true;
        boolean flag6 = true;
        ItemStack itemstack = this.inputSlots.getStackInSlot(0);
        this.maximumCost = 1;
        int i = 0;
        int l1 = 0;
        byte renameCost = 0;
        if (itemstack == null) {
            this.outputSlot.setInventorySlotContents(0, null);
            this.maximumCost = 0;
        } else {
            ItemStack itemstack1 = itemstack.copy();
            ItemStack itemstack2 = this.inputSlots.getStackInSlot(1);
            Map<Integer, Integer> map = EnchantmentHelper.getEnchantments(itemstack1);
            boolean isEnchantedBook = false;
            l1 = l1 + itemstack.getRepairCost() + (itemstack2 == null ? 0 : itemstack2.getRepairCost());
            this.materialCost = 0;
            if (itemstack2 != null) {
                isEnchantedBook = itemstack2.getItem() == Items.enchanted_book && Items.enchanted_book.getEnchantments(itemstack2).tagCount() > 0;
                if (itemstack1.isItemStackDamageable() && itemstack1.getItem().getIsRepairable(itemstack, itemstack2)) {
                    int j4 = Math.min(itemstack1.getItemDamage(), itemstack1.getMaxDamage() / 4);
                    if (j4 <= 0) {
                        this.outputSlot.setInventorySlotContents(0, null);
                        this.maximumCost = 0;
                        return;
                    }

                    int j;
                    for (j = 0; j4 > 0 && j < itemstack2.stackSize; j++) {
                        int k = itemstack1.getItemDamage() - j4;
                        itemstack1.setItemDamage(k);
                        i++;
                        j4 = Math.min(itemstack1.getItemDamage(), itemstack1.getMaxDamage() / 4);
                    }

                    this.materialCost = j;
                } else {
                    if (!isEnchantedBook && (itemstack1.getItem() != itemstack2.getItem() || !itemstack1.isItemStackDamageable())) {
                        this.outputSlot.setInventorySlotContents(0, null);
                        this.maximumCost = 0;
                        return;
                    }

                    if (itemstack1.isItemStackDamageable() && !isEnchantedBook) {
                        int l = itemstack.getMaxDamage() - itemstack.getItemDamage();
                        int i1 = itemstack2.getMaxDamage() - itemstack2.getItemDamage();
                        int j1 = i1 + itemstack1.getMaxDamage() * 12 / 100;
                        int k1 = l + j1;
                        int j2 = itemstack1.getMaxDamage() - k1;
                        if (j2 < 0) {
                            j2 = 0;
                        }

                        if (j2 < itemstack1.getMetadata()) {
                            itemstack1.setItemDamage(j2);
                            i += 2;
                        }
                    }

                    Map map1 = EnchantmentHelper.getEnchantments(itemstack2);

                    for (int l2 : (Iterable<Integer>)(Object)map1.keySet()) {
                        Enchantment enchantment = Enchantment.getEnchantmentById(l2);
                        if (enchantment != null) {
                            int l4 = map.getOrDefault(l2, 0);
                            int j5 = (Integer)map1.get(l2);
                            int k2;
                            if (l4 == j5) {
                                k2 = ++j5;
                            } else {
                                k2 = Math.max(j5, l4);
                            }

                            j5 = k2;
                            boolean flag1 = enchantment.canApply(itemstack);
                            if (this.thePlayer.capabilities.isCreativeMode || itemstack.getItem() == Items.enchanted_book) {
                                flag1 = true;
                            }

                            for (int i3 : (Iterable<Integer>)(Object)map.keySet()) {
                                if (i3 != l2 && !enchantment.canApplyTogether(Enchantment.getEnchantmentById(i3))) {
                                    flag1 = false;
                                    i++;
                                }
                            }

                            if (flag1) {
                                if (j5 > enchantment.getWeight()) {
                                    j5 = enchantment.getWeight();
                                }

                                map.put(l2, j5);
                                int i2 = 0;
                                switch (enchantment.getMinLevel()) {
                                    case 1:
                                        i2 = 8;
                                        break;
                                    case 2:
                                        i2 = 4;
                                    case 3:
                                    case 4:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    default:
                                        break;
                                    case 5:
                                        i2 = 2;
                                        break;
                                    case 10:
                                        i2 = 1;
                                }

                                if (isEnchantedBook) {
                                    i2 = Math.max(1, i2 / 2);
                                }

                                i += i2 * j5;
                            }
                        }
                    }
                }
            }

            if (StringUtils.isBlank(this.repairedItemName)) {
                if (itemstack.hasDisplayName()) {
                    renameCost = 1;
                    i += renameCost;
                    itemstack1.clearCustomName();
                }
            } else if (!this.repairedItemName.equals(itemstack.getDisplayName())) {
                renameCost = 1;
                i += renameCost;
                itemstack1.setStackDisplayName(this.repairedItemName);
            }

            this.maximumCost = l1 + i;
            if (i <= 0) {
                itemstack1 = null;
            }

            if (renameCost == i && renameCost > 0 && this.maximumCost >= 40) {
                this.maximumCost = 39;
            }

            if (this.maximumCost >= 40 && !this.thePlayer.capabilities.isCreativeMode) {
                itemstack1 = null;
            }

            if (itemstack1 != null) {
                int k4 = itemstack1.getRepairCost();
                if (itemstack2 != null && k4 < itemstack2.getRepairCost()) {
                    k4 = itemstack2.getRepairCost();
                }

                k4 = k4 * 2 + 1;
                itemstack1.setRepairCost(k4);
                EnchantmentHelper.setEnchantments(map, itemstack1);
            }

            this.outputSlot.setInventorySlotContents(0, itemstack1);
            this.detectAndSendChanges();
        }
    }

    @Override
    public void onCraftGuiOpened(ICrafting listener) {
        super.onCraftGuiOpened(listener);
        listener.sendProgressBarUpdate(this, 0, this.maximumCost);
    }

    @Override
    public void updateProgressBar(int id, int data) {
        if (id == 0) {
            this.maximumCost = data;
        }
    }

    @Override
    public void onContainerClosed(EntityPlayer playerIn) {
        super.onContainerClosed(playerIn);
        if (!this.theWorld.isRemote) {
            for (int i = 0; i < this.inputSlots.getSizeInventory(); i++) {
                ItemStack itemstack = this.inputSlots.removeStackFromSlot(i);
                if (itemstack != null) {
                    playerIn.dropPlayerItemWithRandomChoice(itemstack, false);
                }
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer playerIn) {
        return this.theWorld.getBlockState(this.selfPosition).getBlock() == Blocks.anvil
            && playerIn.getDistanceSq(this.selfPosition.getX() + 0.5, this.selfPosition.getY() + 0.5, this.selfPosition.getZ() + 0.5) <= 64.0;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer playerIn, int index) {
        ItemStack itemstack = null;
        Slot slot = this.inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            ItemStack itemstack1 = slot.getStack();
            itemstack = itemstack1.copy();
            if (index == 2) {
                if (!this.mergeItemStack(itemstack1, 3, 39, true)) {
                    return null;
                }

                slot.onSlotChange(itemstack1, itemstack);
            } else if (index != 0 && index != 1) {
                if (index >= 3 && index < 39 && !this.mergeItemStack(itemstack1, 0, 2, false)) {
                    return null;
                }
            } else if (!this.mergeItemStack(itemstack1, 3, 39, false)) {
                return null;
            }

            if (itemstack1.stackSize == 0) {
                slot.putStack(null);
            } else {
                slot.onSlotChanged();
            }

            if (itemstack1.stackSize == itemstack.stackSize) {
                return null;
            }

            slot.onPickupFromSlot(playerIn, itemstack1);
        }

        return itemstack;
    }

    public void updateItemName(String newName) {
        this.repairedItemName = newName;
        if (this.getSlot(2).getHasStack()) {
            ItemStack itemstack = this.getSlot(2).getStack();
            if (StringUtils.isBlank(newName)) {
                itemstack.clearCustomName();
            } else {
                itemstack.setStackDisplayName(this.repairedItemName);
            }
        }

        this.updateRepairOutput();
    }
}
