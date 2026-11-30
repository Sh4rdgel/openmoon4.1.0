package com.moon.client.friend;
import lombok.Getter;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.event.impl.MinecraftRunTickEvent4;
import com.moon.client.util.MoonClass_ace;
import com.moon.events.subscription.Subscribe;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class MoonClass_gh {
    private static final Gson dY = new GsonBuilder().setPrettyPrinting().create();
    @Getter
    private final Map<String, MoonClass_gg> dZ = new HashMap<>();
    @Getter
    private final Map<EntityPlayer, MoonClass_gg> ea = new HashMap<>();

    public void f(File directory) {
        File friendsDir = new File(directory, "friends");
        if (!friendsDir.exists()) {
            friendsDir.mkdirs();
        }

        File friendsFile = new File(friendsDir, "friends.json");
        if (!friendsFile.exists()) {
            MoonClass_ah.aJ().ai().info("No friends file was detected, skipping");
        } else {
            try (FileReader reader = new FileReader(friendsFile)) {
                FriendStore friendStore = dY.fromJson(reader, FriendStore.class);
                if (friendStore != null && friendStore.friends() != null) {
                    for (MoonClass_gg friend : friendStore.friends()) {
                        if (friend != null && friend.name() != null) {
                            this.dZ.put(friend.name(), friend);
                        }
                    }
                } else {
                    MoonClass_ah.aJ().ai().warn("Friends file contains no friends, skipping");
                }
            } catch (Exception exception) {
                MoonClass_ah.aJ().ai().error(exception, "Failed to load friends");
            }
        }
    }

    public void g(File directory) {
        File friendsDir = new File(directory, "friends");
        if (!friendsDir.exists()) {
            friendsDir.mkdirs();
        }

        File friendsFile = new File(friendsDir, "friends.json");
        String json = dY.toJson(new FriendStore(this.dZ.values().toArray(new MoonClass_gg[0])));

        try {
            Files.writeString(friendsFile.toPath(), json, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Failed to save friends", new Object[]{exception});
        }
    }

    public void f(String name, String alias) {
        if (this.dZ.containsKey(name)) {
            MoonClass_ace.ci("<red>A friend with the given name already exists!");
        } else {
            MoonClass_gg friend = new MoonClass_gg(name);
            if (!alias.isEmpty()) {
                friend.alias(alias);
            }

            this.dZ.put(name, friend);
            this.ea.clear();
        }
    }

    public void remove(String name) {
        if (!this.dZ.containsKey(name)) {
            MoonClass_ace.ci("<red>The provided friend does not exist!");
        } else {
            this.dZ.remove(name);
            this.ea.clear();
        }
    }

    @Subscribe
    public void a(MinecraftRunTickEvent4 event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (event.dn() == MinecraftRunTickEvent4.PreType.POST && mc.thePlayer != null && mc.thePlayer.ticksExisted <= 1) {
            this.ea.clear();
        }
    }

    public MoonClass_gg b(EntityPlayer player) {
        if (this.ea.containsKey(player)) {
            return this.ea.get(player);
        }

        for (MoonClass_gg friend : this.dZ.values()) {
            if (player.getName().equals(friend.name())) {
                this.ea.put(player, friend);
                return friend;
            }
        }

        this.ea.put(player, null);
        return null;
    }

    public boolean c(EntityPlayer player) {
        if (this.ea.containsKey(player)) {
            return this.ea.get(player) != null;
        }

        for (MoonClass_gg friend : this.dZ.values()) {
            if (player.getName().equals(friend.name())) {
                this.ea.put(player, friend);
                return true;
            }
        }

        this.ea.put(player, null);
        return false;
    }
}
