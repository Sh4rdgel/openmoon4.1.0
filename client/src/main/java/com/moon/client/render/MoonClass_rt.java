package com.moon.client.render;

public class MoonClass_rt implements MoonClass_rv<Integer> {
    public Integer aF(String rawValue) {
        return Integer.parseInt(rawValue.trim().replace(" ", ""));
    }
}
