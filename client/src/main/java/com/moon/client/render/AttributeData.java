package com.moon.client.render;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.util.Arrays;

@EqualsAndHashCode
@ToString
public class AttributeData {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String path;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private AttributeDataPart[] data;
}
