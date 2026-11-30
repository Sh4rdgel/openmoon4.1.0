package com.moon.client.via;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import net.minecraft.network.INetHandler;
import net.minecraft.network.PacketBuffer;

@RequiredArgsConstructor
public class PacketImpl_qa_qb extends PacketImpl_qa {
    @Getter
    private final int Da;
    @Getter
    private final int Db;

    @Override
    public void readPacketData(PacketBuffer buf) throws IOException {
    }

    @Override
    public void writePacketData(PacketBuffer buf) throws IOException {
        buf.writeVarIntToBuffer(this.Da);
        buf.writeInt(this.Db);
    }

    @Override
    public void processPacket(INetHandler handler) {
    }
}
