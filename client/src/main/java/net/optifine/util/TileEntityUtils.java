package net.optifine.util;

import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldNameable;

public class TileEntityUtils {
    public static String getTileEntityName(IBlockAccess var0, BlockPos var1) {
        TileEntity var2 = var0.getTileEntity(var1);
        return getTileEntityName(var2);
    }

    public static String getTileEntityName(TileEntity var0) {
        if (var0 instanceof IWorldNameable var1) {
            updateTileEntityName(var0);
            return !var1.hasCustomName() ? null : var1.getName();
        } else {
            return null;
        }
    }

    public static void updateTileEntityName(TileEntity var0) {
        BlockPos var1 = var0.getPos();
        String var2 = getTileEntityRawName(var0);
        if (var2 == null) {
            String var3 = getServerTileEntityRawName(var1);
            var3 = Config.normalize(var3);
            setTileEntityRawName(var0, var3);
        }
    }

    public static String getServerTileEntityRawName(BlockPos var0) {
        TileEntity var1 = IntegratedServerUtils.getTileEntity(var0);
        return var1 == null ? null : getTileEntityRawName(var1);
    }

    public static String getTileEntityRawName(TileEntity var0) {
        if (var0 instanceof TileEntityBeacon) {
            return ((TileEntityBeacon)var0).customName;
        } else if (var0 instanceof TileEntityBrewingStand) {
            return ((TileEntityBrewingStand)var0).customName;
        } else if (var0 instanceof TileEntityEnchantmentTable) {
            return ((TileEntityEnchantmentTable)var0).customName;
        } else if (var0 instanceof TileEntityFurnace) {
            return ((TileEntityFurnace)var0).furnaceCustomName;
        } else {
            return var0 instanceof IWorldNameable var1 && var1.hasCustomName() ? var1.getName() : null;
        }
    }

    public static boolean setTileEntityRawName(TileEntity var0, String var1) {
        if (var0 instanceof TileEntityBeacon) {
            ((TileEntityBeacon)var0).customName = var1;
            return true;
        } else if (var0 instanceof TileEntityBrewingStand) {
            ((TileEntityBrewingStand)var0).customName = var1;
            return true;
        } else if (var0 instanceof TileEntityEnchantmentTable) {
            ((TileEntityEnchantmentTable)var0).customName = var1;
            return true;
        } else if (var0 instanceof TileEntityFurnace) {
            ((TileEntityFurnace)var0).furnaceCustomName = var1;
            return true;
        } else if (var0 instanceof TileEntityChest) {
            ((TileEntityChest)var0).setCustomName(var1);
            return true;
        } else if (var0 instanceof TileEntityDispenser) {
            ((TileEntityDispenser)var0).setCustomName(var1);
            return true;
        } else if (var0 instanceof TileEntityHopper) {
            ((TileEntityHopper)var0).setCustomName(var1);
            return true;
        } else {
            return false;
        }
    }
}
