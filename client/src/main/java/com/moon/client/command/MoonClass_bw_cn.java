package com.moon.client.command;

public class MoonClass_bw_cn extends MoonClass_bw<String> {
    public static MoonClass_bx_cg ct() {
        return new MoonClass_bx_cg();
    }

    @Override
    public boolean Q(String input) {
        this.value = input;
        return true;
    }

    @Override
    public String R(String input) {
        return "[<text>]";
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
