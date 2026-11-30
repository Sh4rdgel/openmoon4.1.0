package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.render.MoonClass_uc;
import java.util.regex.Pattern;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_od_oj extends MoonClass_od {
    private static final Pattern yA = Pattern.compile("§[0-9]");
    private static final Pattern yB = Pattern.compile("§[a-z]");

    public MoonClass_od_oj(ESPModule espModule) {
        super(espModule);
    }

    @Override
    public void o(Entity entity) {
        MoonClass_uc fontRenderer = MoonClass_ah.aJ().aO().wi();
        Vector4f projected = entity.projected();
        if (projected != null) {
            float minX = projected.x;
            float minY = projected.y;
            float maxX = projected.z;
            float maxY = projected.w;
            float width = maxX - minX;
            float height = maxY - minY;
            if (this.yi().getRj().value() && entity instanceof EntityPlayer player && player.getHeldItem() != null) {
                String itemName = yB.matcher(yA.matcher(player.getHeldItem().getDisplayName().toUpperCase()).replaceAll("")).replaceAll("");
                float textX = minX + width / 2.0F - fontRenderer.aL(itemName) / 2.0F;
                float textY = minY + height + this.yn * 2.0F + (this.yi().getRd().value() ? 2.5F : 0.0F);
                fontRenderer.a(this.ym, itemName, textX, textY, 1.0F, -1);
            }
        }
    }

    @Override
    public boolean p(Entity entity) {
        return this.yi().getRi().value() && entity instanceof EntityPlayer;
    }
}
