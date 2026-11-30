package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_ar {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("kills")
    private int kills;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("deaths")
    private int deaths;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("playTime")
    private long playTime;
}
