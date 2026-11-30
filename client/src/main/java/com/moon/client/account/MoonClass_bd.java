package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
public class MoonClass_bd {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("Properties")
    private MoonClass_bd.Inner_a properties;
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
        @SerializedName("AuthMethod")
        private String authMethod;
        @Accessors(fluent = true)
        @Getter
        @Setter
        @SerializedName("SiteName")
        private String siteName;
        @Accessors(fluent = true)
        @Getter
        @Setter
        @SerializedName("RpsTicket")
        private String rpsTicket;

    }
}
