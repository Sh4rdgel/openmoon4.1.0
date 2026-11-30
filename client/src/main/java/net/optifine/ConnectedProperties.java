package net.optifine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Properties;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.config.Matches;
import net.optifine.config.NbtTagValue;
import net.optifine.config.RangeInt;
import net.optifine.config.RangeListInt;
import net.optifine.util.MathUtils;
import net.optifine.util.TextureUtils;

public class ConnectedProperties {
    public String name = null;
    public String basePath = null;
    public MatchBlock[] matchBlocks = null;
    public int[] metadatas = null;
    public String[] matchTiles = null;
    public int method = 0;
    public String[] tiles = null;
    public int connect = 0;
    public int faces = 63;
    public BiomeGenBase[] biomes = null;
    public RangeListInt heights = null;
    public int renderPass = 0;
    public boolean innerSeams = false;
    public int[] ctmTileIndexes = null;
    public int width = 0;
    public int height = 0;
    public int[] weights = null;
    public int randomLoops = 0;
    public int symmetry = 1;
    public boolean linked = false;
    public NbtTagValue nbtName = null;
    public int[] sumWeights = null;
    public int sumAllWeights = 1;
    public TextureAtlasSprite[] matchTileIcons = null;
    public TextureAtlasSprite[] tileIcons = null;
    public MatchBlock[] connectBlocks = null;
    public String[] connectTiles = null;
    public TextureAtlasSprite[] connectTileIcons = null;
    public int tintIndex = -1;
    public IBlockState tintBlockState = Blocks.air.getDefaultState();
    public EnumWorldBlockLayer layer = null;
    public static final int METHOD_NONE = 0;
    public static final int METHOD_CTM = 1;
    public static final int METHOD_HORIZONTAL = 2;
    public static final int METHOD_TOP = 3;
    public static final int METHOD_RANDOM = 4;
    public static final int METHOD_REPEAT = 5;
    public static final int METHOD_VERTICAL = 6;
    public static final int METHOD_FIXED = 7;
    public static final int METHOD_HORIZONTAL_VERTICAL = 8;
    public static final int METHOD_VERTICAL_HORIZONTAL = 9;
    public static final int METHOD_CTM_COMPACT = 10;
    public static final int METHOD_OVERLAY = 11;
    public static final int METHOD_OVERLAY_FIXED = 12;
    public static final int METHOD_OVERLAY_RANDOM = 13;
    public static final int METHOD_OVERLAY_REPEAT = 14;
    public static final int METHOD_OVERLAY_CTM = 15;
    public static final int CONNECT_NONE = 0;
    public static final int CONNECT_BLOCK = 1;
    public static final int CONNECT_TILE = 2;
    public static final int CONNECT_MATERIAL = 3;
    public static final int CONNECT_UNKNOWN = 128;
    public static final int FACE_BOTTOM = 1;
    public static final int FACE_TOP = 2;
    public static final int FACE_NORTH = 4;
    public static final int FACE_SOUTH = 8;
    public static final int FACE_WEST = 16;
    public static final int FACE_EAST = 32;
    public static final int FACE_SIDES = 60;
    public static final int FACE_ALL = 63;
    public static final int FACE_UNKNOWN = 128;
    public static final int SYMMETRY_NONE = 1;
    public static final int SYMMETRY_OPPOSITE = 2;
    public static final int SYMMETRY_ALL = 6;
    public static final int SYMMETRY_UNKNOWN = 128;
    public static final String TILE_SKIP_PNG = "<skip>.png";
    public static final String TILE_DEFAULT_PNG = "<default>.png";

    public ConnectedProperties(Properties var1, String var2) {
        ConnectedParser var3 = new ConnectedParser("ConnectedTextures");
        this.name = var3.parseName(var2);
        this.basePath = var3.parseBasePath(var2);
        this.matchBlocks = var3.parseMatchBlocks(var1.getProperty("matchBlocks"));
        this.metadatas = var3.parseIntList(var1.getProperty("metadata"));
        this.matchTiles = this.parseMatchTiles(var1.getProperty("matchTiles"));
        this.method = parseMethod(var1.getProperty("method"));
        this.tiles = this.parseTileNames(var1.getProperty("tiles"));
        this.connect = parseConnect(var1.getProperty("connect"));
        this.faces = parseFaces(var1.getProperty("faces"));
        this.biomes = var3.parseBiomes(var1.getProperty("biomes"));
        this.heights = var3.parseRangeListInt(var1.getProperty("heights"));
        if (this.heights == null) {
            int var4 = var3.parseInt(var1.getProperty("minHeight"), -1);
            int var5 = var3.parseInt(var1.getProperty("maxHeight"), 1024);
            if (var4 != -1 || var5 != 1024) {
                this.heights = new RangeListInt(new RangeInt(var4, var5));
            }
        }

        this.renderPass = var3.parseInt(var1.getProperty("renderPass"), -1);
        this.innerSeams = var3.parseBoolean(var1.getProperty("innerSeams"), false);
        this.ctmTileIndexes = this.parseCtmTileIndexes(var1);
        this.width = var3.parseInt(var1.getProperty("width"), -1);
        this.height = var3.parseInt(var1.getProperty("height"), -1);
        this.weights = var3.parseIntList(var1.getProperty("weights"));
        this.randomLoops = var3.parseInt(var1.getProperty("randomLoops"), 0);
        this.symmetry = parseSymmetry(var1.getProperty("symmetry"));
        this.linked = var3.parseBoolean(var1.getProperty("linked"), false);
        this.nbtName = var3.parseNbtTagValue("name", var1.getProperty("name"));
        this.connectBlocks = var3.parseMatchBlocks(var1.getProperty("connectBlocks"));
        this.connectTiles = this.parseMatchTiles(var1.getProperty("connectTiles"));
        this.tintIndex = var3.parseInt(var1.getProperty("tintIndex"), -1);
        this.tintBlockState = var3.parseBlockState(var1.getProperty("tintBlock"), Blocks.air.getDefaultState());
        this.layer = var3.parseBlockRenderLayer(var1.getProperty("layer"), EnumWorldBlockLayer.CUTOUT_MIPPED);
    }

    private int[] parseCtmTileIndexes(Properties var1) {
        if (this.tiles == null) {
            return null;
        }

        HashMap var2 = new HashMap();

        for (Object var4 : var1.keySet()) {
            if (var4 instanceof String var5) {
                String var6 = "ctm.";
                if (var5.startsWith(var6)) {
                    String var7 = var5.substring(var6.length());
                    String var8 = var1.getProperty(var5);
                    if (var8 != null) {
                        var8 = var8.trim();
                        int var9 = Config.parseInt(var7, -1);
                        if (var9 >= 0 && var9 <= 46) {
                            int var10 = Config.parseInt(var8, -1);
                            if (var10 >= 0 && var10 < this.tiles.length) {
                                var2.put(var9, var10);
                            } else {
                                Config.error("Invalid CTM tile index: " + var8);
                            }
                        } else {
                            Config.error("Invalid CTM index: " + var7);
                        }
                    }
                }
            }
        }

        if (var2.isEmpty()) {
            return null;
        }

        int[] var11 = new int[47];

        for (int var12 = 0; var12 < var11.length; var12++) {
            var11[var12] = -1;
            if (var2.containsKey(var12)) {
                var11[var12] = (Integer)var2.get(var12);
            }
        }

        return var11;
    }

    private String[] parseMatchTiles(String var1) {
        if (var1 == null) {
            return null;
        }

        String[] var2 = Config.tokenize(var1, " ");

        for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            if (var4.endsWith(".png")) {
                var4 = var4.substring(0, var4.length() - 4);
            }

            var4 = TextureUtils.fixResourcePath(var4, this.basePath);
            var2[var3] = var4;
        }

        return var2;
    }

    private static String parseName(String var0) {
        String var1 = var0;
        int var2 = var0.lastIndexOf(47);
        if (var2 >= 0) {
            var1 = var0.substring(var2 + 1);
        }

        int var3 = var1.lastIndexOf(46);
        if (var3 >= 0) {
            var1 = var1.substring(0, var3);
        }

        return var1;
    }

    private static String parseBasePath(String var0) {
        int var1 = var0.lastIndexOf(47);
        return var1 < 0 ? "" : var0.substring(0, var1);
    }

    private String[] parseTileNames(String var1) {
        if (var1 == null) {
            return null;
        }

        ArrayList var2 = new ArrayList();
        String[] var3 = Config.tokenize(var1, " ,");

        for (String var7 : var3) {
            if (var7.contains("-")) {
                String[] var8 = Config.tokenize(var7, "-");
                if (var8.length == 2) {
                    int var9 = Config.parseInt(var8[0], -1);
                    int var10 = Config.parseInt(var8[1], -1);
                    if (var9 >= 0 && var10 >= 0) {
                        if (var9 > var10) {
                            Config.error("Invalid interval: " + var7 + ", when parsing: " + var1);
                            continue;
                        }

                        for (int var11 = var9; var11 <= var10; var11++) {
                            var2.add(String.valueOf(var11));
                        }
                        continue;
                    }
                }
            }

            var2.add(var7);
        }

        String[] var12 = (String[])var2.toArray(new String[0]);

        for (int var13 = 0; var13 < var12.length; var13++) {
            String var14 = var12[var13];
            var14 = TextureUtils.fixResourcePath(var14, this.basePath);
            if (!var14.startsWith(this.basePath) && !var14.startsWith("textures/") && !var14.startsWith("mcpatcher/")) {
                var14 = this.basePath + "/" + var14;
            }

            if (var14.endsWith(".png")) {
                var14 = var14.substring(0, var14.length() - 4);
            }

            if (var14.startsWith("/")) {
                var14 = var14.substring(1);
            }

            var12[var13] = var14;
        }

        return var12;
    }

    private static int parseSymmetry(String var0) {
        if (var0 == null) {
            return 1;
        }

        var0 = var0.trim();
        if (var0.equals("opposite")) {
            return 2;
        }

        if (var0.equals("all")) {
            return 6;
        }

        Config.error("Unknown symmetry: " + var0);
        return 1;
    }

    private static int parseFaces(String var0) {
        if (var0 == null) {
            return 63;
        }

        String[] var1 = Config.tokenize(var0, " ,");
        int var2 = 0;

        for (String var6 : var1) {
            int var7 = parseFace(var6);
            var2 |= var7;
        }

        return var2;
    }

    private static int parseFace(String var0) {
        var0 = var0.toLowerCase();
        if (var0.equals("bottom") || var0.equals("down")) {
            return 1;
        }

        if (var0.equals("top") || var0.equals("up")) {
            return 2;
        }

        if (var0.equals("north")) {
            return 4;
        }

        if (var0.equals("south")) {
            return 8;
        }

        if (var0.equals("east")) {
            return 32;
        }

        if (var0.equals("west")) {
            return 16;
        }

        if (var0.equals("sides")) {
            return 60;
        }

        if (var0.equals("all")) {
            return 63;
        }

        Config.error("Unknown face: " + var0);
        return 128;
    }

    private static int parseConnect(String var0) {
        if (var0 == null) {
            return 0;
        }

        var0 = var0.trim();
        if (var0.equals("block")) {
            return 1;
        }

        if (var0.equals("tile")) {
            return 2;
        }

        if (var0.equals("material")) {
            return 3;
        }

        Config.error("Unknown connect: " + var0);
        return 128;
    }

    public static IProperty getProperty(String var0, Collection<IProperty> var1) {
        for (IProperty var3 : var1) {
            if (var0.equals(var3.getName())) {
                return var3;
            }
        }

        return null;
    }

    private static int parseMethod(String var0) {
        if (var0 == null) {
            return 1;
        }

        var0 = var0.trim();
        if (var0.equals("ctm") || var0.equals("glass")) {
            return 1;
        }

        if (var0.equals("ctm_compact")) {
            return 10;
        }

        if (var0.equals("horizontal") || var0.equals("bookshelf")) {
            return 2;
        }

        if (var0.equals("vertical")) {
            return 6;
        }

        if (var0.equals("top")) {
            return 3;
        }

        if (var0.equals("random")) {
            return 4;
        }

        if (var0.equals("repeat")) {
            return 5;
        }

        if (var0.equals("fixed")) {
            return 7;
        }

        if (var0.equals("horizontal+vertical") || var0.equals("h+v")) {
            return 8;
        }

        if (var0.equals("vertical+horizontal") || var0.equals("v+h")) {
            return 9;
        }

        if (var0.equals("overlay")) {
            return 11;
        }

        if (var0.equals("overlay_fixed")) {
            return 12;
        }

        if (var0.equals("overlay_random")) {
            return 13;
        }

        if (var0.equals("overlay_repeat")) {
            return 14;
        }

        if (var0.equals("overlay_ctm")) {
            return 15;
        }

        Config.error("Unknown method: " + var0);
        return 0;
    }

    public boolean isValid(String pos) {
        if (this.name == null || this.name.length() <= 0) {
            Config.error("No name found: " + pos);
            return false;
        }

        if (this.basePath == null) {
            Config.error("No base path found: " + pos);
            return false;
        }

        if (this.matchBlocks == null) {
            this.matchBlocks = this.detectMatchBlocks();
        }

        if (this.matchTiles == null && this.matchBlocks == null) {
            this.matchTiles = this.detectMatchTiles();
        }

        if (this.matchBlocks == null && this.matchTiles == null) {
            Config.error("No matchBlocks or matchTiles specified: " + pos);
            return false;
        }

        if (this.method == 0) {
            Config.error("No method: " + pos);
            return false;
        }

        if (this.tiles != null && this.tiles.length > 0) {
            if (this.connect == 0) {
                this.connect = this.detectConnect();
            }

            if (this.connect == 128) {
                Config.error("Invalid connect in: " + pos);
                return false;
            }

            if (this.renderPass > 0) {
                Config.error("Render pass not supported: " + this.renderPass);
                return false;
            }

            if ((this.faces & 128) != 0) {
                Config.error("Invalid faces in: " + pos);
                return false;
            }

            if ((this.symmetry & 128) != 0) {
                Config.error("Invalid symmetry in: " + pos);
                return false;
            }

            switch (this.method) {
                case 1:
                    return this.isValidCtm(pos);
                case 2:
                    return this.isValidHorizontal(pos);
                case 3:
                    return this.isValidTop(pos);
                case 4:
                    return this.isValidRandom(pos);
                case 5:
                    return this.isValidRepeat(pos);
                case 6:
                    return this.isValidVertical(pos);
                case 7:
                    return this.isValidFixed(pos);
                case 8:
                    return this.isValidHorizontalVertical(pos);
                case 9:
                    return this.isValidVerticalHorizontal(pos);
                case 10:
                    return this.isValidCtmCompact(pos);
                case 11:
                    return this.isValidOverlay(pos);
                case 12:
                    return this.isValidOverlayFixed(pos);
                case 13:
                    return this.isValidOverlayRandom(pos);
                case 14:
                    return this.isValidOverlayRepeat(pos);
                case 15:
                    return this.isValidOverlayCtm(pos);
                default:
                    Config.error("Unknown method: " + pos);
                    return false;
            }
        } else {
            Config.error("No tiles specified: " + pos);
            return false;
        }
    }

    private int detectConnect() {
        return this.matchBlocks != null ? 1 : (this.matchTiles != null ? 2 : 128);
    }

    private MatchBlock[] detectMatchBlocks() {
        int[] var1 = this.detectMatchBlockIds();
        if (var1 == null) {
            return null;
        }

        MatchBlock[] var2 = new MatchBlock[var1.length];

        for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new MatchBlock(var1[var3]);
        }

        return var2;
    }

    private int[] detectMatchBlockIds() {
        if (!this.name.startsWith("block")) {
            return null;
        }

        int var1 = "block".length();

        int var2;
        for (var2 = var1; var2 < this.name.length(); var2++) {
            char var3 = this.name.charAt(var2);
            if (var3 < '0' || var3 > '9') {
                break;
            }
        }

        if (var2 == var1) {
            return null;
        }

        String var5 = this.name.substring(var1, var2);
        int var4 = Config.parseInt(var5, -1);
        return var4 < 0 ? null : new int[]{var4};
    }

    private String[] detectMatchTiles() {
        TextureAtlasSprite var1 = getIcon(this.name);
        return var1 == null ? null : new String[]{this.name};
    }

    private static TextureAtlasSprite getIcon(String var0) {
        TextureMap var1 = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite var2 = var1.getSpriteSafe(var0);
        if (var2 == null) {
            var2 = var1.getSpriteSafe("blocks/" + var0);
        }

        return var2;
    }

    private boolean isValidCtm(String var1) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("0-11 16-27 32-43 48-58");
        }

        if (this.tiles.length < 47) {
            Config.error("Invalid tiles, must be at least 47: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidCtmCompact(String var1) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("0-4");
        }

        if (this.tiles.length < 5) {
            Config.error("Invalid tiles, must be at least 5: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidOverlay(String var1) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("0-16");
        }

        if (this.tiles.length < 17) {
            Config.error("Invalid tiles, must be at least 17: " + var1);
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.error("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayFixed(String var1) {
        if (!this.isValidFixed(var1)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.error("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayRandom(String var1) {
        if (!this.isValidRandom(var1)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.error("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayRepeat(String var1) {
        if (!this.isValidRepeat(var1)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.error("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidOverlayCtm(String var1) {
        if (!this.isValidCtm(var1)) {
            return false;
        }

        if (this.layer != null && this.layer != EnumWorldBlockLayer.SOLID) {
            return true;
        }

        Config.error("Invalid overlay layer: " + this.layer);
        return false;
    }

    private boolean isValidHorizontal(String var1) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("12-15");
        }

        if (this.tiles.length != 4) {
            Config.error("Invalid tiles, must be exactly 4: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidVertical(String var1) {
        if (this.tiles == null) {
            Config.error("No tiles defined for vertical: " + var1);
            return false;
        } else if (this.tiles.length != 4) {
            Config.error("Invalid tiles, must be exactly 4: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidHorizontalVertical(String var1) {
        if (this.tiles == null) {
            Config.error("No tiles defined for horizontal+vertical: " + var1);
            return false;
        } else if (this.tiles.length != 7) {
            Config.error("Invalid tiles, must be exactly 7: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidVerticalHorizontal(String var1) {
        if (this.tiles == null) {
            Config.error("No tiles defined for vertical+horizontal: " + var1);
            return false;
        } else if (this.tiles.length != 7) {
            Config.error("Invalid tiles, must be exactly 7: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidRandom(String var1) {
        if (this.tiles != null && this.tiles.length > 0) {
            if (this.weights != null) {
                if (this.weights.length > this.tiles.length) {
                    Config.error("More weights defined than tiles, trimming weights: " + var1);
                    int[] var2 = new int[this.tiles.length];
                    System.arraycopy(this.weights, 0, var2, 0, var2.length);
                    this.weights = var2;
                }

                if (this.weights.length < this.tiles.length) {
                    Config.error("Less weights defined than tiles, expanding weights: " + var1);
                    int[] var5 = new int[this.tiles.length];
                    System.arraycopy(this.weights, 0, var5, 0, this.weights.length);
                    int var3 = MathUtils.getAverage(this.weights);

                    for (int var4 = this.weights.length; var4 < var5.length; var4++) {
                        var5[var4] = var3;
                    }

                    this.weights = var5;
                }

                this.sumWeights = new int[this.weights.length];
                int var6 = 0;

                for (int var7 = 0; var7 < this.weights.length; var7++) {
                    var6 += this.weights[var7];
                    this.sumWeights[var7] = var6;
                }

                this.sumAllWeights = var6;
                if (this.sumAllWeights <= 0) {
                    Config.error("Invalid sum of all weights: " + var6);
                    this.sumAllWeights = 1;
                }
            }

            if (this.randomLoops >= 0 && this.randomLoops <= 9) {
                return true;
            }

            Config.error("Invalid randomLoops: " + this.randomLoops);
            return false;
        } else {
            Config.error("Tiles not defined: " + var1);
            return false;
        }
    }

    private boolean isValidRepeat(String var1) {
        if (this.tiles == null) {
            Config.error("Tiles not defined: " + var1);
            return false;
        } else if (this.width <= 0) {
            Config.error("Invalid width: " + var1);
            return false;
        } else if (this.height <= 0) {
            Config.error("Invalid height: " + var1);
            return false;
        } else if (this.tiles.length != this.width * this.height) {
            Config.error("Number of tiles does not equal width x height: " + var1);
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidFixed(String var1) {
        if (this.tiles == null) {
            Config.error("Tiles not defined: " + var1);
            return false;
        } else if (this.tiles.length != 1) {
            Config.error("Number of tiles should be 1 for method: fixed.");
            return false;
        } else {
            return true;
        }
    }

    private boolean isValidTop(String var1) {
        if (this.tiles == null) {
            this.tiles = this.parseTileNames("66");
        }

        if (this.tiles.length != 1) {
            Config.error("Invalid tiles, must be exactly 1: " + var1);
            return false;
        } else {
            return true;
        }
    }

    public void updateIcons(TextureMap var1) {
        if (this.matchTiles != null) {
            this.matchTileIcons = registerIcons(this.matchTiles, var1, false, false);
        }

        if (this.connectTiles != null) {
            this.connectTileIcons = registerIcons(this.connectTiles, var1, false, false);
        }

        if (this.tiles != null) {
            this.tileIcons = registerIcons(this.tiles, var1, true, !isMethodOverlay(this.method));
        }
    }

    private static boolean isMethodOverlay(int var0) {
        switch (var0) {
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            default:
                return false;
        }
    }

    private static TextureAtlasSprite[] registerIcons(String[] var0, TextureMap var1, boolean var2, boolean var3) {
        if (var0 == null) {
            return null;
        }

        ArrayList var4 = new ArrayList();

        for (String var8 : var0) {
            ResourceLocation var9 = new ResourceLocation(var8);
            String var10 = var9.getResourceDomain();
            String var11 = var9.getResourcePath();
            if (!var11.contains("/")) {
                var11 = "textures/blocks/" + var11;
            }

            String var12 = var11 + ".png";
            if (var2 && var12.endsWith("<skip>.png")) {
                var4.add(null);
            } else if (var3 && var12.endsWith("<default>.png")) {
                var4.add(ConnectedTextures.SPRITE_DEFAULT);
            } else {
                ResourceLocation var13 = new ResourceLocation(var10, var12);
                boolean var14 = Config.isFromDefaultResourcePack(var13);
                if (!var14) {
                    Config.error("File not found: " + var12);
                }

                String var15 = "textures/";
                String var16 = var11;
                if (var11.startsWith(var15)) {
                    var16 = var11.substring(var15.length());
                }

                ResourceLocation var17 = new ResourceLocation(var10, var16);
                TextureAtlasSprite var18 = var1.registerSprite(var17);
                var4.add(var18);
            }
        }

        return (TextureAtlasSprite[])var4.toArray(new TextureAtlasSprite[0]);
    }

    public boolean matchesBlockId(int var1) {
        return Matches.blockId(var1, this.matchBlocks);
    }

    public boolean matchesBlock(int var1, int var2) {
        return Matches.block(var1, var2, this.matchBlocks) && Matches.metadata(var2, this.metadatas);
    }

    public boolean matchesIcon(TextureAtlasSprite var1) {
        return Matches.sprite(var1, this.matchTileIcons);
    }

    @Override
    public String toString() {
        return "CTM name: "
            + this.name
            + ", basePath: "
            + this.basePath
            + ", matchBlocks: "
            + Config.arrayToString(this.matchBlocks)
            + ", matchTiles: "
            + Config.arrayToString(this.matchTiles);
    }

    public boolean matchesBiome(BiomeGenBase var1) {
        return Matches.biome(var1, this.biomes);
    }

    public int getMetadataMax() {
        int var1 = -1;
        var1 = this.getMax(this.metadatas, var1);
        if (this.matchBlocks != null) {
            for (MatchBlock var5 : this.matchBlocks) {
                var1 = this.getMax(var5.getMetadatas(), var1);
            }
        }

        return var1;
    }

    private int getMax(int[] var1, int var2) {
        if (var1 != null) {
            for (int var6 : var1) {
                if (var6 > var2) {
                    var2 = var6;
                }
            }
        }

        return var2;
    }
}
