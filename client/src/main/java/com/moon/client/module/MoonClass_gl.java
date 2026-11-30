package com.moon.client.module;

import com.moon.client.account.MoonClass_ah;
import net.minecraft.client.Minecraft;

public class MoonClass_gl<T extends Module> {
    protected static final Minecraft ek = Minecraft.getMinecraft();
    private T cV;
    private final Class<? extends Module> el;

    public MoonClass_gl(Class<? extends Module> moduleClass) {
        this.el = moduleClass;
    }

    public T module() {
        this.eb();
        return this.cV;
    }

    private void eb() {
        if (this.cV == null) {
            this.cV = MoonClass_ah.aJ().ak().f(this.el);
        }
    }

    public void ec() {
    }

    public void ed() {
    }
}
