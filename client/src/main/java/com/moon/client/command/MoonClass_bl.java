package com.moon.client.command;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
@NoArgsConstructor
public class MoonClass_bl {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("Token")
    private String token;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("DisplayClaims")
    private MoonClass_bl.Inner_a displayClaims;

    @AllArgsConstructor
    @NoArgsConstructor
    public static class Inner_a {
        @Accessors(fluent = true)
        @Getter
        @Setter
        @SerializedName("xui")
        private MoonClass_bl.Inner_a.Inner_aInner[] xui;

        @AllArgsConstructor
        @NoArgsConstructor
        public static class Inner_aInner {
            @Accessors(fluent = true)
            @Getter
            @Setter
            @SerializedName("uhs")
            private String uhs;

        }
    }
}
