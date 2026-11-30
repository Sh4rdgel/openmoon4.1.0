package com.moon.client.hud;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.util.MoonClass_acu;
import java.time.Duration;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_od_of extends MoonClass_od {
    private final Cache<EntityLivingBase, Double> yt = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(2L)).build();

    public MoonClass_od_of(ESPModule espModule) {
        super(espModule);
    }

    @Override
    public void o(Entity entity) {
        Vector4f projected = entity.projected();
        float minX = projected.x;
        float minY = projected.y;
        float maxX = projected.z;
        float maxY = projected.w;
        float width = maxX - minX;
        float height = maxY - minY;
        if (entity instanceof EntityLivingBase living) {
            float barHeight = 2.0F;
            float barY = minY + height + this.yn;
            float barWidth = width;
            this.yj.a(MoonClass_sjImpl_sp.b(minX, barY, barWidth, 0.5F, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, barY, 0.5F, barHeight, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + barWidth - this.yn, barY, 0.5F, barHeight, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, barY + barHeight - this.yn, barWidth, 0.5F, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, barY, barWidth, barHeight, Integer.MIN_VALUE));
            float armorRatio = this.a(living, true);
            float filledWidth = barWidth * armorRatio;
            if (this.yi().getRe().value() != ESPModule.StaticType.GRADIENT) {
                this.yj.a(MoonClass_sjImpl_sp.b(minX + this.yn, barY + this.yn, filledWidth - this.yn * 2.0F, barHeight - this.yn * 2.0F, this.yi().getRf().value()));
            } else {
                this.yl
                    .a(
                        MoonClass_sjImpl_sn.a(
                            minX + this.yn, barY + this.yn, filledWidth - this.yn * 2.0F, barHeight - this.yn * 2.0F, this.yi().getRf().value(), this.yi().getRg().value(), false
                        )
                    );
            }
        }
    }

    @Override
    public boolean p(Entity entity) {
        return this.yi().getRd().value() && entity instanceof EntityLivingBase;
    }

    private float a(EntityLivingBase living, boolean smooth) {
        Double cachedRatio = this.yt.getIfPresent(living);
        double targetRatio = Math.min(living.getTotalArmorValue() / 20.0F, 1.0F);
        if (cachedRatio == null) {
            cachedRatio = targetRatio;
        }

        double interpolatedRatio = smooth ? MoonClass_acu.c(targetRatio, cachedRatio, 0.1F) : cachedRatio;
        this.yt.put(living, interpolatedRatio);
        return (float)interpolatedRatio;
    }
}
