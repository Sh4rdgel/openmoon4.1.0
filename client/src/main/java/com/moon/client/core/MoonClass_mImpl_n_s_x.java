package com.moon.client.core;

import java.util.Optional;
import net.hypixel.data.type.ServerType;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_mImpl_n_s_x extends MoonClass_mImpl_n_s implements MoonClass_jImpl_k {
    public static final int af = 1;
    private String serverName;
    @Nullable
    private ServerType ag;
    @Nullable
    private String ah;
    @Nullable
    private String V;
    @Nullable
    private String W;

    @Internal
    public MoonClass_mImpl_n_s_x(String serverName, @Nullable ServerType serverType, @Nullable String lobbyName, @Nullable String mode, @Nullable String map) {
        super(1);
        this.serverName = serverName;
        this.ag = serverType;
        this.ah = lobbyName;
        this.V = mode;
        this.W = map;
    }

    @Internal
    public MoonClass_mImpl_n_s_x(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.serverName = buffer.ab();
        this.ag = buffer.a(MoonClass_ae::ab).flatMap(ServerType::valueOf).orElse(null);
        this.ah = buffer.b(MoonClass_ae::ab);
        this.V = buffer.b(MoonClass_ae::ab);
        this.W = buffer.b(MoonClass_ae::ab);
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.g(this.serverName);
        buffer.a(this.ag, (buf, type) -> buf.g(type.name()));
        buffer.a(this.ah, MoonClass_ae::g);
        buffer.a(this.V, MoonClass_ae::g);
        buffer.a(this.W, MoonClass_ae::g);
    }

    @Override
    protected int t() {
        return 1;
    }

    public String J() {
        return this.serverName;
    }

    public Optional<ServerType> L() {
        return Optional.ofNullable(this.ag);
    }

    public Optional<String> Q() {
        return Optional.ofNullable(this.ah);
    }

    public Optional<String> R() {
        return Optional.ofNullable(this.V);
    }

    public Optional<String> S() {
        return Optional.ofNullable(this.W);
    }

    @Override
    public String toString() {
        return "ClientboundLocationPacket{serverName='"
            + this.serverName
            + "', serverType='"
            + this.ag
            + "', lobbyName='"
            + this.ah
            + "', mode='"
            + this.V
            + "', map='"
            + this.W
            + "'} "
            + super.toString();
    }
}
