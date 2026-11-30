package com.moon.client.util;

import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public record Vec3f(float x, float y, float z) {
    private static float PI = (float) Math.PI;
    private static float DEG_TO_RAD = PI / 180.0F;
    public static Vec3f ZEROS = new Vec3f(0.0F, 0.0F, 0.0F);
    public static Vec3f X_AXIS = new Vec3f(1.0F, 0.0F, 0.0F);
    public static Vec3f Y_AXIS = new Vec3f(0.0F, 1.0F, 0.0F);
    public static Vec3f Z_AXIS = new Vec3f(0.0F, 0.0F, 1.0F);
    public static float EPSILON = 1.0E-32F;

    public static Vec3f from(double x, double y, double z) {
        return new Vec3f((float)x, (float)y, (float)z);
    }

    public static Vec3f from(Vec3 vec) {
        return from(vec.xCoord, vec.yCoord, vec.zCoord);
    }

    public static Vec3f center(BlockPos pos) {
        return new Vec3f(pos.getX() + 0.5F, pos.getY() + 0.5F, pos.getZ() + 0.5F);
    }

    public float dot(Vec3f other) {
        return this.x * other.x + this.y * other.y + this.z * other.z;
    }

    public Vec3f add(Vec3f other) {
        return new Vec3f(this.x + other.x, this.y + other.y, this.z + other.z);
    }

    public Vec3f add(float dx, float dy, float dz) {
        return new Vec3f(this.x + dx, this.y + dy, this.z + dz);
    }

    public Vec3f sub(Vec3f other) {
        return new Vec3f(this.x - other.x, this.y - other.y, this.z - other.z);
    }

    public Vec3f scale(float factor) {
        return new Vec3f(this.x * factor, this.y * factor, this.z * factor);
    }

    public float norm() {
        return MathHelper.sqrt_float(this.normSq());
    }

    public float normSq() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }

    public Vec3f normalize() {
        float lengthSq = this.normSq();
        return lengthSq < EPSILON ? ZEROS : this.scale(MathHelper.sqrt_float(lengthSq));
    }

    public AxisAlignedBB toBoundingBox(float width, float height) {
        float halfWidth = width / 2.0F;
        return new AxisAlignedBB(this.x - halfWidth, this.y, this.z - halfWidth, this.x + halfWidth, this.y + height, this.z + halfWidth);
    }

    public Vec3f copy() {
        return new Vec3f(this.x, this.y, this.z);
    }

    public static Vec3f eulerAngles(float yaw, float pitch) {
        float cosYaw = MathHelper.cos(-yaw * DEG_TO_RAD - PI);
        float sinYaw = MathHelper.sin(-yaw * DEG_TO_RAD - PI);
        float negCosPitch = -MathHelper.cos(-pitch * DEG_TO_RAD);
        float sinPitch = MathHelper.sin(-pitch * DEG_TO_RAD);
        return new Vec3f(sinYaw * negCosPitch, sinPitch, cosYaw * negCosPitch);
    }
}
