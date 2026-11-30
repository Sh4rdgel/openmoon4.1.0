package net.minecraft.network.play.server;
import lombok.Getter;

import java.io.IOException;
import lombok.Generated;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S18PacketEntityTeleport implements Packet<INetHandlerPlayClient> {
    private int entityId;
    @Getter
    private int posX;
    @Getter
    private int posY;
    @Getter
    private int posZ;
    private byte yaw;
    private byte pitch;
    private boolean onGround;

    public S18PacketEntityTeleport() {
    }

    public S18PacketEntityTeleport(Entity entityIn) {
        this.entityId = entityIn.getMaxFallHeight();
        this.posX = MathHelper.func_154353_e(entityIn.posX * 32.0);
        this.posY = MathHelper.func_154353_e(entityIn.posY * 32.0);
        this.posZ = MathHelper.func_154353_e(entityIn.posZ * 32.0);
        this.yaw = (byte)(entityIn.rotationYaw * 256.0F / 360.0F);
        this.pitch = (byte)(entityIn.rotationPitch * 256.0F / 360.0F);
        this.onGround = entityIn.onGround;
    }

    public S18PacketEntityTeleport(int entityIdIn, int posXIn, int posYIn, int posZIn, byte yawIn, byte pitchIn, boolean onGroundIn) {
        this.entityId = entityIdIn;
        this.posX = posXIn;
        this.posY = posYIn;
        this.posZ = posZIn;
        this.yaw = yawIn;
        this.pitch = pitchIn;
        this.onGround = onGroundIn;
    }

    @Override
    public void readPacketData(PacketBuffer buf) throws IOException {
        this.entityId = buf.readVarIntFromBuffer();
        this.posX = buf.readInt();
        this.posY = buf.readInt();
        this.posZ = buf.readInt();
        this.yaw = buf.readByte();
        this.pitch = buf.readByte();
        this.onGround = buf.readBoolean();
    }

    @Override
    public void writePacketData(PacketBuffer buf) throws IOException {
        buf.writeVarIntToBuffer(this.entityId);
        buf.writeInt(this.posX);
        buf.writeInt(this.posY);
        buf.writeInt(this.posZ);
        buf.writeByte(this.yaw);
        buf.writeByte(this.pitch);
        buf.writeBoolean(this.onGround);
    }

    public void processPacket(INetHandlerPlayClient handler) {
        handler.handleEntityTeleport(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public int getX() {
        return this.posX;
    }

    public int getY() {
        return this.posY;
    }

    public int getZ() {
        return this.posZ;
    }

    public byte getYaw() {
        return this.yaw;
    }

    public byte getPitch() {
        return this.pitch;
    }

    public boolean getOnGround() {
        return this.onGround;
    }

    @Generated
    public int fx() {
        return this.entityId;
    }

    @Generated
    public byte apG() {
        return this.yaw;
    }

    @Generated
    public byte apH() {
        return this.pitch;
    }

    @Generated
    public boolean isOnGround() {
        return this.onGround;
    }
}
