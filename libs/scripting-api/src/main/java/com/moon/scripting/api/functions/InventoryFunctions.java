package com.moon.scripting.api.functions;

import com.moon.scripting.api.types.Item;
import com.moon.scripting.documentation.annotation.Description;
import com.moon.scripting.documentation.annotation.FunctionContainer;
import com.moon.scripting.documentation.annotation.Parameter;

@FunctionContainer(value = "inventory", path = "functions/inventory")
public interface InventoryFunctions {
    @Description("Drops a given slot id from the inventory")
    void drop(
        @Parameter("slot_id") @Description("The slot id to drop") int var1,
        @Parameter("stack") @Description("Whether to drop the entire stack or a singular item") boolean var2
    );

    @Description("Shifts a slot id in the inventory")
    void shift(@Parameter("slot_id") @Description("The slot id to shift") int var1);

    @Description("Swaps a given slot id with a given hot-bar slot")
    void swap(
        @Parameter("slot_id") @Description("The slot id to swap with") int var1,
        @Parameter("hot_bar_slot") @Description("The hot-bar slot to swap with") int var2
    );

    @Description("Provides full access to window clicks, used to move around items in inventories")
    void window_click(
        @Parameter("window_id") @Description("The window id") int var1,
        @Parameter("slot_id") @Description("The slot id") int var2,
        @Parameter("mouse_button_clicked") @Description("The mouse button clicked") int var3,
        @Parameter("mode") @Description("The clicking mode") int var4
    );

    @Description("Gets an item out of the given window id")
    Item get_item_in_window(@Parameter("window_id") @Description("The window id") int var1, @Parameter("slot_id") @Description("The slot id") int var2);

    @Description("Gets an item out of the players inventory")
    Item get_item(@Parameter("slot_id") @Description("The slot id") int var1);

    @Description("Gets the damage reduction of the given armor item. Returns 0 if the item is not an armor item")
    double get_damage_reduction(@Parameter("slot_id") @Description("The slot id") int var1);

    @Description("Gets the damage amount of the given item")
    double get_damage_amount(@Parameter("slot_id") @Description("The slot id") int var1);

    @Description("Gets the harvest level of the given item")
    double get_harvest_level(@Parameter("slot_id") @Description("The slot id") int var1);

    @Description("Returns the upper chest inventory if a chest gui is currently open")
    int upper_container_id();

    @Description("Returns the lower chest inventory if a chest gui is currently open")
    int lower_container_id();

    @Description("Returns the player's inventory id")
    int player_inventory_id();

    @Description("Returns the current inventory the player is in, returns NIL if player is out of inventory")
    String current_inventory();
}
