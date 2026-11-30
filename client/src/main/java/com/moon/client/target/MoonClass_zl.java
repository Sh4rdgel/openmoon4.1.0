package com.moon.client.target;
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

public class MoonClass_zl {
    private static final Gson PF = new GsonBuilder().setPrettyPrinting().create();
    @Getter
    private final Map<String, MoonClass_zk> PG = new HashMap<>();
    @Getter
    private final Map<EntityPlayer, MoonClass_zk> PH = new HashMap<>();

    public void f(File baseDir) {
        File targetsDir = new File(baseDir, "targets");
        if (!targetsDir.exists()) {
            targetsDir.mkdirs();
        }

        File targetsFile = new File(targetsDir, "targets.json");
        if (!targetsFile.exists()) {
            MoonClass_ah.aJ().ai().info("No targets file was detected, skipping");
        } else {
            try {
                TargetStore store = PF.fromJson(new FileReader(targetsFile), TargetStore.class);

                for (MoonClass_zk target : store.targets()) {
                    this.PG.put(target.name(), target);
                }
            } catch (Exception exception) {
                MoonClass_ah.aJ().ai().error("Failed to load targets", new Object[]{exception});
            }
        }
    }

    public void g(File baseDir) {
        File targetsDir = new File(baseDir, "targets");
        if (!targetsDir.exists()) {
            targetsDir.mkdirs();
        }

        File targetsFile = new File(targetsDir, "targets.json");
        String json = PF.toJson(new TargetStore(this.PG.values().toArray(new MoonClass_zk[0])));

        try {
            Files.writeString(targetsFile.toPath(), json, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Failed to save targets", new Object[]{exception});
        }
    }

    public void bM(String name) {
        if (this.PG.containsKey(name)) {
            MoonClass_ace.ci("<red>A target with the given name already exists!");
        } else {
            MoonClass_zk target = new MoonClass_zk(name);
            this.PG.put(name, target);
            this.PH.clear();
        }
    }

    public void remove(String name) {
        if (!this.PG.containsKey(name)) {
            MoonClass_ace.ci("<red>The provided target does not exist!");
        } else {
            this.PG.remove(name);
            this.PH.clear();
        }
    }

    @Subscribe
    public void a(MinecraftRunTickEvent4 event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (event.dn() == MinecraftRunTickEvent4.PreType.POST && mc.thePlayer != null && mc.thePlayer.ticksExisted <= 1) {
            this.PH.clear();
        }
    }

    public MoonClass_zk h(EntityPlayer player) {
        if (this.PH.containsKey(player)) {
            return this.PH.get(player);
        }

        for (MoonClass_zk target : this.PG.values()) {
            if (player.getName().equals(target.name())) {
                this.PH.put(player, target);
                return target;
            }
        }

        this.PH.put(player, null);
        return null;
    }

    public boolean i(EntityPlayer player) {
        if (this.PH.containsKey(player)) {
            return this.PH.get(player) != null;
        }

        for (MoonClass_zk target : this.PG.values()) {
            if (player.getName().equals(target.name())) {
                this.PH.put(player, target);
                return true;
            }
        }

        this.PH.put(player, null);
        return false;
    }
}
