package com.moon.client.render;
import lombok.Getter;

import com.moon.client.via.MoonClass_qi;

public abstract class MoonClass_sg_tc extends MoonClass_sg {
    @Getter
    protected final Uniform GR = Uniform.builder().name("bloom.texture").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GS = Uniform.builder().name("bloom.base").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GT = Uniform.builder().name("bloom.stencil").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GU = Uniform.builder().name("bloom.texelSize").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GV = Uniform.builder().name("bloom.radius").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GW = Uniform.builder().name("bloom.opacity").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GX = Uniform.builder().name("bloom.spread").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GY = Uniform.builder().name("bloom.intensity").shader(() -> this.shader).build();
    @Getter
    protected final Uniform GZ = Uniform.builder().name("bloom.premultiply").shader(() -> this.shader).build();
    @Getter
    protected final Uniform Ha = Uniform.builder().name("bloom.doStencil").shader(() -> this.shader).build();

    @Override
    protected void uK() {
        this.GR.tU();
        this.GS.tU();
        this.GT.tU();
        this.GU.tU();
        this.GV.tU();
        this.GW.tU();
        this.GX.tU();
        this.GY.tU();
        this.GZ.tU();
        this.Ha.tU();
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
