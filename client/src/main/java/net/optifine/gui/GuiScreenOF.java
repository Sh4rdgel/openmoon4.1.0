package net.optifine.gui;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiVideoSettings;

public class GuiScreenOF extends GuiScreen {
    public void actionPerformedRightClick(GuiButton var1) throws IOException {
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int var3) throws IOException {
        super.mouseClicked(mouseX, mouseY, var3);
        if (var3 == 1) {
            GuiButton var4 = getSelectedButton(mouseX, mouseY, this.buttonList);
            if (var4 != null && var4.enabled) {
                var4.playPressSound(this.mc.getSoundHandler());
                this.actionPerformedRightClick(var4);
            }
        }
    }

    public static GuiButton getSelectedButton(int var0, int var1, List<GuiButton> var2) {
        for (GuiButton var4 : var2) {
            if (var4.visible) {
                int var5 = GuiVideoSettings.getButtonWidth(var4);
                int var6 = GuiVideoSettings.getButtonHeight(var4);
                if (var0 >= var4.xPosition && var1 >= var4.yPosition && var0 < var4.xPosition + var5 && var1 < var4.yPosition + var6) {
                    return var4;
                }
            }
        }

        return null;
    }
}
