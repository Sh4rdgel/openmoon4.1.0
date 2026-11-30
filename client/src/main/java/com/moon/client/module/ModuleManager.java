package com.moon.client.module;

import com.google.common.collect.ClassToInstanceMap;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private final MoonClass_gn em = new MoonClass_gn();

    public void a(Module module) {
        this.em.c(module);
    }

    public void b(Module module) {
        this.em.d(module);
    }

    public Module ah(String name) {
        return this.em.ah(name.toLowerCase());
    }

    public <T extends Module> T f(Class<? extends Module> moduleClass) {
        return (T)this.em.<Module>f(moduleClass);
    }

    public List<Module> a(CombatEnum_gk category) {
        return this.em.values().stream().filter(module -> module.ef() == category).collect(Collectors.toList());
    }

    public MoonClass_gn ee() {
        return this.em;
    }

    public ClassToInstanceMap<Module> ef() {
        return this.em.eg();
    }
}
