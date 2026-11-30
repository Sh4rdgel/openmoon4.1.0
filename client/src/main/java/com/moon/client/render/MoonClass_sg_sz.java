package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.via.MoonClass_qi;

public class MoonClass_sg_sz extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder().attributes("smoothing").vertex("smoothing").fragment("smoothing").build();
    @Getter
    private final Uniform GN = Uniform.builder().name("tex").shader(() -> this.shader).build();
    @Getter
    private final Uniform GO = Uniform.builder().name("texelSize").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.GN.tU();
        this.GO.tU();
    }

    @Override
    protected void uL() {
    }

    @Override
    public void b(MoonClass_qi renderTask) {
        this.a(renderTask);
        super.b(renderTask);
    }
}
