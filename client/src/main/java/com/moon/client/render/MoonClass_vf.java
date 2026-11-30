package com.moon.client.render;
import lombok.Setter;
import lombok.experimental.Accessors;

public abstract class MoonClass_vf {
    @Accessors(fluent = true)
    @Setter
    public MoonClass_vi shader;

    public abstract void j(float width, float height);

    public abstract void xz();
}
