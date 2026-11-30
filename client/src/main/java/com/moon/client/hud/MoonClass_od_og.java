package com.moon.client.hud;

import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.module.impl.visual.StorageEspModule;
import com.moon.client.render.MoonClass_sjImpl_sp;
import com.moon.client.render.MoonClass_sjImpl_ss;
import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_od_og extends MoonClass_od {
    private final StorageEspModule yu;

    public MoonClass_od_og(ESPModule espModule, StorageEspModule storageEspModule) {
        super(espModule);
        this.yu = storageEspModule;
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
        int outlineColor = Color.BLACK.getRGB();
        int boxColor = this.yi().getQN().value();
        if (this.yi().getQO().value()) {
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 1.0F, minY + 1.0F, width - 2.0F, height - 2.0F, Integer.MIN_VALUE));
        }

        if (this.yi().getQP().value()) {
            float cornerWidth = (maxX - minX) / this.yi().getQQ().value();
            float cornerHeight = this.yi().getQR().value() ? (maxY - minY) / this.yi().getQQ().value() : cornerWidth;
            this.yj.a(MoonClass_sjImpl_sp.b(minX, minY, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, minY, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth, minY, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.5F, minY, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, maxY - 1.5F, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, maxY - cornerHeight, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth, maxY - 1.5F, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.5F, maxY - cornerHeight, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, minY + 0.5F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, minY + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth + 0.5F, minY + 0.5F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.0F, minY + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, maxY - 1.0F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, maxY - cornerHeight + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth + 0.5F, maxY - 1.0F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.0F, maxY - cornerHeight + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
        } else {
            this.yj.a(MoonClass_sjImpl_ss.a(minX, minY, maxX, maxY, outlineColor, boxColor));
        }
    }

    public void b(TileEntity tileEntity) {
        Vector4f projected = tileEntity.projected();
        float minX = projected.x;
        float minY = projected.y;
        float maxX = projected.z;
        float maxY = projected.w;
        float width = maxX - minX;
        float height = maxY - minY;
        int outlineColor = Color.BLACK.getRGB();
        int boxColor = this.a(tileEntity);
        if (this.yu.getUG().value()) {
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 1.0F, minY + 1.0F, width - 2.0F, height - 2.0F, Integer.MIN_VALUE));
        }

        if (this.yu.getUD().value()) {
            float cornerWidth = (maxX - minX) / this.yu.getUF().value();
            float cornerHeight = this.yu.getUE().value() ? (maxY - minY) / this.yu.getUF().value() : cornerWidth;
            this.yj.a(MoonClass_sjImpl_sp.b(minX, minY, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, minY, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth, minY, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.5F, minY, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, maxY - 1.5F, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX, maxY - cornerHeight, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth, maxY - 1.5F, cornerWidth, 1.5F, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.5F, maxY - cornerHeight, 1.5F, cornerHeight, outlineColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, minY + 0.5F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, minY + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth + 0.5F, minY + 0.5F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.0F, minY + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, maxY - 1.0F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(minX + 0.5F, maxY - cornerHeight + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - cornerWidth + 0.5F, maxY - 1.0F, cornerWidth - 1.0F, 0.5F, boxColor));
            this.yj.a(MoonClass_sjImpl_sp.b(maxX - 1.0F, maxY - cornerHeight + 0.5F, 0.5F, cornerHeight - 1.0F, boxColor));
        } else {
            this.yj.a(MoonClass_sjImpl_ss.a(minX, minY, maxX, maxY, outlineColor, boxColor));
        }
    }

    @Override
    public boolean p(Entity entity) {
        return this.yi().getQM().value();
    }

    public int a(TileEntity tileEntity) {
        if (tileEntity instanceof TileEntityChest chest) {
            return chest.getChestType() == 1 ? this.yu.getUI().value() : this.yu.getUH().value();
        } else {
            return tileEntity instanceof TileEntityEnderChest ? this.yu.getUJ().value() : -1;
        }
    }
}
