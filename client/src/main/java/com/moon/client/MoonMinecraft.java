package com.moon.client;

import com.moon.client.account.MoonClass_ah;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfiguration;
import org.tinylog.Logger;

public class MoonMinecraft extends Minecraft {
    public MoonMinecraft(GameConfiguration gameConfig) {
        super(gameConfig);
    }

    @Override
    public void initStream() {
        Logger.info("Starting up Moon Client");
    }

    @Override
    public void aM() {
        new MoonClass_ah().ag();
    }
}
