package com.moon.client.render;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@RequiredArgsConstructor
public class MoonClass_qs<T> {
    private static final TaggedLogger ATTRIBUTE_LOGGER = Logger.tag("attributes/compiler");
    private static final Map<Class<? extends MoonClass_rb>, MoonClass_qt> COMPILER_MAP = new HashMap<Class<? extends MoonClass_rb>, MoonClass_qt>() {
        {
            this.put(ValueRecord_re.class, new MoonClass_qt_qw());
            this.put(FlowRecord_rd.class, new MoonClass_qt_qv());
            this.put(NameRecord_rf.class, new MoonClass_qt_qx());
        }
    };
    private final Map<Class<?>, Class<? extends MoonClass_rv<?>>> TRANSFORMER_MAP = new HashMap<Class<?>, Class<? extends MoonClass_rv<?>>>() {
        {
            this.put(String.class, MoonClass_ru.class);
            this.put(Integer.class, MoonClass_rt.class);
            this.put(int.class, MoonClass_rt.class);
        }
    };
    private final List<NameRecord_rc> controlFlow;
    private final Class<T> clazz;

    public T uq() throws Exception {
        try {
            Object instance = this.clazz.getDeclaredConstructor().newInstance();

            for (NameRecord_rc definition : this.controlFlow) {
                Field field = this.clazz.getDeclaredField(definition.name());
                Class fieldType = field.getType();
                Class componentType = fieldType.isArray() ? fieldType.getComponentType() : fieldType;
                if (!field.canAccess(instance)) {
                    field.setAccessible(true);
                }

                for (MoonClass_rb node : definition.flow()) {
                    Class nodeClass = node.getClass();
                    MoonClass_qt compiler = COMPILER_MAP.get(nodeClass);
                    if (compiler != null) {
                        compiler.a(instance, node, field, fieldType, componentType, COMPILER_MAP, this.TRANSFORMER_MAP);
                    }
                }
            }

            return (T)instance;
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | NoSuchFieldException exception) {
            ATTRIBUTE_LOGGER.error("Failed to compile attributes file {}", new Object[]{exception});
            return null;
        }
    }
}
