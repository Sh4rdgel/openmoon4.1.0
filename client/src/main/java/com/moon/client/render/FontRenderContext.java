package com.moon.client.render;

import java.util.Arrays;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Generated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@AllArgsConstructor(access = AccessLevel.PACKAGE)
public class FontRenderContext {
    protected static final char IL = '§';
    private static final int[] IM = new int[32];
    @Accessors(fluent = true)
    @Getter
    private final FontColorState IO = new FontColorState();
    @Accessors(fluent = true)
    @Getter
    private final char[] IP;
    @Accessors(fluent = true)
    @Getter
    private final int IQ;
    @Accessors(fluent = true)
    @Getter
    private int IR;
    private int JU;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean IS;

    public boolean am(int index) {
        if (this.IR == 0) {
            this.IR = this.IQ;
        }

        char currentChar = this.IP[index];
        if (currentChar == 167 && index + 1 < this.IP.length) {
            int formatIndex = "0123456789abcdefklmnor".indexOf(this.IP[index + 1]);
            if (formatIndex < 16) {
                this.IO.obfuscated(false);
                this.IO.bold(false);
                this.IO.strikethrough(false);
                this.IO.underlined(false);
                this.IO.italic(false);
                if (formatIndex < 0) {
                    formatIndex = 15;
                }

                this.JU = formatIndex;
                this.IR = k(formatIndex, this.IQ);
            } else {
                switch (formatIndex) {
                    case 16:
                        this.IO.obfuscated(true);
                        break;
                    case 17:
                        this.IO.bold(true);
                        break;
                    case 18:
                        this.IO.strikethrough(true);
                        break;
                    case 19:
                        this.IO.underlined(true);
                        break;
                    case 20:
                        this.IO.italic(true);
                        break;
                    case 21:
                        this.IR = this.IQ;
                        this.JU = -1;
                        this.IO.si();
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static int k(int colorIndex, int baseColor) {
        int alpha = baseColor >> 24 & 0xFF;
        return IM[colorIndex] + (alpha << 24);
    }

    @Generated
    private static int wu() {
        return -1;
    }

    @Generated
    public static FontRenderContext.FontRenderContextBuilder builder() {
        return new FontRenderContext.FontRenderContextBuilder();
    }

    @Generated
    public int colorCode() {
        return this.JU;
    }

    static {
        for (int index = 0; index < 32; index++) {
            int offset = (index >> 3 & 1) * 85;
            int red = (index >> 2 & 1) * 170 + offset;
            int green = (index >> 1 & 1) * 170 + offset;
            int blue = (index & 1) * 170 + offset;
            if (index == 6) {
                red += 85;
            }

            if (index >= 16) {
                red /= 4;
                green /= 4;
                blue /= 4;
            }

            IM[index] = (red & 0xFF) << 16 | (green & 0xFF) << 8 | blue & 0xFF;
        }
    }

    @NoArgsConstructor(access = AccessLevel.PACKAGE)
    @Generated
    public static class FontRenderContextBuilder {
        @Accessors(fluent = true)
        @Setter
        @Generated
        private char[] IP;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private int initialColor;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private int renderedColor;
        @Generated
        private boolean JW;
        @Generated
        private int JX;
        @Accessors(fluent = true)
        @Setter
        @Generated
        private boolean applyColorCodes;

        @Generated
        public FontRenderContext.FontRenderContextBuilder ap(int colorCode) {
            this.JX = colorCode;
            this.JW = true;
            return this;
        }

        @Generated
        public FontRenderContext build() {
            int resolvedColorCode = this.JX;
            if (!this.JW) {
                resolvedColorCode = FontRenderContext.wu();
            }

            return new FontRenderContext(this.IP, this.initialColor, this.renderedColor, resolvedColorCode, this.applyColorCodes);
        }

        @Generated
        @Override
        public String toString() {
            return "FontRenderContext.FontRenderContextBuilder(characters="
                + Arrays.toString(this.IP)
                + ", initialColor="
                + this.initialColor
                + ", renderedColor="
                + this.renderedColor
                + ", colorCode$value="
                + this.JX
                + ", applyColorCodes="
                + this.applyColorCodes
                + ")";
        }
    }
}
