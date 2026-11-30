package com.moon.client.command;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
@NoArgsConstructor
public class MoonClass_bi {
    @Accessors(fluent = true)
    @Getter
    @SerializedName("id")
    private String id;
    @Accessors(fluent = true)
    @Getter
    @SerializedName("name")
    private String name;
}
