package com.moon.client.via;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.util.List;

@Sharable
public class MessageToMessageDecoder_px extends MessageToMessageDecoder<ByteBuf> {
    private final UserConnection CW;

    public MessageToMessageDecoder_px(UserConnection user) {
        this.CW = user;
    }

    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        if (!this.CW.checkIncomingPacket()) {
            throw CancelDecoderException.generate(null);
        }

        if (!this.CW.shouldTransformPacket()) {
            out.add(in.retain());
        } else {
            ByteBuf transformedBuf = ctx.alloc().buffer().writeBytes(in);

            try {
                this.CW.transformIncoming(transformedBuf, CancelDecoderException::generate);
                out.add(transformedBuf.retain());
            } finally {
                transformedBuf.release();
            }
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        if (!PipelineUtil.containsCause(cause, CancelCodecException.class)) {
            if (PipelineUtil.containsCause(cause, InformativeException.class) && this.CW.getProtocolInfo().getState() != State.HANDSHAKE) {
                cause.printStackTrace();
            }
        }
    }
}
