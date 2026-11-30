package com.moon.client.script.api;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.hud.MoonClass_nl;
import com.moon.client.module.impl.combat.KillAuraModule;
import com.moon.client.util.MoonClass_ace;
import com.moon.client.util.MoonClass_acv;
import com.moon.scripting.api.functions.ClientFunctions;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ClientFunctionsImpl implements ClientFunctions {
    private static final Minecraft Oq = Minecraft.getMinecraft();
    private static final Map<String, String> Or = new HashMap<>();
    private KillAuraModule gq;
    private MoonClass_nl bg;

    @Override
    public void print(String message) {
        for (String code : Or.keySet()) {
            String tag = Or.get(code);
            message = message.replaceAll(code, tag);
        }

        MoonClass_ace.ci(message);
    }

    @Override
    public void message(String message) {
        if (Oq.thePlayer != null) {
            Oq.thePlayer.cD(message);
        }
    }

    @Override
    public void set_timer_speed(double speed) {
        Minecraft.getMinecraft().timer.timerSpeed = (float)speed;
    }

    @Override
    public void force_effects_redraw() {
        if (this.bg == null) {
            this.bg = MoonClass_ah.aJ().bg();
        }

        this.bg.getVS().pJ();
        this.bg.getVR().ua(true);
    }

    @Override
    public boolean is_key_down(int keyCode) {
        return Keyboard.isKeyDown(keyCode);
    }

    @Override
    public boolean is_mouse_down(int button) {
        return Mouse.isButtonDown(button);
    }

    @Override
    public int fps() {
        return Minecraft.getDebugFPS();
    }

    @Override
    public long time() {
        return System.currentTimeMillis();
    }

    @Override
    public int current_kill_aura_target() {
        if (this.gq == null) {
            this.gq = MoonClass_ah.aJ().ak().f(KillAuraModule.class);
        }

        return this.gq.getFB_2().getTarget() == null ? -1 : this.gq.getFB_2().getTarget().getMaxFallHeight();
    }

    @Override
    public float get_scaled_width() {
        return MoonClass_acv.getAaf().getScaledWidth();
    }

    @Override
    public float get_scaled_height() {
        return MoonClass_acv.getAaf().getScaledHeight();
    }

    @Override
    public float get_width() {
        return Oq.displayWidth;
    }

    @Override
    public float get_height() {
        return Oq.displayHeight;
    }

    static {
        Or.put("§0", "<black>");
        Or.put("§1", "<dark_blue>");
        Or.put("§2", "<dark_green>");
        Or.put("§3", "<dark_aqua>");
        Or.put("§4", "<dark_red>");
        Or.put("§5", "<dark_purple>");
        Or.put("§6", "<gold>");
        Or.put("§7", "<gray>");
        Or.put("§8", "<dark_gray>");
        Or.put("§9", "<blue>");
        Or.put("§a", "<green>");
        Or.put("§b", "<aqua>");
        Or.put("§c", "<red>");
        Or.put("§d", "<light_purple>");
        Or.put("§e", "<yellow>");
        Or.put("§f", "<white>");
        Or.put("§k", "<obfuscated>");
        Or.put("§l", "<bold>");
        Or.put("§m", "<strikethrough>");
        Or.put("§n", "<underline>");
        Or.put("§o", "<italic>");
        Or.put("§r", "<reset>");
    }
}
