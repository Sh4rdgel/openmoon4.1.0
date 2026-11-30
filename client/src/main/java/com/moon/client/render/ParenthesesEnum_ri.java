package com.moon.client.render;

import java.util.Arrays;
import lombok.Generated;

public enum ParenthesesEnum_ri {
    PARENTHESES('('),
    CLOSING_PARENTHESES(')'),
    QUOTATION('"'),
    BRACKET('['),
    CLOSING_BRACKET(']'),
    BRACES('{'),
    CLOSING_BRACES('}'),
    EQUALS('='),
    COMMA(',');

    private final char character;

    public static ParenthesesEnum_ri typeOf(char character) {
        return Arrays.stream(values()).filter(entry -> entry.character() == character).findFirst().orElse(null);
    }

    @Generated
    public char character() {
        return this.character;
    }

    @Generated
    ParenthesesEnum_ri(char character) {
        this.character = character;
    }
}
