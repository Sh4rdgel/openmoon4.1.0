package com.moon.client.ui;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.hud.MoonClass_nl;
import net.minecraft.client.Minecraft;

public class MoonClass_abw {
    protected static final Minecraft Yv = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float width;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float height;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float Yw;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float Yx;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float Yy;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float Yz;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean YA;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private MoonClass_nl bg;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean YB;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean YC;

    public MoonClass_abw(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void init() {
        this.eo();
    }

    public void AC() {
    }

    public void t(int mouseX, int mouseY) {
    }

    public void u(int mouseX, int mouseY) {
    }

    public void ao(boolean shadow) {
    }

    public void v(int mouseX, int mouseY) {
    }

    public void b(int mouseX, int mouseY, int mouseButton) {
    }

    public void l(int mouseX, int mouseY, int mouseButton) {
    }

    public void a(char typedChar, int keyCode) {
    }

    public boolean AD() {
        return false;
    }

    public boolean a(int mouseX, int mouseY) {
        return this.a(mouseX, mouseY, this.x, this.y, this.width, this.height);
    }

    protected boolean a(int mouseX, int mouseY, float rectX, float rectY, float rectWidth, float rectHeight) {
        return mouseX >= rectX && mouseX <= rectX + rectWidth && mouseY >= rectY && mouseY <= rectY + rectHeight;
    }

    protected boolean Dz() {
        this.eo();
        return this.bg.pr();
    }

    private void eo() {
        if (this.bg == null) {
            this.bg = MoonClass_ah.aJ().bg();
        }
    }
}
