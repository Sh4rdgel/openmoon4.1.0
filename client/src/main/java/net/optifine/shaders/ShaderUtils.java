package net.optifine.shaders;

import net.minecraft.src.Config;
import net.optifine.shaders.config.ShaderOption;
import net.optifine.shaders.config.ShaderProfile;

public class ShaderUtils {
    public static ShaderOption getShaderOption(String var0, ShaderOption[] var1) {
        if (var1 != null) {
            for (ShaderOption var5 : var1) {
                if (var5.getName().equals(var0)) {
                    return var5;
                }
            }
        }

        return null;
    }

    public static ShaderProfile detectProfile(ShaderProfile[] var0, ShaderOption[] var1, boolean var2) {
        if (var0 != null) {
            for (ShaderProfile var6 : var0) {
                if (matchProfile(var6, var1, var2)) {
                    return var6;
                }
            }
        }

        return null;
    }

    public static boolean matchProfile(ShaderProfile var0, ShaderOption[] var1, boolean var2) {
        if (var0 == null) {
            return false;
        }

        if (var1 == null) {
            return false;
        }

        String[] var3 = var0.getOptions();

        for (String var7 : var3) {
            ShaderOption var8 = getShaderOption(var7, var1);
            if (var8 != null) {
                String var9 = var2 ? var8.getValueDefault() : var8.getDescription();
                String var10 = var0.getValue(var7);
                if (!Config.equals(var9, var10)) {
                    return false;
                }
            }
        }

        return true;
    }
}
