package net.optifine.config;

import net.minecraft.src.Config;

public class RangeListInt {
    private RangeInt[] ranges = new RangeInt[0];

    public RangeListInt() {
    }

    public RangeListInt(RangeInt var1) {
        this.addRange(var1);
    }

    public void addRange(RangeInt var1) {
        this.ranges = (RangeInt[])Config.addObjectToArray(this.ranges, var1);
    }

    public boolean isInRange(int var1) {
        for (RangeInt var5 : this.ranges) {
            if (var5.isInRange(var1)) {
                return true;
            }
        }

        return false;
    }

    public int getCountRanges() {
        return this.ranges.length;
    }

    public RangeInt getRange(int var1) {
        return this.ranges[var1];
    }

    @Override
    public String toString() {
        StringBuilder var1 = new StringBuilder();
        var1.append("[");

        for (int var2 = 0; var2 < this.ranges.length; var2++) {
            RangeInt var3 = this.ranges[var2];
            if (var2 > 0) {
                var1.append(", ");
            }

            var1.append(var3.toString());
        }

        var1.append("]");
        return var1.toString();
    }
}
