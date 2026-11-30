package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

public class MoonClass_uv {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("left")
    private float left;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("top")
    private float top;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("right")
    private float right;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("bottom")
    private float bottom;
}
