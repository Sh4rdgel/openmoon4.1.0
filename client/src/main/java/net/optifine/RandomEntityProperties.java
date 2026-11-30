package net.optifine;

import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.ConnectedParser;

public class RandomEntityProperties {
    public String name = null;
    public String basePath = null;
    public ResourceLocation[] resourceLocations = null;
    public RandomEntityRule[] rules = null;

    public RandomEntityProperties(String var1, ResourceLocation[] var2) {
        ConnectedParser var3 = new ConnectedParser("RandomEntities");
        this.name = var3.parseName(var1);
        this.basePath = var3.parseBasePath(var1);
        this.resourceLocations = var2;
    }

    public RandomEntityProperties(Properties var1, String var2, ResourceLocation var3) {
        ConnectedParser var4 = new ConnectedParser("RandomEntities");
        this.name = var4.parseName(var2);
        this.basePath = var4.parseBasePath(var2);
        this.rules = this.parseRules(var1, var2, var3, var4);
    }

    public ResourceLocation getTextureLocation(ResourceLocation var1, IRandomEntity var2) {
        if (this.rules != null) {
            for (RandomEntityRule var6 : this.rules) {
                if (var6.matches(var2)) {
                    return var6.getTextureLocation(var1, var2.getId());
                }
            }
        }

        if (this.resourceLocations != null) {
            int var7 = var2.getId();
            int var8 = var7 % this.resourceLocations.length;
            return this.resourceLocations[var8];
        } else {
            return var1;
        }
    }

    private RandomEntityRule[] parseRules(Properties var1, String var2, ResourceLocation var3, ConnectedParser var4) {
        ArrayList var5 = new ArrayList();
        int var6 = var1.size();

        for (int var7 = 0; var7 < var6; var7++) {
            int var8 = var7 + 1;
            String var9 = var1.getProperty("textures." + var8);
            if (var9 == null) {
                var9 = var1.getProperty("skins." + var8);
            }

            if (var9 != null) {
                RandomEntityRule var10 = new RandomEntityRule(var1, var2, var3, var8, var9, var4);
                if (var10.isValid(var2)) {
                    var5.add(var10);
                }
            }
        }

        return (RandomEntityRule[])var5.toArray(new RandomEntityRule[0]);
    }

    public boolean isValid(String pos) {
        if (this.resourceLocations == null && this.rules == null) {
            Config.error("No skins specified: " + pos);
            return false;
        }

        if (this.rules != null) {
            for (RandomEntityRule var5 : this.rules) {
                if (!var5.isValid(pos)) {
                    return false;
                }
            }
        }

        if (this.resourceLocations != null) {
            for (ResourceLocation var9 : this.resourceLocations) {
                if (!Config.isFromDefaultResourcePack(var9)) {
                    Config.error("Texture not found: " + var9.getResourcePath());
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isDefault() {
        return this.rules == null && this.resourceLocations == null;
    }
}
