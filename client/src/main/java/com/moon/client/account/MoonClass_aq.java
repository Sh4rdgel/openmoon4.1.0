package com.moon.client.account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_aq {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("name")
    private String name;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("sessions")
    private Map<String, MoonClass_ar> sessions = new HashMap<>();
}
