package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

public class MoonClass_uy {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("unicode1")
    private int glyphOne;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("unicode2")
    private int glyphTwo;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("advance")
    private float advance;
}
