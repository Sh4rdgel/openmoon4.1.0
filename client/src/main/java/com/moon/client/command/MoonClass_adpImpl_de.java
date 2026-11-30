package com.moon.client.command;

import com.moon.client.util.MoonClass_adp;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public class MoonClass_adpImpl_de implements MoonClass_adp {
    private static final Minecraft cM = Minecraft.getMinecraft();

    @Override
    public String content() {
        String statusText = "In menu";
        ServerData serverData = cM.getCurrentServerData();
        if (!cM.isConnectedToRealms()) {
            if (cM.isSingleplayer()) {
                statusText = "In single-player";
            } else if (cM.thePlayer != null && cM.theWorld != null && serverData != null) {
                statusText = "Playing on " + serverData.serverIP;
            }
        }

        return statusText;
    }
}
