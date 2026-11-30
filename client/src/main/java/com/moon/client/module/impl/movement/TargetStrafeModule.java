package com.moon.client.module.impl.movement;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.EntityMoveEntityEvent;
import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.GuiIngameRenderGameOverlayEvent4;
import com.moon.client.event.impl.kmEvent;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.module.MoonClass_kq;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.render.MoonClass_sjImpl_sy;
import com.moon.client.render.RectangleEnum_sk;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.client.setting.MoonClass_yk_yt;
import com.moon.client.setting.MoonClass_yk_yv;
import com.moon.client.util.Color_acm;
import com.moon.client.via.MoonClass_qg;
import com.moon.events.priority.Priority;
import com.moon.events.subscription.Subscribe;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

public class TargetStrafeModule extends Module {
    private static final double jD = 180.0 / Math.PI;
    private static final double jE = Math.PI * 2;
    private final MoonClass_yk_yt jF = MoonClass_yk_yt.br("radius").a("Radius", 1.5F, 0.5F, 4.0F, 0.1F).yS();
    private final MoonClass_yk_yv jG = MoonClass_yk_yv.bu("points").a("Points", 15, 5, 45, 1).yY();
    private final MoonClass_yk_yp jH = MoonClass_yk_yp.bj("only-space").b("Space required", true).yK();
    private final MoonClass_yk_yp jI = MoonClass_yk_yp.bj("draw-points").b("Draw points", true).yK();
    private final List<MoonClass_kq> jJ = new ArrayList<>();
    private MoonClass_kq jK;
    private EntityLivingBase target;
    private int jL = 1;
    private KillAuraModule gq;

    public TargetStrafeModule(String moduleName, String displayName, String description, CombatEnum_gk category) {
        super(moduleName, displayName, description, category);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.PRE) {
            this.eo();
            this.target = this.gq.getFB_2().getTarget();
            if (this.target != null) {
                if (eb.gameSettings.keyBindLeft.isPressed()) {
                    this.jL = 1;
                }

                if (eb.gameSettings.keyBindRight.isPressed()) {
                    this.jL = -1;
                }

                this.a(this.jF.value(), this.jG.value(), this.target);
                this.jK = this.c(this.jJ);
            }
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(EntityMoveEntityEvent event) {
        boolean shouldStrafe = !this.jH.value() || eb.gameSettings.keyBindJump.isKeyDown();
        if (this.target != null && this.jK != null && shouldStrafe) {
            float angle = this.c(this.target.getPositionVector()) + 135 * -this.jL;
            double targetX = -MathHelper.sin((float)Math.toRadians(angle)) * this.jF.value() + this.target.posX;
            double targetZ = MathHelper.cos((float)Math.toRadians(angle)) * this.jF.value() + this.target.posZ;
            event.cZ(1.0F);
            event.da(0.0F);
            event.yaw(this.c(new Vec3(targetX, this.target.posY, targetZ)));
        }
    }

    @Subscribe(priority = Priority.HIGHEST)
    public void a(kmEvent event) {
        boolean shouldStrafe = !this.jH.value() || eb.gameSettings.keyBindJump.isKeyDown();
        if (this.target != null && this.jK != null && shouldStrafe) {
            float angle = this.c(this.target.getPositionVector()) + 135 * -this.jL;
            double targetX = -MathHelper.sin((float)Math.toRadians(angle)) * this.jF.value() + this.target.posX;
            double targetZ = MathHelper.cos((float)Math.toRadians(angle)) * this.jF.value() + this.target.posZ;
            event.cZ(1.0F);
            event.da(0.0F);
            event.yaw(this.c(new Vec3(targetX, this.target.posY, targetZ)));
        }
    }

    @Subscribe
    public void a(GuiIngameRenderGameOverlayEvent4 event) {
        if (event.getDH() == GuiIngameRenderGameOverlayEvent4.PreType.POST && this.jI.value() && this.target != null && this.jK != null) {
            GlStateManager.disableDepth();
            GlStateManager.enableRescaleNormal();
            MoonClass_qg renderer = MoonClass_qg.tf().b(RectangleEnum_sk.WORLD).tk().tm();
            float halfWidth = 0.02F;
            float boxHeight = 0.04F;
            double renderPosX = eb.getRenderManager().renderPosX();
            double renderPosY = eb.getRenderManager().renderPosY();
            double renderPosZ = eb.getRenderManager().renderPosZ();

            for (MoonClass_kq point : this.jJ) {
                Vec3 pointPos = point.hA();
                double pointX = pointPos.xCoord;
                double pointY = pointPos.yCoord;
                double pointZ = pointPos.zCoord;
                AxisAlignedBB boundingBox = new AxisAlignedBB(
                    pointX - renderPosX - halfWidth, pointY - renderPosY, pointZ - renderPosZ - halfWidth, pointX - renderPosX + halfWidth, pointY - renderPosY + boxHeight, pointZ - renderPosZ + halfWidth
                );
                int colorRgb = !point.isKV() ? Color.RED.getRGB() : (point == this.jK ? Color.GREEN.getRGB() : Color.WHITE.getRGB());
                Color_acm color = new Color_acm(colorRgb);
                renderer.a(MoonClass_sjImpl_sy.a(boundingBox, color.cs(0.5F).getRGB()));
            }

            renderer.render();
            GlStateManager.disableRescaleNormal();
        }
    }

    private void a(float radius, int pointCount, @NotNull EntityLivingBase targetEntity) {
        this.jJ.clear();

        for (int i = 0; i < pointCount; i++) {
            double offsetX = radius * Math.cos(i * (Math.PI * 2) / pointCount);
            double offsetZ = radius * Math.sin(i * (Math.PI * 2) / pointCount);
            Vec3 offsetVec = new Vec3(offsetX, 0.0, offsetZ);
            Vec3 worldPos = targetEntity.getPositionVector().add(offsetVec);
            MoonClass_kq point = new MoonClass_kq(targetEntity, offsetVec, worldPos, this.a(worldPos));
            this.jJ.add(point);
        }
    }

    private boolean a(Vec3 pos) {
        MovingObjectPosition rayTrace = eb.theWorld.rayTraceBlocks(eb.thePlayer.getPositionVector(), pos, false, true, false);
        if (rayTrace != null && rayTrace.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            return false;
        }

        BlockPos feetPos = new BlockPos(pos);
        IBlockState feetState = eb.theWorld.getBlockState(feetPos);
        if (feetState.getBlock().canCollideCheck(feetState, false) && !feetState.getBlock().isPassable(eb.theWorld, feetPos)) {
            return false;
        }

        BlockPos headPos = feetPos.add(0, 1, 0);
        IBlockState headState = eb.theWorld.getBlockState(headPos);
        return headState.getBlock().canCollideCheck(feetState, false) && !headState.getBlock().isPassable(eb.theWorld, headPos) ? false : !this.b(pos);
    }

    private boolean b(Vec3 pos) {
        double startY = pos.yCoord;

        for (double checkY = startY - 0.1; checkY > 0.0; checkY--) {
            IBlockState blockState = eb.theWorld.getBlockState(new BlockPos(pos.xCoord, Math.floor(checkY), pos.zCoord));
            if (blockState.getBlock().canCollideCheck(blockState, false)) {
                return startY - checkY > 3.0;
            }
        }

        return true;
    }

    private MoonClass_kq c(List<MoonClass_kq> points) {
        MoonClass_kq closestPoint = this.d(points);
        if (closestPoint == null) {
            return null;
        }

        int pointCount = points.size();
        if (pointCount == 1) {
            return closestPoint;
        }

        int closestIndex = points.indexOf(closestPoint);
        int size = points.size();
        int attempts = 0;

        while (attempts <= size) {
            int nextIndex = closestIndex + this.jL;
            if (nextIndex < 0) {
                nextIndex = size - 1;
            } else if (nextIndex >= size) {
                nextIndex = 0;
            }

            MoonClass_kq candidate = (MoonClass_kq)points.get(nextIndex);
            if (!candidate.isKV()) {
                this.jL = -this.jL;
            }

            attempts++;
            if (candidate.isKV()) {
                return candidate;
            }
        }

        return null;
    }

    private MoonClass_kq d(List<MoonClass_kq> points) {
        double minDistance = 2.147483647E9;
        MoonClass_kq closestPoint = null;

        for (MoonClass_kq point : points) {
            if (point.isKV()) {
                double distance = point.getKU().distanceTo(eb.thePlayer.getPositionVector());
                if (distance < minDistance) {
                    closestPoint = point;
                    minDistance = distance;
                }
            }
        }

        return closestPoint;
    }

    public float c(Vec3 targetPos) {
        Vec3 delta = targetPos.subtract(eb.thePlayer.getPositionVector().addVector(0.0, eb.thePlayer.getEyeHeight(), 0.0));
        return (float)(MathHelper.atan2(delta.zCoord, delta.xCoord) * (180.0 / Math.PI)) - 90.0F;
    }

    private void eo() {
        if (this.gq == null) {
            this.gq = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }
    }
}
