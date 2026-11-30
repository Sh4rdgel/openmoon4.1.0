package com.moon.client.module;

import com.moon.client.event.impl.EntityPlayerSPUpdateRiderPositionEvent;
import com.moon.client.event.impl.NetHandlerPlayClientHandleEntityVelocityEvent;
import com.moon.client.module.impl.combat.VelocityModule;
import com.moon.client.util.MoonClass_adh;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public class MoonClass_gl_ic extends MoonClass_gl<VelocityModule> {
    private boolean hb = false;

    public MoonClass_gl_ic() {
        super(VelocityModule.class);
    }

    @Subscribe
    public void a(EntityPlayerSPUpdateRiderPositionEvent event) {
        int jumpKey = ek.gameSettings.keyBindJump.getKeyCode();
        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.BEFORE) {
            if (ek.thePlayer.ticksExisted <= 2) {
                this.hb = false;
            }

            if (ek.thePlayer.getAlwaysRenderNameTagForRender() && ek.thePlayer.onGround && this.hb) {
                KeyBinding.setKeyBindState(jumpKey, true);
            }

            this.hb = false;
        }

        if (event.ds() == EntityPlayerSPUpdateRiderPositionEvent.PreType.POST && ek.currentScreen == null) {
            KeyBinding.setKeyBindState(jumpKey, Keyboard.isKeyDown(jumpKey));
        }

        this.module().ag("Jump");
    }

    @Subscribe
    public void a(NetHandlerPlayClientHandleEntityVelocityEvent event) {
        if (this.hb) {
            this.hb = false;
        } else {
            MoonClass_adh velocity = event.du();
            double motionX = velocity.getX();
            double motionZ = velocity.getZ();
            double horizontalSpeed = Math.hypot(motionX, motionZ);
            if (horizontalSpeed > 0.15 && !event.explosion() && ek.thePlayer.onGround) {
                int jumpKey = ek.gameSettings.keyBindJump.getKeyCode();
                this.hb = true;
            }
        }
    }
}
