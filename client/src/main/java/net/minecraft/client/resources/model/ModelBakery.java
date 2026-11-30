package net.minecraft.client.resources.model;

import com.google.common.base.Charsets;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.texture.IIconCreator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IRegistry;
import net.minecraft.util.RegistrySimple;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ITransformation;
import net.minecraftforge.fml.common.registry.RegistryDelegate;
import net.optifine.CustomItems;
import net.optifine.util.StrUtils;
import net.optifine.util.TextureUtils;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModelBakery {
    private static final Set<ResourceLocation> LOCATIONS_BUILTIN_TEXTURES = Sets.newHashSet(
        new ResourceLocation("blocks/water_flow"),
        new ResourceLocation("blocks/water_still"),
        new ResourceLocation("blocks/lava_flow"),
        new ResourceLocation("blocks/lava_still"),
        new ResourceLocation("blocks/destroy_stage_0"),
        new ResourceLocation("blocks/destroy_stage_1"),
        new ResourceLocation("blocks/destroy_stage_2"),
        new ResourceLocation("blocks/destroy_stage_3"),
        new ResourceLocation("blocks/destroy_stage_4"),
        new ResourceLocation("blocks/destroy_stage_5"),
        new ResourceLocation("blocks/destroy_stage_6"),
        new ResourceLocation("blocks/destroy_stage_7"),
        new ResourceLocation("blocks/destroy_stage_8"),
        new ResourceLocation("blocks/destroy_stage_9"),
        new ResourceLocation("items/empty_armor_slot_helmet"),
        new ResourceLocation("items/empty_armor_slot_chestplate"),
        new ResourceLocation("items/empty_armor_slot_leggings"),
        new ResourceLocation("items/empty_armor_slot_boots")
    );
    private static final Logger LOGGER = LogManager.getLogger();
    protected static final ModelResourceLocation MODEL_MISSING = new ModelResourceLocation("builtin/missing", "missing");
    private static final Map<String, String> BUILT_IN_MODELS = Maps.newHashMap();
    private static final Joiner JOINER = Joiner.on(" -> ");
    private final IResourceManager resourceManager;
    private final Map<ResourceLocation, TextureAtlasSprite> sprites = Maps.newHashMap();
    private final Map<ResourceLocation, ModelBlock> models = Maps.newLinkedHashMap();
    private final Map<ModelResourceLocation, ModelBlockDefinition.Variants> variants = Maps.newLinkedHashMap();
    private final TextureMap textureMap;
    private final BlockModelShapes blockModelShapes;
    private final FaceBakery faceBakery = new FaceBakery();
    private final ItemModelGenerator itemModelGenerator = new ItemModelGenerator();
    private final RegistrySimple<ModelResourceLocation, IBakedModel> bakedRegistry = new RegistrySimple<>();
    private static final ModelBlock MODEL_GENERATED = ModelBlock.deserialize(
        "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
    );
    private static final ModelBlock MODEL_COMPASS = ModelBlock.deserialize(
        "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
    );
    private static final ModelBlock MODEL_CLOCK = ModelBlock.deserialize(
        "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
    );
    private static final ModelBlock MODEL_ENTITY = ModelBlock.deserialize(
        "{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}"
    );
    private final Map<String, ResourceLocation> itemLocations = Maps.newLinkedHashMap();
    private final Map<ResourceLocation, ModelBlockDefinition> blockDefinitions = Maps.newHashMap();
    private final Map<Item, List<String>> variantNames = Maps.newIdentityHashMap();
    private static final Map<RegistryDelegate<Item>, Set<String>> customVariantNames = Maps.newHashMap();

    public ModelBakery(IResourceManager p_i46085_1_, TextureMap p_i46085_2_, BlockModelShapes p_i46085_3_) {
        this.resourceManager = p_i46085_1_;
        this.textureMap = p_i46085_2_;
        this.blockModelShapes = p_i46085_3_;
    }

    public IRegistry<ModelResourceLocation, IBakedModel> setupModelRegistry() {
        this.loadVariantItemModels();
        this.loadModelsCheck();
        this.loadSprites();
        this.bakeItemModels();
        this.bakeBlockModels();
        return this.bakedRegistry;
    }

    private void loadVariantItemModels() {
        this.loadVariants(this.blockModelShapes.getBlockStateMapper().putAllStateModelLocations().values());
        this.variants
            .put(
                MODEL_MISSING,
                new ModelBlockDefinition.Variants(
                    MODEL_MISSING.getVariant(),
                    Lists.newArrayList(new ModelBlockDefinition.Variant(new ResourceLocation(MODEL_MISSING.getResourcePath()), ModelRotation.X0_Y0, false, 1))
                )
            );
        ResourceLocation resourcelocation = new ResourceLocation("item_frame");
        ModelBlockDefinition modelblockdefinition = this.getModelBlockDefinition(resourcelocation);
        this.registerVariant(modelblockdefinition, new ModelResourceLocation(resourcelocation, "normal"));
        this.registerVariant(modelblockdefinition, new ModelResourceLocation(resourcelocation, "map"));
        this.loadVariantModels();
        this.loadItemModels();
    }

    private void loadVariants(Collection<ModelResourceLocation> p_177591_1_) {
        for (ModelResourceLocation modelresourcelocation : p_177591_1_) {
            try {
                ModelBlockDefinition modelblockdefinition = this.getModelBlockDefinition(modelresourcelocation);

                try {
                    this.registerVariant(modelblockdefinition, modelresourcelocation);
                } catch (Exception exception) {
                    LOGGER.warn("Unable to load variant: " + modelresourcelocation.getVariant() + " from " + modelresourcelocation, exception);
                }
            } catch (Exception exception1) {
                LOGGER.warn("Unable to load definition " + modelresourcelocation, exception1);
            }
        }
    }

    private void registerVariant(ModelBlockDefinition p_177569_1_, ModelResourceLocation p_177569_2_) {
        this.variants.put(p_177569_2_, p_177569_1_.getVariants(p_177569_2_.getVariant()));
    }

    private ModelBlockDefinition getModelBlockDefinition(ResourceLocation p_177586_1_) {
        ResourceLocation resourcelocation = this.getBlockStateLocation(p_177586_1_);
        ModelBlockDefinition modelblockdefinition = this.blockDefinitions.get(resourcelocation);
        if (modelblockdefinition == null) {
            ArrayList<ModelBlockDefinition> list = Lists.newArrayList();

            try {
                for (IResource iresource : this.resourceManager.getAllResources(resourcelocation)) {
                    InputStream inputstream = null;

                    try {
                        inputstream = iresource.getInputStream();
                        ModelBlockDefinition modelblockdefinition1 = ModelBlockDefinition.parseFromReader(new InputStreamReader(inputstream, Charsets.UTF_8));
                        list.add(modelblockdefinition1);
                    } catch (Exception exception) {
                        throw new RuntimeException(
                            "Encountered an exception when loading model definition of '"
                                + p_177586_1_
                                + "' from: '"
                                + iresource.getResourceLocation()
                                + "' in resourcepack: '"
                                + iresource.getResourcePackName()
                                + "'",
                            exception
                        );
                    } finally {
                        IOUtils.closeQuietly(inputstream);
                    }
                }
            } catch (IOException ioexception) {
                throw new RuntimeException("Encountered an exception when loading model definition of model " + resourcelocation, ioexception);
            }

            modelblockdefinition = new ModelBlockDefinition(list);
            this.blockDefinitions.put(resourcelocation, modelblockdefinition);
        }

        return modelblockdefinition;
    }

    private ResourceLocation getBlockStateLocation(ResourceLocation p_177584_1_) {
        return new ResourceLocation(p_177584_1_.getResourceDomain(), "blockstates/" + p_177584_1_.getResourcePath() + ".json");
    }

    private void loadVariantModels() {
        for (ModelResourceLocation modelresourcelocation : this.variants.keySet()) {
            for (ModelBlockDefinition.Variant modelblockdefinition$variant : this.variants.get(modelresourcelocation).getVariants()) {
                ResourceLocation resourcelocation = modelblockdefinition$variant.getModelLocation();
                if (this.models.get(resourcelocation) == null) {
                    try {
                        ModelBlock modelblock = this.loadModel(resourcelocation);
                        this.models.put(resourcelocation, modelblock);
                    } catch (Exception exception) {
                        LOGGER.warn("Unable to load block model: '" + resourcelocation + "' for variant: '" + modelresourcelocation + "'", exception);
                    }
                }
            }
        }
    }

    private ModelBlock loadModel(ResourceLocation p_177594_1_) throws IOException {
        String s = p_177594_1_.getResourcePath();
        if ("builtin/generated".equals(s)) {
            return MODEL_GENERATED;
        }

        if ("builtin/compass".equals(s)) {
            return MODEL_COMPASS;
        }

        if ("builtin/clock".equals(s)) {
            return MODEL_CLOCK;
        }

        if ("builtin/entity".equals(s)) {
            return MODEL_ENTITY;
        }

        Reader reader;
        if (s.startsWith("builtin/")) {
            String s1 = s.substring("builtin/".length());
            String s2 = BUILT_IN_MODELS.get(s1);
            if (s2 == null) {
                throw new FileNotFoundException(p_177594_1_.toString());
            }

            reader = new StringReader(s2);
        } else {
            p_177594_1_ = this.getModelLocation(p_177594_1_);
            IResource iresource = this.resourceManager.getResource(p_177594_1_);
            reader = new InputStreamReader(iresource.getInputStream(), Charsets.UTF_8);
        }

        ModelBlock modelblock1;
        try {
            ModelBlock modelblock = ModelBlock.deserialize(reader);
            modelblock.name = p_177594_1_.toString();
            modelblock1 = modelblock;
            String basePath = TextureUtils.getBasePath(p_177594_1_.getResourcePath());
            fixModelLocations(modelblock, basePath);
        } finally {
            reader.close();
        }

        return modelblock1;
    }

    private ResourceLocation getModelLocation(ResourceLocation p_177580_1_) {
        ResourceLocation resourcelocation = p_177580_1_;
        String s = p_177580_1_.getResourcePath();
        if (!s.startsWith("mcpatcher") && !s.startsWith("optifine")) {
            return new ResourceLocation(p_177580_1_.getResourceDomain(), "models/" + p_177580_1_.getResourcePath() + ".json");
        }

        if (!s.endsWith(".json")) {
            resourcelocation = new ResourceLocation(p_177580_1_.getResourceDomain(), s + ".json");
        }

        return resourcelocation;
    }

    private void loadItemModels() {
        this.registerVariantNames();

        for (Item item : Item.itemRegistry) {
            for (String s : this.getVariantNames(item)) {
                ResourceLocation resourcelocation = this.getItemLocation(s);
                this.itemLocations.put(s, resourcelocation);
                if (this.models.get(resourcelocation) == null) {
                    try {
                        ModelBlock modelblock = this.loadModel(resourcelocation);
                        this.models.put(resourcelocation, modelblock);
                    } catch (Exception exception) {
                        LOGGER.warn("Unable to load item model: '" + resourcelocation + "' for item: '" + Item.itemRegistry.getNameForObject(item) + "'", exception);
                    }
                }
            }
        }
    }

    public void loadItemModel(String variantName, ResourceLocation modelLocation, ResourceLocation itemName) {
        this.itemLocations.put(variantName, modelLocation);
        if (this.models.get(modelLocation) == null) {
            try {
                ModelBlock modelblock = this.loadModel(modelLocation);
                this.models.put(modelLocation, modelblock);
            } catch (Exception exception) {
                LOGGER.warn("Unable to load item model: '{}' for item: '{}'", modelLocation, itemName);
                LOGGER.warn(exception.getClass().getName() + ": " + exception.getMessage());
            }
        }
    }

    private void registerVariantNames() {
        this.variantNames.clear();
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.stone),
                Lists.newArrayList("stone", "granite", "granite_smooth", "diorite", "diorite_smooth", "andesite", "andesite_smooth")
            );
        this.variantNames.put(Item.getItemFromBlock(Blocks.dirt), Lists.newArrayList("dirt", "coarse_dirt", "podzol"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.planks),
                Lists.newArrayList("oak_planks", "spruce_planks", "birch_planks", "jungle_planks", "acacia_planks", "dark_oak_planks")
            );
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.sapling),
                Lists.newArrayList("oak_sapling", "spruce_sapling", "birch_sapling", "jungle_sapling", "acacia_sapling", "dark_oak_sapling")
            );
        this.variantNames.put(Item.getItemFromBlock(Blocks.sand), Lists.newArrayList("sand", "red_sand"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.log), Lists.newArrayList("oak_log", "spruce_log", "birch_log", "jungle_log"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.leaves), Lists.newArrayList("oak_leaves", "spruce_leaves", "birch_leaves", "jungle_leaves"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.sponge), Lists.newArrayList("sponge", "sponge_wet"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.sandstone), Lists.newArrayList("sandstone", "chiseled_sandstone", "smooth_sandstone"));
        this.variantNames
            .put(Item.getItemFromBlock(Blocks.red_sandstone), Lists.newArrayList("red_sandstone", "chiseled_red_sandstone", "smooth_red_sandstone"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.tallgrass), Lists.newArrayList("dead_bush", "tall_grass", "fern"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.deadbush), Lists.newArrayList("dead_bush"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.wool),
                Lists.newArrayList(
                    "black_wool",
                    "red_wool",
                    "green_wool",
                    "brown_wool",
                    "blue_wool",
                    "purple_wool",
                    "cyan_wool",
                    "silver_wool",
                    "gray_wool",
                    "pink_wool",
                    "lime_wool",
                    "yellow_wool",
                    "light_blue_wool",
                    "magenta_wool",
                    "orange_wool",
                    "white_wool"
                )
            );
        this.variantNames.put(Item.getItemFromBlock(Blocks.yellow_flower), Lists.newArrayList("dandelion"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.red_flower),
                Lists.newArrayList("poppy", "blue_orchid", "allium", "houstonia", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy")
            );
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.stone_slab),
                Lists.newArrayList("stone_slab", "sandstone_slab", "cobblestone_slab", "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab")
            );
        this.variantNames.put(Item.getItemFromBlock(Blocks.stone_slab2), Lists.newArrayList("red_sandstone_slab"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.stained_glass),
                Lists.newArrayList(
                    "black_stained_glass",
                    "red_stained_glass",
                    "green_stained_glass",
                    "brown_stained_glass",
                    "blue_stained_glass",
                    "purple_stained_glass",
                    "cyan_stained_glass",
                    "silver_stained_glass",
                    "gray_stained_glass",
                    "pink_stained_glass",
                    "lime_stained_glass",
                    "yellow_stained_glass",
                    "light_blue_stained_glass",
                    "magenta_stained_glass",
                    "orange_stained_glass",
                    "white_stained_glass"
                )
            );
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.monster_egg),
                Lists.newArrayList(
                    "stone_monster_egg",
                    "cobblestone_monster_egg",
                    "stone_brick_monster_egg",
                    "mossy_brick_monster_egg",
                    "cracked_brick_monster_egg",
                    "chiseled_brick_monster_egg"
                )
            );
        this.variantNames
            .put(Item.getItemFromBlock(Blocks.stonebrick), Lists.newArrayList("stonebrick", "mossy_stonebrick", "cracked_stonebrick", "chiseled_stonebrick"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.wooden_slab),
                Lists.newArrayList("oak_slab", "spruce_slab", "birch_slab", "jungle_slab", "acacia_slab", "dark_oak_slab")
            );
        this.variantNames.put(Item.getItemFromBlock(Blocks.cobblestone_wall), Lists.newArrayList("cobblestone_wall", "mossy_cobblestone_wall"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.anvil), Lists.newArrayList("anvil_intact", "anvil_slightly_damaged", "anvil_very_damaged"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.quartz_block), Lists.newArrayList("quartz_block", "chiseled_quartz_block", "quartz_column"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.stained_hardened_clay),
                Lists.newArrayList(
                    "black_stained_hardened_clay",
                    "red_stained_hardened_clay",
                    "green_stained_hardened_clay",
                    "brown_stained_hardened_clay",
                    "blue_stained_hardened_clay",
                    "purple_stained_hardened_clay",
                    "cyan_stained_hardened_clay",
                    "silver_stained_hardened_clay",
                    "gray_stained_hardened_clay",
                    "pink_stained_hardened_clay",
                    "lime_stained_hardened_clay",
                    "yellow_stained_hardened_clay",
                    "light_blue_stained_hardened_clay",
                    "magenta_stained_hardened_clay",
                    "orange_stained_hardened_clay",
                    "white_stained_hardened_clay"
                )
            );
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.stained_glass_pane),
                Lists.newArrayList(
                    "black_stained_glass_pane",
                    "red_stained_glass_pane",
                    "green_stained_glass_pane",
                    "brown_stained_glass_pane",
                    "blue_stained_glass_pane",
                    "purple_stained_glass_pane",
                    "cyan_stained_glass_pane",
                    "silver_stained_glass_pane",
                    "gray_stained_glass_pane",
                    "pink_stained_glass_pane",
                    "lime_stained_glass_pane",
                    "yellow_stained_glass_pane",
                    "light_blue_stained_glass_pane",
                    "magenta_stained_glass_pane",
                    "orange_stained_glass_pane",
                    "white_stained_glass_pane"
                )
            );
        this.variantNames.put(Item.getItemFromBlock(Blocks.leaves2), Lists.newArrayList("acacia_leaves", "dark_oak_leaves"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.log2), Lists.newArrayList("acacia_log", "dark_oak_log"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.prismarine), Lists.newArrayList("prismarine", "prismarine_bricks", "dark_prismarine"));
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.carpet),
                Lists.newArrayList(
                    "black_carpet",
                    "red_carpet",
                    "green_carpet",
                    "brown_carpet",
                    "blue_carpet",
                    "purple_carpet",
                    "cyan_carpet",
                    "silver_carpet",
                    "gray_carpet",
                    "pink_carpet",
                    "lime_carpet",
                    "yellow_carpet",
                    "light_blue_carpet",
                    "magenta_carpet",
                    "orange_carpet",
                    "white_carpet"
                )
            );
        this.variantNames
            .put(
                Item.getItemFromBlock(Blocks.double_plant), Lists.newArrayList("sunflower", "syringa", "double_grass", "double_fern", "double_rose", "paeonia")
            );
        this.variantNames.put(Items.bow, Lists.newArrayList("bow", "bow_pulling_0", "bow_pulling_1", "bow_pulling_2"));
        this.variantNames.put(Items.coal, Lists.newArrayList("coal", "charcoal"));
        this.variantNames.put(Items.fishing_rod, Lists.newArrayList("fishing_rod", "fishing_rod_cast"));
        this.variantNames.put(Items.fish, Lists.newArrayList("cod", "salmon", "clownfish", "pufferfish"));
        this.variantNames.put(Items.cooked_fish, Lists.newArrayList("cooked_cod", "cooked_salmon"));
        this.variantNames
            .put(
                Items.dye,
                Lists.newArrayList(
                    "dye_black",
                    "dye_red",
                    "dye_green",
                    "dye_brown",
                    "dye_blue",
                    "dye_purple",
                    "dye_cyan",
                    "dye_silver",
                    "dye_gray",
                    "dye_pink",
                    "dye_lime",
                    "dye_yellow",
                    "dye_light_blue",
                    "dye_magenta",
                    "dye_orange",
                    "dye_white"
                )
            );
        this.variantNames.put(Items.potionitem, Lists.newArrayList("bottle_drinkable", "bottle_splash"));
        this.variantNames.put(Items.skull, Lists.newArrayList("skull_skeleton", "skull_wither", "skull_zombie", "skull_char", "skull_creeper"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.oak_fence_gate), Lists.newArrayList("oak_fence_gate"));
        this.variantNames.put(Item.getItemFromBlock(Blocks.oak_fence), Lists.newArrayList("oak_fence"));
        this.variantNames.put(Items.oak_door, Lists.newArrayList("oak_door"));

        for (Entry entry : customVariantNames.entrySet()) {
            this.variantNames.put((Item)((RegistryDelegate)entry.getKey()).get(), Lists.newArrayList(((Set)entry.getValue()).iterator()));
        }

        CustomItems.update();
        CustomItems.loadModels(this);
    }

    private List<String> getVariantNames(Item p_177596_1_) {
        List list = this.variantNames.get(p_177596_1_);
        if (list == null) {
            list = Collections.singletonList(Item.itemRegistry.getNameForObject(p_177596_1_).toString());
        }

        return list;
    }

    private ResourceLocation getItemLocation(String p_177583_1_) {
        ResourceLocation resourcelocation = new ResourceLocation(p_177583_1_);
        return new ResourceLocation(resourcelocation.getResourceDomain(), "item/" + resourcelocation.getResourcePath());
    }

    private void bakeBlockModels() {
        for (ModelResourceLocation modelresourcelocation : this.variants.keySet()) {
            WeightedBakedModel.Builder weightedbakedmodel$builder = new WeightedBakedModel.Builder();
            int i = 0;

            for (ModelBlockDefinition.Variant modelblockdefinition$variant : this.variants.get(modelresourcelocation).getVariants()) {
                ModelBlock modelblock = this.models.get(modelblockdefinition$variant.getModelLocation());
                if (modelblock != null && modelblock.isAmbientOcclusion()) {
                    i++;
                    weightedbakedmodel$builder.add(this.bakeModel(modelblock, modelblockdefinition$variant.getRotation(), modelblockdefinition$variant.isUvLocked()), modelblockdefinition$variant.getWeight());
                } else {
                    LOGGER.warn("Missing model for: " + modelresourcelocation);
                }
            }

            if (i == 0) {
                LOGGER.warn("No weighted models for: " + modelresourcelocation);
            } else if (i == 1) {
                this.bakedRegistry.putObject(modelresourcelocation, weightedbakedmodel$builder.first());
            } else {
                this.bakedRegistry.putObject(modelresourcelocation, weightedbakedmodel$builder.build());
            }
        }

        for (Entry entry : this.itemLocations.entrySet()) {
            ResourceLocation resourcelocation = (ResourceLocation)entry.getValue();
            ModelResourceLocation modelresourcelocation1 = new ModelResourceLocation((String)entry.getKey(), "inventory");
            ModelBlock modelblock1 = this.models.get(resourcelocation);
            if (modelblock1 == null || !modelblock1.isAmbientOcclusion()) {
                LOGGER.warn("Missing model for: " + resourcelocation);
            } else if (this.hasItemModel(modelblock1)) {
                this.bakedRegistry.putObject(modelresourcelocation1, new BuiltInModel(modelblock1.getAllTransforms()));
            } else {
                this.bakedRegistry.putObject(modelresourcelocation1, this.bakeModel(modelblock1, ModelRotation.X0_Y0, false));
            }
        }
    }

    private Set<ResourceLocation> getVariantsTextureLocations() {
        HashSet set = Sets.newHashSet();
        ArrayList list = Lists.newArrayList(this.variants.keySet());
        list.sort(Comparator.comparing(ModelResourceLocation::toString));

        for (ModelResourceLocation modelresourcelocation : (Iterable<ModelResourceLocation>)(Object)list) {
            ModelBlockDefinition.Variants modelblockdefinition$variants = this.variants.get(modelresourcelocation);

            for (ModelBlockDefinition.Variant modelblockdefinition$variant : modelblockdefinition$variants.getVariants()) {
                ModelBlock modelblock = this.models.get(modelblockdefinition$variant.getModelLocation());
                if (modelblock == null) {
                    LOGGER.warn("Missing model for: " + modelresourcelocation);
                } else {
                    set.addAll(this.getTextureLocations(modelblock));
                }
            }
        }

        set.addAll(LOCATIONS_BUILTIN_TEXTURES);
        return set;
    }

    public IBakedModel bakeModel(ModelBlock modelBlockIn, ModelRotation modelRotationIn, boolean uvLocked) {
        return this.bakeModel(modelBlockIn, (ITransformation)modelRotationIn, uvLocked);
    }

    protected IBakedModel bakeModel(ModelBlock modelBlockIn, ITransformation modelRotationIn, boolean uvLocked) {
        TextureAtlasSprite textureatlassprite = this.sprites.get(new ResourceLocation(modelBlockIn.resolveTextureName("particle")));
        SimpleBakedModel.Builder builder = new SimpleBakedModel.Builder(modelBlockIn).setTexture(textureatlassprite);

        for (BlockPart blockpart : modelBlockIn.getElements()) {
            for (EnumFacing enumfacing : blockpart.mapFaces.keySet()) {
                BlockPartFace blockpartface = blockpart.mapFaces.get(enumfacing);
                TextureAtlasSprite textureatlassprite1 = this.sprites.get(new ResourceLocation(modelBlockIn.resolveTextureName(blockpartface.texture)));
                if (blockpartface.cullFace != null) {
                    builder.addFaceQuad(modelRotationIn.rotate(blockpartface.cullFace), this.makeBakedQuad(blockpart, blockpartface, textureatlassprite1, enumfacing, modelRotationIn, uvLocked));
                } else {
                    builder.addGeneralQuad(this.makeBakedQuad(blockpart, blockpartface, textureatlassprite1, enumfacing, modelRotationIn, uvLocked));
                }
            }
        }

        return builder.makeBakedModel();
    }

    private BakedQuad makeBakedQuad(BlockPart p_177589_1_, BlockPartFace p_177589_2_, TextureAtlasSprite p_177589_3_, EnumFacing p_177589_4_, ModelRotation p_177589_5_, boolean p_177589_6_) {
        return this.faceBakery.makeBakedQuad(p_177589_1_.positionFrom, p_177589_1_.positionTo, p_177589_2_, p_177589_3_, p_177589_4_, p_177589_5_, p_177589_1_.partRotation, p_177589_6_, p_177589_1_.shade);
    }

    protected BakedQuad makeBakedQuad(BlockPart posFrom, BlockPartFace posTo, TextureAtlasSprite face, EnumFacing sprite, ITransformation facing, boolean modelRotationIn) {
        return this.faceBakery.makeBakedQuad(posFrom.positionFrom, posFrom.positionTo, posTo, face, sprite, facing, posFrom.partRotation, modelRotationIn, posFrom.shade);
    }

    private void loadModelsCheck() {
        this.loadModels();

        for (ModelBlock modelblock : this.models.values()) {
            modelblock.getParentFromMap(this.models);
        }

        ModelBlock.checkModelHierarchy(this.models);
    }

    private void loadModels() {
        ArrayDeque deque = Queues.newArrayDeque();
        HashSet set = Sets.newHashSet();

        for (ResourceLocation resourcelocation : this.models.keySet()) {
            set.add(resourcelocation);
            ResourceLocation resourcelocation1 = this.models.get(resourcelocation).getParentLocation();
            if (resourcelocation1 != null) {
                deque.add(resourcelocation1);
            }
        }

        while (!deque.isEmpty()) {
            ResourceLocation resourcelocation2 = (ResourceLocation)deque.pop();

            try {
                if (this.models.get(resourcelocation2) != null) {
                    continue;
                }

                ModelBlock modelblock = this.loadModel(resourcelocation2);
                this.models.put(resourcelocation2, modelblock);
                ResourceLocation resourcelocation3 = modelblock.getParentLocation();
                if (resourcelocation3 != null && !set.contains(resourcelocation3)) {
                    deque.add(resourcelocation3);
                }
            } catch (Exception exception) {
                LOGGER.warn("In parent chain: " + JOINER.join(this.getParentPath(resourcelocation2)) + "; unable to load model: '" + resourcelocation2 + "'");
            }

            set.add(resourcelocation2);
        }
    }

    private List<ResourceLocation> getParentPath(ResourceLocation p_177573_1_) {
        ArrayList list = Lists.newArrayList(p_177573_1_);
        ResourceLocation resourcelocation = p_177573_1_;

        while ((resourcelocation = this.getParentLocation(resourcelocation)) != null) {
            list.add(0, resourcelocation);
        }

        return list;
    }

    private ResourceLocation getParentLocation(ResourceLocation p_177576_1_) {
        for (Entry entry : this.models.entrySet()) {
            ModelBlock modelblock = (ModelBlock)entry.getValue();
            if (modelblock != null && p_177576_1_.equals(modelblock.getParentLocation())) {
                return (ResourceLocation)entry.getKey();
            }
        }

        return null;
    }

    private Set<ResourceLocation> getTextureLocations(ModelBlock p_177585_1_) {
        HashSet set = Sets.newHashSet();

        for (BlockPart blockpart : p_177585_1_.getElements()) {
            for (BlockPartFace blockpartface : blockpart.mapFaces.values()) {
                ResourceLocation resourcelocation = new ResourceLocation(p_177585_1_.resolveTextureName(blockpartface.texture));
                set.add(resourcelocation);
            }
        }

        set.add(new ResourceLocation(p_177585_1_.resolveTextureName("particle")));
        return set;
    }

    private void loadSprites() {
        Set set = this.getVariantsTextureLocations();
        set.addAll(this.getItemsTextureLocations());
        set.remove(TextureMap.LOCATION_MISSING_TEXTURE);
        IIconCreator iiconcreator = textureMapIn -> {
            for (ResourceLocation resourcelocation : (Iterable<ResourceLocation>)(Object)set) {
                TextureAtlasSprite textureatlassprite = textureMapIn.registerSprite(resourcelocation);
                this.sprites.put(resourcelocation, textureatlassprite);
            }
        };
        this.textureMap.loadSprites(this.resourceManager, iiconcreator);
        this.sprites.put(new ResourceLocation("missingno"), this.textureMap.getMissingSprite());
    }

    private Set<ResourceLocation> getItemsTextureLocations() {
        HashSet set = Sets.newHashSet();

        for (ResourceLocation resourcelocation : this.itemLocations.values()) {
            ModelBlock modelblock = this.models.get(resourcelocation);
            if (modelblock != null) {
                set.add(new ResourceLocation(modelblock.resolveTextureName("particle")));
                if (this.isCustomRenderer(modelblock)) {
                    for (String s : ItemModelGenerator.LAYERS) {
                        ResourceLocation resourcelocation2 = new ResourceLocation(modelblock.resolveTextureName(s));
                        if (modelblock.getRootModel() == MODEL_COMPASS && !TextureMap.LOCATION_MISSING_TEXTURE.equals(resourcelocation2)) {
                            TextureAtlasSprite.setLocationNameCompass(resourcelocation2.toString());
                        } else if (modelblock.getRootModel() == MODEL_CLOCK && !TextureMap.LOCATION_MISSING_TEXTURE.equals(resourcelocation2)) {
                            TextureAtlasSprite.setLocationNameClock(resourcelocation2.toString());
                        }

                        set.add(resourcelocation2);
                    }
                } else if (!this.hasItemModel(modelblock)) {
                    for (BlockPart blockpart : modelblock.getElements()) {
                        for (BlockPartFace blockpartface : blockpart.mapFaces.values()) {
                            ResourceLocation resourcelocation1 = new ResourceLocation(modelblock.resolveTextureName(blockpartface.texture));
                            set.add(resourcelocation1);
                        }
                    }
                }
            }
        }

        return set;
    }

    private boolean isCustomRenderer(ModelBlock p_177587_1_) {
        if (p_177587_1_ == null) {
            return false;
        }

        ModelBlock modelblock = p_177587_1_.getRootModel();
        return modelblock == MODEL_GENERATED || modelblock == MODEL_COMPASS || modelblock == MODEL_CLOCK;
    }

    private boolean hasItemModel(ModelBlock p_177581_1_) {
        if (p_177581_1_ == null) {
            return false;
        }

        ModelBlock modelblock = p_177581_1_.getRootModel();
        return modelblock == MODEL_ENTITY;
    }

    private void bakeItemModels() {
        for (ResourceLocation resourcelocation : this.itemLocations.values()) {
            ModelBlock modelblock = this.models.get(resourcelocation);
            if (this.isCustomRenderer(modelblock)) {
                ModelBlock modelblock1 = this.makeItemModel(modelblock);
                if (modelblock1 != null) {
                    modelblock1.name = resourcelocation.toString();
                }

                this.models.put(resourcelocation, modelblock1);
            } else if (this.hasItemModel(modelblock)) {
                this.models.put(resourcelocation, modelblock);
            }
        }

        for (TextureAtlasSprite textureatlassprite : this.sprites.values()) {
            if (!textureatlassprite.hasAnimationMetadata()) {
                textureatlassprite.resetSprite();
            }
        }
    }

    private ModelBlock makeItemModel(ModelBlock p_177582_1_) {
        return this.itemModelGenerator.makeItemModel(this.textureMap, p_177582_1_);
    }

    public ModelBlock getModelBlock(ResourceLocation location) {
        return this.models.get(location);
    }

    public static void fixModelLocations(ModelBlock modelBlock, String basePath) {
        ResourceLocation parentLoc = fixModelLocation(modelBlock.getParentLocation(), basePath);
        if (parentLoc != modelBlock.getParentLocation()) {
            modelBlock.parentLocation = parentLoc;
        }

        Map textures = modelBlock.textures;
        if (textures != null) {
            for (Entry entry : (Iterable<Entry>)(Object)textures.entrySet()) {
                String texPath = (String)entry.getValue();
                String fixedPath = fixResourcePath(texPath, basePath);
                if (fixedPath != texPath) {
                    entry.setValue(fixedPath);
                }
            }
        }
    }

    public static ResourceLocation fixModelLocation(ResourceLocation loc, String basePath) {
        if (loc != null && basePath != null && loc.getResourceDomain().equals("minecraft")) {
            String path = loc.getResourcePath();
            String fixedPath = fixResourcePath(path, basePath);
            if (fixedPath != path) {
                loc = new ResourceLocation(loc.getResourceDomain(), fixedPath);
            }
        }

        return loc;
    }

    private static String fixResourcePath(String path, String basePath) {
        path = TextureUtils.fixResourcePath(path, basePath);
        path = StrUtils.trimLeading(path, ".json");
        return StrUtils.trimLeading(path, ".png");
    }

    @Deprecated
    public static void addVariantName(Item item, String... names) {
    }

    public static <T extends ResourceLocation> void registerItemVariants(Item item, T... names) {
    }

    static {
        BUILT_IN_MODELS.put(
            "missing",
            "{ \"textures\": {   \"particle\": \"missingno\",   \"missingno\": \"missingno\"}, \"elements\": [ {     \"from\": [ 0, 0, 0 ],     \"to\": [ 16, 16, 16 ],     \"faces\": {         \"down\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"down\", \"texture\": \"#missingno\" },         \"up\":    { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"up\", \"texture\": \"#missingno\" },         \"north\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"north\", \"texture\": \"#missingno\" },         \"south\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"south\", \"texture\": \"#missingno\" },         \"west\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"west\", \"texture\": \"#missingno\" },         \"east\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"east\", \"texture\": \"#missingno\" }    }}]}"
        );
        MODEL_GENERATED.name = "generation marker";
        MODEL_COMPASS.name = "compass generation marker";
        MODEL_CLOCK.name = "class generation marker";
        MODEL_ENTITY.name = "block entity marker";
    }
}
