package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;

public abstract class GuiListExtended extends GuiSlot {
    public GuiListExtended(Minecraft mcIn, int widthIn, int heightIn, int topIn, int bottomIn, int slotHeightIn) {
        super(mcIn, widthIn, heightIn, topIn, bottomIn, slotHeightIn);
    }

    @Override
    public void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY) {
    }

    @Override
    public boolean isSelected(int slotIndex) {
        return false;
    }

    @Override
    public void drawBackground() {
    }

    @Override
    public void drawSlot(int entryID, int p_180791_2_, int p_180791_3_, int p_180791_4_, int mouseXIn, int mouseYIn) {
        this.getListEntry(entryID).drawEntry(entryID, p_180791_2_, p_180791_3_, this.getListWidth(), p_180791_4_, mouseXIn, mouseYIn, this.getSlotIndexFromScreenCoords(mouseXIn, mouseYIn) == entryID);
    }

    @Override
    protected void func_178040_a(int p_178040_1_, int p_178040_2_, int p_178040_3_) {
        this.getListEntry(p_178040_1_).setSelected(p_178040_1_, p_178040_2_, p_178040_3_);
    }

    public boolean mouseReleased(int p_148181_1_, int p_148181_2_, int p_148181_3_) {
        if (this.isMouseYWithinSlotBounds(p_148181_2_)) {
            int j = this.getSlotIndexFromScreenCoords(p_148181_1_, p_148181_2_);
            if (j >= 0) {
                int k = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
                int l = this.top + 4 - this.getSlotHeight() + j * this.slotHeight + this.headerPadding;
                int i1 = p_148181_1_ - k;
                int i = p_148181_2_ - l;
                if (this.getListEntry(j).mousePressed(j, p_148181_1_, p_148181_2_, p_148181_3_, i1, i)) {
                    this.setEnabled(false);
                    return true;
                }
            }
        }

        return false;
    }

    public boolean mouseClicked(int mouseX, int mouseY, int mouseEvent) {
        for (int i1 = 0; i1 < this.getSize(); i1++) {
            int i = this.left + this.width / 2 - this.getListWidth() / 2 + 2;
            int j = this.top + 4 - this.getSlotHeight() + i1 * this.slotHeight + this.headerPadding;
            int k = mouseX - i;
            int l = mouseY - j;
            this.getListEntry(i1).mouseReleased(i1, mouseX, mouseY, mouseEvent, k, l);
        }

        this.setEnabled(true);
        return false;
    }

    public abstract GuiListExtended.IGuiListEntry getListEntry(int index);

    public interface IGuiListEntry {
        void setSelected(int p_178011_1_, int p_178011_2_, int p_178011_3_);

        void drawEntry(int slotIndex, int x, int y, int listWidth, int slotHeight, int mouseX, int mouseY, boolean isSelected);

        boolean mousePressed(int slotIndex, int p_148278_2_, int p_148278_3_, int p_148278_4_, int p_148278_5_, int p_148278_6_);

        void mouseReleased(int slotIndex, int x, int y, int mouseEvent, int relativeX, int relativeY);
    }
}
