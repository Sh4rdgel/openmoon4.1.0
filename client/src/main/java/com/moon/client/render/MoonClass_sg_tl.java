package com.moon.client.render;
import lombok.Getter;

import com.moon.client.via.MoonClass_qi;

public abstract class MoonClass_sg_tl extends MoonClass_sg {
    @Getter
    protected final Uniform Hq = Uniform.builder().name("kawase.texture").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hr = Uniform.builder().name("kawase.offset").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Hs = Uniform.builder().name("kawase.texelSize").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Ht = Uniform.builder().name("kawase.alpha").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.Hq.tU();
        this.Hr.tU();
        this.Hs.tU();
        this.Ht.tU();
    }

    @Override
    public void b(MoonClass_qi renderTask) {
        this.a(renderTask);
        super.b(renderTask);
    }
}
