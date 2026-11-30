package net.optifine.expr;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TestExpressions {
    public static void main(String[] var0) throws Exception {
        ExpressionParser var1 = new ExpressionParser(null);

        while (true) {
            try {
                InputStreamReader var2 = new InputStreamReader(System.in);
                BufferedReader var3 = new BufferedReader(var2);
                String var4 = var3.readLine();
                if (var4.length() == 0) {
                    return;
                }

                IExpression var5 = var1.parse(var4);
                if (var5 instanceof IExpressionFloat var6) {
                    float var7 = var6.eval();
                    System.out.println(var7 + "");
                }

                if (var5 instanceof IExpressionBool var9) {
                    boolean var10 = var9.eval();
                    System.out.println(var10 + "");
                }
            } catch (Exception var8) {
                var8.printStackTrace();
            }
        }
    }
}
