package net.optifine.config;

import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.src.Config;
import net.optifine.util.StrUtils;
import org.apache.commons.text.StringEscapeUtils;

public class NbtTagValue {
    private String[] parents = null;
    private String name = null;
    private boolean negative = false;
    private int type = 0;
    private String value = null;
    private int valueFormat = 0;
    private Pattern aXk = null;
    private static final int TYPE_TEXT = 0;
    private static final int TYPE_PATTERN = 1;
    private static final int TYPE_IPATTERN = 2;
    private static final int TYPE_REGEX = 3;
    private static final int TYPE_IREGEX = 4;
    private static final String PREFIX_PATTERN = "pattern:";
    private static final String PREFIX_IPATTERN = "ipattern:";
    private static final String PREFIX_REGEX = "regex:";
    private static final String PREFIX_IREGEX = "iregex:";
    private static final int FORMAT_DEFAULT = 0;
    private static final int FORMAT_HEX_COLOR = 1;
    private static final String PREFIX_HEX_COLOR = "#";
    private static final Pattern PATTERN_HEX_COLOR = Pattern.compile("^#[0-9a-f]{6}+$");

    public NbtTagValue(String var1, String var2) {
        String[] var3 = Config.tokenize(var1, ".");
        this.parents = Arrays.copyOfRange(var3, 0, var3.length - 1);
        this.name = var3[var3.length - 1];
        if (var2.startsWith("!")) {
            this.negative = true;
            var2 = var2.substring(1);
        }

        if (var2.startsWith("pattern:")) {
            this.type = 1;
            var2 = var2.substring("pattern:".length());
        } else if (var2.startsWith("ipattern:")) {
            this.type = 2;
            var2 = var2.substring("ipattern:".length()).toLowerCase();
        } else if (var2.startsWith("regex:")) {
            this.type = 3;
            var2 = var2.substring("regex:".length());
        } else if (var2.startsWith("iregex:")) {
            this.type = 4;
            var2 = var2.substring("iregex:".length()).toLowerCase();
        } else {
            this.type = 0;
        }

        var2 = StringEscapeUtils.unescapeJava(var2);
        if (this.type == 0 && PATTERN_HEX_COLOR.matcher(var2).matches()) {
            this.valueFormat = 1;
        }

        this.value = var2;
        if (this.type == 3 || this.type == 4) {
            try {
                this.aXk = Pattern.compile(var2);
            } catch (PatternSyntaxException var5) {
            }
        }
    }

    public boolean matches(NBTTagCompound inv) {
        return this.negative != this.matchesCompound(inv);
    }

    public boolean matchesCompound(NBTTagCompound var1) {
        if (var1 == null) {
            return false;
        }

        NBTBase var2 = var1;

        for (String var6 : this.parents) {
            var2 = getChildTag(var2, var6);
            if (var2 == null) {
                return false;
            }
        }

        if (this.name.equals("*")) {
            return this.matchesAnyChild(var2);
        }

        var2 = getChildTag(var2, this.name);
        return var2 == null ? false : this.matchesBase(var2);
    }

    private boolean matchesAnyChild(NBTBase var1) {
        if (var1 instanceof NBTTagCompound var2) {
            for (String var4 : var2.getKeySet()) {
                NBTBase var5 = var2.getTag(var4);
                if (this.matchesBase(var5)) {
                    return true;
                }
            }
        }

        if (var1 instanceof NBTTagList var6) {
            int var7 = var6.tagCount();

            for (int var8 = 0; var8 < var7; var8++) {
                NBTBase var9 = var6.get(var8);
                if (this.matchesBase(var9)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static NBTBase getChildTag(NBTBase var0, String var1) {
        if (var0 instanceof NBTTagCompound var2) {
            return var2.getTag(var1);
        } else if (var0 instanceof NBTTagList var3) {
            if (var1.equals("count")) {
                return new NBTTagInt(var3.tagCount());
            }

            int var4 = Config.parseInt(var1, -1);
            return var4 >= 0 && var4 < var3.tagCount() ? var3.get(var4) : null;
        } else {
            return null;
        }
    }

    public boolean matchesBase(NBTBase var1) {
        if (var1 == null) {
            return false;
        }

        String var2 = getNbtString(var1, this.valueFormat);
        return this.matchesValue(var2);
    }

    public boolean matchesValue(String var1) {
        if (var1 == null) {
            return false;
        }

        switch (this.type) {
            case 0:
                return var1.equals(this.value);
            case 1:
                return this.matchesPattern(var1, this.value);
            case 2:
                return this.matchesPattern(var1.toLowerCase(), this.value);
            case 3:
                return this.matchesRegex(var1, this.value);
            case 4:
                return this.matchesRegex(var1.toLowerCase(), this.value);
            default:
                throw new IllegalArgumentException("Unknown NbtTagValue type: " + this.type);
        }
    }

    private boolean matchesPattern(String var1, String var2) {
        return StrUtils.equalsMask(var1, var2, '*', '?');
    }

    private boolean matchesRegex(String var1, String var2) {
        return this.aXk != null ? this.aXk.matcher(var1).matches() : var1.matches(var2);
    }

    private static String getNbtString(NBTBase var0, int var1) {
        if (var0 == null) {
            return null;
        } else if (var0 instanceof NBTTagString var2) {
            return var2.getString();
        } else if (var0 instanceof NBTTagInt var3) {
            return var1 == 1 ? "#" + StrUtils.fillLeft(Integer.toHexString(var3.getInt()), 6, '0') : Integer.toString(var3.getInt());
        } else if (var0 instanceof NBTTagByte var4) {
            return Byte.toString(var4.getByte());
        } else if (var0 instanceof NBTTagShort var5) {
            return Short.toString(var5.getShort());
        } else if (var0 instanceof NBTTagLong var6) {
            return Long.toString(var6.getLong());
        } else if (var0 instanceof NBTTagFloat var7) {
            return Float.toString(var7.getFloat());
        } else {
            return var0 instanceof NBTTagDouble var8 ? Double.toString(var8.getDouble()) : var0.toString();
        }
    }

    @Override
    public String toString() {
        StringBuilder var1 = new StringBuilder();

        for (int var2 = 0; var2 < this.parents.length; var2++) {
            String var3 = this.parents[var2];
            if (var2 > 0) {
                var1.append(".");
            }

            var1.append(var3);
        }

        if (var1.length() > 0) {
            var1.append(".");
        }

        var1.append(this.name);
        var1.append(" = ");
        var1.append(this.value);
        return var1.toString();
    }
}
