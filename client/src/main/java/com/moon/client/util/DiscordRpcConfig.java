package com.moon.client.util;
import lombok.Builder;
import lombok.Getter;

@Builder
public class DiscordRpcConfig {
    @Getter
    private final long applicationId;
    @Getter
    private final MoonClass_adp state;
    @Getter
    private final MoonClass_adp description;
    @Getter
    private MoonClass_ado bigImage;
    @Getter
    private MoonClass_ado smallImage;
    @Getter
    private boolean autoRefresh;
    @Getter
    private int refreshInterval;
}
