package com.moon.client.render;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class MoonClass_uw {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("atlas")
    private MoonClass_uu atlas;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("metrics")
    private MoonClass_uz metrics;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("glyphs")
    private List<MoonClass_ux> glyphs;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("kerning")
    private List<MoonClass_uy> kerning;
}
