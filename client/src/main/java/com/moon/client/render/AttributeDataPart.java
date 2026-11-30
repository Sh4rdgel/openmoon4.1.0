package com.moon.client.render;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@EqualsAndHashCode
@ToString
public class AttributeDataPart {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private String _name;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int size;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private ByteEnum_qn dataType;

    public String name() {
        return this._name;
    }
}
