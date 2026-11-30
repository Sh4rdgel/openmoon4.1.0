package com.moon.client.script;

import com.moon.client.script.api.WorldFunctionsImpl;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.Vec3d;
import java.util.Arrays;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;

public class MoonClass_wb_wc extends MoonClass_wb {
    private final WorldFunctionsImpl NC = new WorldFunctionsImpl();

    public MoonClass_wb_wc() {
        super("world");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("remove", new LuaRemoveFunc());

        table.set("get_block_at", new LuaGetBlockAtFunc());

        table.set("get_block_at_vec", new LuaGetBlockAtVecFunc());

        table.set("get_entities", new LuaGetEntitiesFunc());

        table.set("get_players", new LuaGetPlayersFunc());

        table.set("get_name", new LuaGetNameFunc());

        table.set("get_display_name", new LuaGetDisplayNameFunc());

        table.set("get_hurt_time", new LuaGetHurtTimeFunc());

        table.set("get_hurt_resistant_time", new LuaGetHurtResistantTimeFunc());

        table.set("get_health", new LuaGetHealthFunc());

        table.set("get_max_health", new LuaGetMaxHealthFunc());

        table.set("is_sprinting", new LuaIsSprintingFunc());

        table.set("is_sneaking", new LuaIsSneakingFunc());

        table.set("is_invisible", new LuaIsInvisibleFunc());

        table.set("is_burning", new LuaIsBurningFunc());

        table.set("is_riding", new LuaIsRidingFunc());

        table.set("get_facing", new LuaGetFacingFunc());

        table.set("get_yaw", new LuaGetYawFunc());

        table.set("get_pitch", new LuaGetPitchFunc());

        table.set("get_ticks_existed", new LuaGetTicksExistedFunc());

        table.set("is_player", new LuaIsPlayerFunc());

        table.set("is_bot", new LuaIsBotFunc());

        table.set("is_target", new LuaIsTargetFunc());

        table.set("is_friend", new LuaIsFriendFunc());

        table.set("held_item", new LuaHeldItemFunc());

        table.set("get_width", new LuaGetWidthFunc());

        table.set("get_height", new LuaGetHeightFunc());

        table.set("get_position_x", new LuaGetPositionXFunc());

        table.set("get_position_y", new LuaGetPositionYFunc());

        table.set("get_position_z", new LuaGetPositionZFunc());

        table.set("get_position", new LuaGetPositionFunc());

        table.set("get_prev_position_x", new LuaGetPrevPositionXFunc());

        table.set("get_prev_position_y", new LuaGetPrevPositionYFunc());

        table.set("get_prev_position_z", new LuaGetPrevPositionZFunc());

        table.set("get_prev_position", new LuaGetPrevPositionFunc());

        table.set("get_active_effects", new LuaGetActiveEffectsFunc());

        table.set("has_effect", new LuaHasEffectFunc());

        table.set("get_effect", new LuaGetEffectFunc());

        table.set("get_biome", new LuaGetBiomeFunc());
    }

    private final class LuaRemoveFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            MoonClass_wb_wc.this.NC.remove(entityId);
            return LuaValue.NIL;
        }
    }

    private final class LuaGetBlockAtFunc extends ThreeArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
            if (!arg1.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg1.typename());
            }

            if (!arg2.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + arg2.typename());
            }

            if (!arg3.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + arg3.typename());
            }

            double x = arg1.todouble();
            double y = arg2.todouble();
            double z = arg3.todouble();
            return MoonClass_wm.translate(MoonClass_wb_wc.this.NC.get_block_at(x, y, z));
        }
    }

    private final class LuaGetBlockAtVecFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isuserdata(Vec3d.class)) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            Vec3d entityId = (Vec3d)arg.touserdata(Vec3d.class);
            return MoonClass_wm.translate(MoonClass_wb_wc.this.NC.get_block_at_vec(entityId));
        }
    }

    private final class LuaGetEntitiesFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            int[] entityIds = MoonClass_wb_wc.this.NC.get_entities();
            LuaValue[] values = Arrays.stream(entityIds).mapToObj(LuaValue::valueOf).toArray(LuaValue[]::new);
            return LuaValue.listOf(values);
        }
    }

    private final class LuaGetPlayersFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            int[] entityIds = MoonClass_wb_wc.this.NC.get_players();
            LuaValue[] values = Arrays.stream(entityIds).mapToObj(LuaValue::valueOf).toArray(LuaValue[]::new);
            return LuaValue.listOf(values);
        }
    }

    private final class LuaGetNameFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_name(entityId));
        }
    }

    private final class LuaGetDisplayNameFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_display_name(entityId));
        }
    }

    private final class LuaGetHurtTimeFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_hurt_time(entityId));
        }
    }

    private final class LuaGetHurtResistantTimeFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_hurt_resistant_time(entityId));
        }
    }

    private final class LuaGetHealthFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_health(entityId));
        }
    }

    private final class LuaGetMaxHealthFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_max_health(entityId));
        }
    }

    private final class LuaIsSprintingFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_sprinting(entityId));
        }
    }

    private final class LuaIsSneakingFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_sneaking(entityId));
        }
    }

    private final class LuaIsInvisibleFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_invisible(entityId));
        }
    }

    private final class LuaIsBurningFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_burning(entityId));
        }
    }

    private final class LuaIsRidingFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_riding(entityId));
        }
    }

    private final class LuaGetFacingFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return CoerceJavaToLua.coerce(MoonClass_wb_wc.this.NC.get_facing(entityId));
        }
    }

    private final class LuaGetYawFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_yaw(entityId));
        }
    }

    private final class LuaGetPitchFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_pitch(entityId));
        }
    }

    private final class LuaGetTicksExistedFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_ticks_existed(entityId));
        }
    }

    private final class LuaIsPlayerFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_player(entityId));
        }
    }

    private final class LuaIsBotFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_bot(entityId));
        }
    }

    private final class LuaIsTargetFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_target(entityId));
        }
    }

    private final class LuaIsFriendFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.is_friend(entityId));
        }
    }

    private final class LuaHeldItemFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.held_item(entityId));
        }
    }

    private final class LuaGetWidthFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_width(entityId));
        }
    }

    private final class LuaGetHeightFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_height(entityId));
        }
    }

    private final class LuaGetPositionXFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_position_x(entityId));
        }
    }

    private final class LuaGetPositionYFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_position_y(entityId));
        }
    }

    private final class LuaGetPositionZFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_position_z(entityId));
        }
    }

    private final class LuaGetPositionFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return CoerceJavaToLua.coerce(MoonClass_wb_wc.this.NC.get_position(entityId));
        }
    }

    private final class LuaGetPrevPositionXFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_prev_position_x(entityId));
        }
    }

    private final class LuaGetPrevPositionYFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_prev_position_y(entityId));
        }
    }

    private final class LuaGetPrevPositionZFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_prev_position_z(entityId));
        }
    }

    private final class LuaGetPrevPositionFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            return CoerceJavaToLua.coerce(MoonClass_wb_wc.this.NC.get_prev_position(entityId));
        }
    }

    private final class LuaGetActiveEffectsFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            if (!arg.istable()) {
                return LuaValue.error("Expected type table at 0, got " + arg.typename());
            }

            int entityId = arg.toint();
            Potion[] effects = MoonClass_wb_wc.this.NC.get_active_effects(entityId);
            LuaValue[] luaEffects = new LuaValue[effects.length];

            for (int i = 0; i < effects.length; i++) {
                luaEffects[i] = MoonClass_wm.translate(effects[i]);
            }

            return LuaTable.listOf(luaEffects);
        }
    }

    private final class LuaHasEffectFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2) {
            if (!arg1.istable()) {
                return LuaValue.error("Expected type table at 0, got " + arg1.typename());
            }

            if (!arg2.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + arg2.typename());
            }

            int entityId = arg1.toint();
            int effectId = arg2.toint();
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.has_effect(entityId, effectId));
        }
    }

    private final class LuaGetEffectFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2) {
            if (!arg1.istable()) {
                return LuaValue.error("Expected type table at 0, got " + arg1.typename());
            }

            if (!arg2.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + arg2.typename());
            }

            int entityId = arg1.toint();
            int effectId = arg2.toint();
            return MoonClass_wm.translate(MoonClass_wb_wc.this.NC.get_effect(entityId, effectId));
        }
    }

    private final class LuaGetBiomeFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_wb_wc.this.NC.get_biome());
        }
    }
}
