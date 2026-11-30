package com.moon.client.util;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.UUID;

@RequiredArgsConstructor
public class MoonClass_ade {
    @Accessors(fluent = true)
    @Getter
    private final UUID aaB;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int aaC;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean aaD = true;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean occluded;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private long aaE = 0L;
}
