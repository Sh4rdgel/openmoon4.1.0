package com.moon.client.module;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.util.MoonClass_acu;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;

@RequiredArgsConstructor
public class MoonClass_kq {
    @Getter
    private final EntityLivingBase kS;
    @Getter
    private final Vec3 kT;
    @Getter
    private final Vec3 kU;
    @Getter
    private final boolean kV;

    public Vec3 hA() {
        float partialTicks = Minecraft.getMinecraft().timer.renderPartialTicks;
        double x = MoonClass_acu.c(this.kS.posX, this.kS.prevPosX, partialTicks);
        double y = MoonClass_acu.c(this.kS.posY, this.kS.prevPosY, partialTicks);
        double z = MoonClass_acu.c(this.kS.posZ, this.kS.prevPosZ, partialTicks);
        Vec3 interpolatedPos = new Vec3(x, y, z);
        return interpolatedPos.add(this.kT);
    }
}
