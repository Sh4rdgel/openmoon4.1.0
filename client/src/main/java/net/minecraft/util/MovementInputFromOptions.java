package net.minecraft.util;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.gtEvent2;
import net.minecraft.client.settings.GameSettings;

public class MovementInputFromOptions extends MovementInput {
    private final GameSettings gameSettings;

    public MovementInputFromOptions(GameSettings gameSettingsIn) {
        this.gameSettings = gameSettingsIn;
    }

    @Override
    public void updatePlayerMoveState() {
        this.moveStrafe = 0.0F;
        this.moveForward = 0.0F;
        if (this.gameSettings.keyBindForward.isKeyDown()) {
            this.moveForward++;
        }

        if (this.gameSettings.keyBindBack.isKeyDown()) {
            this.moveForward--;
        }

        if (this.gameSettings.keyBindLeft.isKeyDown()) {
            this.moveStrafe++;
        }

        if (this.gameSettings.keyBindRight.isKeyDown()) {
            this.moveStrafe--;
        }

        this.jump = this.gameSettings.keyBindJump.isKeyDown();
        this.sneak = this.gameSettings.keyBindSneak.isKeyDown();
        if (this.sneak) {
            gtEvent2 sneakEvent = new gtEvent2(gtEvent2.SneakingType.SNEAKING);
            MoonClass_ah.aJ().aj().publish(sneakEvent);
            if (!sneakEvent.cP()) {
                this.moveStrafe = (float)(this.moveStrafe * 0.3);
                this.moveForward = (float)(this.moveForward * 0.3);
            }
        }
    }
}
