package com.moon.client.ui;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.ClickGUIModule;
import com.moon.client.setting.MoonClass_zc;
import net.minecraft.client.Minecraft;

public class MoonClass_aaj {
    protected static final Minecraft Sh = Minecraft.getMinecraft();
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
    private ClickGUIModule QY;

    public MoonClass_aaj(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void init() {
        this.QY = MoonClass_ah.aJ().ak().f(ClickGUIModule.class);
    }

    public void AC() {
    }

    public void ao(boolean flag) {
    }

    public void t(int mouseX, int mouseY) {
    }

    public void u(int mouseX, int mouseY) {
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

    protected int bk() {
        return MoonClass_zc.zm().getAccent().value();
    }

    protected boolean AE() {
        return MoonClass_aag.RE;
    }

    protected boolean a(int mouseX, int mouseY, float boundsX, float boundsY, float boundsWidth, float boundsHeight) {
        return mouseX >= boundsX && mouseX <= boundsX + boundsWidth && mouseY >= boundsY && mouseY <= boundsY + boundsHeight;
    }
}
