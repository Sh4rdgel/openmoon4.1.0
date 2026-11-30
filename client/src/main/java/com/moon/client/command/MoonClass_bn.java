package com.moon.client.command;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@AllArgsConstructor
public class MoonClass_bn {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String xAccessToken;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String accessToken;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String refreshToken;
}
