package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntitySelectors;

public class EntityAINearestAttackableTarget<T extends EntityLivingBase> extends EntityAITarget {
    protected final Class<T> targetClass;
    private final int targetChance;
    protected final EntityAINearestAttackableTarget.Sorter theNearestAttackableTargetSorter;
    protected Predicate<? super T> targetEntitySelector;
    protected EntityLivingBase targetEntity;

    public EntityAINearestAttackableTarget(EntityCreature creature, Class<T> classTarget, boolean checkSight) {
        this(creature, classTarget, checkSight, false);
    }

    public EntityAINearestAttackableTarget(EntityCreature creature, Class<T> classTarget, boolean checkSight, boolean onlyNearby) {
        this(creature, classTarget, 10, checkSight, onlyNearby, null);
    }

    public EntityAINearestAttackableTarget(EntityCreature creature, Class<T> classTarget, int chance, boolean checkSight, boolean onlyNearby, Predicate<? super T> targetSelector) {
        super(creature, checkSight, onlyNearby);
        this.targetClass = classTarget;
        this.targetChance = chance;
        this.theNearestAttackableTargetSorter = new EntityAINearestAttackableTarget.Sorter(creature);
        this.setMutexBits(1);
        this.targetEntitySelector = entity -> {
            if (targetSelector != null && !targetSelector.apply((T)entity)) {
                return false;
            }

            if (entity instanceof EntityPlayer) {
                double targetDistance = this.getTargetDistance();
                if (entity.canRenderOnFire()) {
                    targetDistance *= 0.8F;
                }

                if (entity.isSneaking()) {
                    float armorVisibility = ((EntityPlayer)entity).getArmorVisibility();
                    if (armorVisibility < 0.1F) {
                        armorVisibility = 0.1F;
                    }

                    targetDistance *= 0.7F * armorVisibility;
                }

                if (entity.getDistanceToEntity(this.taskOwner) > targetDistance) {
                    return false;
                }
            }

            return this.isSuitableTarget(entity, false);
        };
    }

    @Override
    public boolean shouldExecute() {
        if (this.targetChance > 0 && this.taskOwner.getRNG().nextInt(this.targetChance) != 0) {
            return false;
        }

        double d0 = this.getTargetDistance();
        List list = this.taskOwner
            .worldObj
            .getEntitiesWithinAABB(
                this.targetClass,
                this.taskOwner.getCollisionBoundingBox().expand(d0, 4.0, d0),
                Predicates.and(this.targetEntitySelector, EntitySelectors.NOT_SPECTATING)
            );
        list.sort(this.theNearestAttackableTargetSorter);
        if (list.isEmpty()) {
            return false;
        }

        this.targetEntity = (EntityLivingBase)list.get(0);
        return true;
    }

    @Override
    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.targetEntity);
        super.startExecuting();
    }

    public static class Sorter implements Comparator<Entity> {
        private final Entity theEntity;

        public Sorter(Entity theEntityIn) {
            this.theEntity = theEntityIn;
        }

        public int compare(Entity p_compare_1_, Entity p_compare_2_) {
            double d0 = this.theEntity.getDistanceSqToEntity(p_compare_1_);
            double d1 = this.theEntity.getDistanceSqToEntity(p_compare_2_);
            return Double.compare(d0, d1);
        }
    }
}
