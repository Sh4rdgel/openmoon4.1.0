package net.optifine;

import com.moon.client.misc.MoonClass_cno;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.NbtTagValue;
import net.optifine.render.Blender;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;

public class CustomItems {
    private static CustomItemProperties[][] itemProperties = null;
    private static CustomItemProperties[][] enchantmentProperties = null;
    private static Map mapPotionIds = null;
    private static final ItemModelGenerator itemModelGenerator = new ItemModelGenerator();
    private static boolean useGlint = true;
    private static final boolean renderOffHand = false;
    public static final int MASK_POTION_SPLASH = 16384;
    public static final int MASK_POTION_NAME = 63;
    public static final int MASK_POTION_EXTENDED = 64;
    public static final String KEY_TEXTURE_OVERLAY = "texture.potion_overlay";
    public static final String KEY_TEXTURE_SPLASH = "texture.potion_bottle_splash";
    public static final String KEY_TEXTURE_DRINKABLE = "texture.potion_bottle_drinkable";
    public static final String DEFAULT_TEXTURE_OVERLAY = "items/potion_overlay";
    public static final String DEFAULT_TEXTURE_SPLASH = "items/potion_bottle_splash";
    public static final String DEFAULT_TEXTURE_DRINKABLE = "items/potion_bottle_drinkable";
    private static final int[][] EMPTY_INT2_ARRAY = new int[0][];
    private static final String TYPE_POTION_NORMAL = "normal";
    private static final String TYPE_POTION_SPLASH = "splash";
    private static final String TYPE_POTION_LINGER = "linger";

    public static void update() {
        itemProperties = null;
        enchantmentProperties = null;
        useGlint = true;
        if (Config.isEmissiveTextures()) {
            readCitProperties("mcpatcher/cit.properties");
            IResourcePack[] var0 = Config.getResourcePacks();

            for (int var1 = var0.length - 1; var1 >= 0; var1--) {
                IResourcePack var2 = var0[var1];
                update(var2);
            }

            update(Config.getDefaultResourcePack());
            if (itemProperties.length == 0) {
                itemProperties = null;
            }

            if (enchantmentProperties.length == 0) {
                enchantmentProperties = null;
            }
        }
    }

    private static void readCitProperties(String var0) {
        try {
            ResourceLocation var1 = new ResourceLocation(var0);
            InputStream var2 = Config.getResourceStream(var1);
            if (var2 == null) {
                return;
            }

            Config.warn("CustomItems: Loading " + var0);
            PropertiesOrdered var3 = new PropertiesOrdered();
            var3.load(var2);
            var2.close();
            useGlint = Config.parseBoolean(var3.getProperty("useGlint"), true);
        } catch (FileNotFoundException var4) {
        } catch (IOException var5) {
            var5.printStackTrace();
        }
    }

    private static void update(IResourcePack var0) {
        String[] var1 = ResUtils.collectFiles(var0, "mcpatcher/cit/", ".properties", null);
        Map var2 = makeAutoImageProperties(var0);
        if (var2.size() > 0) {
            Set var3 = var2.keySet();
            String[] var4 = (String[])var3.toArray(new String[0]);
            var1 = (String[])Config.addObjectsToArray(var1, var4);
        }

        Arrays.sort(var1);
        List var15 = makePropertyList(itemProperties);
        List var16 = makePropertyList(enchantmentProperties);

        for (String var8 : var1) {
            Config.warn("CustomItems: " + var8);

            try {
                CustomItemProperties var9 = null;
                if (var2.containsKey(var8)) {
                    var9 = (CustomItemProperties)var2.get(var8);
                }

                if (var9 == null) {
                    ResourceLocation var10 = new ResourceLocation(var8);
                    InputStream var11 = var0.getInputStream(var10);
                    if (var11 == null) {
                        Config.error("CustomItems file not found: " + var8);
                        continue;
                    }

                    PropertiesOrdered var12 = new PropertiesOrdered();
                    var12.load(var11);
                    var11.close();
                    var9 = new CustomItemProperties(var12, var8);
                }

                if (var9.isValid(var8)) {
                    addToItemList(var9, var15);
                    addToEnchantmentList(var9, var16);
                }
            } catch (FileNotFoundException var13) {
                Config.error("CustomItems file not found: " + var8);
            } catch (Exception var14) {
                var14.printStackTrace();
            }
        }

        itemProperties = propertyListToArray(var15);
        enchantmentProperties = propertyListToArray(var16);
        Comparator var17 = getPropertiesComparator();

        for (CustomItemProperties[] var24 : itemProperties) {
            if (var24 != null) {
                Arrays.sort(var24, var17);
            }
        }

        for (CustomItemProperties[] var25 : enchantmentProperties) {
            if (var25 != null) {
                Arrays.sort(var25, var17);
            }
        }
    }

    private static Comparator getPropertiesComparator() {
        return (var0, var1) -> {
            CustomItemProperties var2 = (CustomItemProperties)var0;
            CustomItemProperties var3 = (CustomItemProperties)var1;
            return var2.layer != var3.layer
                ? var2.layer - var3.layer
                : (
                    var2.weight != var3.weight
                        ? var3.weight - var2.weight
                        : (!var2.basePath.equals(var3.basePath) ? var2.basePath.compareTo(var3.basePath) : var2.name.compareTo(var3.name))
                );
        };
    }

    public static void updateIcons(TextureMap var0) {
        for (CustomItemProperties var2 : getAllProperties()) {
            var2.updateIcons(var0);
        }
    }

    public static void loadModels(ModelBakery var0) {
        for (CustomItemProperties var2 : getAllProperties()) {
            var2.loadModels(var0);
        }
    }

    public static void updateModels() {
        for (CustomItemProperties var1 : getAllProperties()) {
            if (var1.type == 1) {
                TextureMap var2 = Minecraft.getMinecraft().getTextureMapBlocks();
                var1.updateModelTexture(var2, itemModelGenerator);
                var1.updateModelsFull();
            }
        }
    }

    private static List<CustomItemProperties> getAllProperties() {
        ArrayList var0 = new ArrayList();
        addAll(itemProperties, var0);
        addAll(enchantmentProperties, var0);
        return var0;
    }

    private static void addAll(CustomItemProperties[][] var0, List<CustomItemProperties> var1) {
        if (var0 != null) {
            for (CustomItemProperties[] var5 : var0) {
                if (var5 != null) {
                    for (CustomItemProperties var9 : var5) {
                        if (var9 != null) {
                            var1.add(var9);
                        }
                    }
                }
            }
        }
    }

    private static Map makeAutoImageProperties(IResourcePack var0) {
        HashMap var1 = new HashMap();
        var1.putAll(makePotionImageProperties(var0, "normal", Item.getIdFromItem(Items.potionitem)));
        var1.putAll(makePotionImageProperties(var0, "splash", Item.getIdFromItem(Items.potionitem)));
        var1.putAll(makePotionImageProperties(var0, "linger", Item.getIdFromItem(Items.potionitem)));
        return var1;
    }

    private static Map makePotionImageProperties(IResourcePack var0, String var1, int var2) {
        HashMap var3 = new HashMap();
        String var4 = var1 + "/";
        String[] var5 = new String[]{"mcpatcher/cit/potion/" + var4, "mcpatcher/cit/Potion/" + var4};
        String[] var6 = new String[]{".png"};
        String[] var7 = ResUtils.collectFiles(var0, var5, var6);

        for (String var11 : var7) {
            String var12 = StrUtils.removePrefixSuffix(var11, var5, var6);
            Properties var13 = makePotionProperties(var12, var1, var2, var11);
            if (var13 != null) {
                String var14 = StrUtils.removeSuffix(var11, var6) + ".properties";
                CustomItemProperties var15 = new CustomItemProperties(var13, var14);
                var3.put(var14, var15);
            }
        }

        return var3;
    }

    private static Properties makePotionProperties(String var0, String var1, int var2, String var3) {
        if (StrUtils.endsWith(var0, new String[]{"_n", "_s"})) {
            return null;
        }

        if (var0.equals("empty") && var1.equals("normal")) {
            var2 = Item.getIdFromItem(Items.glass_bottle);
            PropertiesOrdered var9 = new PropertiesOrdered();
            var9.put("type", "item");
            var9.put("items", var2 + "");
            return var9;
        }

        int[] var4 = (int[])getMapPotionIds().get(var0);
        if (var4 == null) {
            Config.error("Potion not found for image: " + var3);
            return null;
        }

        StringBuilder var5 = new StringBuilder();

        for (int var6 = 0; var6 < var4.length; var6++) {
            int var7 = var4[var6];
            if (var1.equals("splash")) {
                var7 |= 16384;
            }

            if (var6 > 0) {
                var5.append(" ");
            }

            var5.append(var7);
        }

        int var10 = 16447;
        if (var0.equals("water") || var0.equals("mundane")) {
            var10 |= 64;
        }

        PropertiesOrdered var11 = new PropertiesOrdered();
        var11.put("type", "item");
        var11.put("items", var2 + "");
        var11.put("damage", var5 + "");
        var11.put("damageMask", var10 + "");
        if (var1.equals("splash")) {
            var11.put("texture.potion_bottle_splash", var0);
        } else {
            var11.put("texture.potion_bottle_drinkable", var0);
        }

        return var11;
    }

    private static Map getMapPotionIds() {
        if (mapPotionIds == null) {
            mapPotionIds = new LinkedHashMap();
            mapPotionIds.put("water", getPotionId(0, 0));
            mapPotionIds.put("awkward", getPotionId(0, 1));
            mapPotionIds.put("thick", getPotionId(0, 2));
            mapPotionIds.put("potent", getPotionId(0, 3));
            mapPotionIds.put("regeneration", getPotionIds(1));
            mapPotionIds.put("movespeed", getPotionIds(2));
            mapPotionIds.put("fireresistance", getPotionIds(3));
            mapPotionIds.put("poison", getPotionIds(4));
            mapPotionIds.put("heal", getPotionIds(5));
            mapPotionIds.put("nightvision", getPotionIds(6));
            mapPotionIds.put("clear", getPotionId(7, 0));
            mapPotionIds.put("bungling", getPotionId(7, 1));
            mapPotionIds.put("charming", getPotionId(7, 2));
            mapPotionIds.put("rank", getPotionId(7, 3));
            mapPotionIds.put("weakness", getPotionIds(8));
            mapPotionIds.put("damageboost", getPotionIds(9));
            mapPotionIds.put("moveslowdown", getPotionIds(10));
            mapPotionIds.put("leaping", getPotionIds(11));
            mapPotionIds.put("harm", getPotionIds(12));
            mapPotionIds.put("waterbreathing", getPotionIds(13));
            mapPotionIds.put("invisibility", getPotionIds(14));
            mapPotionIds.put("thin", getPotionId(15, 0));
            mapPotionIds.put("debonair", getPotionId(15, 1));
            mapPotionIds.put("sparkling", getPotionId(15, 2));
            mapPotionIds.put("stinky", getPotionId(15, 3));
            mapPotionIds.put("mundane", getPotionId(0, 4));
            mapPotionIds.put("speed", mapPotionIds.get("movespeed"));
            mapPotionIds.put("fire_resistance", mapPotionIds.get("fireresistance"));
            mapPotionIds.put("instant_health", mapPotionIds.get("heal"));
            mapPotionIds.put("night_vision", mapPotionIds.get("nightvision"));
            mapPotionIds.put("strength", mapPotionIds.get("damageboost"));
            mapPotionIds.put("slowness", mapPotionIds.get("moveslowdown"));
            mapPotionIds.put("instant_damage", mapPotionIds.get("harm"));
            mapPotionIds.put("water_breathing", mapPotionIds.get("waterbreathing"));
        }

        return mapPotionIds;
    }

    private static int[] getPotionIds(int var0) {
        return new int[]{var0, var0 + 16, var0 + 32, var0 + 48};
    }

    private static int[] getPotionId(int var0, int var1) {
        return new int[]{var0 + var1 * 16};
    }

    private static int getPotionNameDamage(String var0) {
        String var1 = "potion." + var0;
        Potion[] var2 = Potion.potionTypes;

        for (Potion var6 : var2) {
            if (var6 != null) {
                String var7 = var6.getName();
                if (var1.equals(var7)) {
                    return var6.getId();
                }
            }
        }

        return -1;
    }

    private static List makePropertyList(CustomItemProperties[][] var0) {
        ArrayList var1 = new ArrayList();
        if (var0 != null) {
            for (CustomItemProperties[] var5 : var0) {
                ArrayList var6 = null;
                if (var5 != null) {
                    var6 = new ArrayList<>(Arrays.asList(var5));
                }

                var1.add(var6);
            }
        }

        return var1;
    }

    private static CustomItemProperties[][] propertyListToArray(List var0) {
        CustomItemProperties[][] var1 = new CustomItemProperties[var0.size()][];

        for (int var2 = 0; var2 < var0.size(); var2++) {
            List var3 = (List)var0.get(var2);
            if (var3 != null) {
                CustomItemProperties[] var4 = (CustomItemProperties[])var3.toArray(new CustomItemProperties[0]);
                Arrays.sort(var4, new CustomItemsComparator());
                var1[var2] = var4;
            }
        }

        return var1;
    }

    private static void addToItemList(CustomItemProperties var0, List var1) {
        if (var0.items != null) {
            for (int var2 = 0; var2 < var0.items.length; var2++) {
                int var3 = var0.items[var2];
                if (var3 <= 0) {
                    Config.error("Invalid item ID: " + var3);
                } else {
                    addToList(var0, var1, var3);
                }
            }
        }
    }

    private static void addToEnchantmentList(CustomItemProperties var0, List var1) {
        if (var0.type == 2 && var0.enchantmentIds != null) {
            for (int var2 = 0; var2 < 256; var2++) {
                if (var0.enchantmentIds.isInRange(var2)) {
                    addToList(var0, var1, var2);
                }
            }
        }
    }

    private static void addToList(CustomItemProperties var0, List var1, int var2) {
        while (var2 >= var1.size()) {
            var1.add(null);
        }

        List var3 = (List)var1.get(var2);
        if (var3 == null) {
            var3 = new ArrayList();
            var1.set(var2, var3);
        }

        var3.add(var0);
    }

    public static IBakedModel getCustomItemModel(ItemStack var0, IBakedModel var1, ResourceLocation var2, boolean var3) {
        if (!var3 && var1.isGui3d()) {
            return var1;
        }

        if (itemProperties == null) {
            return var1;
        }

        CustomItemProperties var4 = h(var0, 1);
        if (var4 == null) {
            return var1;
        }

        IBakedModel var5 = var4.getBakedModel(var2, var3);
        return var5 != null ? var5 : var1;
    }

    public static boolean bindCustomArmorTexture(ItemStack var0, int var1, String var2) {
        if (itemProperties == null) {
            return false;
        }

        ResourceLocation var3 = getCustomArmorLocation(var0, var1, var2);
        if (var3 == null) {
            return false;
        }

        Config.getTextureManager().bindTexture(var3);
        return true;
    }

    private static ResourceLocation getCustomArmorLocation(ItemStack var0, int var1, String var2) {
        CustomItemProperties var3 = h(var0, 3);
        if (var3 == null) {
            return null;
        }

        if (var3.mapTextureLocations == null) {
            return var3.textureLocation;
        }

        if (var0.getItem() instanceof ItemArmor var5) {
            String var6 = var5.getArmorMaterial().getName();
            StringBuilder var7 = new StringBuilder();
            var7.append("texture.");
            var7.append(var6);
            var7.append("_layer_");
            var7.append(var1);
            if (var2 != null) {
                var7.append("_");
                var7.append(var2);
            }

            String var8 = var7.toString();
            ResourceLocation var9 = (ResourceLocation)var3.mapTextureLocations.get(var8);
            return var9 == null ? var3.textureLocation : var9;
        } else {
            return null;
        }
    }

    private static CustomItemProperties h(ItemStack var0, int var1) {
        if (itemProperties == null || var0 == null) {
            return null;
        }

        if (var1 >= 0 && var1 < 4) {
            CustomItemProperties[][] var2 = itemProperties;
            long var3 = System.nanoTime();
            MoonClass_cno var5 = var0.customItemsCache;
            if (var5 == null) {
                var5 = new MoonClass_cno();
                var0.customItemsCache = var5;
                var5.b(var2, var0, var3);
            } else if (!var5.a(var2, var0, var3)) {
                var5.b(var2, var0, var3);
            }

            if (!var5.jq(var1)) {
                var5.a(var1, getCustomItemProperties(var0, var1));
            }

            return var5.jr(var1);
        } else {
            return getCustomItemProperties(var0, var1);
        }
    }

    private static CustomItemProperties getCustomItemProperties(ItemStack var0, int var1) {
        if (itemProperties == null) {
            return null;
        }

        if (var0 == null) {
            return null;
        }

        Item var2 = var0.getItem();
        int var3 = Item.getIdFromItem(var2);
        if (var3 >= 0 && var3 < itemProperties.length) {
            CustomItemProperties[] var4 = itemProperties[var3];
            if (var4 != null) {
                for (CustomItemProperties var8 : var4) {
                    if (var8.type == var1 && matchesProperties(var8, var0, null)) {
                        return var8;
                    }
                }
            }
        }

        return null;
    }

    private static boolean matchesProperties(CustomItemProperties var0, ItemStack var1, int[][] var2) {
        Item var3 = var1.getItem();
        if (var0.damage != null) {
            int var4 = var1.getItemDamage();
            if (var0.damageMask != 0) {
                var4 &= var0.damageMask;
            }

            if (var0.damagePercent) {
                int var5 = var3.getItemStackLimit();
                var4 = (int)((double)(var4 * 100) / var5);
            }

            if (!var0.damage.isInRange(var4)) {
                return false;
            }
        }

        if (var0.stackSize != null && !var0.stackSize.isInRange(var1.stackSize)) {
            return false;
        }

        int[][] var11 = var2;
        if (var0.enchantmentIds != null) {
            if (var2 == null) {
                var11 = getEnchantmentIdLevels(var1);
            }

            boolean var12 = false;

            for (int[] var9 : var11) {
                int var10 = var9[0];
                if (var0.enchantmentIds.isInRange(var10)) {
                    var12 = true;
                    break;
                }
            }

            if (!var12) {
                return false;
            }
        }

        if (var0.enchantmentLevels != null) {
            if (var11 == null) {
                var11 = getEnchantmentIdLevels(var1);
            }

            boolean var13 = false;

            for (int[] var20 : var11) {
                int var21 = var20[1];
                if (var0.enchantmentLevels.isInRange(var21)) {
                    var13 = true;
                    break;
                }
            }

            if (!var13) {
                return false;
            }
        }

        if (var0.nbtTagValues != null) {
            NBTTagCompound var14 = var1.getTagCompound();

            for (int var16 = 0; var16 < var0.nbtTagValues.length; var16++) {
                NbtTagValue var18 = var0.nbtTagValues[var16];
                if (!var18.matches(var14)) {
                    return false;
                }
            }
        }

        if (var0.hand != 0) {
            if (var0.hand == 1) {
            }

            return var0.hand != 2;
        } else {
            return true;
        }
    }

    private static int[][] getEnchantmentIdLevels(ItemStack var0) {
        Item var1 = var0.getItem();
        NBTTagList var2 = var1 == Items.enchanted_book ? Items.enchanted_book.getEnchantments(var0) : var0.getEnchantmentTagList();
        if (var2 != null && var2.tagCount() > 0) {
            int[][] var3 = new int[var2.tagCount()][2];

            for (int var4 = 0; var4 < var2.tagCount(); var4++) {
                NBTTagCompound var5 = var2.getCompoundTagAt(var4);
                short var6 = var5.getShort("id");
                short var7 = var5.getShort("lvl");
                var3[var4][0] = var6;
                var3[var4][1] = var7;
            }

            return var3;
        } else {
            return EMPTY_INT2_ARRAY;
        }
    }

    public static boolean renderCustomEffect(RenderItem var0, ItemStack var1, IBakedModel var2) {
        if (enchantmentProperties == null) {
            return false;
        }

        if (var1 == null) {
            return false;
        }

        int[][] var3 = getEnchantmentIdLevels(var1);
        if (var3.length == 0) {
            return false;
        }

        HashSet var4 = null;
        boolean var5 = false;
        TextureManager var6 = Config.getTextureManager();

        for (int[] var10 : var3) {
            int var11 = var10[0];
            if (var11 >= 0 && var11 < enchantmentProperties.length) {
                CustomItemProperties[] var12 = enchantmentProperties[var11];
                if (var12 != null) {
                    for (CustomItemProperties var16 : var12) {
                        if (var4 == null) {
                            var4 = new HashSet();
                        }

                        if (var4.add(var11) && matchesProperties(var16, var1, var3) && var16.textureLocation != null) {
                            var6.bindTexture(var16.textureLocation);
                            float var17 = var16.getTextureWidth(var6);
                            if (!var5) {
                                var5 = true;
                                GlStateManager.depthMask(false);
                                GlStateManager.clear(514);
                                GlStateManager.disablePolygonOffset();
                                GlStateManager.cullFace(5890);
                            }

                            Blender.setupBlend(var16.blend, 1.0F);
                            GlStateManager.pushMatrix();
                            GlStateManager.scale(var17 / 2.0F, var17 / 2.0F, var17 / 2.0F);
                            float var18 = var16.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                            GlStateManager.translate(var18, 0.0F, 0.0F);
                            GlStateManager.rotate(var16.rotation, 0.0F, 0.0F, 1.0F);
                            var0.renderModel(var2, -1);
                            GlStateManager.popMatrix();
                        }
                    }
                }
            }
        }

        if (var5) {
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.cullFace(5888);
            GlStateManager.enablePolygonOffset();
            GlStateManager.clear(515);
            GlStateManager.depthMask(true);
            var6.bindTexture(TextureMap.locationBlocksTexture);
        }

        return var5;
    }

    public static boolean renderCustomArmorEffect(
        EntityLivingBase var0, ItemStack var1, ModelBase var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
    ) {
        if (enchantmentProperties == null) {
            return false;
        }

        if (Config.isShowGlErrors() && Shaders.isShadowPass) {
            return false;
        }

        if (var1 == null) {
            return false;
        }

        int[][] var10 = getEnchantmentIdLevels(var1);
        if (var10.length == 0) {
            return false;
        }

        HashSet var11 = null;
        boolean var12 = false;
        TextureManager var13 = Config.getTextureManager();

        for (int[] var17 : var10) {
            int var18 = var17[0];
            if (var18 >= 0 && var18 < enchantmentProperties.length) {
                CustomItemProperties[] var19 = enchantmentProperties[var18];
                if (var19 != null) {
                    for (CustomItemProperties var23 : var19) {
                        if (var11 == null) {
                            var11 = new HashSet();
                        }

                        if (var11.add(var18) && matchesProperties(var23, var1, var10) && var23.textureLocation != null) {
                            var13.bindTexture(var23.textureLocation);
                            float var24 = var23.getTextureWidth(var13);
                            if (!var12) {
                                var12 = true;
                                if (Config.isShowGlErrors()) {
                                    ShadersRender.beaconBeamStartQuad2();
                                }

                                GlStateManager.enableBlend();
                                GlStateManager.clear(514);
                                GlStateManager.depthMask(false);
                            }

                            Blender.setupBlend(var23.blend, 1.0F);
                            GlStateManager.disablePolygonOffset();
                            GlStateManager.cullFace(5890);
                            GlStateManager.loadIdentity();
                            GlStateManager.rotate(var23.rotation, 0.0F, 0.0F, 1.0F);
                            float var25 = var24 / 8.0F;
                            GlStateManager.scale(var25, var25 / 2.0F, var25);
                            float var26 = var23.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                            GlStateManager.translate(0.0F, var26, 0.0F);
                            GlStateManager.cullFace(5888);
                            var2.render(var0, var3, var4, var6, var7, var8, var9);
                        }
                    }
                }
            }
        }

        if (var12) {
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.cullFace(5890);
            GlStateManager.loadIdentity();
            GlStateManager.cullFace(5888);
            GlStateManager.enablePolygonOffset();
            GlStateManager.depthMask(true);
            GlStateManager.clear(515);
            GlStateManager.disableBlend();
            if (Config.isShowGlErrors()) {
                ShadersRender.beginBlockDamage();
            }
        }

        return var12;
    }

    public static boolean isUseGlint() {
        return useGlint;
    }
}
