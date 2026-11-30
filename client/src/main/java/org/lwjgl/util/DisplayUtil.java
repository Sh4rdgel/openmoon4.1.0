package org.lwjgl.util;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Objects;

public final class DisplayUtil {
    private DisplayUtil() {
    }

    public static boolean g(Object first, Object second) {
        return Objects.equals(first, second);
    }

    public static int O(Object obj) {
        return obj == null ? 0 : obj.hashCode();
    }

    public static String P(Object obj) {
        Class clazz = obj.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(clazz.getSimpleName()).append('[');
        int fieldCount = 0;

        for (Field field : clazz.getDeclaredFields()) {
            if ((field.getModifiers() & 136) == 0) {
                field.setAccessible(true);

                try {
                    Object value = field.get(obj);
                    if (fieldCount++ > 0) {
                        sb.append(',');
                    }

                    sb.append(field.getName());
                    sb.append('=');
                    if (value.getClass().isArray()) {
                        if (value.getClass() == boolean[].class) {
                            sb.append(Arrays.toString((boolean[])value));
                        } else if (value.getClass() == byte[].class) {
                            sb.append(Arrays.toString((byte[])value));
                        } else if (value.getClass() == char[].class) {
                            sb.append(Arrays.toString((char[])value));
                        } else if (value.getClass() == double[].class) {
                            sb.append(Arrays.toString((double[])value));
                        } else if (value.getClass() == float[].class) {
                            sb.append(Arrays.toString((float[])value));
                        } else if (value.getClass() == int[].class) {
                            sb.append(Arrays.toString((int[])value));
                        } else if (value.getClass() == long[].class) {
                            sb.append(Arrays.toString((long[])value));
                        } else if (value.getClass() == short[].class) {
                            sb.append(Arrays.toString((short[])value));
                        } else {
                            sb.append(Arrays.toString((Object[])value));
                        }
                    } else if (value.getClass() == Character.class) {
                        sb.append('\'').append(value).append('\'');
                    } else if (value.getClass() == String.class) {
                        sb.append('"').append(value).append('"');
                    } else {
                        sb.append(value);
                    }
                } catch (IllegalAccessException exception) {
                    throw new AssertionError(exception);
                }
            }
        }

        sb.append("]");
        return sb.toString();
    }
}
