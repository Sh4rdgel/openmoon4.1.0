package net.minecraft.command;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class CommandReplaceItem extends CommandBase {
    private static final Map<String, Integer> SHORTCUTS = Maps.newHashMap();

    @Override
    public String getCommandName() {
        return "replaceitem";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "commands.replaceitem.usage";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 1) {
            throw new WrongUsageException("commands.replaceitem.usage");
        }

        boolean flag;
        if (args[0].equals("entity")) {
            flag = false;
        } else {
            if (!args[0].equals("block")) {
                throw new WrongUsageException("commands.replaceitem.usage");
            }

            flag = true;
        }

        int i;
        if (flag) {
            if (args.length < 6) {
                throw new WrongUsageException("commands.replaceitem.block.usage");
            }

            i = 4;
        } else {
            if (args.length < 4) {
                throw new WrongUsageException("commands.replaceitem.entity.usage");
            }

            i = 2;
        }

        int j = this.getSlotForShortcut(args[i++]);

        Item item;
        try {
            item = getItemByText(sender, args[i]);
        } catch (NumberInvalidException numberinvalidexception) {
            if (Block.getBlockFromName(args[i]) != Blocks.air) {
                throw numberinvalidexception;
            }

            item = null;
        }

        i++;
        int k = args.length > i ? parseInt(args[i++], 1, 64) : 1;
        int l = args.length > i ? parseInt(args[i++]) : 0;
        ItemStack itemstack = new ItemStack(item, k, l);
        if (args.length > i) {
            String s = getChatComponentFromNthArg(sender, args, i).getUnformattedText();

            try {
                itemstack.setTagCompound(JsonToNBT.getTagFromJson(s));
            } catch (NBTException nbtexception) {
                throw new CommandException("commands.replaceitem.tagError", nbtexception.getMessage());
            }
        }

        if (itemstack.getItem() == null) {
            itemstack = null;
        }

        if (flag) {
            sender.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, 0);
            BlockPos blockpos = parseBlockPos(sender, args, 1, false);
            World world = sender.getEntityWorld();
            if (!(world.getTileEntity(blockpos) instanceof IInventory iinventory)) {
                throw new CommandException("commands.replaceitem.noContainer", blockpos.getX(), blockpos.getY(), blockpos.getZ());
            }

            if (j >= 0 && j < iinventory.getSizeInventory()) {
                iinventory.setInventorySlotContents(j, itemstack);
            }
        } else {
            Entity entity = getEntity(sender, args[1]);
            sender.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, 0);
            if (entity instanceof EntityPlayer) {
                ((EntityPlayer)entity).inventoryContainer.detectAndSendChanges();
            }

            if (!entity.replaceItemInInventory(j, itemstack)) {
                throw new CommandException("commands.replaceitem.failed", j, k, itemstack == null ? "Air" : itemstack.getChatComponent());
            }

            if (entity instanceof EntityPlayer) {
                ((EntityPlayer)entity).inventoryContainer.detectAndSendChanges();
            }
        }

        sender.setCommandStat(CommandResultStats.Type.AFFECTED_ITEMS, k);
        notifyOperators(sender, this, "commands.replaceitem.success", j, k, itemstack == null ? "Air" : itemstack.getChatComponent());
    }

    private int getSlotForShortcut(String shortcut) throws CommandException {
        if (!SHORTCUTS.containsKey(shortcut)) {
            throw new CommandException("commands.generic.parameter.invalid", shortcut);
        } else {
            return SHORTCUTS.get(shortcut);
        }
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
        return args.length == 1
            ? getListOfStringsMatchingLastWord(args, "entity", "block")
            : (
                args.length == 2 && args[0].equals("entity")
                    ? getListOfStringsMatchingLastWord(args, this.getUsernames())
                    : (
                        args.length >= 2 && args.length <= 4 && args[0].equals("block")
                            ? func_181043_b(args, 1, pos)
                            : (
                                (args.length != 3 || !args[0].equals("entity")) && (args.length != 5 || !args[0].equals("block"))
                                    ? (
                                        args.length == 4 && args[0].equals("entity") || args.length == 6 && args[0].equals("block")
                                            ? getListOfStringsMatchingLastWord(args, Item.itemRegistry.getKeys())
                                            : null
                                    )
                                    : getListOfStringsMatchingLastWord(args, SHORTCUTS.keySet())
                            )
                    )
            );
    }

    protected String[] getUsernames() {
        return MinecraftServer.getServer().getAllUsernames();
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return args.length > 0 && args[0].equals("entity") && index == 1;
    }

    static {
        for (int containerSlot = 0; containerSlot < 54; containerSlot++) {
            SHORTCUTS.put("slot.container." + containerSlot, containerSlot);
        }

        for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
            SHORTCUTS.put("slot.hotbar." + hotbarSlot, hotbarSlot);
        }

        for (int inventorySlot = 0; inventorySlot < 27; inventorySlot++) {
            SHORTCUTS.put("slot.inventory." + inventorySlot, 9 + inventorySlot);
        }

        for (int enderChestSlot = 0; enderChestSlot < 27; enderChestSlot++) {
            SHORTCUTS.put("slot.enderchest." + enderChestSlot, 200 + enderChestSlot);
        }

        for (int villagerSlot = 0; villagerSlot < 8; villagerSlot++) {
            SHORTCUTS.put("slot.villager." + villagerSlot, 300 + villagerSlot);
        }

        for (int horseSlot = 0; horseSlot < 15; horseSlot++) {
            SHORTCUTS.put("slot.horse." + horseSlot, 500 + horseSlot);
        }

        SHORTCUTS.put("slot.weapon", 99);
        SHORTCUTS.put("slot.armor.head", 103);
        SHORTCUTS.put("slot.armor.chest", 102);
        SHORTCUTS.put("slot.armor.legs", 101);
        SHORTCUTS.put("slot.armor.feet", 100);
        SHORTCUTS.put("slot.horse.saddle", 400);
        SHORTCUTS.put("slot.horse.armor", 401);
        SHORTCUTS.put("slot.horse.chest", 499);
    }
}
