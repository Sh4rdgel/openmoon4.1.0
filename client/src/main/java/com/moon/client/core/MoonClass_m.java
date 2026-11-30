package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public interface MoonClass_m {
    @Internal
    void a(MoonClass_ae buffer);

    @Internal
    default String h() {
        return MoonClass_a.a().e().b((Class<? extends MoonClass_m>)this.getClass());
    }
}
