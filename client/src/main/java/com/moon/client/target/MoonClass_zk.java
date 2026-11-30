package com.moon.client.target;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import net.minecraft.entity.player.EntityPlayer;

@RequiredArgsConstructor
public class MoonClass_zk {
    @Accessors(fluent = true)
    @Getter
    @SerializedName("name")
    private final String name;

    public boolean a(EntityPlayer player) {
        return player.getName().equals(this.name);
    }
}
