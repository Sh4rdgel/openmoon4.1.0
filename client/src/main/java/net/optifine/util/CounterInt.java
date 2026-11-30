package net.optifine.util;

public class CounterInt {
    private final int startValue;
    private int value;

    public CounterInt(int var1) {
        this.startValue = var1;
        this.value = var1;
    }

    public synchronized int getValue() {
        return this.value++;
    }

    public synchronized void reset() {
        this.value = this.startValue;
    }

    public int nextValue() {
        return this.value;
    }
}
