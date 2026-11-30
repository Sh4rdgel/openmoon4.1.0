package net.optifine.shaders.config;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.src.Config;
import net.optifine.expr.ExpressionFloatArrayCached;
import net.optifine.expr.ExpressionFloatCached;
import net.optifine.expr.ExpressionParser;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionBool;
import net.optifine.expr.IExpressionFloat;
import net.optifine.expr.IExpressionFloatArray;
import net.optifine.expr.ParseException;
import net.optifine.render.GlAlphaState;
import net.optifine.render.GlBlendState;
import net.optifine.shaders.IShaderPack;
import net.optifine.shaders.Program;
import net.optifine.shaders.SMCLog;
import net.optifine.shaders.ShaderUtils;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.uniform.CustomUniform;
import net.optifine.shaders.uniform.CustomUniforms;
import net.optifine.shaders.uniform.ShaderExpressionResolver;
import net.optifine.shaders.uniform.UniformType;
import net.optifine.util.StrUtils;

public class ShaderPackParser {
    private static final Pattern PATTERN_VERSION = Pattern.compile("^\\s*#version\\s+.*$");
    private static final Pattern PATTERN_INCLUDE = Pattern.compile("^\\s*#include\\s+\"([A-Za-z0-9_/.]+)\".*$");
    private static final Set<String> setConstNames = makeSetConstNames();
    private static final Map<String, Integer> mapAlphaFuncs = makeMapAlphaFuncs();
    private static final Map<String, Integer> mapBlendFactors = makeMapBlendFactors();

    public static ShaderOption[] parseShaderPackOptions(IShaderPack var0, String[] var1, List<Integer> var2) {
        if (var0 == null) {
            return new ShaderOption[0];
        }

        HashMap var3 = new HashMap();
        collectShaderOptions(var0, "/shaders", var1, var3);

        for (int var5 : var2) {
            String var6 = "/shaders/world" + var5;
            collectShaderOptions(var0, var6, var1, var3);
        }

        Collection var7 = var3.values();
        ShaderOption[] var8 = (ShaderOption[])var7.toArray(new ShaderOption[0]);
        Comparator<ShaderOption> var9 = (var0x, var1x) -> var0x.getName().compareToIgnoreCase(var1x.getName());
        Arrays.sort(var8, var9);
        return var8;
    }

    private static void collectShaderOptions(IShaderPack var0, String var1, String[] var2, Map<String, ShaderOption> var3) {
        for (String var7 : var2) {
            if (!var7.equals("")) {
                String var8 = var1 + "/" + var7 + ".vsh";
                String var9 = var1 + "/" + var7 + ".fsh";
                collectShaderOptions(var0, var8, var3);
                collectShaderOptions(var0, var9, var3);
            }
        }
    }

    private static void collectShaderOptions(IShaderPack var0, String var1, Map<String, ShaderOption> var2) {
        String[] var3 = getLines(var0, var1);

        for (String var7 : var3) {
            ShaderOption var8 = getShaderOption(var7, var1);
            if (var8 != null && !var8.getName().startsWith(ShaderMacros.getPrefixMacro()) && (!var8.isVisible() || isOptionUsed(var8, var3))) {
                String var9 = var8.getName();
                ShaderOption var10 = (ShaderOption)var2.get(var9);
                if (var10 != null) {
                    if (!Config.equals(var10.getValueDefault(), var8.getValueDefault())) {
                        Config.error("Ambiguous shader option: " + var8.getName());
                        Config.error(" - in " + Config.arrayToString(var10.getPaths()) + ": " + var10.getValueDefault());
                        Config.error(" - in " + Config.arrayToString(var8.getPaths()) + ": " + var8.getValueDefault());
                        var10.setEnabled(false);
                    }

                    if (var10.getSourceLine() == null || var10.getSourceLine().length() == 0) {
                        var10.setDescription(var8.getSourceLine());
                    }

                    var10.addPaths(var8.getPaths());
                } else {
                    var2.put(var9, var8);
                }
            }
        }
    }

    private static boolean isOptionUsed(ShaderOption var0, String[] var1) {
        for (String var5 : var1) {
            if (var0.isUsedInLine(var5)) {
                return true;
            }
        }

        return false;
    }

    private static String[] getLines(IShaderPack var0, String var1) {
        try {
            ArrayList var2 = new ArrayList();
            String var3 = loadFile(var1, var0, 0, var2, 0);
            if (var3 == null) {
                return new String[0];
            }

            ByteArrayInputStream var4 = new ByteArrayInputStream(var3.getBytes());
            return Config.readLines(var4);
        } catch (IOException var5) {
            Config.warn(var5.getClass().getName() + ": " + var5.getMessage());
            return new String[0];
        }
    }

    private static ShaderOption getShaderOption(String var0, String var1) {
        ShaderOption var2 = null;
        if (var2 == null) {
            var2 = ShaderOptionSwitch.parseOption(var0, var1);
        }

        if (var2 == null) {
            var2 = ShaderOptionVariable.parseOption(var0, var1);
        }

        if (var2 != null) {
            return var2;
        }

        if (var2 == null) {
            var2 = ShaderOptionSwitchConst.parseOption(var0, var1);
        }

        if (var2 == null) {
            var2 = ShaderOptionVariableConst.parseOption(var0, var1);
        }

        return var2 != null && setConstNames.contains(var2.getName()) ? var2 : null;
    }

    private static Set<String> makeSetConstNames() {
        HashSet var0 = new HashSet();
        var0.add("shadowMapResolution");
        var0.add("shadowMapFov");
        var0.add("shadowDistance");
        var0.add("shadowDistanceRenderMul");
        var0.add("shadowIntervalSize");
        var0.add("generateShadowMipmap");
        var0.add("generateShadowColorMipmap");
        var0.add("shadowHardwareFiltering");
        var0.add("shadowHardwareFiltering0");
        var0.add("shadowHardwareFiltering1");
        var0.add("shadowtex0Mipmap");
        var0.add("shadowtexMipmap");
        var0.add("shadowtex1Mipmap");
        var0.add("shadowcolor0Mipmap");
        var0.add("shadowColor0Mipmap");
        var0.add("shadowcolor1Mipmap");
        var0.add("shadowColor1Mipmap");
        var0.add("shadowtex0Nearest");
        var0.add("shadowtexNearest");
        var0.add("shadow0MinMagNearest");
        var0.add("shadowtex1Nearest");
        var0.add("shadow1MinMagNearest");
        var0.add("shadowcolor0Nearest");
        var0.add("shadowColor0Nearest");
        var0.add("shadowColor0MinMagNearest");
        var0.add("shadowcolor1Nearest");
        var0.add("shadowColor1Nearest");
        var0.add("shadowColor1MinMagNearest");
        var0.add("wetnessHalflife");
        var0.add("drynessHalflife");
        var0.add("eyeBrightnessHalflife");
        var0.add("centerDepthHalflife");
        var0.add("sunPathRotation");
        var0.add("ambientOcclusionLevel");
        var0.add("superSamplingLevel");
        var0.add("noiseTextureResolution");
        return var0;
    }

    public static ShaderProfile[] parseProfiles(Properties var0, ShaderOption[] var1) {
        String var2 = "profile.";
        ArrayList<ShaderProfile> var3 = new ArrayList<>();

        for (String var5 : (Iterable<String>)(Object)var0.keySet()) {
            if (var5.startsWith(var2)) {
                String var6 = var5.substring(var2.length());
                var0.getProperty(var5);
                HashSet var7 = new HashSet();
                ShaderProfile var8 = parseProfile(var6, var0, var7, var1);
                if (var8 != null) {
                    var3.add(var8);
                }
            }
        }

        return var3.size() == 0 ? null : var3.toArray(new ShaderProfile[0]);
    }

    public static Map<String, IExpressionBool> parseProgramConditions(Properties var0, ShaderOption[] var1) {
        String var2 = "program.";
        Pattern var3 = Pattern.compile("program\\.([^.]+)\\.enabled");
        HashMap var4 = new HashMap();

        for (String var6 : (Iterable<String>)(Object)var0.keySet()) {
            Matcher var7 = var3.matcher(var6);
            if (var7.matches()) {
                String var8 = var7.group(1);
                String var9 = var0.getProperty(var6).trim();
                IExpressionBool var10 = parseOptionExpression(var9, var1);
                if (var10 == null) {
                    SMCLog.severe("Error parsing program condition: " + var6);
                } else {
                    var4.put(var8, var10);
                }
            }
        }

        return var4;
    }

    private static IExpressionBool parseOptionExpression(String var0, ShaderOption[] var1) {
        try {
            ShaderOptionResolver var2 = new ShaderOptionResolver(var1);
            ExpressionParser var3 = new ExpressionParser(var2);
            return var3.parseBool(var0);
        } catch (ParseException var4) {
            SMCLog.warning(var4.getClass().getName() + ": " + var4.getMessage());
            return null;
        }
    }

    public static Set<String> parseOptionSliders(Properties var0, ShaderOption[] var1) {
        HashSet var2 = new HashSet();
        String var3 = var0.getProperty("sliders");
        if (var3 != null) {
            String[] var4 = Config.tokenize(var3, " ");

            for (String var8 : var4) {
                ShaderOption var9 = ShaderUtils.getShaderOption(var8, var1);
                if (var9 == null) {
                    Config.error("Invalid shader option: " + var8);
                } else {
                    var2.add(var8);
                }
            }
        }

        return var2;
    }

    private static ShaderProfile parseProfile(String var0, Properties var1, Set<String> var2, ShaderOption[] var3) {
        String var4 = "profile.";
        String var5 = var4 + var0;
        if (var2.contains(var5)) {
            Config.error("[Shaders] Profile already parsed: " + var0);
            return null;
        }

        var2.add(var0);
        ShaderProfile var6 = new ShaderProfile(var0);
        String var7 = var1.getProperty(var5);
        String[] var8 = Config.tokenize(var7, " ");

        for (String var12 : var8) {
            if (var12.startsWith(var4)) {
                String var13 = var12.substring(var4.length());
                ShaderProfile var14 = parseProfile(var13, var1, var2, var3);
                if (var6 != null) {
                    var6.addOptionValues(var14);
                    var6.addDisabledPrograms(var14.getDisabledPrograms());
                }
            } else {
                String[] var18 = Config.tokenize(var12, ":=");
                if (var18.length == 1) {
                    String var19 = var18[0];
                    boolean var15 = true;
                    if (var19.startsWith("!")) {
                        var15 = false;
                        var19 = var19.substring(1);
                    }

                    String var16 = "program.";
                    if (var19.startsWith(var16)) {
                        String var17 = var19.substring(var16.length());
                        if (!Shaders.isProgramPath(var17)) {
                            Config.error("Invalid program: " + var17 + " in profile: " + var6.getName());
                        } else if (var15) {
                            var6.removeDisabledProgram(var17);
                        } else {
                            var6.addDisabledProgram(var17);
                        }
                    } else {
                        ShaderOption var23 = ShaderUtils.getShaderOption(var19, var3);
                        if (!(var23 instanceof ShaderOptionSwitch)) {
                            Config.error("[Shaders] Invalid option: " + var19);
                        } else {
                            var6.addOptionValue(var19, String.valueOf(var15));
                            var23.setVisible(true);
                        }
                    }
                } else if (var18.length != 2) {
                    Config.error("[Shaders] Invalid option value: " + var12);
                } else {
                    String var20 = var18[0];
                    String var21 = var18[1];
                    ShaderOption var22 = ShaderUtils.getShaderOption(var20, var3);
                    if (var22 == null) {
                        Config.error("[Shaders] Invalid option: " + var12);
                    } else if (!var22.setValue(var21)) {
                        Config.error("[Shaders] Invalid value: " + var12);
                    } else {
                        var22.setVisible(true);
                        var6.addOptionValue(var20, var21);
                    }
                }
            }
        }

        return var6;
    }

    public static Map<String, ScreenShaderOptions> parseGuiScreens(Properties var0, ShaderProfile[] var1, ShaderOption[] var2) {
        HashMap var3 = new HashMap();
        parseGuiScreen("screen", var0, var3, var1, var2);
        return var3.isEmpty() ? null : var3;
    }

    private static boolean parseGuiScreen(String var0, Properties var1, Map<String, ScreenShaderOptions> var2, ShaderProfile[] var3, ShaderOption[] var4) {
        String var5 = var1.getProperty(var0);
        if (var5 == null) {
            return false;
        }

        ArrayList var6 = new ArrayList();
        HashSet var7 = new HashSet();
        String[] var8 = Config.tokenize(var5, " ");

        for (String var12 : var8) {
            if (var12.equals("<empty>")) {
                var6.add(null);
            } else if (var7.contains(var12)) {
                Config.error("[Shaders] Duplicate option: " + var12 + ", key: " + var0);
            } else {
                var7.add(var12);
                if (var12.equals("<profile>")) {
                    if (var3 == null) {
                        Config.error("[Shaders] Option profile can not be used, no profiles defined: " + var12 + ", key: " + var0);
                    } else {
                        ShaderOptionProfile var13 = new ShaderOptionProfile(var3, var4);
                        var6.add(var13);
                    }
                } else if (var12.equals("*")) {
                    ShaderOptionRest var19 = new ShaderOptionRest("<rest>");
                    var6.add(var19);
                } else if (var12.startsWith("[") && var12.endsWith("]")) {
                    String var21 = StrUtils.removePrefixSuffix(var12, "[", "]");
                    if (!var21.matches("^[a-zA-Z0-9_]+$")) {
                        Config.error("[Shaders] Invalid screen: " + var12 + ", key: " + var0);
                    } else if (!parseGuiScreen("screen." + var21, var1, var2, var3, var4)) {
                        Config.error("[Shaders] Invalid screen: " + var12 + ", key: " + var0);
                    } else {
                        ShaderOptionScreen var14 = new ShaderOptionScreen(var21);
                        var6.add(var14);
                    }
                } else {
                    ShaderOption var20 = ShaderUtils.getShaderOption(var12, var4);
                    if (var20 == null) {
                        Config.error("[Shaders] Invalid option: " + var12 + ", key: " + var0);
                        var6.add(null);
                    } else {
                        var20.setVisible(true);
                        var6.add(var20);
                    }
                }
            }
        }

        ShaderOption[] var15 = (ShaderOption[])var6.toArray(new ShaderOption[0]);
        String var16 = var1.getProperty(var0 + ".columns");
        int var17 = Config.parseInt(var16, 2);
        ScreenShaderOptions var18 = new ScreenShaderOptions(var0, var15, var17);
        var2.put(var0, var18);
        return true;
    }

    public static BufferedReader resolveIncludes(BufferedReader var0, String var1, IShaderPack var2, int var3, List<String> var4, int var5) throws IOException {
        String var6 = "/";
        int var7 = var1.lastIndexOf("/");
        if (var7 >= 0) {
            var6 = var1.substring(0, var7);
        }

        CharArrayWriter var8 = new CharArrayWriter();
        int var9 = -1;
        LinkedHashSet var10 = new LinkedHashSet();
        int var11 = 1;

        while (true) {
            String var12 = var0.readLine();
            if (var12 == null) {
                char[] var21 = var8.toCharArray();
                if (var9 >= 0 && var10.size() > 0) {
                    StringBuilder var24 = new StringBuilder();

                    for (ShaderMacro var30 : (Iterable<ShaderMacro>)(Object)var10) {
                        var24.append("#define ");
                        var24.append(var30.getName());
                        var24.append(" ");
                        var24.append(var30.getValue());
                        var24.append("\n");
                    }

                    String var28 = var24.toString();
                    StringBuilder var31 = new StringBuilder(new String(var21));
                    var31.insert(var9, var28);
                    String var32 = var31.toString();
                    var21 = var32.toCharArray();
                }

                CharArrayReader var25 = new CharArrayReader(var21);
                return new BufferedReader(var25);
            }

            if (var9 < 0) {
                Matcher var13 = PATTERN_VERSION.matcher(var12);
                if (var13.matches()) {
                    String var14 = ShaderMacros.getFixedMacroLines() + ShaderMacros.getOptionMacroLines();
                    String var15 = var12 + "\n" + var14;
                    String var16 = "#line " + (var11 + 1) + " " + var3;
                    var12 = var15 + var16;
                    var9 = var8.size() + var15.length();
                }
            }

            Matcher var20 = PATTERN_INCLUDE.matcher(var12);
            if (var20.matches()) {
                String var22 = var20.group(1);
                boolean var26 = var22.startsWith("/");
                String var29 = var26 ? "/shaders" + var22 : var6 + "/" + var22;
                if (!var4.contains(var29)) {
                    var4.add(var29);
                }

                int var17 = var4.indexOf(var29) + 1;
                var12 = loadFile(var29, var2, var17, var4, var5);
                if (var12 == null) {
                    throw new IOException("Included file not found: " + var1);
                }

                if (var12.endsWith("\n")) {
                    var12 = var12.substring(0, var12.length() - 1);
                }

                String var18 = "#line 1 " + var17 + "\n";
                if (var12.startsWith("#version ")) {
                    var18 = "";
                }

                var12 = var18 + var12 + "\n#line " + (var11 + 1) + " " + var3;
            }

            if (var9 >= 0 && var12.contains(ShaderMacros.getPrefixMacro())) {
                ShaderMacro[] var23 = findMacros(var12, ShaderMacros.getExtensions());
                var10.addAll(Arrays.asList(var23));
            }

            var8.write(var12);
            var8.write("\n");
            var11++;
        }
    }

    private static ShaderMacro[] findMacros(String var0, ShaderMacro[] var1) {
        ArrayList var2 = new ArrayList();

        for (ShaderMacro var6 : var1) {
            if (var0.contains(var6.getName())) {
                var2.add(var6);
            }
        }

        return (ShaderMacro[])var2.toArray(new ShaderMacro[0]);
    }

    private static String loadFile(String var0, IShaderPack var1, int var2, List<String> var3, int var4) throws IOException {
        if (var4 >= 10) {
            throw new IOException("#include depth exceeded: " + var4 + ", file: " + var0);
        }

        var4++;
        InputStream var5 = var1.getResourceAsStream(var0);
        if (var5 == null) {
            return null;
        }

        InputStreamReader var6 = new InputStreamReader(var5, StandardCharsets.US_ASCII);
        BufferedReader var7 = new BufferedReader(var6);
        var7 = resolveIncludes(var7, var0, var1, var2, var3, var4);
        CharArrayWriter var8 = new CharArrayWriter();

        while (true) {
            String var9 = var7.readLine();
            if (var9 == null) {
                return var8.toString();
            }

            var8.write(var9);
            var8.write("\n");
        }
    }

    public static CustomUniforms parseCustomUniforms(Properties var0) {
        String var1 = "uniform";
        String var2 = "variable";
        String var3 = var1 + ".";
        String var4 = var2 + ".";
        HashMap var5 = new HashMap();
        ArrayList var6 = new ArrayList();

        for (String var8 : (Iterable<String>)(Object)var0.keySet()) {
            String[] var9 = Config.tokenize(var8, ".");
            if (var9.length == 3) {
                String var10 = var9[0];
                String var11 = var9[1];
                String var12 = var9[2];
                String var13 = var0.getProperty(var8).trim();
                if (var5.containsKey(var12)) {
                    SMCLog.warning("Expression already defined: " + var12);
                } else if (var10.equals(var1) || var10.equals(var2)) {
                    SMCLog.info("Custom " + var10 + ": " + var12);
                    CustomUniform var14 = parseCustomUniform(var10, var12, var11, var13, var5);
                    if (var14 != null) {
                        var5.put(var12, var14.getExpression());
                        if (!var10.equals(var2)) {
                            var6.add(var14);
                        }
                    }
                }
            }
        }

        if (var6.size() == 0) {
            return null;
        }

        CustomUniform[] var15 = (CustomUniform[])var6.toArray(new CustomUniform[0]);
        return new CustomUniforms(var15, var5);
    }

    private static CustomUniform parseCustomUniform(String var0, String var1, String var2, String var3, Map<String, IExpression> var4) {
        try {
            UniformType var5 = UniformType.parse(var2);
            if (var5 == null) {
                SMCLog.warning("Unknown " + var0 + " type: " + var5);
                return null;
            } else {
                ShaderExpressionResolver var6 = new ShaderExpressionResolver(var4);
                ExpressionParser var7 = new ExpressionParser(var6);
                IExpression var8 = var7.parse(var3);
                ExpressionType var9 = var8.getExpressionType();
                if (!var5.matchesExpressionType(var9)) {
                    SMCLog.warning("Expression type does not match " + var0 + " type, expression: " + var9 + ", " + var0 + ": " + var5 + " " + var1);
                    return null;
                } else {
                    var8 = makeExpressionCached(var8);
                    return new CustomUniform(var1, var5, var8);
                }
            }
        } catch (ParseException var10) {
            SMCLog.warning(var10.getClass().getName() + ": " + var10.getMessage());
            return null;
        }
    }

    private static IExpression makeExpressionCached(IExpression var0) {
        return var0 instanceof IExpressionFloat
            ? new ExpressionFloatCached((IExpressionFloat)var0)
            : (var0 instanceof IExpressionFloatArray ? new ExpressionFloatArrayCached((IExpressionFloatArray)var0) : var0);
    }

    public static void parseAlphaStates(Properties var0) {
        for (String var2 : (Iterable<String>)(Object)var0.keySet()) {
            String[] var3 = Config.tokenize(var2, ".");
            if (var3.length == 2) {
                String var4 = var3[0];
                String var5 = var3[1];
                if (var4.equals("alphaTest")) {
                    Program var6 = Shaders.getProgram(var5);
                    if (var6 == null) {
                        SMCLog.severe("Invalid program name: " + var5);
                    } else {
                        String var7 = var0.getProperty(var2).trim();
                        GlAlphaState var8 = parseAlphaState(var7);
                        if (var8 != null) {
                            var6.setAlphaState(var8);
                        }
                    }
                }
            }
        }
    }

    private static GlAlphaState parseAlphaState(String var0) {
        String[] var1 = Config.tokenize(var0, " ");
        if (var1.length == 1) {
            String var2 = var1[0];
            if (var2.equals("off") || var2.equals("false")) {
                return new GlAlphaState(false);
            }
        } else if (var1.length == 2) {
            String var6 = var1[0];
            String var3 = var1[1];
            Integer var4 = mapAlphaFuncs.get(var6);
            float var5 = Config.parseFloat(var3, -1.0F);
            if (var4 != null && var5 >= 0.0F) {
                return new GlAlphaState(true, var4, var5);
            }
        }

        SMCLog.severe("Invalid alpha test: " + var0);
        return null;
    }

    public static void parseBlendStates(Properties var0) {
        for (String var2 : (Iterable<String>)(Object)var0.keySet()) {
            String[] var3 = Config.tokenize(var2, ".");
            if (var3.length == 2) {
                String var4 = var3[0];
                String var5 = var3[1];
                if (var4.equals("blend")) {
                    Program var6 = Shaders.getProgram(var5);
                    if (var6 == null) {
                        SMCLog.severe("Invalid program name: " + var5);
                    } else {
                        String var7 = var0.getProperty(var2).trim();
                        GlBlendState var8 = parseBlendState(var7);
                        if (var8 != null) {
                            var6.setBlendState(var8);
                        }
                    }
                }
            }
        }
    }

    private static GlBlendState parseBlendState(String var0) {
        String[] var1 = Config.tokenize(var0, " ");
        if (var1.length == 1) {
            String var2 = var1[0];
            if (var2.equals("off") || var2.equals("false")) {
                return new GlBlendState(false);
            }
        } else if (var1.length == 2 || var1.length == 4) {
            String var10 = var1[0];
            String var3 = var1[1];
            String var4 = var10;
            String var5 = var3;
            if (var1.length == 4) {
                var4 = var1[2];
                var5 = var1[3];
            }

            Integer var6 = mapBlendFactors.get(var10);
            Integer var7 = mapBlendFactors.get(var3);
            Integer var8 = mapBlendFactors.get(var4);
            Integer var9 = mapBlendFactors.get(var5);
            if (var6 != null && var7 != null && var8 != null && var9 != null) {
                return new GlBlendState(true, var6, var7, var8, var9);
            }
        }

        SMCLog.severe("Invalid blend mode: " + var0);
        return null;
    }

    public static void parseRenderScales(Properties var0) {
        for (String var2 : (Iterable<String>)(Object)var0.keySet()) {
            String[] var3 = Config.tokenize(var2, ".");
            if (var3.length == 2) {
                String var4 = var3[0];
                String var5 = var3[1];
                if (var4.equals("scale")) {
                    Program var6 = Shaders.getProgram(var5);
                    if (var6 == null) {
                        SMCLog.severe("Invalid program name: " + var5);
                    } else {
                        String var7 = var0.getProperty(var2).trim();
                        RenderScale var8 = parseRenderScale(var7);
                        if (var8 != null) {
                            var6.setRenderScale(var8);
                        }
                    }
                }
            }
        }
    }

    private static RenderScale parseRenderScale(String var0) {
        String[] var1 = Config.tokenize(var0, " ");
        float var2 = Config.parseFloat(var1[0], -1.0F);
        float var3 = 0.0F;
        float var4 = 0.0F;
        if (var1.length > 1) {
            if (var1.length != 3) {
                SMCLog.severe("Invalid render scale: " + var0);
                return null;
            }

            var3 = Config.parseFloat(var1[1], -1.0F);
            var4 = Config.parseFloat(var1[2], -1.0F);
        }

        if (Config.between(var2, 0.0F, 1.0F) && Config.between(var3, 0.0F, 1.0F) && Config.between(var4, 0.0F, 1.0F)) {
            return new RenderScale(var2, var3, var4);
        }

        SMCLog.severe("Invalid render scale: " + var0);
        return null;
    }

    public static void parseBuffersFlip(Properties var0) {
        for (String var2 : (Iterable<String>)(Object)var0.keySet()) {
            String[] var3 = Config.tokenize(var2, ".");
            if (var3.length == 3) {
                String var4 = var3[0];
                String var5 = var3[1];
                String var6 = var3[2];
                if (var4.equals("flip")) {
                    Program var7 = Shaders.getProgram(var5);
                    if (var7 == null) {
                        SMCLog.severe("Invalid program name: " + var5);
                    } else {
                        Boolean[] var8 = var7.getBuffersFlip();
                        int var9 = Shaders.getBufferIndexFromString(var6);
                        if (var9 >= 0 && var9 < var8.length) {
                            String var10 = var0.getProperty(var2).trim();
                            Boolean var11 = Config.parseBoolean(var10, null);
                            if (var11 == null) {
                                SMCLog.severe("Invalid boolean value: " + var10);
                            } else {
                                var8[var9] = var11;
                            }
                        } else {
                            SMCLog.severe("Invalid buffer name: " + var6);
                        }
                    }
                }
            }
        }
    }

    private static Map<String, Integer> makeMapAlphaFuncs() {
        return Map.of("NEVER", 512, "LESS", 513, "EQUAL", 514, "LEQUAL", 515, "GREATER", 516, "NOTEQUAL", 517, "GEQUAL", 518, "ALWAYS", 519);
    }

    private static Map<String, Integer> makeMapBlendFactors() {
        return Map.ofEntries(
            Map.entry("ZERO", 0),
            Map.entry("ONE", 1),
            Map.entry("SRC_COLOR", 768),
            Map.entry("ONE_MINUS_SRC_COLOR", 769),
            Map.entry("DST_COLOR", 774),
            Map.entry("ONE_MINUS_DST_COLOR", 775),
            Map.entry("SRC_ALPHA", 770),
            Map.entry("ONE_MINUS_SRC_ALPHA", 771),
            Map.entry("DST_ALPHA", 772),
            Map.entry("ONE_MINUS_DST_ALPHA", 773),
            Map.entry("CONSTANT_COLOR", 32769),
            Map.entry("ONE_MINUS_CONSTANT_COLOR", 32770),
            Map.entry("CONSTANT_ALPHA", 32771),
            Map.entry("ONE_MINUS_CONSTANT_ALPHA", 32772),
            Map.entry("SRC_ALPHA_SATURATE", 776)
        );
    }
}
