package com.moon.client.render;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

public class MoonClass_qt_qx extends MoonClass_qt {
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
        NameRecord_rf structRecord = (NameRecord_rf)node;
        Object instance = componentType.getDeclaredConstructor().newInstance();

        try {
            Field nameField = componentType.getDeclaredField("_name");
            nameField.set(instance, structRecord.name());
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        for (MoonClass_rb childNode : structRecord.flow()) {
            NameRecord_rg entryRecord = (NameRecord_rg)childNode;
            String entryName = entryRecord.name();
            Field memberField = componentType.getDeclaredField(entryName);
            Class memberType = memberField.getType();
            if (!memberField.canAccess(instance)) {
                memberField.setAccessible(true);
            }

            Class<? extends MoonClass_rv<?>> transformerClass = memberType.isEnum() ? MoonClass_rs.class : transformers.get(memberType);
            if (transformerClass != null) {
                if (transformerClass == MoonClass_rs.class) {
                    memberField.set(instance, ((MoonClass_rs)transformerClass.getDeclaredConstructors()[0].newInstance(memberType)).aF(entryRecord.value()));
                } else {
                    memberField.set(instance, transformerClass.getDeclaredConstructor().newInstance().aF(entryRecord.value()));
                }
            }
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
        NameRecord_rf structRecord = (NameRecord_rf)node;
        Object instance = componentType.getDeclaredConstructor().newInstance();

        try {
            Field nameField = componentType.getDeclaredField("_name");
            if (!nameField.canAccess(instance)) {
                nameField.setAccessible(true);
            }

            nameField.set(instance, structRecord.name());
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        for (MoonClass_rb childNode : structRecord.flow()) {
            NameRecord_rg entryRecord = (NameRecord_rg)childNode;
            String entryName = entryRecord.name();
            Field memberField = componentType.getDeclaredField(entryName);
            Class memberType = memberField.getType();
            if (!memberField.canAccess(instance)) {
                memberField.setAccessible(true);
            }

            Class<? extends MoonClass_rv<?>> transformerClass = memberType.isEnum() ? MoonClass_rs.class : transformers.get(memberType);
            if (transformerClass != null) {
                if (transformerClass == MoonClass_rs.class) {
                    memberField.set(instance, ((MoonClass_rs)transformerClass.getDeclaredConstructors()[0].newInstance(memberType)).aF(entryRecord.value()));
                } else {
                    memberField.set(instance, transformerClass.getDeclaredConstructor().newInstance().aF(entryRecord.value()));
                }
            }
        }

        elements.add(instance);
    }
}
