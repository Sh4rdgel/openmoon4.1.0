package com.moon.client.util;

import net.minecraft.world.World;

public class Location implements Cloneable {
    private World world;
    private double x;
    private double y;
    private double z;
    private float pitch;
    private float yaw;

    public Location(World world, double x, double y, double z) {
        this(world, x, y, z, 0.0F, 0.0F);
    }

    public Location(World world, double x, double y, double z, float yaw, float pitch) {
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = pitch;
        this.yaw = yaw;
    }

    public World EO() {
        return this.world;
    }

    public void a(World world) {
        this.world = world;
    }

    public double EP() {
        return this.x;
    }

    public void w(double x) {
        this.x = x;
    }

    public void x(double deltaX) {
        this.x += deltaX;
    }

    public void y(double deltaX) {
        this.x -= deltaX;
    }

    public double EQ() {
        return this.y;
    }

    public void z(double y) {
        this.y = y;
    }

    public void A(double deltaY) {
        this.y += deltaY;
    }

    public void B(double deltaY) {
        this.y -= deltaY;
    }

    public double ER() {
        return this.z;
    }

    public void C(double z) {
        this.z = z;
    }

    public void D(double deltaZ) {
        this.z += deltaZ;
    }

    public void E(double deltaZ) {
        this.z -= deltaZ;
    }

    public float ES() {
        return this.yaw;
    }

    public void cy(float yaw) {
        this.yaw = yaw;
    }

    public float ET() {
        return this.pitch;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    public Location a(Location other) {
        if (other != null && other.EO() == this.EO()) {
            this.x = this.x + other.x;
            this.y = this.y + other.y;
            this.z = this.z + other.z;
            return this;
        } else {
            throw new IllegalArgumentException("Cannot add Locations of differing worlds");
        }
    }

    public double b(Location other) {
        return Math.sqrt(Math.pow(this.x - other.x, 2.0) + Math.pow(this.z - other.z, 2.0));
    }

    public double c(Location other) {
        return Math.sqrt(Math.pow(this.x - other.x, 2.0) + Math.pow(this.y - other.y, 2.0) + Math.pow(this.z - other.z, 2.0));
    }

    public Location d(double deltaX, double deltaY, double deltaZ) {
        this.x += deltaX;
        this.y += deltaY;
        this.z += deltaZ;
        return this;
    }

    public Location d(Location other) {
        if (other != null && other.EO() == this.EO()) {
            this.x = this.x - other.x;
            this.y = this.y - other.y;
            this.z = this.z - other.z;
            return this;
        } else {
            throw new IllegalArgumentException("Cannot add Locations of differing worlds");
        }
    }

    public Location e(double deltaX, double deltaY, double deltaZ) {
        this.x -= deltaX;
        this.y -= deltaY;
        this.z -= deltaZ;
        return this;
    }

    public Location F(double factor) {
        this.x *= factor;
        this.y *= factor;
        this.z *= factor;
        return this;
    }

    public Location EU() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        return this;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (this.getClass() != obj.getClass()) {
            return false;
        }

        Location other = (Location)obj;
        if (this.world == other.world || this.world != null && this.world.equals(other.world)) {
            if (Double.doubleToLongBits(this.x) != Double.doubleToLongBits(other.x)) {
                return false;
            } else if (Double.doubleToLongBits(this.y) != Double.doubleToLongBits(other.y)) {
                return false;
            } else if (Double.doubleToLongBits(this.z) != Double.doubleToLongBits(other.z)) {
                return false;
            } else {
                return Float.floatToIntBits(this.pitch) != Float.floatToIntBits(other.pitch)
                    ? false
                    : Float.floatToIntBits(this.yaw) == Float.floatToIntBits(other.yaw);
            }
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "Location{world=" + this.world + ",x=" + this.x + ",y=" + this.y + ",z=" + this.z + ",pitch=" + this.pitch + ",yaw=" + this.yaw + "}";
    }

    public Location clone() {
        try {
            return (Location)super.clone();
        } catch (CloneNotSupportedException exception) {
            throw new Error(exception);
        }
    }
}
