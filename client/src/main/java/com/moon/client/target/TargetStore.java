package com.moon.client.target;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class TargetStore {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("targets")
    private MoonClass_zk[] targets;
}
