package net.optifine.shaders.config;

import java.util.ArrayList;
import net.optifine.Lang;
import net.optifine.shaders.ShaderUtils;
import net.optifine.shaders.Shaders;

public class ShaderOptionProfile extends ShaderOption {
    private ShaderProfile[] profiles = null;
    private ShaderOption[] options = null;
    private static final String NAME_PROFILE = "<profile>";
    private static final String VALUE_CUSTOM = "<custom>";

    public ShaderOptionProfile(ShaderProfile[] var1, ShaderOption[] var2) {
        super("<profile>", "", detectProfileName(var1, var2), getProfileNames(var1), detectProfileName(var1, var2, true), null);
        this.profiles = var1;
        this.options = var2;
    }

    @Override
    public void prevValue() {
        super.prevValue();
        if (this.getDescription().equals("<custom>")) {
            super.prevValue();
        }

        this.applyProfileOptions();
    }

    public void updateProfile() {
        ShaderProfile var1 = this.getProfile(this.getDescription());
        if (!ShaderUtils.matchProfile(var1, this.options, false)) {
            String var2 = detectProfileName(this.profiles, this.options);
            this.isValidValue(var2);
        }
    }

    private void applyProfileOptions() {
        ShaderProfile var1 = this.getProfile(this.getDescription());
        if (var1 != null) {
            String[] var2 = var1.getOptions();

            for (String var6 : var2) {
                ShaderOption var7 = this.getOption(var6);
                if (var7 != null) {
                    String var8 = var1.getValue(var6);
                    var7.isValidValue(var8);
                }
            }
        }
    }

    private ShaderOption getOption(String var1) {
        for (ShaderOption var5 : this.options) {
            if (var5.getName().equals(var1)) {
                return var5;
            }
        }

        return null;
    }

    private ShaderProfile getProfile(String var1) {
        for (ShaderProfile var5 : this.profiles) {
            if (var5.getName().equals(var1)) {
                return var5;
            }
        }

        return null;
    }

    @Override
    public String getNameText() {
        return Lang.get("of.shaders.profile");
    }

    @Override
    public String getValueText(String var1) {
        return var1.equals("<custom>") ? Lang.get("of.general.custom", "<custom>") : Shaders.translate("profile." + var1, var1);
    }

    @Override
    public String getValueColor(String var1) {
        return var1.equals("<custom>") ? "§c" : "§a";
    }

    @Override
    public String getDescriptionText() {
        String var1 = Shaders.translate("profile.comment", null);
        if (var1 != null) {
            return var1;
        }

        StringBuilder var2 = new StringBuilder();

        for (ShaderProfile var6 : this.profiles) {
            String var7 = var6.getName();
            if (var7 != null) {
                String var8 = Shaders.translate("profile." + var7 + ".comment", null);
                if (var8 != null) {
                    var2.append(var8);
                    if (!var8.endsWith(". ")) {
                        var2.append(". ");
                    }
                }
            }
        }

        return var2.toString();
    }

    private static String detectProfileName(ShaderProfile[] var0, ShaderOption[] var1) {
        return detectProfileName(var0, var1, false);
    }

    private static String detectProfileName(ShaderProfile[] var0, ShaderOption[] var1, boolean var2) {
        ShaderProfile var3 = ShaderUtils.detectProfile(var0, var1, var2);
        return var3 == null ? "<custom>" : var3.getName();
    }

    private static String[] getProfileNames(ShaderProfile[] var0) {
        ArrayList var1 = new ArrayList();

        for (ShaderProfile var5 : var0) {
            var1.add(var5.getName());
        }

        var1.add("<custom>");
        return (String[])var1.toArray(new String[0]);
    }
}
