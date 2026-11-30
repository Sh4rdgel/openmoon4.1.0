package com.moon.client.account;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

public class MoonClass_az {
    @Getter
    private final Map<String, String> cookies = new HashMap<>();

    public String bo() {
        StringBuilder cookieBuilder = new StringBuilder();
        this.cookies.forEach((cookieName, cookieValue) -> cookieBuilder.append(cookieName).append("=").append(cookieValue).append("; "));
        return cookieBuilder.toString().trim();
    }
}
