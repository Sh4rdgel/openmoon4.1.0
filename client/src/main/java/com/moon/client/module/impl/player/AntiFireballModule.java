package com.moon.client.module.impl.player;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.util.Vec3f;
import com.moon.client.via.MoonClass_adq;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class AntiFireballModule extends Module {
    public static float PI = (float) Math.PI;
    public static float gz = 180.0F / PI;
    private final MoonClass_yk_yt kW = MoonClass_yk_yt.br("range").a("Range", 5.0F, 3.0F, 7.0F, 0.1F).yS();
    private final MoonClass_yk_yp kX = MoonClass_yk_yp.bj("rotate").b("Rotate", true).yK();
    private final List<Entity> kY = new ArrayList<>();

    public AntiFireballModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            if (eb.thePlayer == null || eb.theWorld == null) {
                return;
            }

            if (eb.thePlayer.ticksExisted <= 1) {
                this.kY.clear();
            }

            Entity targetFireball = eb.theWorld
                .loadedEntityList
                .stream()
                .filter(entity -> entity instanceof EntityFireball)
                .filter(fireballEntity -> !this.kY.contains(fireballEntity))
                .filter(fireballEntity2 -> fireballEntity2.getDistanceToEntity(eb.thePlayer) < this.kW.value())
                .min(Comparator.comparingDouble(entity2 -> entity2.getDistanceToEntity(eb.thePlayer)))
                .orElse(null);
            if (targetFireball == null) {
                return;
            }

            if (this.kX.value()) {
                EntityPlayerSP player = eb.thePlayer;
                Vec3f eyePos = new Vec3f((float)player.posX, (float)player.posY + player.getEyeHeight(), (float)player.posZ);
                Vec3 aimPoint = eb.thePlayer.getPositionEyes(1.0F);
                AxisAlignedBB fireballBox = new AxisAlignedBB(
                    targetFireball.posX - 0.4F, targetFireball.posY, targetFireball.posZ - 0.4F, targetFireball.posX + 0.4F, targetFireball.posY + targetFireball.height, targetFireball.posZ + 0.4F
                );
                if (aimPoint.xCoord > fireballBox.maxX) {
                    aimPoint.xCoord = fireballBox.maxX;
                } else {
                    aimPoint.xCoord = Math.max(aimPoint.xCoord, fireballBox.minX);
                }

                if (aimPoint.yCoord > fireballBox.maxY) {
                    aimPoint.yCoord = fireballBox.maxY;
                } else {
                    aimPoint.yCoord = Math.max(aimPoint.yCoord, fireballBox.minY);
                }

                if (aimPoint.zCoord > fireballBox.maxZ) {
                    aimPoint.zCoord = fireballBox.maxZ;
                } else {
                    aimPoint.zCoord = Math.max(aimPoint.zCoord, fireballBox.minZ);
                }

                Vec3f delta = new Vec3f((float)aimPoint.xCoord, (float)aimPoint.yCoord, (float)aimPoint.zCoord).sub(eyePos);
                float horizontalDist = MathHelper.sqrt_float(delta.x() * delta.x() + delta.z() * delta.z());
                float yaw = MathHelper.O(delta.z(), delta.x()) * gz - 90.0F;
                float pitch = -MathHelper.O(delta.y(), horizontalDist) * gz;
                event.yaw(yaw);
                event.pitch(pitch);
            }

            if (MoonClass_adq.getAbp().getAbv() <= 47) {
                eb.thePlayer.swingItem();
            }

            eb.playerController.attackEntity(eb.thePlayer, targetFireball);
            if (MoonClass_adq.getAbp().getAbv() > 47) {
                eb.thePlayer.swingItem();
            }
        }
    }
}
