package com.moon.client.friend;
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
public class FriendStore {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("friends")
    private MoonClass_gg[] friends;
}
