package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
public class MoonClass_be {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("Properties")
    private MoonClass_be.Inner_a properties;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("RelyingParty")
    private String relyingParty;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("TokenType")
    private String tokenType;

    @AllArgsConstructor
    public static class Inner_a {
        @Accessors(fluent = true)
        @Getter
        @Setter
        @SerializedName("UserTokens")
        private String[] userTokens;
        @Accessors(fluent = true)
        @Getter
        @Setter
        @SerializedName("SandboxId")
        private String sandboxId;

    }
}
