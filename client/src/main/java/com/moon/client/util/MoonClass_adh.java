package com.moon.client.util;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

@NoArgsConstructor
@AllArgsConstructor
public class MoonClass_adh {
    @Getter
    public double x;
    @Getter
    public double y;
    @Getter
    public double z;

    public MoonClass_adh G(double x) {
        this.x = x;
        return this;
    }

    public MoonClass_adh H(double y) {
        this.y = y;
        return this;
    }

    public MoonClass_adh I(double z) {
        this.z = z;
        return this;
    }

    public MoonClass_adh f(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }

    public MoonClass_adh g(double dx, double dy, double dz) {
        this.x += dx;
        this.y += dy;
        this.z += dz;
        return this;
    }

    public MoonClass_adh h(double scaleX, double scaleY, double scaleZ) {
        this.x *= scaleX;
        this.y *= scaleY;
        this.z *= scaleZ;
        return this;
    }

    public MoonClass_adh J(double scaleY) {
        this.y *= scaleY;
        return this;
    }

    public MoonClass_adh d(double scaleX, double scaleZ) {
        this.x *= scaleX;
        this.z *= scaleZ;
        return this;
    }

    public double b(MoonClass_adh other) {
        return Math.sqrt(this.c(other));
    }

    public double Fa() {
        return Math.sqrt(this.EY());
    }

    public double Fb() {
        return this.x * this.x + this.z * this.z;
    }

    public double EX() {
        return Math.sqrt(this.EY());
    }

    public double EY() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }

    public double c(MoonClass_adh other) {
        double dxSquared = (this.x - other.x) * (this.x - other.x);
        double dySquared = (this.y - other.y) * (this.y - other.y);
        double dzSquared = (this.z - other.z) * (this.z - other.z);
        return dxSquared + dySquared + dzSquared;
    }

    public void a(MoonClass_adh base, double offsetX, double offsetY, double offsetZ) {
        this.x = base.x + offsetX;
        this.y = base.y + offsetY;
        this.z = base.z + offsetZ;
    }

    public MoonClass_adh d(MoonClass_adh divisor) {
        this.x = this.x / divisor.x;
        this.z = this.z / divisor.z;
        this.y = this.y / divisor.y;
        return this;
    }

    public MoonClass_adh Fc() {
        double length = Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
        this.x /= length;
        this.y /= length;
        this.z /= length;
        return this;
    }

    @Override
    public String toString() {
        return "x: " + this.x + ", y: " + this.y + ", z: " + this.z;
    }

    public String EZ() {
        return String.format("x: %.5f y: %.5f z: %.5f", this.x, this.y, this.z);
    }

    public MoonClass_adh e(MoonClass_adh other) {
        return new MoonClass_adh(this.x - other.x, this.y - other.y, this.z - other.z);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (obj != null && this.getClass() == obj.getClass()) {
            MoonClass_adh other = (MoonClass_adh)obj;
            return Double.compare(other.x, this.x) == 0 && Double.compare(other.y, this.y) == 0 && Double.compare(other.z, this.z) == 0;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
}
