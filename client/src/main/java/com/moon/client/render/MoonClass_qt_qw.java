package com.moon.client.render;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public class MoonClass_qt_qw extends MoonClass_qt {
    @Override
    public <T> void a(
        T target,
        MoonClass_rb node,
        Field field,
        Class<?> fieldType,
        Class<?> componentType,
        Map<Class<? extends MoonClass_rb>, MoonClass_qt> compilers,
        Map<Class<?>, Class<? extends MoonClass_rv<?>>> transformers
    ) throws Exception {
        ValueRecord_re valueRecord = (ValueRecord_re)node;
        MoonClass_rv transformer = this.a(fieldType, transformers);
        if (transformer != null) {
            field.set(target, transformer.aF(valueRecord.value()));
        }
    }

    @Override
    public <T> void a(
        T target,
        MoonClass_rb node,
        Field field,
        Class<?> fieldType,
        Class<?> componentType,
        Map<Class<? extends MoonClass_rb>, MoonClass_qt> compilers,
        Map<Class<?>, Class<? extends MoonClass_rv<?>>> transformers,
        ArrayList elements
    ) throws Exception {
        ValueRecord_re valueRecord = (ValueRecord_re)node;
        MoonClass_rv transformer = this.a(componentType, transformers);
        if (transformer != null) {
            elements.add(transformer.aF(valueRecord.value()));
        }
    }

    private MoonClass_rv<?> a(Class<?> valueType, Map<Class<?>, Class<? extends MoonClass_rv<?>>> transformers) throws Exception {
        Class transformerClass = (Class)transformers.get(valueType);
        return transformerClass == null ? null : (MoonClass_rv)transformerClass.getDeclaredConstructor().newInstance();
    }
}
