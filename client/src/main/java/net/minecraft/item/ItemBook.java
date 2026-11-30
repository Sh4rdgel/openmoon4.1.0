package net.minecraft.item;

public class ItemBook extends Item {
    @Override
    public boolean isPotionIngredient(ItemStack stack) {
        return stack.stackSize == 1;
    }

    @Override
    public int getMaxDamage() {
        return 1;
    }
}
