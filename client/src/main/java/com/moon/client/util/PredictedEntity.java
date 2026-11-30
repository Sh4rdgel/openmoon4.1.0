package com.moon.client.util;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.optifine.BlockPosM;

@EqualsAndHashCode
@ToString
public class PredictedEntity {
    private static final Minecraft aaF = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    private final ArrayList<Vec3> trackedPositions = new ArrayList<>();
    private static final float aaH = 0.02F;
    private static final float aaI = 0.1F;
    @Accessors(fluent = true)
    @Getter
    private final EntityLivingBase entity;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yaw;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float pitch;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float posX;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float posY;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float posZ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float velX;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float velY;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float velZ;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float width;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float height;
    @Accessors(fluent = true)
    @Getter
    private final float stepHeight;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float jumpMovementFactor;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float forward;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float strafe;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean collidedVertically;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean collidedHorizontally;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean onGround;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean sprinting;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean sneaking;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean jumping;

    public PredictedEntity(EntityLivingBase targetEntity) {
        this(targetEntity, 0.0F, 0.0F);
        float moveFactor = 0.98F;
        if (this.sneaking) {
            moveFactor *= 0.3F;
        }

        if (targetEntity instanceof EntityPlayer && ((EntityPlayer)targetEntity).isUsingItem()) {
            moveFactor *= 0.2F;
        }

        if (!this.sneaking && this.sprinting) {
            this.jumping = true;
        }

        float[] inputs = MoonClass_adl.a(this.yaw * MoonClass_acl.DEG_TO_RAD, this.velX, this.velZ, 0.754F, moveFactor);
        float maxInput = MoonClass_acl.b(inputs);
        this.forward = moveFactor * inputs[0] / maxInput;
        this.strafe = moveFactor * inputs[1] / maxInput;
        this.onGround = this.posY % 0.015625 == 0.0;
    }

    public PredictedEntity(EntityLivingBase targetEntity, float forwardInput, float strafeInput) {
        this.entity = targetEntity;
        this.posX = (float)targetEntity.posX;
        this.posY = (float)targetEntity.getCollisionBoundingBox().minY;
        this.posZ = (float)targetEntity.posZ;
        this.velX = (float)(targetEntity.posX - targetEntity.lastTickPosX);
        this.velY = (float)(targetEntity.posY - targetEntity.lastTickPosY);
        this.velZ = (float)(targetEntity.posZ - targetEntity.lastTickPosZ);
        this.width = targetEntity.width;
        this.height = targetEntity.height;
        this.yaw = targetEntity.rotationYaw;
        this.sprinting = targetEntity.getAlwaysRenderNameTagForRender();
        this.sneaking = targetEntity.canRenderOnFire();
        this.forward = forwardInput;
        this.strafe = strafeInput;
        if (this.forward < 0.0F) {
            this.sprinting = false;
        }

        this.stepHeight = 0.6F;
    }

    public void Fd() {
        this.trackedPositions.add(new Vec3(this.posX, this.posY, this.posZ));
        if (this.sprinting && this.collidedHorizontally) {
            this.sprinting = false;
        }

        if (!this.sprinting && !this.collidedHorizontally && this.forward > 0.0F) {
            this.sprinting = true;
        }

        this.Fe();
    }

    private void Fe() {
        if (Math.abs(this.velX) < 0.005F) {
            this.velX = 0.0F;
        }

        if (Math.abs(this.velY) < 0.005F) {
            this.velY = 0.0F;
        }

        if (Math.abs(this.velZ) < 0.005F) {
            this.velZ = 0.0F;
        }

        this.jumpMovementFactor = 0.02F;
        if (this.sprinting) {
            this.jumpMovementFactor += 0.006F;
        }

        float moveStrafe = this.strafe * 0.98F;
        float moveForward = this.forward * 0.98F;
        if (this.sneaking) {
            moveForward *= 0.2F;
            moveStrafe *= 0.2F;
        }

        this.y(moveStrafe, moveForward);
    }

    private void l(float moveStrafe, float moveForward, float friction) {
        float distSq = moveStrafe * moveStrafe + moveForward * moveForward;
        if (distSq >= 1.0E-4F) {
            distSq = Math.max(1.0F, MathHelper.sqrt_float(distSq));
            distSq = friction / distSq;
            moveStrafe *= distSq;
            moveForward *= distSq;
            float sinYaw = MathHelper.sin(this.yaw * MoonClass_acl.DEG_TO_RAD);
            float cosYaw = MathHelper.cos(this.yaw * MoonClass_acl.DEG_TO_RAD);
            this.velX += moveStrafe * cosYaw - moveForward * sinYaw;
            this.velZ += moveForward * cosYaw + moveStrafe * sinYaw;
        }
    }

    private void i(double x, double y, double z) {
        AxisAlignedBB entityBox = this.Fj();
        double origX = x;
        double origY = y;
        double origZ = z;
        boolean isSneakingOnGround = this.onGround && this.sneaking;
        if (isSneakingOnGround) {
            double stepIncrement = 0.05;

            while (x != 0.0 && c(entityBox.offset(x, -1.0, 0.0)).isEmpty()) {
                if (x < stepIncrement && x >= -stepIncrement) {
                    x = 0.0;
                } else if (x > 0.0) {
                    x -= stepIncrement;
                } else {
                    x += stepIncrement;
                }

                origX = x;
            }

            for (; z != 0.0 && c(entityBox.offset(0.0, -1.0, z)).isEmpty(); origZ = z) {
                if (z < stepIncrement && z >= -stepIncrement) {
                    z = 0.0;
                } else if (z > 0.0) {
                    z -= stepIncrement;
                } else {
                    z += stepIncrement;
                }
            }

            for (; x != 0.0 && z != 0.0 && c(entityBox.offset(x, -1.0, z)).isEmpty(); origZ = z) {
                if (x < stepIncrement && x >= -stepIncrement) {
                    x = 0.0;
                } else if (x > 0.0) {
                    x -= stepIncrement;
                } else {
                    x += stepIncrement;
                }

                origX = x;
                if (z < stepIncrement && z >= -stepIncrement) {
                    z = 0.0;
                } else if (z > 0.0) {
                    z -= stepIncrement;
                } else {
                    z += stepIncrement;
                }
            }
        }

        List collisionBoxes = c(entityBox.addCoord(x, y, z));
        AxisAlignedBB preMoveBox = entityBox;

        for (AxisAlignedBB boxY : (Iterable<AxisAlignedBB>)(Object)collisionBoxes) {
            y = boxY.calculateYOffset(entityBox, y);
        }

        entityBox = entityBox.offset(0.0, y, 0.0);
        boolean wasOnGroundOrFalling = this.onGround || origY != y && origY < 0.0;

        for (AxisAlignedBB boxX : (Iterable<AxisAlignedBB>)(Object)collisionBoxes) {
            x = boxX.calculateXOffset(entityBox, x);
        }

        entityBox = entityBox.offset(x, 0.0, 0.0);

        for (AxisAlignedBB boxZ : (Iterable<AxisAlignedBB>)(Object)collisionBoxes) {
            z = boxZ.calculateZOffset(entityBox, z);
        }

        entityBox = entityBox.offset(0.0, 0.0, z);
        if (this.stepHeight > 0.0F && wasOnGroundOrFalling && (origX != x || origZ != z)) {
            double savedX = x;
            double savedY = y;
            double savedZ = z;
            AxisAlignedBB savedBox = entityBox;
            entityBox = preMoveBox;
            y = this.stepHeight;
            List stepCollisionBoxes = c(entityBox.addCoord(origX, y, origZ));
            AxisAlignedBB stepBox = entityBox;
            AxisAlignedBB expandedStepBox = stepBox.addCoord(origX, 0.0, origZ);
            double stepY1 = y;

            for (AxisAlignedBB stepBox1Y : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                stepY1 = stepBox1Y.calculateYOffset(expandedStepBox, stepY1);
            }

            stepBox = stepBox.offset(0.0, stepY1, 0.0);
            double stepX1 = origX;

            for (AxisAlignedBB stepBox1X : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                stepX1 = stepBox1X.calculateXOffset(stepBox, stepX1);
            }

            stepBox = stepBox.offset(stepX1, 0.0, 0.0);
            double stepZ1 = origZ;

            for (AxisAlignedBB stepBox1Z : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                stepZ1 = stepBox1Z.calculateZOffset(stepBox, stepZ1);
            }

            stepBox = stepBox.offset(0.0, 0.0, stepZ1);
            AxisAlignedBB stepBox2 = entityBox;
            double stepY2 = y;

            for (AxisAlignedBB stepBox2Y : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                stepY2 = stepBox2Y.calculateYOffset(stepBox2, stepY2);
            }

            stepBox2 = stepBox2.offset(0.0, stepY2, 0.0);
            double stepX2 = origX;

            for (AxisAlignedBB stepBox2X : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                stepX2 = stepBox2X.calculateXOffset(stepBox2, stepX2);
            }

            stepBox2 = stepBox2.offset(stepX2, 0.0, 0.0);
            double stepZ2 = origZ;

            for (AxisAlignedBB stepBox2Z : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                stepZ2 = stepBox2Z.calculateZOffset(stepBox2, stepZ2);
            }

            stepBox2 = stepBox2.offset(0.0, 0.0, stepZ2);
            double distSq1 = stepX1 * stepX1 + stepZ1 * stepZ1;
            double distSq2 = stepX2 * stepX2 + stepZ2 * stepZ2;
            if (distSq1 > distSq2) {
                x = stepX1;
                z = stepZ1;
                y = -stepY1;
                entityBox = stepBox;
            } else {
                x = stepX2;
                z = stepZ2;
                y = -stepY2;
                entityBox = stepBox2;
            }

            for (AxisAlignedBB stepDownBox : (Iterable<AxisAlignedBB>)(Object)stepCollisionBoxes) {
                y = stepDownBox.calculateYOffset(entityBox, y);
            }

            entityBox = entityBox.offset(0.0, y, 0.0);
            if (savedX * savedX + savedZ * savedZ >= x * x + z * z) {
                x = savedX;
                y = savedY;
                z = savedZ;
                entityBox = savedBox;
            }
        }

        this.collidedHorizontally = origX != x || origZ != z;
        this.collidedVertically = origY != y;
        this.onGround = this.collidedVertically && this.velY < 0.0;
        if (origX != x) {
            this.velX = 0.0F;
        }

        if (origY != y) {
            this.velY = 0.0F;
        }

        if (origZ != z) {
            this.velZ = 0.0F;
        }

        this.posX = (float)(entityBox.minX + entityBox.maxX) / 2.0F;
        this.posY = (float)entityBox.minY;
        this.posZ = (float)(entityBox.minZ + entityBox.maxZ) / 2.0F;
    }

    private void y(float moveStrafe, float moveForward) {
        if (this.Ff() && !this.Fi()) {
            this.l(moveStrafe, moveForward, 0.02F);
            this.i(this.velX, this.velY, this.velZ);
            this.velX *= 0.8F;
            this.velZ *= 0.8F;
            this.velY = (this.velY - 0.02F) * 0.8F;
        } else if (this.Fg() && !this.Fi()) {
            this.l(moveStrafe, moveForward, 0.02F);
            this.i(this.velX, this.velY, this.velZ);
            this.velX *= 0.5F;
            this.velZ *= 0.5F;
            this.velY = (this.velY - 0.02F) * 0.5F;
        } else {
            float slipperiness = 0.91F;
            if (this.onGround) {
                BlockPos underPos = new BlockPos(
                    MathHelper.func_154353_e(this.posX), MathHelper.func_154353_e(this.posY - 1.0F), MathHelper.func_154353_e(this.posZ)
                );
                IBlockState underState = aaF.theWorld.getBlockState(underPos);
                slipperiness *= underState.getBlock().slipperiness;
            }

            float aiMoveSpeed = (float)this.entity.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue();
            float friction = this.onGround ? aiMoveSpeed * 0.16277136F / (slipperiness * slipperiness * slipperiness) : this.jumpMovementFactor;
            this.l(moveStrafe, moveForward, friction);
            if (this.Fh()) {
                float ladderLimit = 0.15F;
                this.velX = MathHelper.clamp_float(this.velX, -0.15F, 0.15F);
                this.velZ = MathHelper.clamp_float(this.velZ, -0.15F, 0.15F);
                if (this.sneaking) {
                    this.velY = 0.0F;
                } else if (this.velY < -0.15F) {
                    this.velY = 0.15F;
                }
            }

            this.i(this.velX, this.velY, this.velZ);
            if (this.Fh() && this.collidedHorizontally) {
                this.velY = 0.2F;
            }

            this.velY = (this.velY - 0.08F) * 0.98F;
            this.velX *= slipperiness;
            this.velZ *= slipperiness;
        }
    }

    private void jump() {
        float jumpMotion = 0.42F;
        if (this.sprinting) {
            float yawRadians = this.yaw * MoonClass_acl.DEG_TO_RAD;
            float boostX = -MathHelper.sin(yawRadians) * 0.2F;
            float boostZ = MathHelper.cos(yawRadians) * 0.2F;
            this.velX += boostX;
            this.velZ += boostZ;
        }

        this.velY = 0.42F;
    }

    private static List<AxisAlignedBB> c(AxisAlignedBB boundingBox) {
        ArrayList collidingBoxes = new ArrayList();
        int minX = MathHelper.func_154353_e(boundingBox.minX);
        int minY = MathHelper.func_154353_e(boundingBox.minY);
        int minZ = MathHelper.func_154353_e(boundingBox.minZ);
        int maxX = MathHelper.func_154353_e(boundingBox.maxX + 1.0);
        int maxY = MathHelper.func_154353_e(boundingBox.maxY + 1.0);
        int maxZ = MathHelper.func_154353_e(boundingBox.maxZ + 1.0);
        BlockPosM mutablePos = new BlockPosM(0, 0, 0);

        for (int blockX = minX; blockX < maxX; blockX++) {
            for (int blockZ = minZ; blockZ < maxZ; blockZ++) {
                for (int blockY = minY - 1; blockY < maxY; blockY++) {
                    mutablePos.set(blockX, blockY, blockZ);
                    IBlockState blockState = aaF.theWorld.getBlockState(mutablePos);
                    blockState.getBlock().addCollisionBoxesToList(aaF.theWorld, mutablePos, blockState, boundingBox, collidingBoxes, aaF.thePlayer);
                }
            }
        }

        return collidingBoxes;
    }

    private boolean Ff() {
        AxisAlignedBB boundingBox = this.Fj();
        return aaF.theWorld.isMaterialInBB(boundingBox.expand(-0.1F, -0.4F, -0.1F), Material.water);
    }

    private boolean Fg() {
        AxisAlignedBB boundingBox = this.Fj();
        return aaF.theWorld.isMaterialInBB(boundingBox.expand(-0.1F, -0.4F, -0.1F), Material.lava);
    }

    private boolean Fh() {
        BlockPos feetPos = new BlockPos(MathHelper.floor_float(this.posX), MathHelper.floor_float(this.posY), MathHelper.floor_float(this.posZ));
        Block block = aaF.theWorld.getBlockState(feetPos).getBlock();
        return block == Blocks.ladder || block == Blocks.vine;
    }

    private boolean Fi() {
        return false;
    }

    public Vec3 bb(int ticksAhead) {
        for (int i = this.trackedPositions().size(); i <= ticksAhead + 1; i++) {
            this.Fd();
        }

        return this.trackedPositions.get(ticksAhead);
    }

    private AxisAlignedBB Fj() {
        return new AxisAlignedBB(
            this.posX - this.width / 2.0F,
            this.posY,
            this.posZ - this.width / 2.0F,
            this.posX + this.width / 2.0F,
            this.posY + this.height,
            this.posZ + this.width / 2.0F
        );
    }
}
