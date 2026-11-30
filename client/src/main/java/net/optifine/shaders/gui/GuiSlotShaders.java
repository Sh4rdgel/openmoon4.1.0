package net.optifine.shaders.gui;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.shaders.IShaderPack;
import net.optifine.shaders.Shaders;
import net.optifine.util.ResUtils;

class GuiSlotShaders extends GuiSlot {
    private ArrayList shaderslist;
    private int selectedIndex;
    private long lastClickedCached = 0L;
    final GuiShaders shadersGui;

    public GuiSlotShaders(GuiShaders var1, int var2, int var3, int var4, int var5, int var6) {
        super(var1.getMc(), var2, var3, var4, var5, var6);
        this.shadersGui = var1;
        this.updateList();
        this.amountScrolled = 0.0F;
        int var7 = this.selectedIndex * var6;
        int var8 = (var5 - var4) / 2;
        if (var7 > var8) {
            this.scrollBy(var7 - var8);
        }
    }

    @Override
    public int getListWidth() {
        return this.width - 20;
    }

    public void updateList() {
        this.shaderslist = Shaders.listOfShaders();
        this.selectedIndex = 0;
        int var1 = 0;

        for (int var2 = this.shaderslist.size(); var1 < var2; var1++) {
            if (this.shaderslist.get(var1).equals(Shaders.currentShaderName)) {
                this.selectedIndex = var1;
                break;
            }
        }
    }

    @Override
    public int getSize() {
        return this.shaderslist.size();
    }

    @Override
    public void elementClicked(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY) {
        if (slotIndex != this.selectedIndex || this.lastClicked != this.lastClickedCached) {
            String var5 = (String)this.shaderslist.get(slotIndex);
            IShaderPack var6 = Shaders.getShaderPack(var5);
            if (this.checkCompatible(var6, slotIndex)) {
                this.selectIndex(slotIndex);
            }
        }
    }

    private void selectIndex(int var1) {
        this.selectedIndex = var1;
        this.lastClickedCached = this.lastClicked;
        Shaders.setShaderPack((String)this.shaderslist.get(var1));
        Shaders.uninit();
        this.shadersGui.updateButtons();
    }

    private boolean checkCompatible(IShaderPack var1, int var2) {
        if (var1 == null) {
            return true;
        }

        InputStream var3 = var1.getResourceAsStream("/shaders/shaders.properties");
        Properties var4 = ResUtils.readProperties(var3, "Shaders");
        if (var4 == null) {
            return true;
        }

        String var5 = "version.1.8.9";
        String var6 = var4.getProperty(var5);
        if (var6 == null) {
            return true;
        }

        var6 = var6.trim();
        String var7 = "M5";
        int var8 = Config.compareRelease(var7, var6);
        if (var8 >= 0) {
            return true;
        }

        String var9 = ("HD_U_" + var6).replace('_', ' ');
        String var10 = I18n.format("of.message.shaders.nv1", var9);
        String var11 = I18n.format("of.message.shaders.nv2");
        GuiYesNoCallback var12 = (var2x, var3x) -> {
            if (var2x) {
                this.selectIndex(var2);
            }

            this.mc.displayGuiScreen(this.shadersGui);
        };
        GuiYesNo var13 = new GuiYesNo(var12, var10, var11, 0);
        this.mc.displayGuiScreen(var13);
        return false;
    }

    @Override
    public boolean isSelected(int slotIndex) {
        return slotIndex == this.selectedIndex;
    }

    @Override
    public int getScrollBarX() {
        return this.width - 6;
    }

    @Override
    public int getContentHeight() {
        return this.getSize() * 18;
    }

    @Override
    public void drawBackground() {
    }

    @Override
    public void drawSlot(int var1, int var2, int var3, int var4, int mouseXIn, int mouseYIn) {
        String var7 = (String)this.shaderslist.get(var1);
        if (var7.equals("OFF")) {
            var7 = Lang.get("of.options.shaders.packNone");
        } else if (var7.equals("(internal)")) {
            var7 = Lang.get("of.options.shaders.packDefault");
        }

        this.shadersGui.drawCenteredString(var7, this.width / 2, var3 + 1, 14737632);
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }
}
