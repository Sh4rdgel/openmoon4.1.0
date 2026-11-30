package com.moon.client.core;

import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_mImpl_n_s_t_u extends MoonClass_mImpl_n_s_t {
    public static final int aa = 1;
    private MoonClass_mImpl_n_s_t_u.WinType ab;
    private int ac;

    @Internal
    public MoonClass_mImpl_n_s_t_u(String serverName, String serverTypeName, String mode, String map, MoonClass_mImpl_n_s_t_u.WinType outcome, int secondsPlayed) {
        super(1, serverName, serverTypeName, mode, map);
        this.ab = outcome;
        this.ac = secondsPlayed;
    }

    @Internal
    public MoonClass_mImpl_n_s_t_u(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.ab = MoonClass_mImpl_n_s_t_u.WinType.getById(buffer.aa());
        this.ac = buffer.aa();
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.b(this.ab.getId());
        buffer.b(this.ac);
    }

    @Override
    protected int t() {
        return 1;
    }

    public MoonClass_mImpl_n_s_t_u.WinType O() {
        return this.ab;
    }

    public int P() {
        return this.ac;
    }

    @Override
    public String toString() {
        return "ClientboundGameFinishPacket{outcome=" + this.ab + ", secondsPlayed=" + this.ac + "} " + super.toString();
    }

    public enum WinType {
        WIN(0),
        LOSS(1),
        DRAW(2),
        CANCELLED(3),
        UNKNOWN(-1);

        private final int id;

        WinType(int id) {
            this.id = id;
        }

        public int getId() {
            return this.id;
        }

        static MoonClass_mImpl_n_s_t_u.WinType getById(int id) {
            for (MoonClass_mImpl_n_s_t_u.WinType winType : values()) {
                if (winType.id == id) {
                    return winType;
                }
            }

            return UNKNOWN;
        }
    }
}
