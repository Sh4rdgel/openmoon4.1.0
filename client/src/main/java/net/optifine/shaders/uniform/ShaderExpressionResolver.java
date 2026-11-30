package net.optifine.shaders.uniform;

import com.moon.client.misc.IsAliveEnum_cxz;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.expr.ConstantFloat;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionResolver;
import net.optifine.shaders.SMCLog;

public class ShaderExpressionResolver implements IExpressionResolver {
    private final Map<String, IExpression> mapExpressions = new HashMap<>();

    public ShaderExpressionResolver(Map<String, IExpression> var1) {
        this.registerExpressions();

        for (String var3 : var1.keySet()) {
            IExpression var4 = (IExpression)var1.get(var3);
            this.registerExpression(var3, var4);
        }
    }

    private void registerExpressions() {
        ShaderParameterFloat[] var1 = ShaderParameterFloat.values();

        for (ShaderParameterFloat var5 : var1) {
            this.addParameterFloat(this.mapExpressions, var5);
        }

        IsAliveEnum_cxz[] var8 = IsAliveEnum_cxz.values();

        for (IsAliveEnum_cxz var6 : var8) {
            this.mapExpressions.put(var6.getName(), var6);
        }

        for (BiomeGenBase var12 : BiomeGenBase.BIOME_ID_MAP.values()) {
            String var14 = var12.biomeName.trim();
            var14 = "BIOME_" + var14.toUpperCase().replace(' ', '_');
            int var16 = var12.biomeID;
            ConstantFloat var7 = new ConstantFloat(var16);
            this.registerExpression(var14, var7);
        }
    }

    private void addParameterFloat(Map<String, IExpression> var1, ShaderParameterFloat var2) {
        String[] var3 = var2.getIndexNames1();
        if (var3 == null) {
            var1.put(var2.getName(), new ShaderParameterIndexed(var2));
        } else {
            for (int var4 = 0; var4 < var3.length; var4++) {
                String var5 = var3[var4];
                String[] var6 = var2.getIndexNames2();
                if (var6 == null) {
                    var1.put(var2.getName() + "." + var5, new ShaderParameterIndexed(var2, var4));
                } else {
                    for (int var7 = 0; var7 < var6.length; var7++) {
                        String var8 = var6[var7];
                        var1.put(var2.getName() + "." + var5 + "." + var8, new ShaderParameterIndexed(var2, var4, var7));
                    }
                }
            }
        }
    }

    public boolean registerExpression(String var1, IExpression var2) {
        if (this.mapExpressions.containsKey(var1)) {
            SMCLog.warning("Expression already defined: " + var1);
            return false;
        } else {
            this.mapExpressions.put(var1, var2);
            return true;
        }
    }

    @Override
    public IExpression getExpression(String var1) {
        return this.mapExpressions.get(var1);
    }

    public boolean hasExpression(String var1) {
        return this.mapExpressions.containsKey(var1);
    }
}
