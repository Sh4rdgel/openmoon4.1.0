package com.moon.client.util;

import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class MoonClass_ace {
    private static final Minecraft Zh = Minecraft.getMinecraft();
    private static final MiniMessage Zi = MiniMessage.miniMessage();
    private static final GsonComponentSerializer Zj = GsonComponentSerializer.colorDownsamplingGson();

    public static void ci(String message) {
        String formatted = "<aqua><bold>Moon Client</bold><aqua> <gray><bold>»</bold> <white>" + message;
        Minecraft.getMinecraft().h(() -> {
            if (Zh.thePlayer != null) {
                Zh.thePlayer.addChatMessage(IChatComponent.Serializer.jsonToComponent(Zj.serialize(Zi.deserialize(formatted))));
            }
        });
    }

    public static void cj(String message) {
        String formatted = "<aqua><bold>IRC</bold><aqua> <gray><bold>»</bold> <white>" + message;
        Minecraft.getMinecraft().h(() -> {
            if (Zh.thePlayer != null) {
                Zh.thePlayer.addChatMessage(IChatComponent.Serializer.jsonToComponent(Zj.serialize(Zi.deserialize(formatted))));
            }
        });
    }

    public static void ck(String message) {
        String formatted = "§b§lMoon Client §7§l» §f" + message;
        Minecraft.getMinecraft().h(() -> {
            if (Zh.thePlayer != null) {
                Zh.thePlayer.addChatMessage(new ChatComponentText(formatted));
            }
        });
    }
}
