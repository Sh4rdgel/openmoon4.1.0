package com.moon.client.render;
import lombok.Getter;
import lombok.experimental.Accessors;

import com.moon.client.via.MoonClass_qi;

public class MoonClass_sg_to extends MoonClass_sg {
    @Accessors(fluent = true)
    @Getter
    private final TaskDispatcherConfiguration uJ = TaskDispatcherConfiguration.builder()
        .allowed(MoonClass_sjImpl_st.class)
        .attributes("flood_base")
        .vertex("flood_base")
        .fragment("flood_base")
        .build();
    @Getter
    protected final Uniform HQ = Uniform.builder().name("tex").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.HQ.tU();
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
