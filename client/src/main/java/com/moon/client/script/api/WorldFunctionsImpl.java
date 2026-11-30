package com.moon.client.script.api;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.combat.AntiBotModule;
import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.functions.WorldFunctions;
import com.moon.scripting.api.types.Block;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.Vec3d;
import java.util.List;
import java.util.Map;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;

public class WorldFunctionsImpl implements WorldFunctions {
    private static final Minecraft Ov = Minecraft.getMinecraft();
    private AntiBotModule gK;

    @Override
    public void remove(int entityId) {
        if (Ov.theWorld != null) {
            Ov.theWorld.removeEntityFromWorld(entityId);
        }
    }

    @Override
    public Block get_block_at(double x, double y, double z) {
        if (Ov.theWorld != null && Ov.thePlayer != null) {
            BlockPos pos = new BlockPos(x, y, z);
            IBlockState blockState = Ov.theWorld.getBlockState(pos);
            if (blockState == null) {
                return null;
            }

            net.minecraft.block.Block block = blockState.getBlock();
            return block == null
                ? null
                : new Block(
                    block.getUnlocalizedName(),
                    block.getLocalizedName(),
                    block.isFullCube(),
                    block.isOpaqueCube(),
                    block.getBlockHardness(Ov.theWorld, pos),
                    block.getPlayerRelativeBlockHardness(Ov.thePlayer, Ov.theWorld, pos),
                    block.slipperiness
                );
        } else {
            return null;
        }
    }

    @Override
    public Block get_block_at_vec(Vec3d position) {
        if (Ov.theWorld != null && Ov.thePlayer != null) {
            BlockPos blockPos = new BlockPos(position.x, position.y, position.z);
            IBlockState blockState = Ov.theWorld.getBlockState(blockPos);
            if (blockState == null) {
                return null;
            }

            net.minecraft.block.Block block = blockState.getBlock();
            return block == null
                ? null
                : new Block(
                    block.getUnlocalizedName(),
                    block.getLocalizedName(),
                    block.isFullCube(),
                    block.isOpaqueCube(),
                    block.getBlockHardness(Ov.theWorld, blockPos),
                    block.getPlayerRelativeBlockHardness(Ov.thePlayer, Ov.theWorld, blockPos),
                    block.slipperiness
                );
        } else {
            return null;
        }
    }

    @Override
    public int[] get_entities() {
        if (Ov.theWorld == null) {
            return new int[0];
        }

        List loadedEntities = Ov.theWorld.loadedEntityList;
        int[] entityIds = new int[loadedEntities.size()];

        for (int i = 0; i < loadedEntities.size(); i++) {
            Entity entity = (Entity)loadedEntities.get(i);
            entityIds[i] = entity.getMaxFallHeight();
        }

        return entityIds;
    }

    @Override
    public int[] get_players() {
        if (Ov.theWorld == null) {
            return new int[0];
        }

        List playerEntities = Ov.theWorld.playerEntities;
        int[] playerIds = new int[playerEntities.size()];

        for (int i = 0; i < playerEntities.size(); i++) {
            Entity entity = (Entity)playerEntities.get(i);
            playerIds[i] = entity.getMaxFallHeight();
        }

        return playerIds;
    }

    @Override
    public String get_name(int entityId) {
        if (Ov.theWorld == null) {
            return null;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? null : entity.getName();
    }

    @Override
    public String get_display_name(int entityId) {
        if (Ov.theWorld == null) {
            return null;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? null : entity.getDisplayName().getUnformattedText();
    }

    @Override
    public int get_hurt_time(int entityId) {
        if (Ov.theWorld == null) {
            return 0;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityLivingBase entity ? entity.hurtTime : 0;
        }
    }

    @Override
    public int get_hurt_resistant_time(int entityId) {
        if (Ov.theWorld == null) {
            return 0;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityLivingBase entity ? entity.hurtResistantTime : 0;
        }
    }

    @Override
    public double get_health(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityLivingBase entity ? entity.getHealth() : 0.0;
        }
    }

    @Override
    public double get_max_health(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityLivingBase entity ? entity.getMaxHealth() : 0.0;
        }
    }

    @Override
    public boolean is_sprinting(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? false : entity.getAlwaysRenderNameTagForRender();
    }

    @Override
    public boolean is_sneaking(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? false : entity.canRenderOnFire();
    }

    @Override
    public boolean is_invisible(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? false : entity.isSneaking();
    }

    @Override
    public boolean is_burning(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? false : entity.isBurning();
    }

    @Override
    public boolean is_riding(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? false : entity.isSneaking();
    }

    @Override
    public Facing get_facing(int entityId) {
        if (Ov.theWorld == null) {
            return null;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? Facing.UP : Facing.values()[entity.getHorizontalFacing().ordinal()];
    }

    @Override
    public float get_yaw(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0F;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0F : entity.rotationYaw;
    }

    @Override
    public float get_pitch(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0F;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0F : entity.rotationPitch;
    }

    @Override
    public int get_ticks_existed(int entityId) {
        if (Ov.theWorld == null) {
            return 0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0 : entity.ticksExisted;
    }

    @Override
    public boolean is_player(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity instanceof EntityPlayer;
    }

    @Override
    public boolean is_bot(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        if (entity == null) {
            return false;
        }

        if (this.gK == null) {
            this.gK = MoonClass_ah.aJ().ak().f(AntiBotModule.class);
        }

        return this.gK.r(entityId);
    }

    @Override
    public boolean is_target(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityPlayer player ? MoonClass_ah.aJ().aT().i(player) : false;
        }
    }

    @Override
    public boolean is_friend(int entityId) {
        if (Ov.theWorld == null) {
            return false;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityPlayer player ? MoonClass_ah.aJ().aS().c(player) : false;
        }
    }

    @Override
    public String held_item(int entityId) {
        if (Ov.theWorld == null) {
            return "";
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityPlayer player ? player.getHeldItem().getUnlocalizedName() : "";
        }
    }

    @Override
    public float get_width(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0F;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0F : entity.width;
    }

    @Override
    public float get_height(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0F;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0F : entity.height;
    }

    @Override
    public double get_position_x(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0 : entity.posX;
    }

    @Override
    public double get_position_y(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0 : entity.posY;
    }

    @Override
    public double get_position_z(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0 : entity.posZ;
    }

    @Override
    public Vec3d get_position(int entityId) {
        if (Ov.theWorld == null) {
            return null;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? null : new Vec3d(entity.posX, entity.posY, entity.posZ);
    }

    @Override
    public double get_prev_position_x(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0 : entity.prevPosX;
    }

    @Override
    public double get_prev_position_y(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0 : entity.prevPosY;
    }

    @Override
    public double get_prev_position_z(int entityId) {
        if (Ov.theWorld == null) {
            return 0.0;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? 0.0 : entity.prevPosZ;
    }

    @Override
    public Vec3d get_prev_position(int entityId) {
        if (Ov.theWorld == null) {
            return null;
        }

        Entity entity = Ov.theWorld.getEntityByID(entityId);
        return entity == null ? null : new Vec3d(entity.prevPosX, entity.prevPosY, entity.prevPosZ);
    }

    @Override
    public Potion[] get_active_effects(int entityId) {
        if (Ov.theWorld == null) {
            return new Potion[0];
        } else if (!(Ov.theWorld.getEntityByID(entityId) instanceof EntityLiving livingEntity)) {
            return null;
        } else {
            Map activePotions = livingEntity.getActivePotionsMap();
            Potion[] effects = new Potion[activePotions.size()];
            int index = 0;

            for (Integer potionId : (Iterable<Integer>)(Object)activePotions.keySet()) {
                effects[index] = this.get_effect(entityId, potionId);
                index++;
            }

            return effects;
        }
    }

    @Override
    public boolean has_effect(int entityId, int potionId) {
        if (Ov.theWorld == null) {
            return false;
        } else {
            return Ov.theWorld.getEntityByID(entityId) instanceof EntityLiving livingEntity ? livingEntity.getActivePotionsMap().get(entityId) != null : false;
        }
    }

    @Override
    public Potion get_effect(int entityId, int potionId) {
        if (Ov.theWorld == null) {
            return null;
        }

        if (Ov.theWorld.getEntityByID(entityId) instanceof EntityLiving livingEntity) {
            PotionEffect effect = livingEntity.getActivePotionsMap().get(entityId);
            if (effect == null) {
                return null;
            }

            net.minecraft.potion.Potion mcPotion = net.minecraft.potion.Potion.potionTypes[effect.getAmplifier()];
            Potion potion = new Potion();
            potion.id = effect.getAmplifier();
            potion.amplifier = effect.deincrementDuration();
            potion.duration = effect.getDuration();
            potion.color = mcPotion.getLiquidColor();
            potion.name = mcPotion.getName();
            potion.bad_effect = mcPotion.isInstant();
            return potion;
        } else {
            return null;
        }
    }

    @Override
    public String get_biome() {
        return Ov.theWorld == null ? null : Ov.theWorld.getBiomeGenForCoords(Ov.thePlayer.playerLocation).biomeName;
    }
}
