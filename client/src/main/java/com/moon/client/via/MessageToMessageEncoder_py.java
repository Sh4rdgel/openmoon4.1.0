package com.moon.client.via;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

@Sharable
public class MessageToMessageEncoder_py extends MessageToMessageEncoder<ByteBuf> {
    private final UserConnection CX;

    public MessageToMessageEncoder_py(UserConnection user) {
        this.CX = user;
    }

    protected void encode(ChannelHandlerContext ctx, ByteBuf msg, List<Object> out) throws Exception {
        if (!this.CX.checkOutgoingPacket()) {
            throw CancelEncoderException.generate(null);
        }

        if (!this.CX.shouldTransformPacket()) {
            out.add(msg.retain());
        } else {
            int packetId = Type.VAR_INT.readPrimitive(msg);
            msg = msg.readerIndex(0);
            ByteBuf transformedBuf = ctx.alloc().buffer().writeBytes(msg);

            try {
                this.CX.transformOutgoing(transformedBuf, CancelEncoderException::generate);
                out.add(transformedBuf.retain());
            } finally {
                transformedBuf.release();
            }
        }
    }

    @Override
    public boolean acceptOutboundMessage(Object msg) throws Exception {
        return super.acceptOutboundMessage(msg);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        if (!PipelineUtil.containsCause(cause, CancelCodecException.class)) {
            super.exceptionCaught(ctx, cause);
        }
    }
}
