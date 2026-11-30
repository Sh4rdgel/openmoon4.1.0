package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_aq_at extends MoonClass_aq {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("refreshToken")
    private String refreshToken;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("accessToken")
    private String accessToken;
}
