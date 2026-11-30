package net.minecraft.network.play.client;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class C02PacketUseEntity implements Packet<INetHandlerPlayServer> {
    @Accessors(fluent = true)
    @Setter
    @Getter
    private int entityId;
    @Accessors(fluent = true)
    @Setter
    @Getter
    private C02PacketUseEntity.Action action;
    @Accessors(fluent = true)
    @Setter
    @Getter
    private Vec3 hitVec;

    public C02PacketUseEntity() {
    }

    public C02PacketUseEntity(Entity entity, C02PacketUseEntity.Action action) {
        this.entityId = entity.getMaxFallHeight();
        this.action = action;
        this.hitVec = new Vec3(0.0, 0.0, 0.0);
    }

    public C02PacketUseEntity(int entityIdIn, C02PacketUseEntity.Action actionIn) {
        this.entityId = entityIdIn;
        this.action = actionIn;
        this.hitVec = new Vec3(0.0, 0.0, 0.0);
    }

    public C02PacketUseEntity(int entityIdIn, Vec3 hitVecIn) {
        this(entityIdIn, C02PacketUseEntity.Action.INTERACT_AT);
        this.hitVec = hitVecIn;
    }

    public C02PacketUseEntity(Entity entity, Vec3 hitVec) {
        this(entity, C02PacketUseEntity.Action.INTERACT_AT);
        this.hitVec = hitVec;
    }

    @Override
    public void readPacketData(PacketBuffer buf) throws IOException {
        this.entityId = buf.readVarIntFromBuffer();
        this.action = buf.readEnumValue(C02PacketUseEntity.Action.class);
        if (this.action == C02PacketUseEntity.Action.INTERACT_AT) {
            this.hitVec = new Vec3(buf.readFloat(), buf.readFloat(), buf.readFloat());
        }
    }

    @Override
    public void writePacketData(PacketBuffer buf) throws IOException {
        buf.writeVarIntToBuffer(this.entityId);
        buf.writeEnumValue(this.action);
        if (this.action == C02PacketUseEntity.Action.INTERACT_AT) {
            buf.writeFloat((float)this.hitVec.xCoord);
            buf.writeFloat((float)this.hitVec.yCoord);
            buf.writeFloat((float)this.hitVec.zCoord);
        }
    }

    public void processPacket(INetHandlerPlayServer handler) {
        handler.processUseEntity(this);
    }

    public Entity getEntityFromWorld(World worldIn) {
        return worldIn.getEntityByID(this.entityId);
    }

    public C02PacketUseEntity.Action getAction() {
        return this.action;
    }

    public Vec3 getHitVec() {
        return this.hitVec;
    }

    public enum Action {
        INTERACT,
        ATTACK,
        INTERACT_AT;
    }
}
