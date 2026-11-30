package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.optifine.override.PlayerControllerOF;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;

public class CustomGuis {
    private static final Minecraft mc = Config.getMinecraft();
    private static PlayerControllerOF playerControllerOF = null;
    private static CustomGuiProperties[][] guiProperties = null;
    public static boolean isChristmas = isChristmas();

    public static ResourceLocation getTextureLocation(ResourceLocation var0) {
        if (guiProperties == null) {
            return var0;
        }

        GuiScreen var1 = mc.currentScreen;
        if (!(var1 instanceof GuiContainer)) {
            return var0;
        }

        if (!var0.getResourceDomain().equals("minecraft") || !var0.getResourcePath().startsWith("textures/gui/")) {
            return var0;
        }

        if (playerControllerOF == null) {
            return var0;
        }

        WorldClient var2 = mc.theWorld;
        if (var2 == null) {
            return var0;
        }

        if (var1 instanceof GuiContainerCreative) {
            return getTexturePos(CustomGuiProperties.EnumContainer.CREATIVE, mc.thePlayer.getPosition(), var2, var0, var1);
        }

        if (var1 instanceof GuiInventory) {
            return getTexturePos(CustomGuiProperties.EnumContainer.INVENTORY, mc.thePlayer.getPosition(), var2, var0, var1);
        }

        BlockPos var3 = playerControllerOF.getLastClickBlockPos();
        if (var3 != null) {
            if (var1 instanceof GuiRepair) {
                return getTexturePos(CustomGuiProperties.EnumContainer.ANVIL, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiBeacon) {
                return getTexturePos(CustomGuiProperties.EnumContainer.BEACON, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiBrewingStand) {
                return getTexturePos(CustomGuiProperties.EnumContainer.BREWING_STAND, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiChest) {
                return getTexturePos(CustomGuiProperties.EnumContainer.CHEST, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiCrafting) {
                return getTexturePos(CustomGuiProperties.EnumContainer.CRAFTING, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiDispenser) {
                return getTexturePos(CustomGuiProperties.EnumContainer.DISPENSER, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiEnchantment) {
                return getTexturePos(CustomGuiProperties.EnumContainer.ENCHANTMENT, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiFurnace) {
                return getTexturePos(CustomGuiProperties.EnumContainer.FURNACE, var3, var2, var0, var1);
            }

            if (var1 instanceof GuiHopper) {
                return getTexturePos(CustomGuiProperties.EnumContainer.HOPPER, var3, var2, var0, var1);
            }
        }

        Entity var4 = playerControllerOF.getLastClickEntity();
        if (var4 != null) {
            if (var1 instanceof GuiScreenHorseInventory) {
                return getTextureEntity(CustomGuiProperties.EnumContainer.HORSE, var4, var2, var0);
            }

            if (var1 instanceof GuiMerchant) {
                return getTextureEntity(CustomGuiProperties.EnumContainer.VILLAGER, var4, var2, var0);
            }
        }

        return var0;
    }

    private static ResourceLocation getTexturePos(
        CustomGuiProperties.EnumContainer var0, BlockPos var1, IBlockAccess var2, ResourceLocation var3, GuiScreen var4
    ) {
        CustomGuiProperties[] var5 = guiProperties[var0.ordinal()];
        if (var5 != null) {
            for (CustomGuiProperties var9 : var5) {
                if (var9.matchesPos(var0, var1, var2, var4)) {
                    return var9.getTextureLocation(var3);
                }
            }
        }

        return var3;
    }

    private static ResourceLocation getTextureEntity(CustomGuiProperties.EnumContainer var0, Entity var1, IBlockAccess var2, ResourceLocation var3) {
        CustomGuiProperties[] var4 = guiProperties[var0.ordinal()];
        if (var4 != null) {
            for (CustomGuiProperties var8 : var4) {
                if (var8.matchesEntity(var0, var1, var2)) {
                    return var8.getTextureLocation(var3);
                }
            }
        }

        return var3;
    }

    public static void update() {
        guiProperties = null;
        if (Config.isSmoothWorld()) {
            ArrayList var0 = new ArrayList();
            IResourcePack[] var1 = Config.getResourcePacks();

            for (int var2 = var1.length - 1; var2 >= 0; var2--) {
                IResourcePack var3 = var1[var2];
                update(var3, var0);
            }

            guiProperties = propertyListToArray(var0);
        }
    }

    private static CustomGuiProperties[][] propertyListToArray(List<List<CustomGuiProperties>> var0) {
        if (var0.isEmpty()) {
            return null;
        }

        CustomGuiProperties[][] var1 = new CustomGuiProperties[CustomGuiProperties.EnumContainer.VALUES.length][];

        for (int var2 = 0; var2 < var1.length; var2++) {
            if (var0.size() > var2) {
                List var3 = (List)var0.get(var2);
                if (var3 != null) {
                    CustomGuiProperties[] var4 = (CustomGuiProperties[])var3.toArray(new CustomGuiProperties[0]);
                    var1[var2] = var4;
                }
            }
        }

        return var1;
    }

    private static void update(IResourcePack var0, List<List<CustomGuiProperties>> x) {
        String[] var2 = ResUtils.collectFiles(var0, "optifine/gui/container/", ".properties", null);
        Arrays.sort(var2);

        for (String var6 : var2) {
            Config.warn("CustomGuis: " + var6);

            try {
                ResourceLocation var7 = new ResourceLocation(var6);
                InputStream var8 = var0.getInputStream(var7);
                if (var8 == null) {
                    Config.error("CustomGuis file not found: " + var6);
                } else {
                    PropertiesOrdered var9 = new PropertiesOrdered();
                    var9.load(var8);
                    var8.close();
                    CustomGuiProperties var10 = new CustomGuiProperties(var9, var6);
                    if (var10.isValid(var6)) {
                        addToList(var10, x);
                    }
                }
            } catch (FileNotFoundException var11) {
                Config.error("CustomGuis file not found: " + var6);
            } catch (Exception var12) {
                var12.printStackTrace();
            }
        }
    }

    private static void addToList(CustomGuiProperties var0, List<List<CustomGuiProperties>> var1) {
        if (var0.getContainer() == null) {
            warn("Invalid container: " + var0.getContainer());
        } else {
            int var2 = var0.getContainer().ordinal();

            while (var1.size() <= var2) {
                var1.add(null);
            }

            List var3 = (List)var1.get(var2);
            if (var3 == null) {
                var3 = new ArrayList();
                var1.set(var2, var3);
            }

            var3.add(var0);
        }
    }

    public static PlayerControllerOF getPlayerControllerOF() {
        return playerControllerOF;
    }

    public static void setPlayerControllerOF(PlayerControllerOF var0) {
        playerControllerOF = var0;
    }

    private static boolean isChristmas() {
        Calendar var0 = Calendar.getInstance();
        return var0.get(2) + 1 == 12 && var0.get(5) >= 24 && var0.get(5) <= 26;
    }

    private static void warn(String var0) {
        Config.error("[CustomGuis] " + var0);
    }
}
