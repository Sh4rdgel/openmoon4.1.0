package net.minecraft.entity.ai;

import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class EntityAITradePlayer extends EntityAIBase {
    private final EntityVillager villager;

    public EntityAITradePlayer(EntityVillager villagerIn) {
        this.villager = villagerIn;
        this.setMutexBits(5);
    }

    @Override
    public boolean shouldExecute() {
        if (!this.villager.isEntityAlive()) {
            return false;
        }

        if (this.villager.canTriggerWalking()) {
            return false;
        }

        if (!this.villager.onGround) {
            return false;
        }

        if (this.villager.velocityChanged) {
            return false;
        }

        EntityPlayer entityplayer = this.villager.getCustomer();
        return entityplayer != null && !(this.villager.getDistanceSqToEntity(entityplayer) > 16.0) && entityplayer.openContainer instanceof Container;
    }

    @Override
    public void startExecuting() {
        this.villager.getNavigator().removeSunnyPath();
    }

    @Override
    public void resetTask() {
        this.villager.setCustomer(null);
    }
}
