package net.optifine.player;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import net.minecraft.src.Config;
import net.optifine.http.IFileDownloadListener;

public class PlayerConfigurationReceiver implements IFileDownloadListener {
    private String player = null;

    public PlayerConfigurationReceiver(String var1) {
        this.player = var1;
    }

    @Override
    public void fileDownloadFinished(String var1, byte[] var2, Throwable var3) {
        if (var2 != null) {
            try {
                String var4 = new String(var2, StandardCharsets.US_ASCII);
                JsonElement var5 = JsonParser.parseString(var4);
                PlayerConfigurationParser var6 = new PlayerConfigurationParser(this.player);
                PlayerConfiguration var7 = var6.parsePlayerConfiguration(var5);
                if (var7 != null) {
                    var7.setInitialized(true);
                    PlayerConfigurations.setPlayerConfiguration(this.player, var7);
                }
            } catch (Exception var8) {
                Config.warn("Error parsing configuration: " + var1 + ", " + var8.getClass().getName() + ": " + var8.getMessage());
            }
        }
    }
}
