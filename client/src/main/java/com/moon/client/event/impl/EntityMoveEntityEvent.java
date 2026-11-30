package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;
import com.moon.client.util.MoonClass_acn;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

@AllArgsConstructor
public class EntityMoveEntityEvent extends Event {
    private static final Minecraft dg = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double z;
    @Accessors(fluent = true)
    @Setter
    private float cZ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float da;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yaw;

    public void b(double speed) {
        this.x = -MathHelper.sin(MoonClass_acn.j(this.yaw, this.cZ, this.da)) * speed;
        this.z = MathHelper.cos(MoonClass_acn.j(this.yaw, this.cZ, this.da)) * speed;
    }

    @Generated
    public float cM() {
        return this.cZ;
    }
}
