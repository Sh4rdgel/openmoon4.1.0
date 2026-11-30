package net.optifine.expr;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.optifine.shaders.uniform.Smoother;
import net.optifine.util.MathUtils;

public enum FunctionType {
    PLUS(10, ExpressionType.FLOAT, "+", ExpressionType.FLOAT, ExpressionType.FLOAT),
    MINUS(10, ExpressionType.FLOAT, "-", ExpressionType.FLOAT, ExpressionType.FLOAT),
    MUL(11, ExpressionType.FLOAT, "*", ExpressionType.FLOAT, ExpressionType.FLOAT),
    DIV(11, ExpressionType.FLOAT, "/", ExpressionType.FLOAT, ExpressionType.FLOAT),
    MOD(11, ExpressionType.FLOAT, "%", ExpressionType.FLOAT, ExpressionType.FLOAT),
    NEG(12, ExpressionType.FLOAT, "neg", ExpressionType.FLOAT),
    PI(ExpressionType.FLOAT, "pi"),
    SIN(ExpressionType.FLOAT, "sin", ExpressionType.FLOAT),
    COS(ExpressionType.FLOAT, "cos", ExpressionType.FLOAT),
    ASIN(ExpressionType.FLOAT, "asin", ExpressionType.FLOAT),
    ACOS(ExpressionType.FLOAT, "acos", ExpressionType.FLOAT),
    TAN(ExpressionType.FLOAT, "tan", ExpressionType.FLOAT),
    ATAN(ExpressionType.FLOAT, "atan", ExpressionType.FLOAT),
    ATAN2(ExpressionType.FLOAT, "atan2", ExpressionType.FLOAT, ExpressionType.FLOAT),
    TORAD(ExpressionType.FLOAT, "torad", ExpressionType.FLOAT),
    TODEG(ExpressionType.FLOAT, "todeg", ExpressionType.FLOAT),
    MIN(ExpressionType.FLOAT, "min", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT)),
    MAX(ExpressionType.FLOAT, "max", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT)),
    CLAMP(ExpressionType.FLOAT, "clamp", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
    ABS(ExpressionType.FLOAT, "abs", ExpressionType.FLOAT),
    FLOOR(ExpressionType.FLOAT, "floor", ExpressionType.FLOAT),
    CEIL(ExpressionType.FLOAT, "ceil", ExpressionType.FLOAT),
    EXP(ExpressionType.FLOAT, "exp", ExpressionType.FLOAT),
    FRAC(ExpressionType.FLOAT, "frac", ExpressionType.FLOAT),
    LOG(ExpressionType.FLOAT, "log", ExpressionType.FLOAT),
    POW(ExpressionType.FLOAT, "pow", ExpressionType.FLOAT, ExpressionType.FLOAT),
    RANDOM(ExpressionType.FLOAT, "random"),
    ROUND(ExpressionType.FLOAT, "round", ExpressionType.FLOAT),
    SIGNUM(ExpressionType.FLOAT, "signum", ExpressionType.FLOAT),
    SQRT(ExpressionType.FLOAT, "sqrt", ExpressionType.FLOAT),
    FMOD(ExpressionType.FLOAT, "fmod", ExpressionType.FLOAT, ExpressionType.FLOAT),
    TIME(ExpressionType.FLOAT, "time"),
    IF(
        ExpressionType.FLOAT,
        "if",
        new ParametersVariable().first(ExpressionType.BOOL, ExpressionType.FLOAT).repeat(ExpressionType.BOOL, ExpressionType.FLOAT).last(ExpressionType.FLOAT)
    ),
    NOT(12, ExpressionType.BOOL, "!", ExpressionType.BOOL),
    AND(3, ExpressionType.BOOL, "&&", ExpressionType.BOOL, ExpressionType.BOOL),
    OR(2, ExpressionType.BOOL, "||", ExpressionType.BOOL, ExpressionType.BOOL),
    GREATER(8, ExpressionType.BOOL, ">", ExpressionType.FLOAT, ExpressionType.FLOAT),
    GREATER_OR_EQUAL(8, ExpressionType.BOOL, ">=", ExpressionType.FLOAT, ExpressionType.FLOAT),
    SMALLER(8, ExpressionType.BOOL, "<", ExpressionType.FLOAT, ExpressionType.FLOAT),
    SMALLER_OR_EQUAL(8, ExpressionType.BOOL, "<=", ExpressionType.FLOAT, ExpressionType.FLOAT),
    EQUAL(7, ExpressionType.BOOL, "==", ExpressionType.FLOAT, ExpressionType.FLOAT),
    NOT_EQUAL(7, ExpressionType.BOOL, "!=", ExpressionType.FLOAT, ExpressionType.FLOAT),
    BETWEEN(7, ExpressionType.BOOL, "between", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
    EQUALS(7, ExpressionType.BOOL, "equals", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
    IN(ExpressionType.BOOL, "in", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT).last(ExpressionType.FLOAT)),
    SMOOTH(ExpressionType.FLOAT, "smooth", new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT).maxCount(4)),
    TRUE(ExpressionType.BOOL, "true"),
    FALSE(ExpressionType.BOOL, "false"),
    VEC2(ExpressionType.FLOAT_ARRAY, "vec2", ExpressionType.FLOAT, ExpressionType.FLOAT),
    VEC3(ExpressionType.FLOAT_ARRAY, "vec3", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT),
    VEC4(ExpressionType.FLOAT_ARRAY, "vec4", ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT);

    private final int precedence;
    private final ExpressionType expressionType;
    private final String name;
    private final IParameters parameters;
    public static FunctionType[] VALUES = values();
    private static final Map<Integer, Float> mapSmooth = new HashMap<>();

    FunctionType(ExpressionType var3, String var4, ExpressionType... var5) {
        this(0, var3, var4, var5);
    }

    FunctionType(int var3, ExpressionType var4, String var5, ExpressionType... var6) {
        this(var3, var4, var5, new Parameters(var6));
    }

    FunctionType(ExpressionType var3, String var4, IParameters var5) {
        this(0, var3, var4, var5);
    }

    FunctionType(int var3, ExpressionType var4, String var5, IParameters var6) {
        this.precedence = var3;
        this.expressionType = var4;
        this.name = var5;
        this.parameters = var6;
    }

    public String getName() {
        return this.name;
    }

    public int getPrecedence() {
        return this.precedence;
    }

    public ExpressionType getExpressionType() {
        return this.expressionType;
    }

    public IParameters getParameters() {
        return this.parameters;
    }

    public int getParameterCount(IExpression[] var1) {
        return this.parameters.getParameterTypes(var1).length;
    }

    public ExpressionType[] getParameterTypes(IExpression[] var1) {
        return this.parameters.getParameterTypes(var1);
    }

    public float evalFloat(IExpression[] var1) {
        switch (this) {
            case PLUS:
                return evalFloat(var1, 0) + evalFloat(var1, 1);
            case MINUS:
                return evalFloat(var1, 0) - evalFloat(var1, 1);
            case MUL:
                return evalFloat(var1, 0) * evalFloat(var1, 1);
            case DIV:
                return evalFloat(var1, 0) / evalFloat(var1, 1);
            case MOD:
                float var2 = evalFloat(var1, 0);
                float var3 = evalFloat(var1, 1);
                return var2 - var3 * (int)(var2 / var3);
            case NEG:
                return -evalFloat(var1, 0);
            case PI:
                return MathHelper.aJq;
            case SIN:
                return MathHelper.sin(evalFloat(var1, 0));
            case COS:
                return MathHelper.cos(evalFloat(var1, 0));
            case ASIN:
                return MathUtils.asin(evalFloat(var1, 0));
            case ACOS:
                return MathUtils.acos(evalFloat(var1, 0));
            case TAN:
                return (float)Math.tan(evalFloat(var1, 0));
            case ATAN:
                return (float)Math.atan(evalFloat(var1, 0));
            case ATAN2:
                return MathHelper.O(evalFloat(var1, 0), evalFloat(var1, 1));
            case TORAD:
                return MathUtils.toRad(evalFloat(var1, 0));
            case TODEG:
                return MathUtils.toDeg(evalFloat(var1, 0));
            case MIN:
                return this.getMin(var1);
            case MAX:
                return this.getMax(var1);
            case CLAMP:
                return MathHelper.clamp_float(evalFloat(var1, 0), evalFloat(var1, 1), evalFloat(var1, 2));
            case ABS:
                return MathHelper.abs(evalFloat(var1, 0));
            case FLOOR:
                return MathHelper.floor_float(evalFloat(var1, 0));
            case CEIL:
                return MathHelper.ceiling_float_int(evalFloat(var1, 0));
            case EXP:
                return (float)Math.exp(evalFloat(var1, 0));
            case FRAC:
                return (float)MathHelper.func_181162_h(evalFloat(var1, 0));
            case LOG:
                return (float)Math.log(evalFloat(var1, 0));
            case POW:
                return (float)Math.pow(evalFloat(var1, 0), evalFloat(var1, 1));
            case RANDOM:
                return (float)Math.random();
            case ROUND:
                return Math.round(evalFloat(var1, 0));
            case SIGNUM:
                return Math.signum(evalFloat(var1, 0));
            case SQRT:
                return MathHelper.sqrt_float(evalFloat(var1, 0));
            case FMOD:
                float var4 = evalFloat(var1, 0);
                float var5 = evalFloat(var1, 1);
                return var4 - var5 * MathHelper.floor_float(var4 / var5);
            case TIME:
                Minecraft var6 = Minecraft.getMinecraft();
                WorldClient var7 = var6.theWorld;
                if (var7 == null) {
                    return 0.0F;
                }

                return (float)(var7.getTotalWorldTime() % 24000L) + Config.renderPartialTicks;
            case IF:
                int var8 = (var1.length - 1) / 2;

                for (int var13 = 0; var13 < var8; var13++) {
                    int var14 = var13 * 2;
                    if (evalBool(var1, var14)) {
                        return evalFloat(var1, var14 + 1);
                    }
                }

                return evalFloat(var1, var8 * 2);
            case NOT:
            case AND:
            case OR:
            case GREATER:
            case GREATER_OR_EQUAL:
            case SMALLER:
            case SMALLER_OR_EQUAL:
            case EQUAL:
            case NOT_EQUAL:
            case BETWEEN:
            case EQUALS:
            case IN:
            default:
                Config.error("Unknown function type: " + this);
                return 0.0F;
            case SMOOTH:
                int var9 = (int)evalFloat(var1, 0);
                float var10 = evalFloat(var1, 1);
                float var11 = var1.length > 2 ? evalFloat(var1, 2) : 1.0F;
                float var12 = var1.length > 3 ? evalFloat(var1, 3) : var11;
                return Smoother.getSmoothValue(var9, var10, var11, var12);
        }
    }

    private float getMin(IExpression[] var1) {
        if (var1.length == 2) {
            return Math.min(evalFloat(var1, 0), evalFloat(var1, 1));
        }

        float var2 = evalFloat(var1, 0);

        for (int var3 = 1; var3 < var1.length; var3++) {
            float var4 = evalFloat(var1, var3);
            if (var4 < var2) {
                var2 = var4;
            }
        }

        return var2;
    }

    private float getMax(IExpression[] var1) {
        if (var1.length == 2) {
            return Math.max(evalFloat(var1, 0), evalFloat(var1, 1));
        }

        float var2 = evalFloat(var1, 0);

        for (int var3 = 1; var3 < var1.length; var3++) {
            float var4 = evalFloat(var1, var3);
            if (var4 > var2) {
                var2 = var4;
            }
        }

        return var2;
    }

    private static float evalFloat(IExpression[] var0, int var1) {
        IExpressionFloat var2 = (IExpressionFloat)var0[var1];
        return var2.eval();
    }

    public boolean evalBool(IExpression[] var1) {
        switch (this) {
            case NOT:
                return !evalBool(var1, 0);
            case AND:
                return evalBool(var1, 0) && evalBool(var1, 1);
            case OR:
                return evalBool(var1, 0) || evalBool(var1, 1);
            case GREATER:
                return evalFloat(var1, 0) > evalFloat(var1, 1);
            case GREATER_OR_EQUAL:
                return evalFloat(var1, 0) >= evalFloat(var1, 1);
            case SMALLER:
                return evalFloat(var1, 0) < evalFloat(var1, 1);
            case SMALLER_OR_EQUAL:
                return evalFloat(var1, 0) <= evalFloat(var1, 1);
            case EQUAL:
                return evalFloat(var1, 0) == evalFloat(var1, 1);
            case NOT_EQUAL:
                return evalFloat(var1, 0) != evalFloat(var1, 1);
            case BETWEEN:
                float var2 = evalFloat(var1, 0);
                return var2 >= evalFloat(var1, 1) && var2 <= evalFloat(var1, 2);
            case EQUALS:
                float var3 = evalFloat(var1, 0) - evalFloat(var1, 1);
                float var4 = evalFloat(var1, 2);
                return Math.abs(var3) <= var4;
            case IN:
                float var5 = evalFloat(var1, 0);

                for (int var6 = 1; var6 < var1.length; var6++) {
                    float var7 = evalFloat(var1, var6);
                    if (var5 == var7) {
                        return true;
                    }
                }

                return false;
            case SMOOTH:
            default:
                Config.error("Unknown function type: " + this);
                return false;
            case TRUE:
                return true;
            case FALSE:
                return false;
        }
    }

    private static boolean evalBool(IExpression[] var0, int var1) {
        IExpressionBool var2 = (IExpressionBool)var0[var1];
        return var2.eval();
    }

    public float[] evalFloatArray(IExpression[] var1) {
        switch (this) {
            case VEC2:
                return new float[]{evalFloat(var1, 0), evalFloat(var1, 1)};
            case VEC3:
                return new float[]{evalFloat(var1, 0), evalFloat(var1, 1), evalFloat(var1, 2)};
            case VEC4:
                return new float[]{evalFloat(var1, 0), evalFloat(var1, 1), evalFloat(var1, 2), evalFloat(var1, 3)};
            default:
                Config.error("Unknown function type: " + this);
                return null;
        }
    }

    public static FunctionType parse(String var0) {
        for (FunctionType var4 : VALUES) {
            if (var4.getName().equals(var0)) {
                return var4;
            }
        }

        return null;
    }
}
