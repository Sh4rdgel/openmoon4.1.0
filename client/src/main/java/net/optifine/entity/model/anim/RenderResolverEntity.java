package net.optifine.entity.model.anim;

import com.moon.client.misc.IsAliveEnum_crx;
import net.optifine.expr.IExpression;

public class RenderResolverEntity implements IRenderResolver {
    @Override
    public IExpression getParameter(String var1) {
        IsAliveEnum_crx var2 = IsAliveEnum_crx.parse(var1);
        return var2 != null ? var2 : RenderEntityParameterFloat.parse(var1);
    }
}
