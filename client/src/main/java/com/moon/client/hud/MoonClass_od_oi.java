package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_uc;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_od_oi extends MoonClass_od {
    private final List<MoonClass_oc> yw = List.of(
        new MoonClass_oc() {
            @Override
            public boolean m(Entity entity) {
                return entity instanceof EntityPlayer player && player.isBlocking() && MoonClass_od_oi.this.yi().getRo().b(ESPModule.BlockType.BLOCK);
            }

            @Override
            public String n(Entity entity) {
                return "§aBLCK";
            }
        },
        new MoonClass_oc() {
            @Override
            public boolean m(Entity entity) {
                return entity instanceof EntityPlayer player && player.canRenderOnFire() && MoonClass_od_oi.this.yi().getRo().b(ESPModule.BlockType.SNEAK);
            }

            @Override
            public String n(Entity entity) {
                return "§cSNK";
            }
        },
        new MoonClass_oc() {
            @Override
            public boolean m(Entity entity) {
                return entity instanceof EntityPlayer player
                    && player.getHealth() / player.getMaxHealth() < 0.25
                    && MoonClass_od_oi.this.yi().getRo().b(ESPModule.BlockType.LOW_HP);
            }

            @Override
            public String n(Entity entity) {
                return "§4LOW";
            }
        }
    );

    public MoonClass_od_oi(ESPModule espModule) {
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
        float tagX = minX + width + this.yn * 2.0F;
        float tagY = minY + this.yn;
        float yOffset = 0.0F;

        for (MoonClass_oc tagProvider : this.yw) {
            if (tagProvider.m(entity)) {
                String label = tagProvider.n(entity);
                fontRenderer.a(this.ym, label, tagX, tagY + yOffset, 1.0F, -1);
                yOffset += fontRenderer.height() + 2.0F;
            }
        }
    }

    @Override
    public boolean p(Entity entity) {
        return this.yi().getRn().value();
    }
}
