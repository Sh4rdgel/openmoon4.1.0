package com.moon.client.ui;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.util.MoonClass_adg;
import java.util.function.Consumer;

@RequiredArgsConstructor
public class MoonClass_abt {
    private static final float Xw = 10.0F;
    public static final float Xx = 4.0F;
    @Accessors(fluent = true)
    @Getter
    private final Consumer<MoonClass_adg> Xy;
    @Accessors(fluent = true)
    @Getter
    private final boolean Xz;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float x;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private float y;

    public void jy() {
        this.Xy.accept(new MoonClass_adg(this.x, this.y));
    }

    public boolean I(int mouseX, int mouseY) {
        return this.a(mouseX, mouseY, this.x - 10.0F, this.y - 10.0F, 20.0F, 20.0F);
    }

    private boolean a(int mouseX, int mouseY, float rectX, float rectY, float width, float height) {
        return mouseX >= rectX && mouseX <= rectX + width && mouseY >= rectY && mouseY <= rectY + height;
    }
}
