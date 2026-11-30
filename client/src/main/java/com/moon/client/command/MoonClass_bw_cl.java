package com.moon.client.command;

public class MoonClass_bw_cl extends MoonClass_bw<String> {
    @Override
    public boolean Q(String input) {
        return false;
    }

    @Override
    public boolean b(String[] args) {
        this.value = String.join(" ", args);
        return true;
    }

    @Override
    public String R(String input) {
        return "[<message>]";
    }

    @Override
    public AlwaysEnum_bz ce() {
        return AlwaysEnum_bz.SPACE;
    }

    @Override
    public boolean cf() {
        return true;
    }

    public static MoonClass_bx_ce cr() {
        return new MoonClass_bx_ce();
    }
}
