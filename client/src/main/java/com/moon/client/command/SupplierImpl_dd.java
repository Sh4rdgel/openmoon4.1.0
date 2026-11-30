package com.moon.client.command;

import java.util.function.Supplier;

public class SupplierImpl_dd implements Supplier<String> {
    public String get() {
        return "Playing with Moon 4.0/" + "0b672c3ec40805934667bbdd5bae53bbe0189f10".substring(0, 7);
    }
}
