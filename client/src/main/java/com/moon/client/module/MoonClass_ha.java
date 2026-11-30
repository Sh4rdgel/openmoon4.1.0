package com.moon.client.module;
import lombok.Getter;

public class MoonClass_ha {
    @Getter
    private double gi;
    @Getter
    private double gj;

    public double o(double amount) {
        amount = Math.min(this.gj, amount);
        double wholeUnits = this.b(amount, 0.0);
        this.gj -= amount;
        return wholeUnits;
    }

    public double b(double value, double ratio) {
        double whole = Math.floor(value);
        double fraction = value - whole;
        this.gj += fraction * ratio;
        fraction -= fraction * ratio;
        this.gi += fraction * (1.0 - ratio);
        return whole + this.fC();
    }

    public double fC() {
        double whole = Math.floor(this.gi);
        this.gi -= whole;
        return whole;
    }
}
