package com.moon.client.util;

public class MoonClass_aco {
    public static Double p(Object value) {
        Double result = null;
        if (value instanceof Number) {
            result = ((Number)value).doubleValue();
        }

        return result;
    }

    public static Float q(Object value) {
        Float result = null;
        if (value instanceof Number) {
            result = ((Number)value).floatValue();
        }

        return result;
    }

    public static Integer r(Object value) {
        Integer result = null;
        if (value instanceof Number) {
            result = ((Number)value).intValue();
        }

        return result;
    }

    public static Short s(Object value) {
        Short result = null;
        if (value instanceof Number) {
            result = ((Number)value).shortValue();
        }

        return result;
    }
}
