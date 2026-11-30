package com.moon.client.hud;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.module.impl.visual.StorageEspModule;
import com.moon.client.render.MoonClass_sjImpl_sy;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.util.Color_acm;
import com.moon.client.util.MoonClass_acj;
import com.moon.client.util.MoonClass_acu;
import com.moon.client.via.MoonClass_qg;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;

public class MoonClass_nt_nv extends MoonClass_nt {
    private MoonClass_qg xn;
    private MoonClass_qg xo;
    private KillAuraModule gq;
    private StorageEspModule xm;

    public MoonClass_nt_nv(ESPModule espModule, StorageEspModule storageEspModule) {
        super(espModule);
        this.xm = storageEspModule;
    }

    @Override
    public void render() {
        GlStateManager.disableDepth();
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GL11.glLineWidth(0.5F);
        if (this.xn != null) {
            this.xn.render();
        }

        if ((this.getXa().getRX_2().value() || this.xm.getUS().value()) && this.xo != null) {
            this.xo.render();
        }

        GlStateManager.disableRescaleNormal();
    }

    @Override
    public void oC() {
        this.xn = this.a(this.xn, false);
        if (this.getXa().getRX_2().value() || this.xm.getUS().value()) {
            this.xo = this.a(this.xo, true);
        }
    }

    @Override
    public void pV() {
    }

    @Override
    public boolean pW() {
        return true;
    }

    private MoonClass_qg a(MoonClass_qg batch, boolean outline) {
        this.eo();
        if (batch != null) {
            batch.Dq().rV();
        }

        batch = MoonClass_qg.tf().J(outline ? 1 : 7).b(RectangleEnum_sk.WORLD).tk().tl().tj().tm();
        if (this.xm.cT() && this.xm.getUR().value() && (!outline || this.xm.getUS().value())) {
            for (TileEntity tileEntity : wZ.theWorld.loadedTileEntityList) {
                if ((tileEntity instanceof TileEntityChest || tileEntity instanceof TileEntityEnderChest) && MoonClass_acj.a(tileEntity.ayB())) {
                    double camPosX = wZ.getRenderManager().renderPosX();
                    double camPosY = wZ.getRenderManager().renderPosY();
                    double camPosZ = wZ.getRenderManager().renderPosZ();
                    double tileRelX = tileEntity.getPos().getX() - camPosX;
                    double tileRelY = tileEntity.getPos().getY() - camPosY;
                    double tileRelZ = tileEntity.getPos().getZ() - camPosZ;
                    AxisAlignedBB tileBox = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(tileRelX, tileRelY, tileRelZ);
                    if (tileEntity instanceof TileEntityChest chest) {
                        TileEntityChest adjacentChest = null;
                        if (chest.adjacentChestXNeg != null) {
                            adjacentChest = chest.adjacentChestXNeg;
                        } else if (chest.adjacentChestXPos != null) {
                            adjacentChest = chest.adjacentChestXPos;
                        } else if (chest.adjacentChestZNeg != null) {
                            adjacentChest = chest.adjacentChestZNeg;
                        } else if (chest.adjacentChestZPos != null) {
                            adjacentChest = chest.adjacentChestZPos;
                        }

                        if (adjacentChest != null) {
                            tileBox = tileBox.union(
                                new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94)
                                    .offset(adjacentChest.getPos().getX() - camPosX, adjacentChest.getPos().getY() - camPosY, adjacentChest.getPos().getZ() - camPosZ)
                            );
                        }
                    }

                    batch.a(MoonClass_sjImpl_sy.a(tileBox, new Color_acm(this.a(tileEntity)).cs(outline ? 1.0F : this.xm.getUT().value()).getRGB()));
                }
            }
        }

        if (this.getXa().cT() && this.getXa().getRS_2().value() && (!outline || this.getXa().getRX_2().value())) {
            Color_acm defaultColor = new Color_acm(this.getXa().getRT_2().value()).cs(outline ? 1.0F : this.getXa().getRW_2().value());
            Color_acm targetColor = new Color_acm(this.getXa().getRV_2().value()).cs(outline ? 1.0F : this.getXa().getRW_2().value());

            for (Entity entity : wZ.theWorld.loadedEntityList) {
                if (this.j(entity) && MoonClass_acj.q(entity)) {
                    float partialTicks = wZ.timer.renderPartialTicks;
                    double interpX = MoonClass_acu.c(entity.posX, entity.lastTickPosX, partialTicks);
                    double interpY = MoonClass_acu.c(entity.posY, entity.lastTickPosY, partialTicks);
                    double interpZ = MoonClass_acu.c(entity.posZ, entity.lastTickPosZ, partialTicks);
                    float entityWidth = entity.width;
                    float entityHeight = entity.height + 0.1F;
                    double renderPosX = wZ.getRenderManager().renderPosX();
                    double renderPosY = wZ.getRenderManager().renderPosY();
                    double renderPosZ = wZ.getRenderManager().renderPosZ();
                    MoonClass_yk_yt widthExpandSetting = this.getXa().getRY_2();
                    MoonClass_yk_yt heightExpandSetting = this.getXa().getRZ_2();
                    AxisAlignedBB entityBox = new AxisAlignedBB(
                        interpX - renderPosX - entityWidth + 0.25 - widthExpandSetting.value().floatValue(),
                        interpY - renderPosY - heightExpandSetting.value().floatValue(),
                        interpZ - renderPosZ - entityWidth + 0.25 - widthExpandSetting.value().floatValue(),
                        interpX - renderPosX + entityWidth - 0.25 + widthExpandSetting.value().floatValue(),
                        interpY - renderPosY + entityHeight + heightExpandSetting.value().floatValue(),
                        interpZ - renderPosZ + entityWidth - 0.25 + widthExpandSetting.value().floatValue()
                    );
                    batch.a(MoonClass_sjImpl_sy.a(entityBox, (this.gq.cT() && this.gq.getFB_2().getTarget() == entity ? targetColor : defaultColor).getRGB()));
                }
            }
        }

        return batch;
    }

    private void eo() {
        if (this.gq == null) {
            this.gq = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }

    public int a(TileEntity tileEntity) {
        if (tileEntity instanceof TileEntityChest chest) {
            return chest.getChestType() == 1 ? this.xm.getUW().value() : this.xm.getUV().value();
        } else {
            return tileEntity instanceof TileEntityEnderChest ? this.xm.getUX().value() : -1;
        }
    }
}
