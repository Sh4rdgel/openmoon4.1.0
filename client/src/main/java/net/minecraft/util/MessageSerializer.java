package net.minecraft.util;

import com.moon.client.via.MessageToMessageEncoder_py;
import com.moon.client.via.PacketImpl_qa_qb;
import com.moon.client.via.PacketImpl_qa_qc;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class MessageSerializer extends MessageToByteEncoder<Packet> {
    private static final Logger logger = LogManager.getLogger();
    private static final Marker RECEIVED_PACKET_MARKER = MarkerManager.getMarker("PACKET_SENT", NetworkManager.logMarkerPackets);
    private final EnumPacketDirection direction;

    public MessageSerializer(EnumPacketDirection direction) {
        this.direction = direction;
    }

    protected void encode(ChannelHandlerContext p_encode_1_, Packet p_encode_2_, ByteBuf p_encode_3_) throws Exception {
        if (!(p_encode_2_ instanceof PacketImpl_qa_qb) && !(p_encode_2_ instanceof PacketImpl_qa_qc)) {
            Integer integer = p_encode_1_.channel().attr(NetworkManager.attrKeyConnectionState).get().getPacketId(this.direction, p_encode_2_);
            if (logger.isDebugEnabled()) {
                logger.debug(
                    RECEIVED_PACKET_MARKER,
                    "OUT: [{}:{}] {}",
                    p_encode_1_.channel().attr(NetworkManager.attrKeyConnectionState).get(),
                    integer,
                    p_encode_2_.getClass().getName()
                );
            }

            if (integer == null) {
                throw new IOException("Can't serialize unregistered packet");
            }

            PacketBuffer packetbuffer = new PacketBuffer(p_encode_3_);
            packetbuffer.writeVarIntToBuffer(integer);

            try {
                p_encode_2_.writePacketData(packetbuffer);
            } catch (Throwable throwable) {
                logger.error(throwable);
            }
        } else {
            PacketBuffer customBuffer = new PacketBuffer(Unpooled.buffer());

            try {
                p_encode_2_.writePacketData(customBuffer);
            } catch (Throwable encodeError) {
                logger.error(encodeError);
            }

            p_encode_1_.channel().pipeline().context(MessageToMessageEncoder_py.class).writeAndFlush(customBuffer);
        }
    }
}
