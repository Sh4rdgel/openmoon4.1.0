package net.optifine.shaders.uniform;

import java.util.ArrayList;
import java.util.Map;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionCached;

public class CustomUniforms {
    private final CustomUniform[] uniforms;
    private final IExpressionCached[] expressionsCached;

    public CustomUniforms(CustomUniform[] var1, Map<String, IExpression> var2) {
        this.uniforms = var1;
        ArrayList var3 = new ArrayList();

        for (String var5 : var2.keySet()) {
            IExpression var6 = (IExpression)var2.get(var5);
            if (var6 instanceof IExpressionCached var7) {
                var3.add(var7);
            }
        }

        this.expressionsCached = (IExpressionCached[])var3.toArray(new IExpressionCached[0]);
    }

    public void setProgram(int var1) {
        for (CustomUniform var5 : this.uniforms) {
            var5.setProgram(var1);
        }
    }

    public void update() {
        this.resetCache();

        for (CustomUniform var4 : this.uniforms) {
            var4.update();
        }
    }

    private void resetCache() {
        for (IExpressionCached var4 : this.expressionsCached) {
            var4.reset();
        }
    }

    public void reset() {
        for (CustomUniform var4 : this.uniforms) {
            var4.reset();
        }
    }
}
