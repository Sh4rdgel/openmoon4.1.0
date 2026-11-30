package com.moon.client.render;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_vr {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("name")
    private String name;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("scriptPath")
    private String scriptPath;
}
