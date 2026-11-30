package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.friend.MoonClass_gg;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_un;
import com.moon.client.render.RobotoMediumEnum_uq;
import com.moon.client.target.MoonClass_zk;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_od_ok extends MoonClass_od {
    public MoonClass_od_ok(ESPModule espModule) {
        super(espModule);
    }

    @Override
    public void o(Entity entity) {
        MoonClass_un fontRenderer = MoonClass_ah.aJ().aP().a(RobotoMediumEnum_uq.VERDANA);
        Vector4f projected = entity.projected();
        float minX = projected.x;
        float minY = projected.y;
        float maxX = projected.z;
        float maxY = projected.w;
        float width = maxX - minX;
        float height = maxY - minY;
        if (entity instanceof EntityLivingBase livingEntity && livingEntity.getName() != null) {
            String displayName = livingEntity.aci();
            if (this.yi().getQU().value()) {
                displayName = livingEntity.getName();
            }

            if (livingEntity instanceof EntityPlayer player) {
                MoonClass_gg friend = MoonClass_ah.aJ().aS().b(player);
                MoonClass_zk target = MoonClass_ah.aJ().aT().h(player);
                if (friend != null) {
                    displayName = friend.alias().isEmpty() ? "§d§l" + friend.name() : "§d§l" + friend.alias();
                }

                if (target != null) {
                    displayName = displayName + " §c§l[Target]";
                }
            }

            float fontSize = 5.25F;
            float textWidth = fontRenderer.a(displayName, fontSize);
            float textX = minX + width / 2.0F - textWidth / 2.0F;
            float textY = minY - fontRenderer.b(displayName, fontSize) - this.yn;
            fontRenderer.b(this.yk, displayName, fontSize, textX, textY, this.yi().getQU().value() ? this.yi().getQV().value() : -1);
        }
    }

    @Override
    public boolean p(Entity entity) {
        return this.yi().getQT().value() && entity instanceof EntityLivingBase;
    }
}
