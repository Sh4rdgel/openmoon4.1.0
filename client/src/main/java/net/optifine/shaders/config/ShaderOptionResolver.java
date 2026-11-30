package net.optifine.shaders.config;

import java.util.HashMap;
import java.util.Map;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionResolver;

public class ShaderOptionResolver implements IExpressionResolver {
    private final Map<String, ExpressionShaderOptionSwitch> mapOptions = new HashMap<>();

    public ShaderOptionResolver(ShaderOption[] var1) {
        for (ShaderOption var5 : var1) {
            if (var5 instanceof ShaderOptionSwitch var6) {
                ExpressionShaderOptionSwitch var7 = new ExpressionShaderOptionSwitch(var6);
                this.mapOptions.put(var5.getName(), var7);
            }
        }
    }

    @Override
    public IExpression getExpression(String var1) {
        return this.mapOptions.get(var1);
    }
}
