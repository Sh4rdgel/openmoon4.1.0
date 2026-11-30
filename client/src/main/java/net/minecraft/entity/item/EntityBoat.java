package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityBoat extends Entity {
    private boolean isBoatEmpty = true;
    private double speedMultiplier = 0.07;
    private int boatPosRotationIncrements;
    private double boatX;
    private double boatY;
    private double boatZ;
    private double boatYaw;
    private double boatPitch;
    private double velocityX;
    private double velocityY;
    private double velocityZ;

    public EntityBoat(World worldIn) {
        super(worldIn);
        this.preventEntitySpawning = true;
        this.setSize(1.5F, 0.6F);
    }

    @Override
    public boolean shouldSetPosAfterLoading() {
        return false;
    }

    @Override
    public void entityInit() {
        this.dataWatcher.addObject(17, 0);
        this.dataWatcher.addObject(18, 1);
        this.dataWatcher.addObject(19, 0.0F);
    }

    @Override
    public AxisAlignedBB getCollisionBox(Entity entityIn) {
        return entityIn.getCollisionBoundingBox();
    }

    @Override
    public AxisAlignedBB getEntityBoundingBox() {
        return this.getCollisionBoundingBox();
    }

    @Override
    public boolean doesEntityNotTriggerPressurePlate() {
        return true;
    }

    public EntityBoat(World worldIn, double p_i1705_2_, double p_i1705_4_, double p_i1705_6_) {
        this(worldIn);
        this.setPosition(p_i1705_2_, p_i1705_4_, p_i1705_6_);
        this.motionX = 0.0;
        this.motionY = 0.0;
        this.motionZ = 0.0;
        this.prevPosX = p_i1705_2_;
        this.prevPosY = p_i1705_4_;
        this.prevPosZ = p_i1705_6_;
    }

    @Override
    public double getMountedYOffset() {
        return -0.3;
    }

    @Override
    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (this.isEntityInvulnerable(source)) {
            return false;
        }

        if (!this.worldObj.isRemote && !this.isDead) {
            if (this.riddenByEntity != null && this.riddenByEntity == source.getEntity() && source instanceof EntityDamageSourceIndirect) {
                return false;
            }

            this.setForwardDirection(-this.getForwardDirection());
            this.setTimeSinceHit(10);
            this.setDamageTaken(this.getDamageTaken() + amount * 10.0F);
            this.setDead();
            boolean flag = source.getEntity() instanceof EntityPlayer && ((EntityPlayer)source.getEntity()).capabilities.isCreativeMode;
            if (flag || this.getDamageTaken() > 40.0F) {
                if (this.riddenByEntity != null) {
                    this.riddenByEntity.mountEntity(this);
                }

                if (!flag && this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                    this.dropItemWithOffset(Items.boat, 1, 0.0F);
                }

                this.onChunkLoad();
            }

            return true;
        } else {
            return true;
        }
    }

    @Override
    public void setInWeb() {
        this.setForwardDirection(-this.getForwardDirection());
        this.setTimeSinceHit(10);
        this.setDamageTaken(this.getDamageTaken() * 11.0F);
    }

    @Override
    public boolean canAttackWithItem() {
        return !this.isDead;
    }

    @Override
    public void setPositionAndRotation2(double x, double y, double z, float yaw, float pitch, int posRotationIncrements, boolean p_180426_10_) {
        if (p_180426_10_ && this.riddenByEntity != null) {
            this.prevPosX = this.posX = x;
            this.prevPosY = this.posY = y;
            this.prevPosZ = this.posZ = z;
            this.rotationYaw = yaw;
            this.rotationPitch = pitch;
            this.boatPosRotationIncrements = 0;
            this.setPosition(x, y, z);
            this.motionX = this.velocityX = 0.0;
            this.motionY = this.velocityY = 0.0;
            this.motionZ = this.velocityZ = 0.0;
        } else {
            if (this.isBoatEmpty) {
                this.boatPosRotationIncrements = posRotationIncrements + 5;
            } else {
                double d0 = x - this.posX;
                double d1 = y - this.posY;
                double d2 = z - this.posZ;
                double d3 = d0 * d0 + d1 * d1 + d2 * d2;
                if (d3 <= 1.0) {
                    return;
                }

                this.boatPosRotationIncrements = 3;
            }

            this.boatX = x;
            this.boatY = y;
            this.boatZ = z;
            this.boatYaw = yaw;
            this.boatPitch = pitch;
            this.motionX = this.velocityX;
            this.motionY = this.velocityY;
            this.motionZ = this.velocityZ;
        }
    }

    @Override
    public void addVelocity(double x, double y, double z) {
        this.velocityX = this.motionX = x;
        this.velocityY = this.motionY = y;
        this.velocityZ = this.motionZ = z;
    }

    @Override
    public void updateRiderPosition() {
        super.updateRiderPosition();
        if (this.getTimeSinceHit() > 0) {
            this.setTimeSinceHit(this.getTimeSinceHit() - 1);
        }

        if (this.getDamageTaken() > 0.0F) {
            this.setDamageTaken(this.getDamageTaken() - 1.0F);
        }

        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        byte submersionSteps = 5;
        double d0 = 0.0;

        for (int stepIdx = 0; stepIdx < submersionSteps; stepIdx++) {
            double d1 = this.getCollisionBoundingBox().minY
                + (this.getCollisionBoundingBox().maxY - this.getCollisionBoundingBox().minY) * stepIdx / submersionSteps
                - 0.125;
            double stepTopY = this.getCollisionBoundingBox().minY
                + (this.getCollisionBoundingBox().maxY - this.getCollisionBoundingBox().minY) * (stepIdx + 1) / submersionSteps
                - 0.125;
            AxisAlignedBB subBox = new AxisAlignedBB(
                this.getCollisionBoundingBox().minX,
                d1,
                this.getCollisionBoundingBox().minZ,
                this.getCollisionBoundingBox().maxX,
                stepTopY,
                this.getCollisionBoundingBox().maxZ
            );
            if (this.worldObj.isAABBInMaterial(subBox, Material.water)) {
                d0 += 1.0 / submersionSteps;
            }
        }

        double horizSpeed = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
        if (horizSpeed > 0.2975) {
            double cosYaw = Math.cos(this.rotationYaw * Math.PI / 180.0);
            double sinYaw = Math.sin(this.rotationYaw * Math.PI / 180.0);

            for (int splashIdx = 0; splashIdx < 1.0 + horizSpeed * 60.0; splashIdx++) {
                double randOffset = this.rand.nextFloat() * 2.0F - 1.0F;
                double sideOffset = (this.rand.nextInt(2) * 2 - 1) * 0.7;
                if (this.rand.nextBoolean()) {
                    double splashX1 = this.posX - cosYaw * randOffset * 0.8 + sinYaw * sideOffset;
                    double splashZ1 = this.posZ - sinYaw * randOffset * 0.8 - cosYaw * sideOffset;
                    this.worldObj.spawnParticle(EnumParticleTypes.WATER_SPLASH, splashX1, this.posY - 0.125, splashZ1, this.motionX, this.motionY, this.motionZ);
                } else {
                    double splashX2 = this.posX + cosYaw + sinYaw * randOffset * 0.7;
                    double splashZ2 = this.posZ + sinYaw - cosYaw * randOffset * 0.7;
                    this.worldObj.spawnParticle(EnumParticleTypes.WATER_SPLASH, splashX2, this.posY - 0.125, splashZ2, this.motionX, this.motionY, this.motionZ);
                }
            }
        }

        if (this.worldObj.isRemote && this.isBoatEmpty) {
            if (this.boatPosRotationIncrements > 0) {
                double interpX = this.posX + (this.boatX - this.posX) / this.boatPosRotationIncrements;
                double interpY = this.posY + (this.boatY - this.posY) / this.boatPosRotationIncrements;
                double interpZ = this.posZ + (this.boatZ - this.posZ) / this.boatPosRotationIncrements;
                double deltaYaw = MathHelper.wrapAngleTo180_double(this.boatYaw - this.rotationYaw);
                this.rotationYaw = (float)(this.rotationYaw + deltaYaw / this.boatPosRotationIncrements);
                this.rotationPitch = (float)(this.rotationPitch + (this.boatPitch - this.rotationPitch) / this.boatPosRotationIncrements);
                this.boatPosRotationIncrements--;
                this.setPosition(interpX, interpY, interpZ);
                this.setRotation(this.rotationYaw, this.rotationPitch);
            } else {
                double nextX = this.posX + this.motionX;
                double nextY = this.posY + this.motionY;
                double nextZ = this.posZ + this.motionZ;
                this.setPosition(nextX, nextY, nextZ);
                if (this.onGround) {
                    this.motionX *= 0.5;
                    this.motionY *= 0.5;
                    this.motionZ *= 0.5;
                }

                this.motionX *= 0.99F;
                this.motionY *= 0.95F;
                this.motionZ *= 0.99F;
            }
        } else {
            if (d0 < 1.0) {
                double buoyancy = d0 * 2.0 - 1.0;
                this.motionY += 0.04F * buoyancy;
            } else {
                if (this.motionY < 0.0) {
                    this.motionY /= 2.0;
                }

                this.motionY += 0.007F;
            }

            if (this.riddenByEntity instanceof EntityLivingBase rider) {
                float steerYaw = this.riddenByEntity.rotationYaw + -rider.moveStrafing * 90.0F;
                this.motionX = this.motionX + -Math.sin(steerYaw * (float) Math.PI / 180.0F) * this.speedMultiplier * rider.moveForward * 0.05F;
                this.motionZ = this.motionZ + Math.cos(steerYaw * (float) Math.PI / 180.0F) * this.speedMultiplier * rider.moveForward * 0.05F;
            }

            double newSpeed = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ);
            if (newSpeed > 0.35) {
                double speedScale = 0.35 / newSpeed;
                this.motionX *= speedScale;
                this.motionZ *= speedScale;
                newSpeed = 0.35;
            }

            if (newSpeed > horizSpeed && this.speedMultiplier < 0.35) {
                this.speedMultiplier = this.speedMultiplier + (0.35 - this.speedMultiplier) / 35.0;
                if (this.speedMultiplier > 0.35) {
                    this.speedMultiplier = 0.35;
                }
            } else {
                this.speedMultiplier = this.speedMultiplier - (this.speedMultiplier - 0.07) / 35.0;
                if (this.speedMultiplier < 0.07) {
                    this.speedMultiplier = 0.07;
                }
            }

            for (int checkIdx = 0; checkIdx < 4; checkIdx++) {
                int checkX = MathHelper.func_154353_e(this.posX + (checkIdx % 2 - 0.5) * 0.8);
                int checkZ = MathHelper.func_154353_e(this.posZ + (checkIdx / 2 - 0.5) * 0.8);

                for (int yIdx = 0; yIdx < 2; yIdx++) {
                    int checkY = MathHelper.func_154353_e(this.posY) + yIdx;
                    BlockPos checkPos = new BlockPos(checkX, checkY, checkZ);
                    Block checkBlock = this.worldObj.getBlockState(checkPos).getBlock();
                    if (checkBlock == Blocks.snow_layer) {
                        this.worldObj.setBlockToAir(checkPos);
                        this.isCollidedHorizontally = false;
                    } else if (checkBlock == Blocks.waterlily) {
                        this.worldObj.destroyBlock(checkPos, true);
                        this.isCollidedHorizontally = false;
                    }
                }
            }

            if (this.onGround) {
                this.motionX *= 0.5;
                this.motionY *= 0.5;
                this.motionZ *= 0.5;
            }

            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            if (this.isCollidedHorizontally && horizSpeed > 0.2975) {
                if (!this.worldObj.isRemote && !this.isDead) {
                    this.onChunkLoad();
                    if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                        for (int plankDropIdx = 0; plankDropIdx < 3; plankDropIdx++) {
                            this.dropItemWithOffset(Item.getItemFromBlock(Blocks.planks), 1, 0.0F);
                        }

                        for (int stickDropIdx = 0; stickDropIdx < 2; stickDropIdx++) {
                            this.dropItemWithOffset(Items.stick, 1, 0.0F);
                        }
                    }
                }
            } else {
                this.motionX *= 0.99F;
                this.motionY *= 0.95F;
                this.motionZ *= 0.99F;
            }

            this.rotationPitch = 0.0F;
            double targetYaw = this.rotationYaw;
            double deltaPosX = this.prevPosX - this.posX;
            double deltaPosZ = this.prevPosZ - this.posZ;
            if (deltaPosX * deltaPosX + deltaPosZ * deltaPosZ > 0.001) {
                targetYaw = (float)(MathHelper.atan2(deltaPosZ, deltaPosX) * 180.0 / Math.PI);
            }

            double yawDiff = MathHelper.wrapAngleTo180_double(targetYaw - this.rotationYaw);
            if (yawDiff > 20.0) {
                yawDiff = 20.0;
            }

            if (yawDiff < -20.0) {
                yawDiff = -20.0;
            }

            this.rotationYaw = (float)(this.rotationYaw + yawDiff);
            this.setRotation(this.rotationYaw, this.rotationPitch);
            if (!this.worldObj.isRemote) {
                List nearbyEntities = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getCollisionBoundingBox().expand(0.2F, 0.0, 0.2F));
                if (nearbyEntities != null && !nearbyEntities.isEmpty()) {
                    for (Entity nearbyEntity : (Iterable<Entity>)(Object)nearbyEntities) {
                        if (nearbyEntity != this.riddenByEntity && nearbyEntity.doesEntityNotTriggerPressurePlate() && nearbyEntity instanceof EntityBoat) {
                            nearbyEntity.applyEntityCollision(this);
                        }
                    }
                }

                if (this.riddenByEntity != null && this.riddenByEntity.isDead) {
                    this.riddenByEntity = null;
                }
            }
        }
    }

    @Override
    public void spawnRunningParticles() {
        if (this.riddenByEntity != null) {
            double d0 = Math.cos(this.rotationYaw * Math.PI / 180.0) * 0.4;
            double d1 = Math.sin(this.rotationYaw * Math.PI / 180.0) * 0.4;
            this.riddenByEntity.setPosition(this.posX + d0, this.posY + this.getMountedYOffset() + this.riddenByEntity.getYOffset(), this.posZ + d1);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound tagCompound) {
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound tagCompund) {
    }

    @Override
    public boolean interactFirst(EntityPlayer playerIn) {
        if ((this.riddenByEntity == null || !(this.riddenByEntity instanceof EntityPlayer) || this.riddenByEntity == playerIn) && !this.worldObj.isRemote) {
            playerIn.mountEntity(this);
        }

        return true;
    }

    @Override
    public void updateFallState(double y, boolean onGroundIn, Block blockIn, BlockPos pos) {
        if (onGroundIn) {
            if (this.fallDistance > 3.0F) {
                this.fall(this.fallDistance, 1.0F);
                if (!this.worldObj.isRemote && !this.isDead) {
                    this.onChunkLoad();
                    if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                        for (int i = 0; i < 3; i++) {
                            this.dropItemWithOffset(Item.getItemFromBlock(Blocks.planks), 1, 0.0F);
                        }

                        for (int j = 0; j < 2; j++) {
                            this.dropItemWithOffset(Items.stick, 1, 0.0F);
                        }
                    }
                }

                this.fallDistance = 0.0F;
            }
        } else if (this.worldObj.getBlockState(new BlockPos(this).down()).getBlock().getMaterial() != Material.water && y < 0.0) {
            this.fallDistance = (float)(this.fallDistance - y);
        }
    }

    public void setDamageTaken(float p_70266_1_) {
        this.dataWatcher.updateObject(19, p_70266_1_);
    }

    public float getDamageTaken() {
        return this.dataWatcher.getWatchableObjectFloat(19);
    }

    public void setTimeSinceHit(int p_70265_1_) {
        this.dataWatcher.updateObject(17, p_70265_1_);
    }

    public int getTimeSinceHit() {
        return this.dataWatcher.getWatchableObjectInt(17);
    }

    public void setForwardDirection(int p_70269_1_) {
        this.dataWatcher.updateObject(18, p_70269_1_);
    }

    public int getForwardDirection() {
        return this.dataWatcher.getWatchableObjectInt(18);
    }

    public void setIsBoatEmpty(boolean p_70270_1_) {
        this.isBoatEmpty = p_70270_1_;
    }
}
