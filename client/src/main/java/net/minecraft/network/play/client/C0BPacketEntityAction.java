package net.minecraft.network.play.client;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.IOException;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0BPacketEntityAction implements Packet<INetHandlerPlayServer> {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int entityID;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private C0BPacketEntityAction.Action action;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int auxData;

    public C0BPacketEntityAction() {
    }

    public C0BPacketEntityAction(Entity entity, C0BPacketEntityAction.Action action) {
        this(entity, action, 0);
    }

    public C0BPacketEntityAction(Entity entity, C0BPacketEntityAction.Action action, int auxData) {
        this.entityID = entity.getMaxFallHeight();
        this.action = action;
        this.auxData = auxData;
    }

    public C0BPacketEntityAction(int entityIdIn, C0BPacketEntityAction.Action actionIn, int auxDataIn) {
        this.entityID = entityIdIn;
        this.action = actionIn;
        this.auxData = auxDataIn;
    }

    @Override
    public void readPacketData(PacketBuffer buf) throws IOException {
        this.entityID = buf.readVarIntFromBuffer();
        this.action = buf.readEnumValue(C0BPacketEntityAction.Action.class);
        this.auxData = buf.readVarIntFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer buf) throws IOException {
        buf.writeVarIntToBuffer(this.entityID);
        buf.writeEnumValue(this.action);
        buf.writeVarIntToBuffer(this.auxData);
    }

    public void processPacket(INetHandlerPlayServer handler) {
        handler.processEntityAction(this);
    }

    public C0BPacketEntityAction.Action getAction() {
        return this.action;
    }

    public int getAuxData() {
        return this.auxData;
    }

    public int anL() {
        return this.entityID;
    }

    public enum Action {
        START_SNEAKING,
        STOP_SNEAKING,
        STOP_SLEEPING,
        START_SPRINTING,
        STOP_SPRINTING,
        RIDING_JUMP,
        OPEN_INVENTORY;
    }
}
