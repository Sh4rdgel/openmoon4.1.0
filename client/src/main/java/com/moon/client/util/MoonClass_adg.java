package com.moon.client.util;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_adg {
    @Accessors(fluent = true)
    @Getter
    private float x;
    @Accessors(fluent = true)
    @Getter
    private float y;

    @Override
    public boolean equals(Object obj) {
        return !(obj instanceof MoonClass_adg other) ? false : this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }

    public MoonClass_adg cz(float x) {
        this.x = x;
        return this;
    }

    public MoonClass_adg cA(float y) {
        this.y = y;
        return this;
    }

    public MoonClass_adg w(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public MoonClass_adg x(float dx, float dy) {
        this.x += dx;
        this.y += dy;
        return this;
    }

    public MoonClass_adg g(MoonClass_adg other) {
        this.w(other.x(), other.y());
        return this;
    }

    public MoonClass_adg clone() {
        return new MoonClass_adg(this.x, this.y);
    }

    public double h(MoonClass_adg other) {
        return Math.sqrt(this.i(other));
    }

    public double EX() {
        return Math.sqrt(this.EY());
    }

    public double EY() {
        return this.x * this.x + this.y * this.y;
    }

    public double i(MoonClass_adg other) {
        double dxSquared = (this.x - other.x) * (this.x - other.x);
        double dySquared = (this.y - other.y) * (this.y - other.y);
        return dxSquared + dySquared;
    }

    @Override
    public String toString() {
        return "x: " + this.x + ", y: " + this.y;
    }

    public String EZ() {
        return String.format("x: %.5f y: %.5f", this.x, this.y);
    }

    public MoonClass_adg j(MoonClass_adg other) {
        return new MoonClass_adg(this.x - other.x, this.y - other.y);
    }

    public MoonClass_adg k(MoonClass_adg other) {
        return new MoonClass_adg(this.x - other.x, this.y - other.y);
    }

    public MoonClass_adg ba(int scale) {
        return new MoonClass_adg(this.x * scale, this.y * scale);
    }

    public MoonClass_adg cB(float scale) {
        return new MoonClass_adg(this.x * scale, this.y * scale);
    }

    public MoonClass_adg l(MoonClass_adg other) {
        return new MoonClass_adg(this.x + other.x, this.y + other.y);
    }
}
