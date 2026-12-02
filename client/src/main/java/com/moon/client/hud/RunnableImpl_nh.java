package com.moon.client.hud;

import com.moon.client.util.MoonClass_adh;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class RunnableImpl_nh implements Runnable {
    private static final Minecraft vi = Minecraft.getMinecraft();
    private final MoonClass_pe vj = new MoonClass_pe(128);

    @Override
    public void run() {
        try {
            Thread.sleep(10L);
            if (vi.theWorld != null && vi.thePlayer != null) {
                this.vj.rX();
                this.pj();
                this.pk();
            }
        } catch (InterruptedException exception) {
            exception.printStackTrace();
        }
    }

    private void pj() {
        boolean spectator = vi.thePlayer.isSpectator();
        Entity entity = null;
        Iterator<Entity> iterator = vi.theWorld.loadedEntityList.iterator();

        while (iterator.hasNext()) {
            try {
                entity = iterator.next();
            } catch (NullPointerException | ConcurrentModificationException exception) {
                break;
            }

            if (entity != null) {
                if (!spectator && !(entity instanceof EntityArmorStand)) {
                    if (entity.getDistanceToEntity(vi.thePlayer) > 128.0F) {
                        entity.occluded = false;
                    } else {
                        AxisAlignedBB bounds = entity.getCollisionBoundingBox();
                        if (!(bounds.maxX - bounds.minX > 50.0) && !(bounds.maxY - bounds.minY > 50.0) && !(bounds.maxZ - bounds.minZ > 50.0)) {
                            MoonClass_adh aabbMin = new MoonClass_adh(bounds.minX, bounds.minY, bounds.minZ);
                            MoonClass_adh aabbMax = new MoonClass_adh(bounds.maxX, bounds.maxY, bounds.maxZ);
                            boolean visible = this.vj
                                .a(
                                    aabbMin,
                                    aabbMax,
                                    new MoonClass_adh(
                                        vi.getRenderManager().renderPosX(), vi.getRenderManager().renderPosY() + vi.thePlayer.getEyeHeight(), vi.getRenderManager().renderPosZ()
                                    )
                                );
                            entity.occluded = !visible;
                        } else {
                            entity.occluded = false;
                        }
                    }
                } else {
                    entity.occluded = false;
                }
            }
        }
    }

    private void pk() {
        boolean spectator = vi.thePlayer.isSpectator();
        TileEntity tileEntity = null;
        Iterator<TileEntity> iterator = vi.theWorld.loadedTileEntityList.iterator();

        while (iterator.hasNext()) {
            try {
                tileEntity = iterator.next();
            } catch (NullPointerException | ConcurrentModificationException exception) {
                break;
            }

            if (tileEntity != null) {
                if (spectator) {
                    tileEntity.occluded = false;
                } else if (tileEntity.getDistanceSq(vi.thePlayer.posX, vi.thePlayer.posY, vi.thePlayer.posZ) > 128.0) {
                    tileEntity.occluded = false;
                } else {
                    BlockPos pos = tileEntity.getPos();
                    AxisAlignedBB bounds = new AxisAlignedBB(pos.getX(), pos.getY(), pos.getZ());
                    if (!(bounds.maxX - bounds.minX > 50.0) && !(bounds.maxY - bounds.minY > 50.0) && !(bounds.maxZ - bounds.minZ > 50.0)) {
                        MoonClass_adh aabbMin = new MoonClass_adh(bounds.minX, bounds.minY, bounds.minZ);
                        MoonClass_adh aabbMax = new MoonClass_adh(bounds.maxX, bounds.maxY, bounds.maxZ);
                        boolean visible = this.vj
                            .a(
                                aabbMin,
                                aabbMax,
                                new MoonClass_adh(
                                    vi.getRenderManager().renderPosX(), vi.getRenderManager().renderPosY() + vi.thePlayer.getEyeHeight(), vi.getRenderManager().renderPosZ()
                                )
                            );
                        tileEntity.occluded = !visible;
                    } else {
                        tileEntity.occluded = false;
                    }
                }
            }
        }
    }
}
