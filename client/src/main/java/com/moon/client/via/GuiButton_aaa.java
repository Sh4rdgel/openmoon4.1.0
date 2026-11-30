package com.moon.client.via;

import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;

public class GuiButton_aaa extends GuiButton {
    private final int Qk;
    private final int Ql;
    private final String Qm;
    public boolean isMouseDown;
    private float sliderPosition = 1.0F;

    public GuiButton_aaa(int buttonId, int x, int y, String label, int minValue, int maxValue, float initialValue) {
        super(buttonId, x, y, 125, 20, "");
        this.Qm = label;
        this.Qk = minValue;
        this.Ql = maxValue;
        this.sliderPosition = (initialValue - minValue) / (maxValue - minValue);
        this.displayString = this.zT();
    }

    public float zR() {
        return this.Qk + (this.Ql - this.Qk) * this.sliderPosition;
    }

    public void b(float value, boolean notify) {
        this.sliderPosition = (value - this.Qk) / (this.Ql - this.Qk);
        this.displayString = this.zT();
    }

    public float zS() {
        return this.sliderPosition;
    }

    private String zT() {
        List values = Arrays.asList(R1191Enum_adr.values());
        int index = Math.round(this.zR());
        R1191Enum_adr protocolEntry = R1191Enum_adr.values()[R1191Enum_adr.values().length - 1 - index];
        if (protocolEntry != null) {
            int protocolVersion = protocolEntry.version().getVersion();
            if (MoonClass_adq.getAbp().getAbv() != protocolVersion) {
                MoonClass_adq.getAbp().setAbv(protocolVersion);
            }

            return protocolEntry.version().getName();
        } else {
            return "Invalid Selection";
        }
    }

    @Override
    public int getHoverState(boolean mouseOver) {
        return 0;
    }

    @Override
    public void mouseDragged(Minecraft mc, int mouseX, int mouseY) {
        if (this.visible) {
            if (this.isMouseDown) {
                this.sliderPosition = (float)(mouseX - (this.xPosition + 4)) / (this.width - 8);
                if (this.sliderPosition < 0.0F) {
                    this.sliderPosition = 0.0F;
                }

                if (this.sliderPosition > 1.0F) {
                    this.sliderPosition = 1.0F;
                }

                this.displayString = this.zT();
            }

            GlStateManager.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
            this.drawTexturedModalRect(this.xPosition + (int)(this.sliderPosition * (this.width - 8)), this.yPosition, 0, 66, 4, 20);
            this.drawTexturedModalRect(this.xPosition + (int)(this.sliderPosition * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
        }
    }

    public void bw(float position) {
        this.sliderPosition = position;
        this.displayString = this.zT();
    }

    @Override
    public boolean mousePressed(Minecraft mc, int mouseX, int mouseY) {
        if (super.mousePressed(mc, mouseX, mouseY)) {
            this.sliderPosition = (float)(mouseX - (this.xPosition + 4)) / (this.width - 8);
            if (this.sliderPosition < 0.0F) {
                this.sliderPosition = 0.0F;
            }

            if (this.sliderPosition > 1.0F) {
                this.sliderPosition = 1.0F;
            }

            this.displayString = this.zT();
            this.isMouseDown = true;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY) {
        this.isMouseDown = false;
    }

    public interface Inner_a {
        String a(int id, String name, float value);
    }
}
