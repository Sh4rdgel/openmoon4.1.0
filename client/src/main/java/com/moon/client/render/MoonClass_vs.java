package com.moon.client.render;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_vs {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("scripts")
    private List<MoonClass_vr> scripts;
}
