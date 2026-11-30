package com.moon.client.render;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import lombok.Generated;
import net.minecraft.util.AxisAlignedBB;

@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class MoonClass_sjImpl_sy implements MoonClass_sj {
    @Getter
    private final AxisAlignedBB boundingBox;
    @Getter
    private final int GL;

    @Override
    public int a(MoonClass_sf buffer, float width, float height) {
        double minX = this.boundingBox.minX;
        double maxX = this.boundingBox.maxX;
        double minY = this.boundingBox.minY;
        double maxY = this.boundingBox.maxY;
        double minZ = this.boundingBox.minZ;
        double maxZ = this.boundingBox.maxZ;
        buffer.a(minX, minY, minZ).aa(this.GL);
        buffer.a(minX, maxY, minZ).aa(this.GL);
        buffer.a(maxX, minY, minZ).aa(this.GL);
        buffer.a(maxX, maxY, minZ).aa(this.GL);
        buffer.a(maxX, minY, maxZ).aa(this.GL);
        buffer.a(maxX, maxY, maxZ).aa(this.GL);
        buffer.a(minX, minY, maxZ).aa(this.GL);
        buffer.a(minX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, maxY, minZ).aa(this.GL);
        buffer.a(maxX, minY, minZ).aa(this.GL);
        buffer.a(minX, maxY, minZ).aa(this.GL);
        buffer.a(minX, minY, minZ).aa(this.GL);
        buffer.a(minX, maxY, maxZ).aa(this.GL);
        buffer.a(minX, minY, maxZ).aa(this.GL);
        buffer.a(maxX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, minY, maxZ).aa(this.GL);
        buffer.a(minX, maxY, minZ).aa(this.GL);
        buffer.a(maxX, maxY, minZ).aa(this.GL);
        buffer.a(maxX, maxY, maxZ).aa(this.GL);
        buffer.a(minX, maxY, maxZ).aa(this.GL);
        buffer.a(minX, maxY, minZ).aa(this.GL);
        buffer.a(minX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, maxY, minZ).aa(this.GL);
        buffer.a(minX, minY, minZ).aa(this.GL);
        buffer.a(maxX, minY, minZ).aa(this.GL);
        buffer.a(maxX, minY, maxZ).aa(this.GL);
        buffer.a(minX, minY, maxZ).aa(this.GL);
        buffer.a(minX, minY, minZ).aa(this.GL);
        buffer.a(minX, minY, maxZ).aa(this.GL);
        buffer.a(maxX, minY, maxZ).aa(this.GL);
        buffer.a(maxX, minY, minZ).aa(this.GL);
        buffer.a(minX, minY, minZ).aa(this.GL);
        buffer.a(minX, maxY, minZ).aa(this.GL);
        buffer.a(minX, minY, maxZ).aa(this.GL);
        buffer.a(minX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, minY, maxZ).aa(this.GL);
        buffer.a(maxX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, minY, minZ).aa(this.GL);
        buffer.a(maxX, maxY, minZ).aa(this.GL);
        buffer.a(minX, maxY, maxZ).aa(this.GL);
        buffer.a(minX, minY, maxZ).aa(this.GL);
        buffer.a(minX, maxY, minZ).aa(this.GL);
        buffer.a(minX, minY, minZ).aa(this.GL);
        buffer.a(maxX, maxY, minZ).aa(this.GL);
        buffer.a(maxX, minY, minZ).aa(this.GL);
        buffer.a(maxX, maxY, maxZ).aa(this.GL);
        buffer.a(maxX, minY, maxZ).aa(this.GL);
        return 48;
    }

    @Override
    public int vi() {
        return 1344;
    }

    @Generated
    public static MoonClass_sjImpl_sy a(AxisAlignedBB boundingBox, int color) {
        return new MoonClass_sjImpl_sy(boundingBox, color);
    }
}
