package com.moon.client.hud;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moon.client.account.MoonClass_ah;
import com.moon.client.module.impl.visual.HUDModule;
import com.moon.client.via.MoonClass_qg;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import net.minecraft.client.Minecraft;

@RequiredArgsConstructor
public abstract class MoonClass_ol {
    protected static final Minecraft yC = Minecraft.getMinecraft();
    private static final Gson yD = new GsonBuilder().setPrettyPrinting().create();
    @Accessors(fluent = true)
    @Getter
    private final String yE;
    @Accessors(fluent = true)
    @Getter
    protected final HUDModule yF;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yG;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yH;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yI;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float yJ;

    public void g(File directory) {
        File dataFile = new File(directory, this.yE + ".json");
        String json = yD.toJson(new DraggableComponentData(this.x, this.y));

        try {
            Files.writeString(dataFile.toPath(), json, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException exception) {
            MoonClass_ah.aJ().ai().error("Failed to save component data of " + this.yE, new Object[]{exception});
        }
    }

    public void f(File directory) {
        File dataFile = new File(directory, this.yE + ".json");
        if (!dataFile.exists()) {
            MoonClass_ah.aJ().ai().info("Failed to load component data of " + this.yE + " as the component does not exist!");
        } else {
            try {
                DraggableComponentData componentData = yD.fromJson(new FileReader(dataFile), DraggableComponentData.class);
                this.x = componentData.x();
                this.y = componentData.y();
            } catch (FileNotFoundException exception) {
                MoonClass_ah.aJ().ai().error("Failed to load component data of " + this.yE, new Object[]{exception});
            }
        }
    }

    public abstract void e(MoonClass_qg renderer);

    public abstract void f(MoonClass_qg renderer);

    public abstract void g(MoonClass_qg renderer);

    public abstract void h(MoonClass_qg renderer);

    public abstract void qJ();

    public abstract DraggableComponentProperties qK();

    public abstract boolean qL();
}
