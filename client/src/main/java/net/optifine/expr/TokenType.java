package net.optifine.expr;

public enum TokenType {
    IDENTIFIER("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_:."),
    NUMBER("0123456789", "0123456789."),
    OPERATOR("+-*/%!&|<>=", "&|="),
    COMMA(","),
    BRACKET_OPEN("("),
    BRACKET_CLOSE(")");

    private final String charsFirst;
    private final String charsNext;
    public static final TokenType[] VALUES = values();

    TokenType(String var3) {
        this(var3, "");
    }

    TokenType(String var3, String var4) {
        this.charsFirst = var3;
        this.charsNext = var4;
    }

    public String getCharsFirst() {
        return this.charsFirst;
    }

    public String getCharsNext() {
        return this.charsNext;
    }

    public static TokenType getTypeByFirstChar(char var0) {
        for (TokenType var4 : VALUES) {
            if (var4.getCharsFirst().indexOf(var0) >= 0) {
                return var4;
            }
        }

        return null;
    }

    public boolean hasCharNext(char var1) {
        return this.charsNext.indexOf(var1) >= 0;
    }

    private static class Const {
        static final String ALPHAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        static final String DIGITS = "0123456789";
    }
}
