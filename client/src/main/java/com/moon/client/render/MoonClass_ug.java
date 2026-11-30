package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

public class MoonClass_ug {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("id")
    private int id;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("x")
    private int x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("y")
    private int y;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("w")
    private int w;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("h")
    private int h;
}
