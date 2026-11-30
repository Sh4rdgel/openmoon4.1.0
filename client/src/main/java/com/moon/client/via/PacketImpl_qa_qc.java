package com.moon.client.via;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import net.minecraft.network.INetHandler;
import net.minecraft.network.PacketBuffer;

@RequiredArgsConstructor
public class PacketImpl_qa_qc extends PacketImpl_qa {
    private final int Dc;
    private final int Dd;

    @Override
    public void readPacketData(PacketBuffer buf) throws IOException {
    }

    @Override
    public void writePacketData(PacketBuffer buf) throws IOException {
        buf.writeVarIntToBuffer(this.Dc);
        buf.writeVarIntToBuffer(this.Dd);
    }

    @Override
    public void processPacket(INetHandler handler) {
    }
}
