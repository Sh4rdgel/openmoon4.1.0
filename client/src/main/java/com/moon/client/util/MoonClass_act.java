package com.moon.client.util;

import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class MoonClass_act {
    private static final Minecraft aad = Minecraft.getMinecraft();
    public static float DEG_TO_RAD = (float) (Math.PI / 180.0);

    public static boolean a(MoonClass_adg rotations, EnumFacing expectedSide, BlockPos expectedPos) {
        MovingObjectPosition raycast = h(rotations.x(), rotations.y(), 4.5F, 1.0F);
        if (raycast == null) {
            return false;
        }

        Vec3 hitVec = raycast.hitVec;
        if (hitVec == null) {
            return false;
        }

        BlockPos hitPos = raycast.getBlockPos();
        if (hitPos == null) {
            return false;
        }

        boolean matchesPos = hitPos.equals(expectedPos);
        boolean matchesSide = raycast.sideHit == expectedSide;
        return matchesPos && matchesSide;
    }

    public static boolean a(Vec3 origin, MoonClass_adg rotations, EnumFacing expectedSide, BlockPos expectedPos) {
        MovingObjectPosition raycast = a(origin, rotations.x(), rotations.y(), 4.5F, 1.0F);
        if (raycast == null) {
            return false;
        }

        Vec3 hitVec = raycast.hitVec;
        if (hitVec == null) {
            return false;
        }

        BlockPos hitPos = raycast.getBlockPos();
        if (hitPos == null) {
            return false;
        }

        boolean matchesPos = hitPos.equals(expectedPos);
        boolean matchesSide = raycast.sideHit == expectedSide;
        return matchesPos && matchesSide;
    }

    public static Vec3 v(float yaw, float pitch) {
        float cosYaw = MathHelper.cos(-yaw * DEG_TO_RAD - (float) Math.PI);
        float sinYaw = MathHelper.sin(-yaw * DEG_TO_RAD - (float) Math.PI);
        float negCosPitch = -MathHelper.cos(-pitch * DEG_TO_RAD);
        float sinPitch = MathHelper.sin(-pitch * DEG_TO_RAD);
        return new Vec3(sinYaw * negCosPitch, sinPitch, cosYaw * negCosPitch);
    }

    public static MovingObjectPosition a(Vec3 origin, float yaw, float pitch, float range) {
        Vec3 lookVec = v(yaw, pitch);
        return a(origin, lookVec, range);
    }

    public static MovingObjectPosition a(Vec3 origin, Vec3 direction, float range) {
        return a(origin, origin.add(direction.normalize().fb(range)));
    }

    public static MovingObjectPosition a(Vec3 start, Vec3 end) {
        return aad.theWorld.rayTraceBlocks(start, end, false);
    }

    public static MovingObjectPosition a(Vec3 origin, float yaw, float pitch, float range, float partialTicks) {
        Entity pointedEntity = null;
        MovingObjectPosition result = a(origin, yaw, pitch, range);
        double blockHitDistance = range;
        if (result != null) {
            blockHitDistance = result.hitVec.distanceTo(origin);
        }

        Vec3 lookVec = v(yaw, pitch);
        Vec3 rayEnd = origin.addVector(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range);
        Vec3 hitVec = null;
        float expandMargin = 1.0F;
        List entities = aad.theWorld
            .getEntitiesInAABBexcluding(
                aad.thePlayer,
                aad.thePlayer.getCollisionBoundingBox().addCoord(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range).expand(1.0, 1.0, 1.0),
                Predicates.and(EntitySelectors.NOT_SPECTATING, Entity::canAttackWithItem)
            );
        double closestDistance = blockHitDistance;

        for (Entity candidate : (Iterable<Entity>)(Object)entities) {
            float borderSize = candidate.getCollisionBorderSize();
            AxisAlignedBB boundingBox = candidate.getCollisionBoundingBox().expand(borderSize, borderSize, borderSize);
            MovingObjectPosition intercept = boundingBox.calculateIntercept(origin, rayEnd);
            if (boundingBox.isVecInYZ(origin)) {
                if (closestDistance >= 0.0) {
                    pointedEntity = candidate;
                    hitVec = intercept == null ? origin : intercept.hitVec;
                    closestDistance = 0.0;
                }
            } else if (intercept != null) {
                double distance = origin.distanceTo(intercept.hitVec);
                if (distance < closestDistance || closestDistance == 0.0) {
                    if (candidate == candidate.ridingEntity) {
                        if (closestDistance == 0.0) {
                            pointedEntity = candidate;
                            hitVec = intercept.hitVec;
                        }
                    } else {
                        pointedEntity = candidate;
                        hitVec = intercept.hitVec;
                        closestDistance = distance;
                    }
                }
            }
        }

        if (pointedEntity != null && (closestDistance < blockHitDistance || result == null)) {
            result = new MovingObjectPosition(pointedEntity, hitVec);
        }

        return result;
    }

    public static MovingObjectPosition h(float yaw, float pitch, float range, float partialTicks) {
        Vec3 eyePos = aad.thePlayer.getPositionEyes(partialTicks);
        Entity pointedEntity = null;
        MovingObjectPosition result = a(eyePos, yaw, pitch, range);
        double blockHitDistance = range;
        if (result != null) {
            blockHitDistance = result.hitVec.distanceTo(eyePos);
        }

        Vec3 lookVec = v(yaw, pitch);
        Vec3 rayEnd = eyePos.addVector(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range);
        Vec3 hitVec = null;
        float expandMargin = 1.0F;
        List entities = aad.theWorld
            .getEntitiesInAABBexcluding(
                aad.thePlayer,
                aad.thePlayer.getCollisionBoundingBox().addCoord(lookVec.xCoord * range, lookVec.yCoord * range, lookVec.zCoord * range).expand(1.0, 1.0, 1.0),
                Predicates.and(EntitySelectors.NOT_SPECTATING, Entity::canAttackWithItem)
            );
        double closestDistance = blockHitDistance;

        for (Entity candidate : (Iterable<Entity>)(Object)entities) {
            float borderSize = candidate.getCollisionBorderSize();
            AxisAlignedBB boundingBox = candidate.getCollisionBoundingBox().expand(borderSize, borderSize, borderSize);
            MovingObjectPosition intercept = boundingBox.calculateIntercept(eyePos, rayEnd);
            if (boundingBox.isVecInYZ(eyePos)) {
                if (closestDistance >= 0.0) {
                    pointedEntity = candidate;
                    hitVec = intercept == null ? eyePos : intercept.hitVec;
                    closestDistance = 0.0;
                }
            } else if (intercept != null) {
                double distance = eyePos.distanceTo(intercept.hitVec);
                if (distance < closestDistance || closestDistance == 0.0) {
                    if (candidate == candidate.ridingEntity) {
                        if (closestDistance == 0.0) {
                            pointedEntity = candidate;
                            hitVec = intercept.hitVec;
                        }
                    } else {
                        pointedEntity = candidate;
                        hitVec = intercept.hitVec;
                        closestDistance = distance;
                    }
                }
            }
        }

        if (pointedEntity != null && (closestDistance < blockHitDistance || result == null)) {
            result = new MovingObjectPosition(pointedEntity, hitVec);
        }

        return result;
    }
}
