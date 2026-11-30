package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Team;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAIFindEntityNearestPlayer extends EntityAIBase {
    private static final Logger LOGGER = LogManager.getLogger();
    private final EntityLiving entityLiving;
    private final Predicate<Entity> predicate;
    private final EntityAINearestAttackableTarget.Sorter sorter;
    private EntityLivingBase entityTarget;

    public EntityAIFindEntityNearestPlayer(EntityLiving entityLivingIn) {
        this.entityLiving = entityLivingIn;
        if (entityLivingIn instanceof EntityCreature) {
            LOGGER.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
        }

        this.predicate = targetEntity -> {
            if (!(targetEntity instanceof EntityPlayer)) {
                return false;
            }

            if (((EntityPlayer)targetEntity).capabilities.disableDamage) {
                return false;
            }

            double maxRange = this.maxTargetRange();
            if (targetEntity.canRenderOnFire()) {
                maxRange *= 0.8F;
            }

            if (targetEntity.isSneaking()) {
                float armorVisibility = ((EntityPlayer)targetEntity).getArmorVisibility();
                if (armorVisibility < 0.1F) {
                    armorVisibility = 0.1F;
                }

                maxRange *= 0.7F * armorVisibility;
            }

            return !(targetEntity.getDistanceToEntity(this.entityLiving) > maxRange)
                && EntityAITarget.isSuitableTarget(this.entityLiving, (EntityLivingBase)targetEntity, false, true);
        };
        this.sorter = new EntityAINearestAttackableTarget.Sorter(entityLivingIn);
    }

    @Override
    public boolean shouldExecute() {
        double d0 = this.maxTargetRange();
        List list = this.entityLiving
            .worldObj
            .getEntitiesWithinAABB(EntityPlayer.class, this.entityLiving.getCollisionBoundingBox().expand(d0, 4.0, d0), this.predicate);
        list.sort(this.sorter);
        if (list.isEmpty()) {
            return false;
        }

        this.entityTarget = (EntityLivingBase)list.get(0);
        return true;
    }

    @Override
    public boolean continueExecuting() {
        EntityLivingBase entitylivingbase = this.entityLiving.getAttackTarget();
        if (entitylivingbase == null) {
            return false;
        }

        if (!entitylivingbase.isEntityAlive()) {
            return false;
        }

        if (entitylivingbase instanceof EntityPlayer && ((EntityPlayer)entitylivingbase).capabilities.disableDamage) {
            return false;
        }

        Team team = this.entityLiving.getTeam();
        Team team1 = entitylivingbase.getTeam();
        if (team != null && team1 == team) {
            return false;
        }

        double d0 = this.maxTargetRange();
        return !(this.entityLiving.getDistanceSqToEntity(entitylivingbase) > d0 * d0)
            && (!(entitylivingbase instanceof EntityPlayerMP) || !((EntityPlayerMP)entitylivingbase).theItemInWorldManager.isCreative());
    }

    @Override
    public void startExecuting() {
        this.entityLiving.setAttackTarget(this.entityTarget);
        super.startExecuting();
    }

    @Override
    public void resetTask() {
        this.entityLiving.setAttackTarget(null);
        super.startExecuting();
    }

    protected double maxTargetRange() {
        IAttributeInstance iattributeinstance = this.entityLiving.getEntityAttribute(SharedMonsterAttributes.followRange);
        return iattributeinstance == null ? 16.0 : iattributeinstance.getAttributeValue();
    }
}
