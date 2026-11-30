package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public final class EntitySelectors {
    public static final Predicate<Entity> selectAnything = Entity::isEntityAlive;
    public static final Predicate<Entity> IS_STANDALONE = entity -> entity.isEntityAlive() && entity.riddenByEntity == null && entity.ridingEntity == null;
    public static final Predicate<Entity> selectInventories = entity -> entity instanceof IInventory && entity.isEntityAlive();
    public static final Predicate<Entity> NOT_SPECTATING = entity -> !(entity instanceof EntityPlayer) || !((EntityPlayer)entity).isSpectator();

    public static class ArmoredMob implements Predicate<Entity> {
        private final ItemStack armor;

        public ArmoredMob(ItemStack armor) {
            this.armor = armor;
        }

        public boolean apply(Entity p_apply_1_) {
            if (!p_apply_1_.isEntityAlive()) {
                return false;
            } else {
                return !(p_apply_1_ instanceof EntityLivingBase entitylivingbase)
                    ? false
                    : entitylivingbase.getEquipmentInSlot(EntityLiving.getArmorPosition(this.armor)) == null
                        && (entitylivingbase instanceof EntityLiving ? ((EntityLiving)entitylivingbase).canDespawn() : entitylivingbase instanceof EntityArmorStand || entitylivingbase instanceof EntityPlayer);
            }
        }
    }
}
