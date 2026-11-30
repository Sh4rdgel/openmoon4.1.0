package com.moon.client.profiler;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.puEvent;
import com.moon.client.module.impl.visual.ESPModule;
import com.moon.client.module.impl.visual.NametagsModule;
import com.moon.client.module.impl.visual.StorageEspModule;
import com.moon.client.util.MoonClass_acj;
import com.moon.client.util.MoonClass_acs;
import com.moon.client.util.MoonClass_acu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.lwjgl.util.vector.Vector4f;

public class MoonClass_psImpl_pu implements MoonClass_ps {
    private static final Minecraft CS = Minecraft.getMinecraft();
    private ESPModule CT;
    private StorageEspModule CU;
    private NametagsModule Dt;
    private final double[] CV = new double[3];

    @Override
    public void sA() {
        if (this.CT == null) {
            this.CT = MoonClass_ah.aJ().ak().f(ESPModule.class);
            this.Dt = MoonClass_ah.aJ().ak().f(NametagsModule.class);
            this.CU = MoonClass_ah.aJ().ak().f(StorageEspModule.class);
        }

        boolean espEnabled = this.CT.cT() || this.Dt.cT();
        boolean storageEspEnabled = this.CU.cT() && this.CU.getUB().value();
        if (espEnabled || storageEspEnabled) {
            RenderManager renderManager = CS.getRenderManager();
            if (CS.theWorld != null) {
                for (Entity entity : CS.theWorld.loadedEntityList) {
                    if (!espEnabled) {
                        break;
                    }

                    if (entity instanceof EntityLivingBase && !(entity instanceof EntityArmorStand)) {
                        float partialTicks = CS.timer.renderPartialTicks;
                        double interpX = MoonClass_acu.c(entity.posX, entity.lastTickPosX, partialTicks);
                        double interpY = MoonClass_acu.c(entity.posY, entity.lastTickPosY, partialTicks);
                        double interpZ = MoonClass_acu.c(entity.posZ, entity.lastTickPosZ, partialTicks);
                        float halfWidth = entity.width / 1.5F;
                        double height = entity.height - (entity.canRenderOnFire() ? 0.2 : 0.0);
                        if (entity instanceof EntityPlayer) {
                            puEvent event = new puEvent(entity, false, false);
                            MoonClass_ah.aJ().aj().publish(event);
                            if (event.dT()) {
                                halfWidth *= 0.5F;
                                height *= 0.6F;
                            }
                        }

                        AxisAlignedBB entityBox = new AxisAlignedBB(interpX - halfWidth, interpY, interpZ - halfWidth, interpX + halfWidth, interpY + height, interpZ + halfWidth);
                        if (MoonClass_acj.a(entityBox)) {
                            entity.projected(this.a(entityBox, renderManager));
                        }
                    }
                }

                for (TileEntity tileEntity : CS.theWorld.loadedTileEntityList) {
                    if (!storageEspEnabled) {
                        break;
                    }

                    if (tileEntity instanceof TileEntityChest || tileEntity instanceof TileEntityEnderChest) {
                        AxisAlignedBB tileBox;
                        if (tileEntity instanceof TileEntityChest) {
                            tileBox = this.a((TileEntityChest)tileEntity);
                        } else {
                            tileBox = this.a((TileEntityEnderChest)tileEntity);
                        }

                        if (!MoonClass_acj.a(tileBox)) {
                            tileEntity.projected(null);
                        } else {
                            tileEntity.projected(this.a(tileBox, renderManager));
                        }
                    }
                }
            }
        }
    }

    private Vector4f a(AxisAlignedBB boundingBox, RenderManager renderManager) {
        double renderPosX = renderManager.renderPosX();
        double renderPosY = renderManager.renderPosY();
        double renderPosZ = renderManager.renderPosZ();
        double[] projected = this.CV;
        Vector4f bounds = null;

        for (int cornerIndex = 0; cornerIndex < 8; cornerIndex++) {
            double cornerX = (cornerIndex & 2) == 0 ? boundingBox.minX : boundingBox.maxX;
            double cornerY = (cornerIndex & 4) == 0 ? boundingBox.minY : boundingBox.maxY;
            double cornerZ = (cornerIndex & 1) == 0 ? boundingBox.minZ : boundingBox.maxZ;
            if (MoonClass_acs.a((float)(cornerX - renderPosX), (float)(cornerY - renderPosY), (float)(cornerZ - renderPosZ), projected)) {
                double screenX = projected[0];
                double screenY = projected[1];
                double depth = projected[2];
                if (depth >= 0.0 && depth <= 1.0) {
                    if (bounds == null) {
                        bounds = new Vector4f((float)screenX, (float)screenY, (float)depth, (float)screenY);
                    }

                    bounds.x = (float)Math.min(screenX, bounds.x);
                    bounds.y = (float)Math.min(screenY, bounds.y);
                    bounds.z = (float)Math.max(screenX, bounds.z);
                    bounds.w = (float)Math.max(screenY, bounds.w);
                }
            }
        }

        return bounds;
    }

    private AxisAlignedBB a(TileEntityChest chest) {
        BlockPos pos = chest.getPos();
        double x = pos.getX();
        double y = pos.getY();
        double z = pos.getZ();
        AxisAlignedBB box = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(x, y, z);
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
            box = box.union(
                new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(adjacentChest.getPos().getX(), adjacentChest.getPos().getY(), adjacentChest.getPos().getZ())
            );
        }

        return box;
    }

    private AxisAlignedBB a(TileEntityEnderChest enderChest) {
        double x = enderChest.getPos().getX();
        double y = enderChest.getPos().getY();
        double z = enderChest.getPos().getZ();
        return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.94, 0.875, 0.94).offset(x, y, z);
    }
}
