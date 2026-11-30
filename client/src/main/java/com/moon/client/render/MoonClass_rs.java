package com.moon.client.render;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class MoonClass_rs implements MoonClass_rv<Enum<?>> {
    private final Class<? extends Enum<?>> clazz;

    public Enum<?> aF(String rawValue) {
        String name = rawValue.trim().replace(" ", "");

        for (Enum constant : this.clazz.getEnumConstants()) {
            if (constant.name().equals(name)) {
                return constant;
            }
        }

        return null;
    }
}
