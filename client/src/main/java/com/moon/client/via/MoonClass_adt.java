package com.moon.client.via;

import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.lang.reflect.InvocationTargetException;

public class MoonClass_adt {
    public static void a(ChannelHandlerContext ctx, ByteBuf buf) throws InvocationTargetException {
        ChannelHandler decompressHandler = ctx.pipeline().get("decompress");
        ByteBuf decodedBuf = decompressHandler instanceof MessageToMessageDecoder
            ? (ByteBuf)PipelineUtil.callDecode((MessageToMessageDecoder)decompressHandler, ctx, buf).get(0)
            : (ByteBuf)PipelineUtil.callDecode((ByteToMessageDecoder)decompressHandler, ctx, buf).get(0);

        try {
            buf.clear().writeBytes(decodedBuf);
        } finally {
            decodedBuf.release();
        }
    }

    public static void b(ChannelHandlerContext ctx, ByteBuf buf) throws Exception {
        ByteBuf compressedBuf = ctx.alloc().buffer();

        try {
            PipelineUtil.callEncode((MessageToByteEncoder)ctx.pipeline().get("compress"), ctx, buf, compressedBuf);
            buf.clear().writeBytes(compressedBuf);
        } finally {
            compressedBuf.release();
        }
    }
}
