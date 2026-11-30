package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class EntityPotion extends EntityThrowable {
    private ItemStack potionDamage;

    public EntityPotion(World worldIn) {
        super(worldIn);
    }

    public EntityPotion(World worldIn, EntityLivingBase throwerIn, int meta) {
        this(worldIn, throwerIn, new ItemStack(Items.potionitem, 1, meta));
    }

    public EntityPotion(World worldIn, EntityLivingBase throwerIn, ItemStack potionDamageIn) {
        super(worldIn, throwerIn);
        this.potionDamage = potionDamageIn;
    }

    public EntityPotion(World worldIn, double x, double y, double z, int p_i1791_8_) {
        this(worldIn, x, y, z, new ItemStack(Items.potionitem, 1, p_i1791_8_));
    }

    public EntityPotion(World worldIn, double x, double y, double z, ItemStack potionDamageIn) {
        super(worldIn, x, y, z);
        this.potionDamage = potionDamageIn;
    }

    @Override
    public float getGravityVelocity() {
        return 0.05F;
    }

    @Override
    public float getVelocity() {
        return 0.5F;
    }

    @Override
    public float getInaccuracy() {
        return -20.0F;
    }

    public void setPotionDamage(int potionId) {
        if (this.potionDamage == null) {
            this.potionDamage = new ItemStack(Items.potionitem, 1, 0);
        }

        this.potionDamage.setItemDamage(potionId);
    }

    public int getPotionDamage() {
        if (this.potionDamage == null) {
            this.potionDamage = new ItemStack(Items.potionitem, 1, 0);
        }

        return this.potionDamage.getMetadata();
    }

    @Override
    public void onImpact(MovingObjectPosition p_70184_1_) {
        if (!this.worldObj.isRemote) {
            List list = Items.potionitem.getEffects(this.potionDamage);
            if (list != null && !list.isEmpty()) {
                AxisAlignedBB axisalignedbb = this.getCollisionBoundingBox().expand(4.0, 2.0, 4.0);
                List list1 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, axisalignedbb);
                if (!list1.isEmpty()) {
                    for (EntityLivingBase entitylivingbase : (Iterable<EntityLivingBase>)(Object)list1) {
                        double d0 = this.getDistanceSqToEntity(entitylivingbase);
                        if (d0 < 16.0) {
                            double d1 = 1.0 - Math.sqrt(d0) / 4.0;
                            if (entitylivingbase == p_70184_1_.entityHit) {
                                d1 = 1.0;
                            }

                            for (PotionEffect potioneffect : (Iterable<PotionEffect>)(Object)list) {
                                int i = potioneffect.getAmplifier();
                                if (Potion.potionTypes[i].isUsable()) {
                                    Potion.potionTypes[i].affectEntity(this, this.getThrower(), entitylivingbase, potioneffect.deincrementDuration(), d1);
                                } else {
                                    int j = (int)(d1 * potioneffect.getDuration() + 0.5);
                                    if (j > 20) {
                                        entitylivingbase.addPotionEffect(new PotionEffect(i, j, potioneffect.deincrementDuration()));
                                    }
                                }
                            }
                        }
                    }
                }
            }

            this.worldObj.playAuxSFX(2002, new BlockPos(this), this.getPotionDamage());
            this.onChunkLoad();
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.hasKey("Potion", 10)) {
            this.potionDamage = ItemStack.loadItemStackFromNBT(tagCompund.getCompoundTag("Potion"));
        } else {
            this.setPotionDamage(tagCompund.getInteger("potionValue"));
        }

        if (this.potionDamage == null) {
            this.onChunkLoad();
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        if (this.potionDamage != null) {
            tagCompound.setTag("Potion", this.potionDamage.writeToNBT(new NBTTagCompound()));
        }
    }
}
