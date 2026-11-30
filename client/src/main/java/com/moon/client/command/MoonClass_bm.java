package com.moon.client.command;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
public class MoonClass_bm {
    @Getter
    private final UUID uuid;
    @Getter
    private final String username;
    @Getter
    private final MoonClass_bn tokens;
}
