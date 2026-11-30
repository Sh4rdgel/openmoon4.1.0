package com.moon.client.module;
import lombok.RequiredArgsConstructor;

import com.moon.client.hud.MoonClass_op;
import com.moon.client.module.impl.visual.HUDModule;
import java.util.function.Supplier;

@RequiredArgsConstructor
public class SupplierImpl_mo implements Supplier<Boolean> {
    private final HUDModule pB;

    public Boolean get() {
        return this.pB.si().value() && MoonClass_op.qX() == HUDModule.StaticType.INDIVIDUAL;
    }
}
