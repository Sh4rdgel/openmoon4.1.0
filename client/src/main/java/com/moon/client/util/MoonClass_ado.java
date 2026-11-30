package com.moon.client.util;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.function.Supplier;
import lombok.Generated;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_ado {
    @Getter
    private final String abn;
    @Getter
    private final Supplier<String> abo;

    @Generated
    public static MoonClass_ado a(String imageKey, Supplier<String> textSupplier) {
        return new MoonClass_ado(imageKey, textSupplier);
    }
}
