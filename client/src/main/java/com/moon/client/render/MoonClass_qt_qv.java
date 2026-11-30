package com.moon.client.render;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public class MoonClass_qt_qv extends MoonClass_qt {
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
        FlowRecord_rd flowRecord = (FlowRecord_rd)node;
        ArrayList elements = new ArrayList();

        for (MoonClass_rb childNode : flowRecord.flow()) {
            Class childClass = childNode.getClass();
            MoonClass_qt compiler = (MoonClass_qt)compilers.get(childClass);
            if (compiler != null) {
                compiler.a(target, childNode, field, fieldType, componentType, compilers, transformers, elements);
            }
        }

        if (componentType.isPrimitive()) {
            String typeName = componentType.getTypeName();
            switch (typeName) {
                case "int":
                    field.set(target, MoonClass_qu.a(elements));
                    break;
                case "float":
                    field.set(target, MoonClass_qu.b(elements));
                    break;
                case "double":
                    field.set(target, MoonClass_qu.c(elements));
                    break;
                case "byte":
                    field.set(target, MoonClass_qu.d(elements));
                    break;
                case "short":
                    field.set(target, MoonClass_qu.f(elements));
                    break;
                case "long":
                    field.set(target, MoonClass_qu.e(elements));
            }
        } else {
            field.set(target, fieldType.isArray() ? elements.toArray((T[])((Object[])Array.newInstance(fieldType.getComponentType(), elements.size()))) : elements);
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
    ) {
    }
}
