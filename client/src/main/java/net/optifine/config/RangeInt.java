package net.optifine.config;

public class RangeInt {
    private final int min;
    private final int max;

    public RangeInt(int var1, int var2) {
        this.min = Math.min(var1, var2);
        this.max = Math.max(var1, var2);
    }

    public boolean isInRange(int var1) {
        return var1 >= this.min && var1 <= this.max;
    }

    public int getMin() {
        return this.min;
    }

    public int getMax() {
        return this.max;
    }

    @Override
    public String toString() {
        return "min: " + this.min + ", max: " + this.max;
    }
}
