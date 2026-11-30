package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

public class MoonClass_th extends MoonClass_sg_tl {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().attributes("kawase").vertex("kawase_down").fragment("grayscale").build();

    @Override
    protected void uK() {
        this.Hq.tU();
        this.Ht.tU();
    }

    @Override
    protected void uL() {
    }
}
