package com.moon.client.module;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.moon.client.module.impl.misc.Module_wu;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MoonClass_gn {
    private final Map<String, Module> en = new HashMap<>();
    private final ClassToInstanceMap<Module> eo = MutableClassToInstanceMap.create();

    public void c(Module module) {
        this.en.put(module.ec().toLowerCase(), module);
        if (!(module instanceof Module_wu)) {
            this.eo.put((Class<? extends Module>)module.getClass(), module);
        }
    }

    public Module ah(String name) {
        return this.en.get(name);
    }

    public <T extends Module> T f(Class<? extends T> moduleClass) {
        return (T)this.eo.get(moduleClass);
    }

    public Module d(Module module) {
        this.en.remove(module.ec().toLowerCase());
        this.eo.remove(module.getClass());
        return module;
    }

    public Collection<Module> values() {
        return this.en.values();
    }

    public ClassToInstanceMap<Module> eg() {
        return this.eo;
    }

    public Map<String, Module> eh() {
        return this.en;
    }
}
