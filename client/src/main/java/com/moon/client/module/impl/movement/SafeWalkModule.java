package com.moon.client.module.impl.movement;

import com.moon.client.event.impl.EntityMoveEntityEvent2;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.module.CombatEnum_gk;
import com.moon.client.module.Module;
import com.moon.client.setting.MoonClass_yk_yp;
import com.moon.events.subscription.Subscribe;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.BlockPos;
import org.lwjgl.input.Keyboard;

public class SafeWalkModule extends Module {
    private final MoonClass_yk_yp jh = MoonClass_yk_yp.bj("only-if-necessary").b("Only if necessary", true).yK();
    private final MoonClass_yk_yp ji = MoonClass_yk_yp.bj("sneak").b("Sneak", true).yK();

    public SafeWalkModule(String name, String displayName, String description, CombatEnum_gk category) {
        super(name, displayName, description, category);
    }

    @Subscribe
    public void a(EntityMoveEntityEvent2 event) {
        if (!this.ji.value()) {
            if (!this.jh.value()) {
                if (eb.thePlayer.onGround) {
                    event.cP(true);
                }
            } else {
                boolean hasGroundBelow = false;

                for (int depth = 0; depth <= 4; depth++) {
                    BlockPos pos = new BlockPos(eb.thePlayer.posX, eb.thePlayer.posY - depth, eb.thePlayer.posZ);
                    if (!eb.theWorld.isAirBlock(pos)) {
                        hasGroundBelow = true;
                        break;
                    }
                }

                if (!hasGroundBelow && eb.thePlayer.onGround) {
                    event.cP(true);
                }
            }
        }
    }

    @Subscribe
    public void b(MinecraftRunTickEvent4 event) {
        if (event.dn() == MinecraftRunTickEvent4.PreType.PRE && this.ji.value() && eb.thePlayer != null && eb.theWorld != null) {
            if (!this.jh.value()) {
                int sneakKeyCode = eb.gameSettings.keyBindSneak.getKeyCode();
                BlockPos belowPos = new BlockPos(eb.thePlayer.posX, eb.thePlayer.posY - 1.0, eb.thePlayer.posZ);
                KeyBinding.onTick(sneakKeyCode);
                boolean shouldSneak = eb.thePlayer.onGround && eb.theWorld.isAirBlock(belowPos)
                    || Keyboard.isKeyDown(eb.gameSettings.keyBindSneak.getKeyCode()) && eb.currentScreen == null;
                KeyBinding.setKeyBindState(sneakKeyCode, shouldSneak);
                return;
            }

            boolean hasGroundBelow = false;

            for (int depth = 0; depth <= 4; depth++) {
                BlockPos checkPos = new BlockPos(eb.thePlayer.posX, eb.thePlayer.posY - depth, eb.thePlayer.posZ);
                if (!eb.theWorld.isAirBlock(checkPos)) {
                    hasGroundBelow = true;
                    break;
                }
            }

            int fallbackSneakKeyCode = eb.gameSettings.keyBindSneak.getKeyCode();
            KeyBinding.onTick(fallbackSneakKeyCode);
            boolean sneakPressed = !hasGroundBelow && eb.thePlayer.onGround || Keyboard.isKeyDown(eb.gameSettings.keyBindSneak.getKeyCode()) && eb.currentScreen == null;
            KeyBinding.setKeyBindState(fallbackSneakKeyCode, sneakPressed);
        }
    }
}
