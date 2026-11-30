package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
@NoArgsConstructor
public class MoonClass_bc {
    @Getter
    @SerializedName("profileName")
    private String profileName;
}
