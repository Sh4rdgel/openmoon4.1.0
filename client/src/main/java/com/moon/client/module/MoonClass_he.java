package com.moon.client.module;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.client.module.impl.combat.KillAuraModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemSword;

public abstract class MoonClass_he {
    protected static final Minecraft gp = Minecraft.getMinecraft();
    @Accessors(fluent = true)
    @Getter
    @Setter
    protected KillAuraModule gq;

    public abstract void a(NetHandlerPlayClientEvent event);

    public abstract void a(EntityPlayerSPUpdateRiderPositionEvent event);

    public abstract void dW();

    public abstract void disable();

    public abstract void fG();

    public abstract void fH();

    public boolean fI() {
        return gp.thePlayer != null && gp.thePlayer.getHeldItem() != null && gp.thePlayer.getHeldItem().getItem() instanceof ItemSword;
    }

    protected void fJ() {
        int useKeyCode = gp.gameSettings.keyBindUseItem.getKeyCode();
        KeyBinding.setKeyBindState(useKeyCode, true);
    }

    protected void fK() {
        int useKeyCode = gp.gameSettings.keyBindUseItem.getKeyCode();
        KeyBinding.setKeyBindState(useKeyCode, false);
    }
}
