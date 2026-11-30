package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

public class MoonClass_uz {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("emSize")
    private float emSize;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("lineHeight")
    private float lineHeight;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("ascender")
    private float ascender;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("descender")
    private float descender;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("underlineY")
    private float underlineY;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("underlineThickness")
    private float underlineThickness;

    public float xh() {
        return this.lineHeight + this.descender + this.underlineY / 2.0F;
    }
}
