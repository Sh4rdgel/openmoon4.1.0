package com.moon.client.hud;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import com.google.gson.annotations.SerializedName;

@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
public class DraggableComponentData {
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("x")
    private float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @SerializedName("y")
    private float y;
}
