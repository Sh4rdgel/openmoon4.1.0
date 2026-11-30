package com.moon.client.script;

import com.moon.client.script.api.PlayerFunctionsImpl;
import com.moon.scripting.api.enums.Facing;
import com.moon.scripting.api.types.Potion;
import com.moon.scripting.api.types.Vec3d;
import com.moon.scripting.api.types.Vec3i;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.ThreeArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;
import org.luaj.vm2.lib.jse.CoerceJavaToLua;
import org.luaj.vm2.lib.jse.CoerceLuaToJava;

public class MoonClass_vz extends MoonClass_wb {
    private final PlayerFunctionsImpl LW = new PlayerFunctionsImpl();

    public MoonClass_vz() {
        super("player");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("jump", new LuaJumpFunc());

        table.set("left_click", new LuaLeftClickFunc());

        table.set("right_click", new LuaRightClickFunc());

        table.set("swing_item", new LuaSwingItemFunc());

        table.set("use_item", new LuaUseItemFunc());

        table.set("is_on_edge", new LuaIsOnEdgeFunc());

        table.set("get_input", new LuaGetInputFunc());

        table.set("get_yaw", new LuaGetYawFunc());

        table.set("get_pitch", new LuaGetPitchFunc());

        table.set("get_prev_yaw", new LuaGetPrevYawFunc());

        table.set("get_prev_pitch", new LuaGetPrevPitchFunc());

        table.set("get_motion_x", new LuaGetMotionXFunc());

        table.set("get_motion_y", new LuaGetMotionYFunc());

        table.set("get_motion_z", new LuaGetMotionZFunc());

        table.set("get_motion", new LuaGetMotionFunc());

        table.set("get_position_x", new LuaGetPositionXFunc());

        table.set("get_position_y", new LuaGetPositionYFunc());

        table.set("get_position_z", new LuaGetPositionZFunc());

        table.set("get_prev_position_x", new LuaGetPrevPositionXFunc());

        table.set("get_prev_position_y", new LuaGetPrevPositionYFunc());

        table.set("get_prev_position_z", new LuaGetPrevPositionZFunc());

        table.set("get_position", new LuaGetPositionFunc());

        table.set("is_moving", new LuaIsMovingFunc());

        table.set("is_on_ground", new LuaIsOnGroundFunc());

        table.set("is_sprinting", new LuaIsSprintingFunc());

        table.set("is_using_item", new LuaIsUsingItemFunc());

        table.set("is_blocking", new LuaIsBlockingFunc());

        table.set("is_in_water", new LuaIsInWaterFunc());

        table.set("is_in_lava", new LuaIsInLavaFunc());

        table.set("is_burning", new LuaIsBurningFunc());

        table.set("is_sneaking", new LuaIsSneakingFunc());

        table.set("is_in_cobweb", new LuaIsInCobwebFunc());

        table.set("is_dead", new LuaIsDeadFunc());

        table.set("is_riding", new LuaIsRidingFunc());

        table.set("is_on_ladder", new LuaIsOnLadderFunc());

        table.set("collided_vertically", new LuaCollidedVerticallyFunc());

        table.set("collided_horizontally", new LuaCollidedHorizontallyFunc());

        table.set("get_ticks_existed", new LuaGetTicksExistedFunc());

        table.set("get_speed", new LuaGetSpeedFunc());

        table.set("get_base_move_speed", new LuaGetBaseMoveSpeedFunc());

        table.set("get_fall_distance", new LuaGetFallDistanceFunc());

        table.set("get_health", new LuaGetHealthFunc());

        table.set("get_max_health", new LuaGetMaxHealthFunc());

        table.set("get_absorption", new LuaGetAbsorptionFunc());

        table.set("get_food_amount", new LuaGetFoodAmountFunc());

        table.set("get_hurt_time", new LuaGetHurtTimeFunc());

        table.set("get_held_item_slot", new LuaGetHeldItemSlotFunc());

        table.set("get_name", new LuaGetNameFunc());

        table.set("get_id", new LuaGetIdFunc());

        table.set("get_facing", new LuaGetFacingFunc());

        table.set("get_mouse_over", new LuaGetMouseOverFunc());

        table.set("get_active_effects", new LuaGetActiveEffectsFunc());

        table.set("has_effect", new LuaHasEffectFunc());

        table.set("get_effect", new LuaGetEffectFunc());

        table.set("set_speed", new LuaSetSpeedFunc());

        table.set("set_motion_speed", new LuaSetMotionSpeedFunc());

        table.set("place_block", new LuaPlaceBlockFunc());

        table.set("ray_cast", new LuaRayCastFunc());

        table.set("set_yaw", new LuaSetYawFunc());

        table.set("set_pitch", new LuaSetPitchFunc());

        table.set("set_held_item", new LuaSetHeldItemFunc());

        table.set("set_sprinting", new LuaSetSprintingFunc());

        table.set("set_motion_x", new LuaSetMotionXFunc());

        table.set("set_motion_y", new LuaSetMotionYFunc());

        table.set("set_motion_z", new LuaSetMotionZFunc());

        table.set("set_motion", new LuaSetMotionFunc());

        table.set("set_position", new LuaSetPositionFunc());

        table.set("set_position_and_update", new LuaSetPositionAndUpdateFunc());

        table.set("set_sneaking", new LuaSetSneakingFunc());

        table.set("send_packet", new LuaSendPacketFunc());

        table.set("send_packet_no_event", new LuaSendPacketNoEventFunc());

        table.set("distance_to", new LuaDistanceToFunc());

        table.set("distance_to_vec", new LuaDistanceToVecFunc());

        table.set("distance_to_entity", new LuaDistanceToEntityFunc());

        table.set("rotations_to", new LuaRotationsToFunc());
    }

    private final class LuaJumpFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_vz.this.LW.jump();
            return LuaValue.NIL;
        }
    }

    private final class LuaLeftClickFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_vz.this.LW.left_click();
            return LuaValue.NIL;
        }
    }

    private final class LuaRightClickFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_vz.this.LW.right_click();
            return LuaValue.NIL;
        }
    }

    private final class LuaSwingItemFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_vz.this.LW.swing_item();
            return LuaValue.NIL;
        }
    }

    private final class LuaUseItemFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            MoonClass_vz.this.LW.use_item();
            return LuaValue.NIL;
        }
    }

    private final class LuaIsOnEdgeFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_on_edge());
        }
    }

    private final class LuaGetInputFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(MoonClass_vz.this.LW.get_input());
        }
    }

    private final class LuaGetYawFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_yaw());
        }
    }

    private final class LuaGetPitchFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_pitch());
        }
    }

    private final class LuaGetPrevYawFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_prev_yaw());
        }
    }

    private final class LuaGetPrevPitchFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_prev_pitch());
        }
    }

    private final class LuaGetMotionXFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_motion_x());
        }
    }

    private final class LuaGetMotionYFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_motion_y());
        }
    }

    private final class LuaGetMotionZFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_motion_z());
        }
    }

    private final class LuaGetMotionFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(MoonClass_vz.this.LW.get_motion());
        }
    }

    private final class LuaGetPositionXFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_position_x());
        }
    }

    private final class LuaGetPositionYFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_position_y());
        }
    }

    private final class LuaGetPositionZFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_position_z());
        }
    }

    private final class LuaGetPrevPositionXFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_prev_position_x());
        }
    }

    private final class LuaGetPrevPositionYFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_prev_position_y());
        }
    }

    private final class LuaGetPrevPositionZFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_prev_position_z());
        }
    }

    private final class LuaGetPositionFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(MoonClass_vz.this.LW.get_position());
        }
    }

    private final class LuaIsMovingFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_moving());
        }
    }

    private final class LuaIsOnGroundFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_on_ground());
        }
    }

    private final class LuaIsSprintingFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_sprinting());
        }
    }

    private final class LuaIsUsingItemFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_using_item());
        }
    }

    private final class LuaIsBlockingFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_blocking());
        }
    }

    private final class LuaIsInWaterFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_in_water());
        }
    }

    private final class LuaIsInLavaFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_in_lava());
        }
    }

    private final class LuaIsBurningFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_burning());
        }
    }

    private final class LuaIsSneakingFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_sneaking());
        }
    }

    private final class LuaIsInCobwebFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_in_cobweb());
        }
    }

    private final class LuaIsDeadFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_dead());
        }
    }

    private final class LuaIsRidingFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_riding());
        }
    }

    private final class LuaIsOnLadderFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.is_on_ladder());
        }
    }

    private final class LuaCollidedVerticallyFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.collided_vertically());
        }
    }

    private final class LuaCollidedHorizontallyFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.collided_horizontally());
        }
    }

    private final class LuaGetTicksExistedFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_ticks_existed());
        }
    }

    private final class LuaGetSpeedFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_speed());
        }
    }

    private final class LuaGetBaseMoveSpeedFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_base_move_speed());
        }
    }

    private final class LuaGetFallDistanceFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_fall_distance());
        }
    }

    private final class LuaGetHealthFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_health());
        }
    }

    private final class LuaGetMaxHealthFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_max_health());
        }
    }

    private final class LuaGetAbsorptionFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_absorption());
        }
    }

    private final class LuaGetFoodAmountFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_food_amount());
        }
    }

    private final class LuaGetHurtTimeFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_hurt_time());
        }
    }

    private final class LuaGetHeldItemSlotFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_held_item_slot());
        }
    }

    private final class LuaGetNameFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_name());
        }
    }

    private final class LuaGetIdFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vz.this.LW.get_id());
        }
    }

    private final class LuaGetFacingFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return CoerceJavaToLua.coerce(MoonClass_vz.this.LW.get_facing());
        }
    }

    private final class LuaGetMouseOverFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return MoonClass_wm.translate(MoonClass_vz.this.LW.get_mouse_over());
        }
    }

    private final class LuaGetActiveEffectsFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            Potion[] effects = MoonClass_vz.this.LW.get_active_effects();
            LuaValue[] luaEffects = new LuaValue[effects.length];

            for (int i = 0; i < effects.length; i++) {
                luaEffects[i] = MoonClass_wm.translate(effects[i]);
            }

            return LuaValue.listOf(luaEffects);
        }
    }

    private final class LuaHasEffectFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            return !effectId.isnil() && effectId.isnumber()
                ? LuaValue.valueOf(MoonClass_vz.this.LW.has_effect(effectId.toint()))
                : LuaValue.error("Expected type number at 0, got " + effectId.typename());
        }
    }

    private final class LuaGetEffectFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            return !effectId.isnil() && effectId.isnumber()
                ? MoonClass_wm.translate(MoonClass_vz.this.LW.get_effect(effectId.toint()))
                : LuaValue.error("Expected type number at 0, got " + effectId.typename());
        }
    }

    private final class LuaSetSpeedFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2) {
            LuaValue speed = arg2.arg(1);
            if (!speed.isnil() && speed.isnumber()) {
                MoonClass_vz.this.LW.set_speed(arg1.checktable(), speed.todouble());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + speed.typename());
            }
        }
    }

    private final class LuaSetMotionSpeedFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_motion_speed(effectId.todouble());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaPlaceBlockFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue slotArg = args.arg(1);
            LuaValue posArg = args.arg(2);
            LuaValue hitVecArg = args.arg(3);
            LuaValue facingArg = args.arg(4);
            if (slotArg.isnil() || !slotArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            } else if (posArg.isnil() || !posArg.isuserdata(Vec3i.class)) {
                return LuaValue.error("Expected type vec3i at 1, got " + posArg.typename());
            } else if (hitVecArg.isnil() || !hitVecArg.isuserdata(Vec3d.class)) {
                return LuaValue.error("Expected type vec3d at 2, got " + hitVecArg.typename());
            } else {
                return !facingArg.isnil() && facingArg.isuserdata(Facing.class)
                    ? LuaValue.valueOf(
                        MoonClass_vz.this.LW
                            .place_block(
                                slotArg.toint(),
                                (Vec3i)posArg.touserdata(Vec3i.class),
                                (Vec3d)hitVecArg.touserdata(Vec3d.class),
                                (Facing)facingArg.touserdata(Facing.class)
                            )
                    )
                    : LuaValue.error("Expected type facing at 3, got " + facingArg.typename());
            }
        }
    }

    private final class LuaRayCastFunc extends ThreeArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
            LuaValue value1 = arg1.arg(1);
            LuaValue value2 = arg2.arg(1);
            LuaValue value3 = arg3.arg(1);
            if (value1.isnil() || !value1.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + value1.typename());
            } else if (value2.isnil() || !value2.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + value2.typename());
            } else {
                return !value3.isnil() && value3.isnumber()
                    ? MoonClass_wm.translate(MoonClass_vz.this.LW.ray_cast(value1.tofloat(), value2.tofloat(), value3.tofloat()))
                    : LuaValue.error("Expected type number at 2, got " + value3.typename());
            }
        }
    }

    private final class LuaSetYawFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_yaw(effectId.tofloat());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetPitchFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_pitch(effectId.tofloat());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetHeldItemFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_held_item(effectId.toint());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetSprintingFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isboolean()) {
                MoonClass_vz.this.LW.set_sprinting(effectId.toboolean());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type boolean at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetMotionXFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_motion_x(effectId.todouble());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetMotionYFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_motion_y(effectId.todouble());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetMotionZFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isnumber()) {
                MoonClass_vz.this.LW.set_motion_z(effectId.todouble());
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetMotionFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isuserdata(Vec3d.class)) {
                MoonClass_vz.this.LW.set_motion((Vec3d)effectId.touserdata(Vec3d.class));
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type table at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetPositionFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isuserdata(Vec3d.class)) {
                MoonClass_vz.this.LW.set_position((Vec3d)effectId.touserdata(Vec3d.class));
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type table at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetPositionAndUpdateFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isnil() && effectId.isuserdata(Vec3d.class)) {
                MoonClass_vz.this.LW.set_position_and_update((Vec3d)effectId.touserdata(Vec3d.class));
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type table at 0, got " + effectId.typename());
            }
        }
    }

    private final class LuaSetSneakingFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            if (!effectId.isboolean()) {
                return LuaValue.error("Expected type boolean at 0, got " + effectId.typename());
            }

            MoonClass_vz.this.LW.set_sneaking(effectId.toboolean());
            return LuaValue.NIL;
        }
    }

    private final class LuaSendPacketFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue slotArg = args.arg(1);
            LuaTable posArg = args.arg(2).checktable();
            if (slotArg.isnil() || !slotArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            } else if (!posArg.isnil() && posArg.istable()) {
                Object[] hitVecArg = (Object[])CoerceLuaToJava.coerce(posArg, Object[].class);
                MoonClass_vz.this.LW.send_packet(slotArg.toint(), hitVecArg);
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type table at 1, got " + posArg.typename());
            }
        }
    }

    private final class LuaSendPacketNoEventFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue slotArg = args.arg(1);
            LuaTable posArg = args.arg(2).checktable();
            if (slotArg.isnil() || !slotArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            } else if (!posArg.isnil() && posArg.istable()) {
                Object[] hitVecArg = (Object[])CoerceLuaToJava.coerce(posArg, Object[].class);
                MoonClass_vz.this.LW.send_packet_no_event(slotArg.toint(), hitVecArg);
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type table at 1, got " + posArg.typename());
            }
        }
    }

    private final class LuaDistanceToFunc extends ThreeArgFunction {
        @Override
        public LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
            if (arg1.isnil() || !arg1.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + arg1.typename());
            } else if (arg2.isnil() || !arg2.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + arg2.typename());
            } else {
                return !arg3.isnil() && arg3.isnumber()
                    ? LuaValue.valueOf(MoonClass_vz.this.LW.distance_to(arg1.tofloat(), arg2.tofloat(), arg3.tofloat()))
                    : LuaValue.error("Expected type number at 2, got " + arg3.typename());
            }
        }
    }

    private final class LuaDistanceToVecFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            LuaValue effectId = arg.arg(1);
            return !effectId.isnil() && effectId.isuserdata(Vec3d.class)
                ? LuaValue.valueOf(MoonClass_vz.this.LW.distance_to_vec((Vec3d)effectId.touserdata(Vec3d.class)))
                : LuaValue.error("Expected type table at 0, got " + effectId.typename());
        }
    }

    private final class LuaDistanceToEntityFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            return !arg.isnil() && arg.isnumber()
                ? LuaValue.valueOf(MoonClass_vz.this.LW.distance_to_entity(arg.toint()))
                : LuaValue.error("Expected type number at 0, got " + arg.typename());
        }
    }

    private final class LuaRotationsToFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue arg) {
            return !arg.isnil() && arg.isuserdata(Vec3d.class)
                ? CoerceJavaToLua.coerce(MoonClass_vz.this.LW.rotations_to((Vec3d)arg.touserdata(Vec3d.class)))
                : LuaValue.error("Expected type table at 0, got " + arg.typename());
        }
    }
}
