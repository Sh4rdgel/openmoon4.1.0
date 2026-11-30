package com.moon.client.target;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import com.moon.client.mc.Item_bqh;
import com.moon.client.module.MoonClass_lw;
import com.moon.client.setting.MoonClass_ym;
import java.util.List;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public enum SwordEnum_ze implements MoonClass_ym {
    SWORD("Sword", true, List.of(SwordEnum_ze.SpriteData_a.of("items/diamond_sword")), stack -> stack.getItem() instanceof ItemSword),
    BOW("Bow", true, List.of(SwordEnum_ze.SpriteData_a.of("items/bow_standby")), stack -> stack.getItem() instanceof ItemBow),
    PICKAXE("Pickaxe", true, List.of(SwordEnum_ze.SpriteData_a.of("items/diamond_pickaxe")), stack -> stack.getItem() instanceof ItemPickaxe),
    AXE("Axe", true, List.of(SwordEnum_ze.SpriteData_a.of("items/diamond_axe")), stack -> stack.getItem() instanceof ItemAxe),
    SHOVEL("Shovel", true, List.of(SwordEnum_ze.SpriteData_a.of("items/diamond_shovel")), stack -> stack.getItem() instanceof ItemSpade),
    FISHING_ROD("Fishing Rod", true, List.of(SwordEnum_ze.SpriteData_a.of("items/fishing_rod_uncast")), stack -> stack.getItem() instanceof ItemFishingRod),
    BLOCKS(
        "Blocks",
        false,
        List.of(SwordEnum_ze.SpriteData_a.cube("blocks/planks_oak")),
        stack -> stack.getItem() instanceof ItemBlock itemBlock && MoonClass_lw.b(itemBlock.getBlock())
    ),
    GOLDEN_APPLE("Golden Apple", true, List.of(SwordEnum_ze.SpriteData_a.of("items/apple_golden")), stack -> stack.getItem() instanceof ItemAppleGold),
    ENDER_PEARL("Ender Pearl", true, List.of(SwordEnum_ze.SpriteData_a.of("items/ender_pearl")), stack -> stack.getItem() instanceof Item_bqh),
    WATER_BUCKET("Water Bucket", false, List.of(SwordEnum_ze.SpriteData_a.of("items/bucket_water")), stack -> stack.getItem() == Items.water_bucket),
    LAVA_BUCKET("Lava Bucket", false, List.of(SwordEnum_ze.SpriteData_a.of("items/bucket_lava")), stack -> stack.getItem() == Items.lava_bucket),
    POTION(
        "Potion",
        false,
        List.of(SwordEnum_ze.SpriteData_a.builder().sprite("items/potion_overlay").tint(-515037).zt(), SwordEnum_ze.SpriteData_a.of("items/potion_bottle_splash")),
        stack -> stack.getItem() instanceof ItemPotion && ItemPotion.isSplash(stack.getMetadata())
    ),
    SOUP("Soup", false, List.of(SwordEnum_ze.SpriteData_a.of("items/mushroom_stew")), stack -> stack.getItem() instanceof ItemSoup),
    FOOD("Food", false, List.of(SwordEnum_ze.SpriteData_a.of("items/beef_cooked")), stack -> {
        Item item = stack.getItem();
        return item instanceof ItemFood && !(item instanceof ItemAppleGold) && !(item instanceof ItemSoup);
    });

    public static final SwordEnum_ze[] VALUES = values();
    private final String displayName;
    private final boolean unique;
    private final List<SwordEnum_ze.SpriteData_a> icon;
    private final Predicate<ItemStack> matcher;

    SwordEnum_ze(String displayName, boolean unique, List<SwordEnum_ze.SpriteData_a> icon, Predicate<ItemStack> matcher) {
        this.displayName = displayName;
        this.unique = unique;
        this.icon = icon;
        this.matcher = matcher;
    }

    public boolean matches(ItemStack stack) {
        return stack != null && stack.getItem() != null && this.matcher.test(stack);
    }

    public static SwordEnum_ze of(ItemStack stack) {
        for (SwordEnum_ze entry : VALUES) {
            if (entry.matches(stack)) {
                return entry;
            }
        }

        return null;
    }

    @Override
    public String displayName() {
        return this.displayName;
    }

    @Generated
    public boolean unique() {
        return this.unique;
    }

    @Generated
    public List<SwordEnum_ze.SpriteData_a> icon() {
        return this.icon;
    }

    @Generated
    public Predicate<ItemStack> matcher() {
        return this.matcher;
    }

    public record SpriteData_a(String sprite, int tint, boolean cube) {
        public SpriteData_a(String sprite, int tint, boolean cube) {
            if (!sprite.startsWith("minecraft:")) {
                sprite = "minecraft:" + sprite;
            }

            this.sprite = sprite;
            this.tint = tint;
            this.cube = cube;
        }

        public static SwordEnum_ze.SpriteData_a of(String sprite) {
            return builder().sprite(sprite).zt();
        }

        public static SwordEnum_ze.SpriteData_a cube(String sprite) {
            return builder().sprite(sprite).cube(true).zt();
        }

        @Generated
        public static SwordEnum_ze.SpriteData_a.Inner_a builder() {
            return new SwordEnum_ze.SpriteData_a.Inner_a();
        }

        @NoArgsConstructor(access = AccessLevel.PACKAGE)
        @ToString(doNotUseGetters = true)
        public static class Inner_a {
            @Accessors(fluent = true)
            @Setter
            @Generated
            private String sprite;
            @Accessors(fluent = true)
            @Setter
            @Generated
            private boolean cube;
            @Accessors(fluent = true)
            @Setter
            private int tint = -1;

            @Generated
            public SwordEnum_ze.SpriteData_a zt() {
                return new SwordEnum_ze.SpriteData_a(this.sprite, this.tint, this.cube);
            }

        }
    }
}
