package com.moon.client.render;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;

import com.moon.client.via.MoonClass_qd;
import java.util.HashMap;
import lombok.Generated;
import org.lwjgl.opengl.GL20;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_vf_vg extends MoonClass_vf {
    private static final long JT = System.currentTimeMillis();
    private static final HashMap<MoonClass_vi, Uniform> JU = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> JV = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> JW = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> JX = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> JY = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> JZ = new HashMap<>();
    private static final HashMap<MoonClass_vi, Uniform> Ka = new HashMap<>();
    private final int Kb;
    private final int Kc;
    private final float Kd;
    private final float Ke;
    private final boolean Kf;

    @Override
    public void j(float width, float height) {
        JU.computeIfAbsent(this.shader, shaderProgram -> {
            Uniform uniform = Uniform.builder().name("gradient.color1").shader(() -> this.shader).build();
            uniform.tU();
            return uniform;
        });
        JV.computeIfAbsent(this.shader, shaderProgram2 -> {
            Uniform uniform2 = Uniform.builder().name("gradient.color2").shader(() -> this.shader).build();
            uniform2.tU();
            return uniform2;
        });
        JW.computeIfAbsent(this.shader, shaderProgram3 -> {
            Uniform uniform3 = Uniform.builder().name("gradient.alpha").shader(() -> this.shader).build();
            uniform3.tU();
            return uniform3;
        });
        JX.computeIfAbsent(this.shader, shaderProgram4 -> {
            Uniform uniform4 = Uniform.builder().name("gradient.factor").shader(() -> this.shader).build();
            uniform4.tU();
            return uniform4;
        });
        JY.computeIfAbsent(this.shader, shaderProgram5 -> {
            Uniform uniform5 = Uniform.builder().name("gradient.rainbow").shader(() -> this.shader).build();
            uniform5.tU();
            return uniform5;
        });
        JZ.computeIfAbsent(this.shader, shaderProgram5 -> {
            Uniform uniform5 = Uniform.builder().name("gradient.time").shader(() -> this.shader).build();
            uniform5.tU();
            return uniform5;
        });
        Ka.computeIfAbsent(this.shader, shaderProgram5 -> {
            Uniform uniform5 = Uniform.builder().name("gradient.required").shader(() -> this.shader).build();
            uniform5.tU();
            return uniform5;
        });
        Uniform color1Uniform = JU.get(this.shader);
        Uniform color2Uniform = JV.get(this.shader);
        Uniform alphaUniform = JW.get(this.shader);
        Uniform factorUniform = JX.get(this.shader);
        Uniform rainbowUniform = JY.get(this.shader);
        Uniform timeUniform = JZ.get(this.shader);
        Uniform requiredUniform = Ka.get(this.shader);
        this.a(color1Uniform, this.Kb);
        this.a(color2Uniform, this.Kc);
        alphaUniform.bk(this.Kd);
        factorUniform.at(this.Kf ? 4 : 8);
        rainbowUniform.ai(this.Kf);
        timeUniform.bk(((float)(System.currentTimeMillis() - JT) + this.Ke / 5.0F) / 1000.0F);
        requiredUniform.at(1);
    }

    @Override
    public void xz() {
        Uniform requiredUniform = Ka.get(this.shader);
        this.shader.xH();
        requiredUniform.at(0);
        GL20.glUseProgram(0);
    }

    private void a(Uniform uniform, int argbColor) {
        float globalAlpha = MoonClass_qd.getAlpha();
        float red = (argbColor >> 16 & 0xFF) / 255.0F;
        float green = (argbColor >> 8 & 0xFF) / 255.0F;
        float blue = (argbColor & 0xFF) / 255.0F;
        float alpha = (argbColor >> 24 & 0xFF) / 255.0F * globalAlpha;
        uniform.e(red, green, blue, alpha);
    }

    @Generated
    public static MoonClass_vf_vg a(int color1, int color2, float alpha, float timeOffset, boolean rainbow) {
        return new MoonClass_vf_vg(color1, color2, alpha, timeOffset, rainbow);
    }
}
