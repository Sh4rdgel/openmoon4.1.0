package com.moon.client.render;
import lombok.Builder;
import lombok.Getter;

@Builder
public class TaskDispatcherConfiguration {
    @Getter
    private Class<? extends MoonClass_sj> allowed;
    @Getter
    private String attributes;
    @Getter
    private String fragment;
    @Getter
    private String vertex;
    @Getter
    private int mode;
    @Getter
    private boolean optionalBuffer;
}
