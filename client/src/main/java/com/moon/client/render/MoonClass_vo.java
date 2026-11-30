package com.moon.client.render;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.module.Module;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class MoonClass_vo {
    @Accessors(fluent = true)
    @Getter
    private final List<Module> KL = new ArrayList<>();
    @Accessors(fluent = true)
    @Getter
    private final String KM;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String KN;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean enabled;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String error;
}
