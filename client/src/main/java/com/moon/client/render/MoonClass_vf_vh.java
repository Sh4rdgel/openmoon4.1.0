package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import lombok.Generated;
import org.lwjgl.opengl.GL20;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_vf_vh extends MoonClass_vf {
    private static final HashMap<MoonClass_vi, Uniform> Kg = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> Kh = new HashMap<>();
    private final float Ki;
    private final float Kj;
    private final float Kk;
    private final float Kl;

    @Override
    public void j(float width, float height) {
        Kg.computeIfAbsent(this.shader, shaderProgram -> {
            Uniform uniform = Uniform.builder().name("stencil.area").shader(() -> this.shader).build();
            uniform.tU();
            return uniform;
        });
        Kh.computeIfAbsent(this.shader, shaderProgram2 -> {
            Uniform uniform2 = Uniform.builder().name("stencil.required").shader(() -> this.shader).build();
            uniform2.tU();
            return uniform2;
        });
        float minU = this.Ki / width;
        float maxU = (this.Ki + this.Kk) / width;
        float minV = this.Kj / height;
        float maxV = (this.Kj + this.Kl) / height;
        Uniform areaUniform = Kg.get(this.shader);
        Uniform requiredUniform = Kh.get(this.shader);
        areaUniform.e(minU, minV, maxU, maxV);
        requiredUniform.at(1);
    }

    @Override
    public void xz() {
        Uniform requiredUniform = Kh.get(this.shader);
        this.shader.xH();
        requiredUniform.at(0);
        GL20.glUseProgram(0);
    }

    @Generated
    public static MoonClass_vf_vh d(float x, float y, float width, float height) {
        return new MoonClass_vf_vh(x, y, width, height);
    }
}
