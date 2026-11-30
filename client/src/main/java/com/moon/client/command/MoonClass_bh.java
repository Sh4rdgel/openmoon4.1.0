package com.moon.client.command;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
@NoArgsConstructor
public class MoonClass_bh {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("access_token")
    private String accessToken;
}
