package com.moon.client.via;

import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public abstract class ChannelInboundHandlerAdapter_pz extends ChannelInboundHandlerAdapter {
    public static final String CY = "via-decoder";
    public static final String CZ = "via-encoder";
    private final UserConnection user;

    public ChannelInboundHandlerAdapter_pz(UserConnection user) {
        this.user = user;
    }

    @Override
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
        super.handlerAdded(ctx);
        ctx.pipeline().addBefore(this.sB(), "via-decoder", new MessageToMessageDecoder_px(this.user));
        ctx.pipeline().addBefore(this.sC(), "via-encoder", new MessageToMessageEncoder_py(this.user));
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        super.userEventTriggered(ctx, evt);
        if (evt instanceof MoonClass_pw) {
            int handlerIndex = ctx.pipeline().names().indexOf(this.sD());
            if (handlerIndex == -1) {
                return;
            }

            if (handlerIndex > ctx.pipeline().names().indexOf("via-decoder")) {
                ChannelHandler decoder = ctx.pipeline().get("via-decoder");
                ChannelHandler encoder = ctx.pipeline().get("via-encoder");
                ctx.pipeline().remove(decoder);
                ctx.pipeline().remove(encoder);
                ctx.pipeline().addAfter(this.sD(), "via-decoder", decoder);
                ctx.pipeline().addAfter(this.sE(), "via-encoder", encoder);
            }
        }
    }

    public abstract String sB();

    public abstract String sC();

    public abstract String sD();

    public abstract String sE();

    public UserConnection sF() {
        return this.user;
    }
}
