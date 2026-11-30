package com.moon.client.via;

import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.connection.UserConnectionImpl;
import com.viaversion.viaversion.exception.CancelException;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;

public class MoonUserConnection extends UserConnectionImpl {
    public MoonUserConnection(Channel socketChannel, boolean clientSide) {
        super(socketChannel, clientSide);
    }

    @Override
    public void transformIncoming(ByteBuf buf, Function<Throwable, Exception> cancelSupplier) throws Exception {
        if (buf.isReadable() && MoonClass_adq.getAbp().getAbv() == R1191Enum_adr.R_1_19_1.version().getVersion()) {
            PacketBuffer packetBuffer = new PacketBuffer(buf.copy());
            long packetId = Type.VAR_INT.readPrimitive(packetBuffer);
            if (packetId == 47L) {
                int pingId = Type.INT.read(packetBuffer);
                this.setActive(false);
                Minecraft.getMinecraft().addScheduledTask(() -> Minecraft.getMinecraft().thePlayer.sendQueue.l(new PacketImpl_qa_qb(32, pingId)));
                this.setActive(true);
                packetBuffer.release();
                throw (Exception)cancelSupplier.apply(new CancelException());
            }

            packetBuffer.release();
        }

        super.transformIncoming(buf, cancelSupplier);
    }

    @Override
    public void transformOutgoing(ByteBuf buf, Function<Throwable, Exception> cancelSupplier) throws Exception {
        super.transformOutgoing(buf, cancelSupplier);
    }
}
