package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

public class MoonClass_uu {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("type")
    private String type;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("distanceRange")
    private float distanceRange;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("size")
    private float size;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("width")
    private float width;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("height")
    private float height;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("yOrigin")
    private String yOrigin;
}
