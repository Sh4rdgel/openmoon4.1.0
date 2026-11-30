package com.moon.client.render;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public abstract class MoonClass_qt {
    public abstract <T> void a(
        T target,
        MoonClass_rb node,
        Field field,
        Class<?> fieldType,
        Class<?> componentType,
        Map<Class<? extends MoonClass_rb>, MoonClass_qt> compilers,
        Map<Class<?>, Class<? extends MoonClass_rv<?>>> transformers
    ) throws Exception;

    public abstract <T> void a(
        T target,
        MoonClass_rb node,
        Field field,
        Class<?> fieldType,
        Class<?> componentType,
        Map<Class<? extends MoonClass_rb>, MoonClass_qt> compilers,
        Map<Class<?>, Class<? extends MoonClass_rv<?>>> transformers,
        ArrayList elements
    ) throws Exception;
}
