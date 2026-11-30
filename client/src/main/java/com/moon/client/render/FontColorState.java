package com.moon.client.render;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@EqualsAndHashCode
@ToString
public class FontColorState {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean bold;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean italic;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean obfuscated;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean strikethrough;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean underlined;

    public void si() {
        this.bold = false;
        this.italic = false;
        this.obfuscated = false;
        this.strikethrough = false;
        this.underlined = false;
    }
}
