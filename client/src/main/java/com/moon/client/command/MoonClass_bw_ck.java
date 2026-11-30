package com.moon.client.command;
import lombok.Setter;
import lombok.experimental.Accessors;

public class MoonClass_bw_ck extends MoonClass_bw<Integer> {
    @Accessors(fluent = true)
    @Setter
    private int cj;
    @Accessors(fluent = true)
    @Setter
    private int ck;

    public static MoonClass_bx_cd cq() {
        return new MoonClass_bx_cd();
    }

    @Override
    public boolean Q(String input) {
        try {
            int parsedValue = Integer.parseInt(input);
            if (parsedValue >= this.cj && parsedValue <= this.ck) {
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
        return "[<" + this.cj + "-" + this.ck + ">]";
    }

    @Override
    public AlwaysEnum_bz ce() {
        return AlwaysEnum_bz.SPACE;
    }

    @Override
    public boolean cf() {
        return false;
    }
}
