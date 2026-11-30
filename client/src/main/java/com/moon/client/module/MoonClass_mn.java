package com.moon.client.module;
import lombok.RequiredArgsConstructor;

import com.moon.client.hud.MoonClass_ooImpl_or;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.setting.BiConsumerImpl_yi;

@RequiredArgsConstructor
public class MoonClass_mn implements BiConsumerImpl_yi<Integer> {
    private final HUDModule pz;
    private final MoonClass_ooImpl_or pA;

    public void accept(Integer oldValue, Integer newValue) {
        this.pz.a(this.pA);
    }
}
