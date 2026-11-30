package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import javax.annotation.Nullable;

public class MoonClass_ux {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("unicode")
    private int unicode;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("advance")
    private float advance;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("planeBounds")
    @Nullable
    private MoonClass_uv plane;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("atlasBounds")
    @Nullable
    private MoonClass_uv atlas;
}
