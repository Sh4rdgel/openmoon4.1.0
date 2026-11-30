package com.moon.client.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiTextField;

public class GuiTextField_zz extends GuiTextField {
    private static Minecraft bm = Minecraft.getMinecraft();
    private boolean Qj = false;

    public GuiTextField_zz(int componentId, int x, int y, int width, int height) {
        super(componentId, bm.fontRendererObj, x, y, width, height);
        this.deleteWords(10000000);
    }

    public GuiTextField_zz(int componentId, int x, int y, int width, int height, boolean masked) {
        super(componentId, bm.fontRendererObj, x, y, width, height);
        this.Qj = masked;
        this.deleteWords(10000000);
    }

    @Override
    public void drawTextBox() {
        if (this.getVisible()) {
            drawRect(this.xPosition, this.yPosition + this.height - 1, this.xPosition + this.width, this.yPosition + this.height, -1);
            int textColor = this.isEnabled ? this.enabledColor : this.disabledColor;
            int cursorOffset = this.cursorPosition - this.lineScrollOffset;
            int selectionOffset = this.selectionEnd - this.lineScrollOffset;
            String displayText = this.Qj ? this.text.replaceAll(".", "*") : this.text;
            String visibleText = bm.fontRendererObj.trimStringToWidth(displayText.substring(this.lineScrollOffset), this.getWidth());
            boolean cursorVisible = cursorOffset >= 0 && cursorOffset <= visibleText.length();
            boolean drawCursor = this.isFocused && this.cursorCounter / 6 % 2 == 0 && cursorVisible;
            int textX = this.xPosition + 4;
            int textY = this.yPosition + (this.height - 8) / 2;
            int drawX = textX;
            if (selectionOffset > visibleText.length()) {
                selectionOffset = visibleText.length();
            }

            if (visibleText.length() > 0) {
                String beforeCursor = cursorVisible ? visibleText.substring(0, cursorOffset) : visibleText;
                drawX = bm.fontRendererObj.drawStringWithShadow(beforeCursor, textX, textY, textColor);
            }

            boolean insertCursor = this.cursorPosition < displayText.length() || displayText.length() >= this.getMaxStringLength();
            int cursorX = drawX;
            if (!cursorVisible) {
                cursorX = cursorOffset > 0 ? textX + this.width : textX;
            } else if (insertCursor) {
                cursorX = drawX - 1;
                drawX--;
            }

            if (visibleText.length() > 0 && cursorVisible && cursorOffset < visibleText.length()) {
                drawX = bm.fontRendererObj.drawStringWithShadow(visibleText.substring(cursorOffset), drawX, textY, textColor);
            }

            if (drawCursor) {
                if (insertCursor) {
                    Gui.drawRect(cursorX, textY - 1, cursorX + 1, textY + 1 + bm.fontRendererObj.FONT_HEIGHT, -3092272);
                } else {
                    bm.fontRendererObj.drawStringWithShadow("_", cursorX, textY, textColor);
                }
            }

            if (selectionOffset != cursorOffset) {
                int selectionX = textX + bm.fontRendererObj.getStringWidth(visibleText.substring(0, selectionOffset));
                this.drawCursorVertical(cursorX, textY - 1, selectionX - 1, textY + 1 + bm.fontRendererObj.FONT_HEIGHT);
            }
        }
    }
}
