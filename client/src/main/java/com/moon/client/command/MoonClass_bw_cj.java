package com.moon.client.command;
import lombok.Setter;
import lombok.experimental.Accessors;

public class MoonClass_bw_cj extends MoonClass_bw<Float> {
    @Accessors(fluent = true)
    @Setter
    private float ch;
    @Accessors(fluent = true)
    @Setter
    private float ci;

    @Override
    public boolean Q(String input) {
        try {
            float parsedValue = Float.parseFloat(input);
            if (!(parsedValue < this.ch) && !(parsedValue > this.ci)) {
                this.value = parsedValue;
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException exception) {
            return false;
        }
    }

    @Override
    public String R(String input) {
        return "[<" + this.ch + "-" + this.ci + ">]";
    }

    @Override
    public AlwaysEnum_bz ce() {
        return AlwaysEnum_bz.SPACE;
    }

    @Override
    public boolean cf() {
        return false;
    }

    public static MoonClass_bx_cc cp() {
        return new MoonClass_bx_cc();
    }
}
