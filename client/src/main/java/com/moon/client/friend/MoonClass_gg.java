package com.moon.client.friend;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import net.minecraft.entity.player.EntityPlayer;

@RequiredArgsConstructor
public class MoonClass_gg {
    @Accessors(fluent = true)
    @Getter
    @SerializedName("name")
    private final String name;
    @Accessors(fluent = true)
    @Setter
    @Getter
    @SerializedName("alias")
    private String alias = "";

    public boolean a(EntityPlayer player) {
        return player.getName().equals(this.name);
    }
}
