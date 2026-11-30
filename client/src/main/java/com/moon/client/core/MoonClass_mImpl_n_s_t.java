package com.moon.client.core;

import java.util.Optional;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class MoonClass_mImpl_n_s_t extends MoonClass_mImpl_n_s implements MoonClass_jImpl_k {
    private String serverName;
    private String U;
    private String V;
    private String W;

    @Internal
    protected MoonClass_mImpl_n_s_t(int version, String serverName, String serverTypeName, String mode, String map) {
        super(version);
        this.serverName = serverName;
        this.U = serverTypeName;
        this.V = mode;
        this.W = map;
    }

    @Internal
    protected MoonClass_mImpl_n_s_t(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.serverName = buffer.ab();
        this.U = buffer.ab();
        this.V = buffer.ab();
        this.W = buffer.ab();
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.g(this.serverName);
        buffer.g(this.U);
        buffer.g(this.V);
        buffer.g(this.W);
    }

    public String J() {
        return this.serverName;
    }

    public String K() {
        return this.U;
    }

    public Optional<ServerType> L() {
        return ServerType.valueOf(this.U);
    }

    public String M() {
        return this.V;
    }

    public String N() {
        return this.W;
    }

    @Override
    public String toString() {
        return "ClientboundGameEventPacket{serverName='"
            + this.serverName
            + "', serverTypeName='"
            + this.U
            + "', mode='"
            + this.V
            + "', map='"
            + this.W
            + "'} "
            + super.toString();
    }
}
