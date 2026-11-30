package com.moon.client.hud;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_sjImpl_sn;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_uc;
import com.moon.client.util.MoonClass_acu;
import java.awt.Color;
import java.time.Duration;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_od_oh extends MoonClass_od {
    private final Cache<EntityLivingBase, Double> yv = CacheBuilder.newBuilder().expireAfterWrite(Duration.ofMinutes(2L)).build();

    public MoonClass_od_oh(ESPModule espModule) {
        super(espModule);
    }

    @Override
    public void o(Entity entity) {
        MoonClass_uc fontRenderer = MoonClass_ah.aJ().aO().wi();
        Vector4f projected = entity.projected();
        float minX = projected.x;
        float minY = projected.y;
        float maxX = projected.z;
        float maxY = projected.w;
        float width = maxX - minX;
        float height = maxY - minY;
        if (entity instanceof EntityLivingBase livingEntity) {
            float barWidth = 2.0F;
            float barX = minX - this.yn - barWidth;
            float barHeight = height;
            int healthColor = this.h(livingEntity);
            this.yj.a(MoonClass_sjImpl_sp.b(barX, minY, 0.5F, barHeight, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(barX, minY, barWidth, 0.5F, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(barX + barWidth - this.yn, minY, 0.5F, barHeight, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(barX, minY + barHeight - this.yn, barWidth, 0.5F, Integer.MIN_VALUE));
            this.yj.a(MoonClass_sjImpl_sp.b(barX, minY, barWidth, barHeight, Integer.MIN_VALUE));
            float healthRatio = this.b(livingEntity, true);
            float fillHeight = barHeight * healthRatio;
            if (this.yi().getQZ().value() != ESPModule.NormalType2.GRADIENT) {
                this.yj
                    .a(
                        MoonClass_sjImpl_sp.b(
                            barX + this.yn,
                            minY + this.yn + (barHeight - fillHeight),
                            barWidth - this.yn * 2.0F,
                            fillHeight - this.yn * 2.0F,
                            this.yi().getQZ().value() == ESPModule.NormalType2.STATIC ? this.yi().getRa().value() : healthColor
                        )
                    );
            } else {
                this.yl
                    .a(
                        MoonClass_sjImpl_sn.a(
                            barX + this.yn,
                            minY + this.yn + (barHeight - fillHeight),
                            barWidth - this.yn * 2.0F,
                            fillHeight - this.yn * 2.0F,
                            this.yi().getRa().value(),
                            this.yi().getRb().value(),
                            true
                        )
                    );
            }

            if (livingEntity.getHealth() < livingEntity.getMaxHealth() && this.yi().getQY().value()) {
                String healthPercentText = Math.round(MathHelper.clamp_float(livingEntity.getHealth() / livingEntity.getMaxHealth(), 0.0F, 1.0F) * 100.0F) + "";
                fontRenderer.a(this.ym, healthPercentText, barX + barWidth - fontRenderer.aL(healthPercentText), minY + this.yn + (barHeight - fillHeight) - fontRenderer.height(), 1.0F, -1);
            }
        }
    }

    @Override
    public boolean p(Entity entity) {
        return this.yi().getQX().value() && entity instanceof EntityLivingBase;
    }

    private int h(EntityLivingBase entity) {
        return Color.HSBtoRGB(Math.max(0.0F, Math.min(entity.getHealth(), entity.getMaxHealth()) / entity.getMaxHealth()) / 3.0F, 1.0F, 1.0F) | 0xFF000000;
    }

    private float b(EntityLivingBase entity, boolean animate) {
        Double cachedRatio = this.yv.getIfPresent(entity);
        double targetRatio = Math.min(entity.getHealth() / entity.getMaxHealth(), 1.0F);
        if (cachedRatio == null) {
            cachedRatio = targetRatio;
        }

        double interpolatedRatio = animate ? MoonClass_acu.c(targetRatio, cachedRatio, 0.1F) : cachedRatio;
        this.yv.put(entity, interpolatedRatio);
        return (float)interpolatedRatio;
    }
}
