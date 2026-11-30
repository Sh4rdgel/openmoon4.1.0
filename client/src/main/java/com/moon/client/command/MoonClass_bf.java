package com.moon.client.command;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@AllArgsConstructor
public class MoonClass_bf extends MoonClass_bg {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String clientId;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String refreshToken;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String grantType;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String redirectUri;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String scope;

    @Override
    public String bB() {
        String tokenParam = this.grantType.equals("refresh_token") ? "refresh_token" : "code";
        return "client_id="
            + URLEncoder.encode(this.clientId, StandardCharsets.UTF_8)
            + "&"
            + tokenParam
            + "="
            + URLEncoder.encode(this.refreshToken, StandardCharsets.UTF_8)
            + "&grant_type="
            + this.grantType
            + "&redirect_uri="
            + URLEncoder.encode(this.redirectUri, StandardCharsets.UTF_8)
            + "&scope="
            + this.scope;
    }
}
