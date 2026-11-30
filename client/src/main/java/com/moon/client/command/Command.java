package com.moon.client.command;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

@RequiredArgsConstructor
public abstract class Command {
    protected static final Minecraft bV = Minecraft.getMinecraft();
    private static final TaggedLogger bW = Logger.tag("command");
    @Getter
    private final String bX;
    @Getter
    private final String description;
    @Getter
    private final String[] bY;
    @Getter
    private final List<MoonClass_bw<?>> bZ = new ArrayList<>();

    public abstract CommandExecutionResult bS();

    public void bT() {
        for (Field field : this.getClass().getDeclaredFields()) {
            try {
                field.setAccessible(true);
                if (field.get(this) instanceof MoonClass_bw argument) {
                    this.bZ.add(argument);
                }
            } catch (IllegalAccessException exception) {
                bW.error("Error while resolving arguments in object " + this, new Object[]{exception});
            }
        }
    }

    public List<MoonClass_bw<?>> bU() {
        return this.bZ.stream().filter(MoonClass_bw::ch).collect(Collectors.toList());
    }
}
