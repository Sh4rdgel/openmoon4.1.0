package net.optifine.config;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.src.Config;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.ConnectedProperties;
import net.optifine.util.EntityUtils;

public class ConnectedParser {
    private String context = null;
    public static final VillagerProfession[] PROFESSIONS_INVALID = new VillagerProfession[0];
    public static final EnumDyeColor[] DYE_COLORS_INVALID = new EnumDyeColor[0];
    private static final INameGetter<Enum> NAME_GETTER_ENUM = Enum::name;
    private static final INameGetter<EnumDyeColor> NAME_GETTER_DYE_COLOR = EnumDyeColor::getName;

    public ConnectedParser(String var1) {
        this.context = var1;
    }

    public String parseName(String var1) {
        String var2 = var1;
        int var3 = var1.lastIndexOf(47);
        if (var3 >= 0) {
            var2 = var1.substring(var3 + 1);
        }

        int var4 = var2.lastIndexOf(46);
        if (var4 >= 0) {
            var2 = var2.substring(0, var4);
        }

        return var2;
    }

    public String parseBasePath(String var1) {
        int var2 = var1.lastIndexOf(47);
        return var2 < 0 ? "" : var1.substring(0, var2);
    }

    public MatchBlock[] parseMatchBlocks(String var1) {
        if (var1 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(var1, " ");

        for (String var7 : var3) {
            MatchBlock[] var8 = this.parseMatchBlock(var7);
            if (var8 != null) {
                var2.addAll(Arrays.asList(var8));
            }
        }

        return (MatchBlock[])var2.toArray(new MatchBlock[0]);
    }

    public IBlockState parseBlockState(String var1, IBlockState var2) {
        MatchBlock[] var3 = this.parseMatchBlock(var1);
        if (var3 == null) {
            return var2;
        }

        if (var3.length != 1) {
            return var2;
        }

        MatchBlock var4 = var3[0];
        int var5 = var4.getBlockId();
        Block var6 = Block.getBlockById(var5);
        return var6.getDefaultState();
    }

    public MatchBlock[] parseMatchBlock(String var1) {
        if (var1 == null) {
            return null;
        }

        var1 = var1.trim();
        if (var1.length() == 0) {
            return null;
        }

        String[] var2 = Config.tokenize(var1, ":");
        String var3 = "minecraft";
        byte var4 = 0;
        if (var2.length > 1 && this.isFullBlockName(var2)) {
            var3 = var2[0];
            var4 = 1;
        } else {
            var3 = "minecraft";
            var4 = 0;
        }

        String var5 = var2[var4];
        String[] var6 = Arrays.copyOfRange(var2, var4 + 1, var2.length);
        Block[] var7 = this.parseBlockPart(var3, var5);
        if (var7 == null) {
            return null;
        }

        MatchBlock[] var8 = new MatchBlock[var7.length];

        for (int var9 = 0; var9 < var7.length; var9++) {
            Block var10 = var7[var9];
            int var11 = Block.getIdFromBlock(var10);
            int[] var12 = null;
            if (var6.length > 0) {
                var12 = this.parseBlockMetadatas(var10, var6);
                if (var12 == null) {
                    return null;
                }
            }

            MatchBlock var13 = new MatchBlock(var11, var12);
            var8[var9] = var13;
        }

        return var8;
    }

    public boolean isFullBlockName(String[] var1) {
        if (var1.length < 2) {
            return false;
        }

        String var2 = var1[1];
        return var2.length() >= 1 && !this.startsWithDigit(var2) && !var2.contains("=");
    }

    public boolean startsWithDigit(String var1) {
        if (var1 == null) {
            return false;
        }

        if (var1.length() < 1) {
            return false;
        }

        char var2 = var1.charAt(0);
        return Character.isDigit(var2);
    }

    public Block[] parseBlockPart(String var1, String var2) {
        if (this.startsWithDigit(var2)) {
            int[] var8 = this.parseIntList(var2);
            if (var8 == null) {
                return null;
            }

            Block[] var9 = new Block[var8.length];

            for (int var5 = 0; var5 < var8.length; var5++) {
                int var6 = var8[var5];
                Block var7 = Block.getBlockById(var6);
                if (var7 == null) {
                    this.warn("Block not found for id: " + var6);
                    return null;
                }

                var9[var5] = var7;
            }

            return var9;
        } else {
            String var3 = var1 + ":" + var2;
            Block var4 = Block.getBlockFromName(var3);
            if (var4 == null) {
                this.warn("Block not found for name: " + var3);
                return null;
            } else {
                return new Block[]{var4};
            }
        }
    }

    public int[] parseBlockMetadatas(Block var1, String[] var2) {
        if (var2.length == 0) {
            return null;
        }

        String var3 = var2[0];
        if (this.startsWithDigit(var3)) {
            return this.parseIntList(var3);
        }

        IBlockState var4 = var1.getDefaultState();
        Collection var5 = var4.getPropertyNames();
        HashMap var6 = new HashMap();

        for (String var10 : var2) {
            if (var10.length() > 0) {
                String[] var11 = Config.tokenize(var10, "=");
                if (var11.length != 2) {
                    this.warn("Invalid block property: " + var10);
                    return null;
                }

                String var12 = var11[0];
                String var13 = var11[1];
                IProperty var14 = ConnectedProperties.getProperty(var12, var5);
                if (var14 == null) {
                    this.warn("Property not found: " + var12 + ", block: " + var1);
                    return null;
                }

                List var15 = (List)var6.get(var12);
                if (var15 == null) {
                    var15 = new ArrayList();
                    var6.put(var14, var15);
                }

                String[] var16 = Config.tokenize(var13, ",");

                for (String var20 : var16) {
                    Comparable var21 = parsePropertyValue(var14, var20);
                    if (var21 == null) {
                        this.warn("Property value not found: " + var20 + ", property: " + var12 + ", block: " + var1);
                        return null;
                    }

                    var15.add(var21);
                }
            }
        }

        if (var6.isEmpty()) {
            return null;
        }

        ArrayList var23 = new ArrayList();

        for (int var24 = 0; var24 < 16; var24++) {
            try {
                IBlockState var26 = this.getStateFromMeta(var1, var24);
                if (this.matchState(var26, var6)) {
                    var23.add(var24);
                }
            } catch (IllegalArgumentException var22) {
            }
        }

        if (var23.size() == 16) {
            return null;
        }

        int[] var25 = new int[var23.size()];

        for (int var27 = 0; var27 < var25.length; var27++) {
            var25[var27] = (Integer)var23.get(var27);
        }

        return var25;
    }

    private IBlockState getStateFromMeta(Block meta, int var2) {
        try {
            IBlockState var3 = meta.getStateFromMeta(var2);
            if (meta == Blocks.double_plant && var2 > 7) {
                IBlockState var4 = meta.getStateFromMeta(var2 & 7);
                var3 = var3.withProperty(BlockDoublePlant.VARIANT, var4.getValue(BlockDoublePlant.VARIANT));
            }

            return var3;
        } catch (IllegalArgumentException var5) {
            return meta.getDefaultState();
        }
    }

    public static Comparable parsePropertyValue(IProperty var0, String var1) {
        Class var2 = var0.getValueClass();
        Comparable var3 = parseValue(var1, var2);
        if (var3 == null) {
            Collection var4 = var0.getAllowedValues();
            var3 = getPropertyValue(var1, var4);
        }

        return var3;
    }

    public static Comparable getPropertyValue(String var0, Collection<Comparable> var1) {
        for (Comparable var3 : var1) {
            if (getValueName(var3).equals(var0)) {
                return var3;
            }
        }

        return null;
    }

    private static Object getValueName(Comparable var0) {
        return var0 instanceof IStringSerializable var1 ? var1.getName() : var0.toString();
    }

    public static Comparable parseValue(String var0, Class var1) {
        return var1 == String.class
            ? var0
            : (Comparable)(
                var1 == Boolean.class
                    ? Boolean.valueOf(var0)
                    : var1 == Float.class
                        ? Float.parseFloat(var0)
                        : (
                            var1 == Double.class
                                ? Double.parseDouble(var0)
                                : (var1 == Integer.class ? Integer.parseInt(var0) : var1 == Long.class ? Long.valueOf(var0) : null)
                        )
            );
    }

    public boolean matchState(IBlockState var1, Map<IProperty, List<Comparable>> var2) {
        for (IProperty var4 : var2.keySet()) {
            List var5 = (List)var2.get(var4);
            Comparable var6 = var1.getValue(var4);
            if (var6 == null) {
                return false;
            }

            if (!var5.contains(var6)) {
                return false;
            }
        }

        return true;
    }

    public BiomeGenBase[] parseBiomes(String var1) {
        if (var1 == null) {
            return null;
        }

        var1 = var1.trim();
        boolean var2 = false;
        if (var1.startsWith("!")) {
            var2 = true;
            var1 = var1.substring(1);
        }

        String[] var3 = Config.tokenize(var1, " ");
        ArrayList var4 = new ArrayList();

        for (String var8 : var3) {
            BiomeGenBase var9 = this.findBiome(var8);
            if (var9 == null) {
                this.warn("Biome not found: " + var8);
            } else {
                var4.add(var9);
            }
        }

        if (var2) {
            ArrayList var11 = new ArrayList<>(Arrays.asList(BiomeGenBase.getBiomeGenArray()));
            var11.removeAll(var4);
            var4 = var11;
        }

        return (BiomeGenBase[])var4.toArray(new BiomeGenBase[0]);
    }

    public BiomeGenBase findBiome(String var1) {
        var1 = var1.toLowerCase();
        if (var1.equals("nether")) {
            return BiomeGenBase.hell;
        }

        BiomeGenBase[] var2 = BiomeGenBase.getBiomeGenArray();

        for (BiomeGenBase var6 : var2) {
            if (var6 != null) {
                String var7 = var6.biomeName.replace(" ", "").toLowerCase();
                if (var7.equals(var1)) {
                    return var6;
                }
            }
        }

        return null;
    }

    public int parseInt(String min, int max) {
        if (min == null) {
            return max;
        } else {
            min = min.trim();
            int var3 = Config.parseInt(min, -1);
            if (var3 < 0) {
                this.warn("Invalid number: " + min);
                return max;
            } else {
                return var3;
            }
        }
    }

    public int[] parseIntList(String var1) {
        if (var1 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(var1, " ,");

        for (String var7 : var3) {
            if (var7.contains("-")) {
                String[] var14 = Config.tokenize(var7, "-");
                if (var14.length != 2) {
                    this.warn("Invalid interval: " + var7 + ", when parsing: " + var1);
                } else {
                    int var9 = Config.parseInt(var14[0], -1);
                    int var10 = Config.parseInt(var14[1], -1);
                    if (var9 >= 0 && var10 >= 0 && var9 <= var10) {
                        for (int var11 = var9; var11 <= var10; var11++) {
                            var2.add(var11);
                        }
                    } else {
                        this.warn("Invalid interval: " + var7 + ", when parsing: " + var1);
                    }
                }
            } else {
                int var8 = Config.parseInt(var7, -1);
                if (var8 < 0) {
                    this.warn("Invalid number: " + var7 + ", when parsing: " + var1);
                } else {
                    var2.add(var8);
                }
            }
        }

        int[] var12 = new int[var2.size()];

        for (int var13 = 0; var13 < var12.length; var13++) {
            var12[var13] = (Integer)var2.get(var13);
        }

        return var12;
    }

    public boolean[] parseFaces(String var1, boolean[] var2) {
        if (var1 == null) {
            return var2;
        }

        EnumSet var3 = EnumSet.allOf(EnumFacing.class);
        String[] var4 = Config.tokenize(var1, " ,");

        for (String var8 : var4) {
            if (var8.equals("sides")) {
                var3.add(EnumFacing.NORTH);
                var3.add(EnumFacing.SOUTH);
                var3.add(EnumFacing.WEST);
                var3.add(EnumFacing.EAST);
            } else if (var8.equals("all")) {
                var3.addAll(Arrays.asList(EnumFacing.VALUES));
            } else {
                EnumFacing var9 = this.parseFace(var8);
                if (var9 != null) {
                    var3.add(var9);
                }
            }
        }

        boolean[] var10 = new boolean[EnumFacing.VALUES.length];

        for (int var11 = 0; var11 < var10.length; var11++) {
            var10[var11] = var3.contains(EnumFacing.VALUES[var11]);
        }

        return var10;
    }

    public EnumFacing parseFace(String var1) {
        var1 = var1.toLowerCase();
        if (var1.equals("bottom") || var1.equals("down")) {
            return EnumFacing.DOWN;
        }

        if (var1.equals("top") || var1.equals("up")) {
            return EnumFacing.UP;
        }

        if (var1.equals("north")) {
            return EnumFacing.NORTH;
        }

        if (var1.equals("south")) {
            return EnumFacing.SOUTH;
        }

        if (var1.equals("east")) {
            return EnumFacing.EAST;
        }

        if (var1.equals("west")) {
            return EnumFacing.WEST;
        }

        Config.error("Unknown face: " + var1);
        return null;
    }

    public void dbg(String var1) {
        Config.warn(this.context + ": " + var1);
    }

    public void warn(String var1) {
        Config.error(this.context + ": " + var1);
    }

    public RangeListInt parseRangeListInt(String var1) {
        if (var1 == null) {
            return null;
        }

        RangeListInt var2 = new RangeListInt();
        String[] var3 = Config.tokenize(var1, " ,");

        for (String var7 : var3) {
            RangeInt var8 = this.parseRangeInt(var7);
            if (var8 == null) {
                return null;
            }

            var2.addRange(var8);
        }

        return var2;
    }

    private RangeInt parseRangeInt(String var1) {
        if (var1 == null) {
            return null;
        }

        if (var1.indexOf(45) >= 0) {
            String[] var5 = Config.tokenize(var1, "-");
            if (var5.length != 2) {
                this.warn("Invalid range: " + var1);
                return null;
            }

            int var3 = Config.parseInt(var5[0], -1);
            int var4 = Config.parseInt(var5[1], -1);
            if (var3 >= 0 && var4 >= 0) {
                return new RangeInt(var3, var4);
            }

            this.warn("Invalid range: " + var1);
            return null;
        } else {
            int var2 = Config.parseInt(var1, -1);
            if (var2 < 0) {
                this.warn("Invalid integer: " + var1);
                return null;
            } else {
                return new RangeInt(var2, var2);
            }
        }
    }

    public boolean parseBoolean(String var1, boolean var2) {
        if (var1 == null) {
            return var2;
        }

        String var3 = var1.toLowerCase().trim();
        if (var3.equals("true")) {
            return true;
        }

        if (var3.equals("false")) {
            return false;
        }

        this.warn("Invalid boolean: " + var1);
        return var2;
    }

    public Boolean parseBooleanObject(String var1) {
        if (var1 == null) {
            return null;
        }

        String var2 = var1.toLowerCase().trim();
        if (var2.equals("true")) {
            return Boolean.TRUE;
        }

        if (var2.equals("false")) {
            return Boolean.FALSE;
        }

        this.warn("Invalid boolean: " + var1);
        return null;
    }

    public static int parseColor(String var0, int var1) {
        if (var0 == null) {
            return var1;
        }

        var0 = var0.trim();

        try {
            return Integer.parseInt(var0, 16) & 16777215;
        } catch (NumberFormatException var3) {
            return var1;
        }
    }

    public static int parseColor4(String var0, int var1) {
        if (var0 == null) {
            return var1;
        }

        var0 = var0.trim();

        try {
            return (int)Long.parseLong(var0, 16);
        } catch (NumberFormatException var3) {
            return var1;
        }
    }

    public EnumWorldBlockLayer parseBlockRenderLayer(String var1, EnumWorldBlockLayer var2) {
        if (var1 != null) {
            var1 = var1.toLowerCase().trim();
            EnumWorldBlockLayer[] var3 = EnumWorldBlockLayer.values();

            for (EnumWorldBlockLayer var7 : var3) {
                if (var1.equals(var7.name().toLowerCase())) {
                    return var7;
                }
            }
        }

        return var2;
    }

    public <T> T parseObject(String var1, T[] var2, INameGetter var3, String var4) {
        if (var1 != null) {
            String var5 = var1.toLowerCase().trim();

            for (Object var9 : var2) {
                String var10 = var3.getName(var9);
                if (var10 != null && var10.toLowerCase().equals(var5)) {
                    return (T)var9;
                }
            }

            this.warn("Invalid " + var4 + ": " + var1);
        }

        return null;
    }

    public <T> T[] parseObjects(String var1, T[] var2, INameGetter var3, String var4, T[] var5) {
        if (var1 == null) {
            return null;
        }

        var1 = var1.toLowerCase().trim();
        String[] var6 = Config.tokenize(var1, " ");
        Object[] var7 = (Object[])Array.newInstance(var2.getClass().getComponentType(), var6.length);

        for (int var8 = 0; var8 < var6.length; var8++) {
            String var9 = var6[var8];
            Object var10 = this.parseObject(var9, var2, var3, var4);
            if (var10 == null) {
                return (T[])var5;
            }

            var7[var8] = var10;
        }

        return (T[])var7;
    }

    public Enum parseEnum(String var1, Enum[] var2, String var3) {
        return this.parseObject(var1, var2, NAME_GETTER_ENUM, var3);
    }

    public Enum[] parseEnums(String var1, Enum[] var2, String var3, Enum[] var4) {
        return this.parseObjects(var1, var2, NAME_GETTER_ENUM, var3, var4);
    }

    public EnumDyeColor[] parseDyeColors(String var1, String var2, EnumDyeColor[] var3) {
        return this.parseObjects(var1, EnumDyeColor.values(), NAME_GETTER_DYE_COLOR, var2, var3);
    }

    public Weather[] parseWeather(String var1, String var2, Weather[] var3) {
        return this.parseObjects(var1, Weather.values(), NAME_GETTER_ENUM, var2, var3);
    }

    public NbtTagValue parseNbtTagValue(String var1, String var2) {
        return var1 != null && var2 != null ? new NbtTagValue(var1, var2) : null;
    }

    public VillagerProfession[] parseProfessions(String var1) {
        if (var1 == null) {
            return null;
        }

        ArrayList<VillagerProfession> var2 = new ArrayList<>();
        String[] var3 = Config.tokenize(var1, " ");

        for (String var7 : var3) {
            VillagerProfession var8 = this.parseProfession(var7);
            if (var8 == null) {
                this.warn("Invalid profession: " + var7);
                return PROFESSIONS_INVALID;
            }

            var2.add(var8);
        }

        return var2.isEmpty() ? null : var2.toArray(new VillagerProfession[0]);
    }

    private VillagerProfession parseProfession(String var1) {
        var1 = var1.toLowerCase();
        String[] var2 = Config.tokenize(var1, ":");
        if (var2.length > 2) {
            return null;
        }

        String var3 = var2[0];
        String var4 = null;
        if (var2.length > 1) {
            var4 = var2[1];
        }

        int var5 = parseProfessionId(var3);
        if (var5 < 0) {
            return null;
        }

        int[] var6 = null;
        if (var4 != null) {
            var6 = parseCareerIds(var5, var4);
            if (var6 == null) {
                return null;
            }
        }

        return new VillagerProfession(var5, var6);
    }

    private static int parseProfessionId(String var0) {
        int var1 = Config.parseInt(var0, -1);
        return var1 >= 0
            ? var1
            : (
                var0.equals("farmer")
                    ? 0
                    : (
                        var0.equals("librarian")
                            ? 1
                            : (var0.equals("priest") ? 2 : (var0.equals("blacksmith") ? 3 : (var0.equals("butcher") ? 4 : (var0.equals("nitwit") ? 5 : -1))))
                    )
            );
    }

    private static int[] parseCareerIds(int var0, String var1) {
        HashSet var2 = new HashSet();
        String[] var3 = Config.tokenize(var1, ",");

        for (String var7 : var3) {
            int var8 = parseCareerId(var0, var7);
            if (var8 < 0) {
                return null;
            }

            var2.add(var8);
        }

        Integer[] var9 = (Integer[])var2.toArray(new Integer[0]);
        int[] var10 = new int[var9.length];

        for (int var11 = 0; var11 < var10.length; var11++) {
            var10[var11] = var9[var11];
        }

        return var10;
    }

    private static int parseCareerId(int var0, String var1) {
        int var2 = Config.parseInt(var1, -1);
        if (var2 >= 0) {
            return var2;
        }

        if (var0 == 0) {
            if (var1.equals("farmer")) {
                return 1;
            }

            if (var1.equals("fisherman")) {
                return 2;
            }

            if (var1.equals("shepherd")) {
                return 3;
            }

            if (var1.equals("fletcher")) {
                return 4;
            }
        }

        if (var0 == 1) {
            if (var1.equals("librarian")) {
                return 1;
            }

            if (var1.equals("cartographer")) {
                return 2;
            }
        }

        if (var0 == 2 && var1.equals("cleric")) {
            return 1;
        }

        if (var0 == 3) {
            if (var1.equals("armor")) {
                return 1;
            }

            if (var1.equals("weapon")) {
                return 2;
            }

            if (var1.equals("tool")) {
                return 3;
            }
        }

        if (var0 == 4) {
            if (var1.equals("butcher")) {
                return 1;
            }

            if (var1.equals("leather")) {
                return 2;
            }
        }

        return var0 == 5 && var1.equals("nitwit") ? 1 : -1;
    }

    public int[] parseItems(String var1) {
        var1 = var1.trim();
        TreeSet var2 = new TreeSet();
        String[] var3 = Config.tokenize(var1, " ");

        for (String var7 : var3) {
            ResourceLocation var8 = new ResourceLocation(var7);
            Item var9 = Item.itemRegistry.getObject(var8);
            if (var9 == null) {
                this.warn("Item not found: " + var7);
            } else {
                int var10 = Item.getIdFromItem(var9);
                if (var10 < 0) {
                    this.warn("Item has no ID: " + var9 + ", name: " + var7);
                } else {
                    var2.add(var10);
                }
            }
        }

        Integer[] var12 = (Integer[])var2.toArray(new Integer[0]);
        return Config.toPrimitive(var12);
    }

    public int[] parseEntities(String var1) {
        var1 = var1.trim();
        TreeSet var2 = new TreeSet();
        String[] var3 = Config.tokenize(var1, " ");

        for (String var7 : var3) {
            int var8 = EntityUtils.getEntityIdByName(var7);
            if (var8 < 0) {
                this.warn("Entity not found: " + var7);
            } else {
                var2.add(var8);
            }
        }

        Integer[] var10 = (Integer[])var2.toArray(new Integer[0]);
        return Config.toPrimitive(var10);
    }
}
