package com.moon.client.script;

import com.moon.client.script.api.InventoryFunctionsImpl;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;
import org.luaj.vm2.lib.OneArgFunction;
import org.luaj.vm2.lib.TwoArgFunction;
import org.luaj.vm2.lib.VarArgFunction;
import org.luaj.vm2.lib.ZeroArgFunction;

public class MoonClass_vx extends MoonClass_wb {
    private final InventoryFunctionsImpl Lw = new InventoryFunctionsImpl();

    public MoonClass_vx() {
        super("inventory");
    }

    @Override
    public void compose(LuaTable table) {
        table.set("drop", new LuaDropFunc());

        table.set("shift", new LuaShiftFunc());

        table.set("swap", new LuaSwapFunc());

        table.set("window_click", new LuaWindowClickFunc());

        table.set("get_item_in_window", new LuaGetItemInWindowFunc());

        table.set("get_item", new LuaGetItemFunc());

        table.set("get_damage_reduction", new LuaGetDamageReductionFunc());

        table.set("get_damage_amount", new LuaGetDamageAmountFunc());

        table.set("get_harvest_level", new LuaGetHarvestLevelFunc());

        table.set("upper_container_id", new LuaUpperContainerIdFunc());

        table.set("lower_container_id", new LuaLowerContainerIdFunc());

        table.set("player_inventory_id", new LuaPlayerInventoryIdFunc());

        table.set("current_inventory", new LuaCurrentInventoryFunc());
    }

    private final class LuaDropFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg, LuaValue flagArg) {
            if (slotArg.isnil() || !slotArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            } else if (!flagArg.isnil() && flagArg.isboolean()) {
                int slot = slotArg.toint();
                boolean flag = flagArg.toboolean();
                MoonClass_vx.this.Lw.drop(slot, flag);
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type boolean at 1, got " + flagArg.typename());
            }
        }
    }

    private final class LuaShiftFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg) {
            if (!slotArg.isnil() && slotArg.isnumber()) {
                int slot = slotArg.toint();
                MoonClass_vx.this.Lw.shift(slot);
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            }
        }
    }

    private final class LuaSwapFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg, LuaValue flagArg) {
            if (slotArg.isnil() || !slotArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            } else if (!flagArg.isnil() && flagArg.isnumber()) {
                int slot = slotArg.toint();
                int flag = flagArg.toint();
                MoonClass_vx.this.Lw.swap(slot, flag);
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 1, got " + flagArg.typename());
            }
        }
    }

    private final class LuaWindowClickFunc extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            LuaValue firstArg = args.arg(1);
            LuaValue secondArg = args.arg(2);
            LuaValue thirdArg = args.arg(3);
            LuaValue fourthArg = args.arg(4);
            if (firstArg.isnil() || !firstArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + firstArg.typename());
            } else if (secondArg.isnil() || !secondArg.isnumber()) {
                return LuaValue.error("Expected type number at 1, got " + secondArg.typename());
            } else if (thirdArg.isnil() || !thirdArg.isnumber()) {
                return LuaValue.error("Expected type number at 2, got " + thirdArg.typename());
            } else if (!fourthArg.isnil() && fourthArg.isnumber()) {
                int firstParam = firstArg.toint();
                int secondParam = secondArg.toint();
                int thirdParam = thirdArg.toint();
                int fourthParam = fourthArg.toint();
                MoonClass_vx.this.Lw.window_click(firstParam, secondParam, thirdParam, fourthParam);
                return LuaValue.NIL;
            } else {
                return LuaValue.error("Expected type number at 3, got " + fourthArg.typename());
            }
        }
    }

    private final class LuaGetItemInWindowFunc extends TwoArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg, LuaValue flagArg) {
            if (slotArg.isnil() || !slotArg.isnumber()) {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            } else if (!flagArg.isnil() && flagArg.isnumber()) {
                int slot = slotArg.toint();
                int flag = flagArg.toint();
                return MoonClass_wm.translate(MoonClass_vx.this.Lw.get_item_in_window(slot, flag));
            } else {
                return LuaValue.error("Expected type number at 1, got " + flagArg.typename());
            }
        }
    }

    private final class LuaGetItemFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg) {
            if (!slotArg.isnil() && slotArg.isnumber()) {
                int slot = slotArg.toint();
                return MoonClass_wm.translate(MoonClass_vx.this.Lw.get_item(slot));
            } else {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            }
        }
    }

    private final class LuaGetDamageReductionFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg) {
            if (!slotArg.isnil() && slotArg.isnumber()) {
                int slot = slotArg.toint();
                return LuaValue.valueOf(MoonClass_vx.this.Lw.get_damage_reduction(slot));
            } else {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            }
        }
    }

    private final class LuaGetDamageAmountFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg) {
            if (!slotArg.isnil() && slotArg.isnumber()) {
                int slot = slotArg.toint();
                return LuaValue.valueOf(MoonClass_vx.this.Lw.get_damage_amount(slot));
            } else {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            }
        }
    }

    private final class LuaGetHarvestLevelFunc extends OneArgFunction {
        @Override
        public LuaValue call(LuaValue slotArg) {
            if (!slotArg.isnil() && slotArg.isnumber()) {
                int slot = slotArg.toint();
                return LuaValue.valueOf(MoonClass_vx.this.Lw.get_harvest_level(slot));
            } else {
                return LuaValue.error("Expected type number at 0, got " + slotArg.typename());
            }
        }
    }

    private final class LuaUpperContainerIdFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vx.this.Lw.upper_container_id());
        }
    }

    private final class LuaLowerContainerIdFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vx.this.Lw.lower_container_id());
        }
    }

    private final class LuaPlayerInventoryIdFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vx.this.Lw.player_inventory_id());
        }
    }

    private final class LuaCurrentInventoryFunc extends ZeroArgFunction {
        @Override
        public LuaValue call() {
            return LuaValue.valueOf(MoonClass_vx.this.Lw.current_inventory());
        }
    }
}
