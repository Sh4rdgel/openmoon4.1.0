package com.moon.client.util;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class MoonClass_adk {
    private static final Minecraft aaR = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    private final ArrayList<Vec3> aaS = new ArrayList<>();
    private static final float aaT = 0.02F;
    private static final float aaU = 0.1F;
    @Accessors(fluent = true)
    @Getter
    private final EntityLivingBase aaV;
    @Accessors(fluent = true)
    @Getter
    private float yaw;
    @Accessors(fluent = true)
    @Getter
    private float pitch;
    @Accessors(fluent = true)
    @Getter
    private double posX;
    @Accessors(fluent = true)
    @Getter
    private double posY;
    @Accessors(fluent = true)
    @Getter
    private double posZ;
    @Accessors(fluent = true)
    @Getter
    private double aaW;
    @Accessors(fluent = true)
    @Getter
    private double aaX;
    @Accessors(fluent = true)
    @Getter
    private double aaY;
    @Accessors(fluent = true)
    @Getter
    private float width;
    @Accessors(fluent = true)
    @Getter
    private float height;
    @Accessors(fluent = true)
    @Getter
    private final float aaZ;
    @Accessors(fluent = true)
    @Getter
    private float jumpMovementFactor;
    @Accessors(fluent = true)
    @Getter
    private float cZ;
    @Accessors(fluent = true)
    @Getter
    private float da;
    @Accessors(fluent = true)
    @Getter
    private boolean aaO;
    @Accessors(fluent = true)
    @Getter
    private boolean aaP;
    @Accessors(fluent = true)
    @Getter
    private boolean onGround;
    @Accessors(fluent = true)
    @Getter
    private boolean aaQ;
    @Accessors(fluent = true)
    @Getter
    private boolean sneaking;
    @Accessors(fluent = true)
    @Getter
    private boolean jumping;

    public MoonClass_adk(EntityLivingBase entity) {
        this(entity, 0.0F, 0.0F);
        float inputScale = 0.98F;
        if (this.sneaking) {
            inputScale *= 0.3F;
        }

        if (entity instanceof EntityPlayer && ((EntityPlayer)entity).isUsingItem()) {
            inputScale *= 0.2F;
        }

        if (!this.sneaking && this.aaQ) {
            this.jumping = true;
        }

        float[] moveInputs = MoonClass_adl.a(this.yaw * MoonClass_acl.DEG_TO_RAD, (float)this.aaW, (float)this.aaY, 0.754F, inputScale);
        float normFactor = MoonClass_acl.b(moveInputs);
        this.cZ = (float)MoonClass_acl.a(inputScale * moveInputs[0] / normFactor, 2);
        this.da = (float)MoonClass_acl.a(inputScale * moveInputs[1] / normFactor, 2);
        if (Math.abs(this.cZ) < 0.1) {
            this.cZ = 0.0F;
        }

        if (Math.abs(this.da) < 0.1) {
            this.da = 0.0F;
        }

        this.onGround = this.posY % 0.015625 == 0.0;
        if (this.onGround) {
            this.aaX = (this.aaX - 0.08F) * 0.98F;
        }
    }

    public MoonClass_adk(EntityLivingBase entity, float moveForward, float moveStrafing) {
        this.aaV = entity;
        if (entity instanceof EntityPlayerSP) {
            this.posX = entity.posX;
            this.posY = entity.getCollisionBoundingBox().minY;
            this.posZ = entity.posZ;
        } else {
            this.posX = entity.posX;
            this.posY = entity.posY;
            this.posZ = entity.posZ;
        }

        if (entity instanceof EntityPlayerSP) {
            this.aaW = entity.motionX;
            this.aaX = entity.motionY;
            this.aaY = entity.motionZ;
        } else {
            this.aaW = entity.posX - entity.lastTickPosX;
            this.aaX = entity.posY - entity.lastTickPosY;
            this.aaY = entity.posZ - entity.lastTickPosZ;
        }

        this.width = entity.width;
        this.height = entity.height;
        if (entity instanceof EntityPlayerSP) {
            this.yaw = ((EntityPlayerSP)entity).lastReportedYaw;
        } else {
            this.yaw = entity.rotationYaw;
        }

        this.aaQ = entity.getAlwaysRenderNameTagForRender();
        this.sneaking = entity.canRenderOnFire();
        this.cZ = moveForward;
        this.da = moveStrafing;
        this.onGround = entity.onGround;
        if (this.cZ < 0.0F) {
            this.aaQ = false;
        }

        this.aaZ = 0.6F;
    }

    public void Fd() {
        this.aaS.add(new Vec3(this.posX, this.posY, this.posZ));
        this.Fe();
    }

    private void Fe() {
        if (Math.abs(this.aaW) < 0.005F) {
            this.aaW = 0.0;
        }

        if (Math.abs(this.aaX) < 0.005F) {
            this.aaX = 0.0;
        }

        if (Math.abs(this.aaY) < 0.005F) {
            this.aaY = 0.0;
        }

        this.jumpMovementFactor = 0.02F;
        if (this.aaQ) {
            this.jumpMovementFactor += 0.006F;
        }

        float strafe = this.da;
        float forward = this.cZ;
        if (this.sneaking) {
            forward *= 0.2F;
            strafe *= 0.2F;
        }

        this.y(strafe, forward);
    }

    private void l(float strafe, float forward, float friction) {
        float distance = strafe * strafe + forward * forward;
        if (distance >= 1.0E-4F) {
            distance = MathHelper.sqrt_float(distance);
            if (distance < 1.0F) {
                distance = 1.0F;
            }

            distance = friction / distance;
            strafe *= distance;
            forward *= distance;
            float sinYaw = MathHelper.sin(this.yaw * (float) Math.PI / 180.0F);
            float cosYaw = MathHelper.cos(this.yaw * (float) Math.PI / 180.0F);
            this.aaW += strafe * cosYaw - forward * sinYaw;
            this.aaY += forward * cosYaw + strafe * sinYaw;
        }
    }

    private void y(float strafe, float forward) {
        if (this.Ff() && !this.Fi()) {
            this.l(strafe, forward, 0.02F);
            this.i(this.aaW, this.aaX, this.aaY);
            this.aaW *= 0.8F;
            this.aaY *= 0.8F;
            this.aaX = (this.aaX - 0.02F) * 0.8F;
        } else if (this.Fg() && !this.Fi()) {
            this.l(strafe, forward, 0.02F);
            this.i(this.aaW, this.aaX, this.aaY);
            this.aaW *= 0.5;
            this.aaY *= 0.5;
            this.aaX = (this.aaX - 0.02F) * 0.5;
        } else {
            float slipperiness = 0.91F;
            if (this.onGround) {
                slipperiness = aaR.theWorld
                        .getBlockState(
                            new BlockPos(MathHelper.func_154353_e(this.posX), MathHelper.func_154353_e(this.posY) - 1, MathHelper.func_154353_e(this.posZ))
                        )
                        .getBlock()
                        .slipperiness
                    * 0.91F;
            }

            float aiMoveSpeed = 0.1F;
            if (forward > 0.1 && this.aaQ) {
                aiMoveSpeed = 0.13F;
            }

            float moveSpeed = aiMoveSpeed;
            float acceleration = this.onGround ? moveSpeed * 0.16277136F / (slipperiness * slipperiness * slipperiness) : this.jumpMovementFactor;
            this.l(strafe, forward, acceleration);
            if (this.Fh()) {
                float ladderMaxSpeed = 0.15F;
                this.aaW = MathHelper.func_181160_c(this.aaW, -0.15F, 0.15F);
                this.aaY = MathHelper.func_181160_c(this.aaY, -0.15F, 0.15F);
                if (this.sneaking) {
                    this.aaX = 0.0;
                } else if (this.aaX < -0.15F) {
                    this.aaX = 0.15F;
                }
            }

            this.i(this.aaW, this.aaX, this.aaY);
            if (this.Fh() && this.aaP) {
                this.aaX = 0.2F;
            }

            this.aaX = (this.aaX - 0.08F) * 0.98F;
            this.aaW *= slipperiness;
            this.aaY *= slipperiness;
        }
    }

    private void i(double x, double y, double z) {
        AxisAlignedBB entityBox = this.Fj();
        double origX = x;
        double origY = y;
        double origZ = z;
        boolean isSneakingOnGround = this.onGround && this.sneaking;
        if (isSneakingOnGround) {
            double sneakStep = 0.05;

            while (x != 0.0 && this.c(entityBox.offset(x, -1.0, 0.0)).isEmpty()) {
                if (x < sneakStep && x >= -sneakStep) {
                    x = 0.0;
                } else if (x > 0.0) {
                    x -= sneakStep;
                } else {
                    x += sneakStep;
                }

                origX = x;
            }

            for (; z != 0.0 && this.c(entityBox.offset(0.0, -1.0, z)).isEmpty(); origZ = z) {
                if (z < sneakStep && z >= -sneakStep) {
                    z = 0.0;
                } else if (z > 0.0) {
                    z -= sneakStep;
                } else {
                    z += sneakStep;
                }
            }

            for (; x != 0.0 && z != 0.0 && this.c(entityBox.offset(x, -1.0, z)).isEmpty(); origZ = z) {
                if (x < sneakStep && x >= -sneakStep) {
                    x = 0.0;
                } else if (x > 0.0) {
                    x -= sneakStep;
                } else {
                    x += sneakStep;
                }

                origX = x;
                if (z < sneakStep && z >= -sneakStep) {
                    z = 0.0;
                } else if (z > 0.0) {
                    z -= sneakStep;
                } else {
                    z += sneakStep;
                }
            }
        }

        List collisionBoxes = this.c(entityBox.addCoord(x, y, z));
        AxisAlignedBB originalBox = entityBox;

        for (AxisAlignedBB yCollisionBox : (Iterable<AxisAlignedBB>)(Object)collisionBoxes) {
            y = yCollisionBox.calculateYOffset(entityBox, y);
        }

        entityBox = entityBox.offset(0.0, y, 0.0);
        boolean hitGround = this.onGround || origY != y && origY < 0.0;

        for (AxisAlignedBB xCollisionBox : (Iterable<AxisAlignedBB>)(Object)collisionBoxes) {
            x = xCollisionBox.calculateXOffset(entityBox, x);
        }

        entityBox = entityBox.offset(x, 0.0, 0.0);

        for (AxisAlignedBB zCollisionBox : (Iterable<AxisAlignedBB>)(Object)collisionBoxes) {
            z = zCollisionBox.calculateZOffset(entityBox, z);
        }

        entityBox = entityBox.offset(0.0, 0.0, z);
        if (this.aaZ > 0.0F && hitGround && (origX != x || origZ != z)) {
            double savedX = x;
            double savedY = y;
            double savedZ = z;
            AxisAlignedBB savedBox = entityBox;
            entityBox = originalBox;
            y = this.aaZ;
            List stepBoxes = this.c(entityBox.addCoord(origX, y, origZ));
            AxisAlignedBB stepBox1 = entityBox;
            AxisAlignedBB stepCheckBox = stepBox1.addCoord(origX, 0.0, origZ);
            double stepY1 = y;

            for (AxisAlignedBB stepYBox1 : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                stepY1 = stepYBox1.calculateYOffset(stepCheckBox, stepY1);
            }

            stepBox1 = stepBox1.offset(0.0, stepY1, 0.0);
            double stepX1 = origX;

            for (AxisAlignedBB stepXBox1 : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                stepX1 = stepXBox1.calculateXOffset(stepBox1, stepX1);
            }

            stepBox1 = stepBox1.offset(stepX1, 0.0, 0.0);
            double stepZ1 = origZ;

            for (AxisAlignedBB stepZBox1 : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                stepZ1 = stepZBox1.calculateZOffset(stepBox1, stepZ1);
            }

            stepBox1 = stepBox1.offset(0.0, 0.0, stepZ1);
            AxisAlignedBB stepBox2 = entityBox;
            double stepY2 = y;

            for (AxisAlignedBB stepYBox2 : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                stepY2 = stepYBox2.calculateYOffset(stepBox2, stepY2);
            }

            stepBox2 = stepBox2.offset(0.0, stepY2, 0.0);
            double stepX2 = origX;

            for (AxisAlignedBB stepXBox2 : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                stepX2 = stepXBox2.calculateXOffset(stepBox2, stepX2);
            }

            stepBox2 = stepBox2.offset(stepX2, 0.0, 0.0);
            double stepZ2 = origZ;

            for (AxisAlignedBB stepZBox2 : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
                stepZ2 = stepZBox2.calculateZOffset(stepBox2, stepZ2);
            }

            stepBox2 = stepBox2.offset(0.0, 0.0, stepZ2);
            double distSq1 = stepX1 * stepX1 + stepZ1 * stepZ1;
            double distSq2 = stepX2 * stepX2 + stepZ2 * stepZ2;
            if (distSq1 > distSq2) {
                x = stepX1;
                z = stepZ1;
                y = -stepY1;
                entityBox = stepBox1;
            } else {
                x = stepX2;
                z = stepZ2;
                y = -stepY2;
                entityBox = stepBox2;
            }

            for (AxisAlignedBB stepDownBox : (Iterable<AxisAlignedBB>)(Object)stepBoxes) {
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

        this.aaP = origX != x || origZ != z;
        this.aaO = origY != y;
        this.onGround = this.aaO && this.aaX < 0.0;
        if (origX != x) {
            this.aaW = 0.0;
        }

        if (origY != y) {
            this.aaX = 0.0;
        }

        if (origZ != z) {
            this.aaY = 0.0;
        }

        this.posX = (entityBox.minX + entityBox.maxX) / 2.0;
        this.posY = entityBox.minY;
        this.posZ = (entityBox.minZ + entityBox.maxZ) / 2.0;
    }

    private void jump() {
        float jumpVelocity = 0.42F;
        if (this.aaQ) {
            float yawRadians = this.yaw * MoonClass_acl.DEG_TO_RAD;
            float boostX = -MathHelper.sin(yawRadians) * 0.2F;
            float boostZ = MathHelper.cos(yawRadians) * 0.2F;
            this.aaW += boostX;
            this.aaY += boostZ;
        }

        this.aaX = 0.42F;
    }

    private List<AxisAlignedBB> c(AxisAlignedBB boundingBox) {
        return aaR.theWorld.getCollisionBoxes(boundingBox);
    }

    private boolean Ff() {
        AxisAlignedBB boundingBox = this.Fj();
        return aaR.theWorld.isMaterialInBB(boundingBox.expand(-0.1F, -0.4F, -0.1F), Material.water);
    }

    private boolean Fg() {
        AxisAlignedBB boundingBox = this.Fj();
        return aaR.theWorld.isMaterialInBB(boundingBox.expand(-0.1F, -0.4F, -0.1F), Material.lava);
    }

    private boolean Fh() {
        BlockPos pos = new BlockPos(MathHelper.func_154353_e(this.posX), MathHelper.func_154353_e(this.posY), MathHelper.func_154353_e(this.posZ));
        Block block = aaR.theWorld.getBlockState(pos).getBlock();
        return block == Blocks.ladder || block == Blocks.vine;
    }

    private boolean Fi() {
        return false;
    }

    public Vec3 bb(int ticks) {
        for (int i = 0; i < ticks; i++) {
            this.Fd();
        }

        return new Vec3(this.posX, this.posY, this.posZ);
    }

    public Vec3 bc(int tickIndex) {
        for (int i = this.aaS.size(); i <= tickIndex + 1; i++) {
            this.Fd();
        }

        return this.aaS.get(tickIndex);
    }

    public AxisAlignedBB Fj() {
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
