package com.moon.client.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.IExpressionBool;

public enum IsAliveEnum_crx implements IExpressionBool {
    IS_ALIVE("is_alive"),
    IS_BURNING("is_burning"),
    IS_CHILD("is_child"),
    IS_GLOWING("is_glowing"),
    IS_HURT("is_hurt"),
    IS_IN_LAVA("is_in_lava"),
    IS_IN_WATER("is_in_water"),
    IS_INVISIBLE("is_invisible"),
    IS_ON_GROUND("is_on_ground"),
    IS_RIDDEN("is_ridden"),
    IS_RIDING("is_riding"),
    IS_SNEAKING("is_sneaking"),
    IS_SPRINTING("is_sprinting"),
    IS_WET("is_wet");

    private final String name;
    private final RenderManager renderManager;
    private static final IsAliveEnum_crx[] VALUES = values();

    IsAliveEnum_crx(String expressionName) {
        this.name = expressionName;
        this.renderManager = Minecraft.getMinecraft().getRenderManager();
    }

    public String getName() {
        return this.name;
    }

    @Override
    public ExpressionType getExpressionType() {
        return ExpressionType.BOOL;
    }

    @Override
    public boolean eval() {
        Render render = this.renderManager.renderRender;
        if (render != null && render instanceof RendererLivingEntity rendererLiving) {
            EntityLivingBase entity = rendererLiving.renderEntity;
            if (entity == null) {
                return false;
            }

            switch (this) {
                case IS_ALIVE:
                    return entity.isEntityAlive();
                case IS_BURNING:
                    return entity.isBurning();
                case IS_CHILD:
                    return entity.isChild();
                case IS_GLOWING:
                default:
                    break;
                case IS_HURT:
                    return entity.hurtTime > 0;
                case IS_IN_LAVA:
                    return entity.isInLava();
                case IS_IN_WATER:
                    return entity.canTriggerWalking();
                case IS_INVISIBLE:
                    return entity.isSneaking();
                case IS_ON_GROUND:
                    return entity.onGround;
                case IS_RIDDEN:
                    return entity.riddenByEntity != null;
                case IS_RIDING:
                    return entity.isRiding();
                case IS_SNEAKING:
                    return entity.canRenderOnFire();
                case IS_SPRINTING:
                    return entity.getAlwaysRenderNameTagForRender();
                case IS_WET:
                    return entity.isWet();
            }
        }

        return false;
    }

    public static IsAliveEnum_crx parse(String str) {
        if (str != null) {
            for (IsAliveEnum_crx entry : VALUES) {
                if (entry.getName().equals(str)) {
                    return entry;
                }
            }
        }

        return null;
    }
}
