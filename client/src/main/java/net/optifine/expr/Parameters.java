package net.optifine.expr;

public class Parameters implements IParameters {
    private final ExpressionType[] parameterTypes;

    public Parameters(ExpressionType[] var1) {
        this.parameterTypes = var1;
    }

    @Override
    public ExpressionType[] getParameterTypes(IExpression[] var1) {
        return this.parameterTypes;
    }
}
