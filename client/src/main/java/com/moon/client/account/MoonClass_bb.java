package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
public class MoonClass_bb {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("identityToken")
    private String identityToken;
}
