package com.moon.client.core;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_p extends MoonClass_mImpl_n_s {
    private static final int F = 2;
    private boolean G;
    private Map<UUID, MoonClass_p.Inner_a> H;

    @Internal
    public MoonClass_p(int version, boolean inParty, Map<UUID, MoonClass_p.Inner_a> memberMap) {
        super(version);
        if (version > 2) {
            throw new IllegalArgumentException("Version " + version + " is greater than the current version 2");
        }

        this.G = inParty;
        this.H = memberMap;
    }

    @Internal
    public MoonClass_p(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.G = buffer.readBoolean();
        if (!this.G) {
            this.H = Collections.emptyMap();
            return true;
        }

        int memberCount = buffer.aa();
        HashMap members = new HashMap(memberCount);

        for (int i = 0; i < memberCount; i++) {
            MoonClass_p.Inner_a member = new MoonClass_p.Inner_a(buffer);
            members.put(member.B(), member);
        }

        this.H = Collections.unmodifiableMap(members);
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        if (this.version == 1) {
            Optional leader = this.v();
            if (!leader.isPresent()) {
                buffer.c(false);
            } else {
                buffer.c(true);
                buffer.a((UUID)leader.get());
                Set memberIds = this.w();
                buffer.b(memberIds.size());

                for (UUID memberId : (Iterable<UUID>)(Object)memberIds) {
                    buffer.a(memberId);
                }
            }
        } else {
            buffer.c(this.G);
            if (this.G) {
                buffer.b(this.H.size());

                for (MoonClass_p.Inner_a member : this.H.values()) {
                    member.a(buffer);
                }
            }
        }
    }

    @Override
    protected int t() {
        return 2;
    }

    public boolean u() {
        return this.G;
    }

    public Optional<UUID> v() {
        return !this.G
            ? Optional.empty()
            : this.H.values().stream().filter(member -> member.C() == MoonClass_p.LeaderType.LEADER).map(MoonClass_p.Inner_a::B).findFirst();
    }

    public Set<UUID> w() {
        return this.H.keySet();
    }

    public Map<UUID, MoonClass_p.Inner_a> A() {
        return this.H;
    }

    @Override
    public String toString() {
        return "ClientboundPartyInfoPacket{inParty=" + this.G + ", memberMap=" + this.H + "} " + super.toString();
    }

    public static class Inner_a {
        private final UUID I;
        private final MoonClass_p.LeaderType J;

        @Internal
        public Inner_a(UUID uuid, MoonClass_p.LeaderType role) {
            this.I = uuid;
            this.J = role;
        }

        @Internal
        Inner_a(MoonClass_ae buffer) {
            this.I = buffer.ac();
            this.J = MoonClass_p.LeaderType.VALUES[buffer.aa()];
        }

        void a(MoonClass_ae buffer) {
            buffer.a(this.I);
            buffer.b(this.J.ordinal());
        }

        public UUID B() {
            return this.I;
        }

        public MoonClass_p.LeaderType C() {
            return this.J;
        }

        @Override
        public String toString() {
            return "PartyMember{uuid=" + this.I + ", role=" + this.J + "}";
        }
    }

    public enum LeaderType {
        LEADER,
        MOD,
        MEMBER;

        private static final MoonClass_p.LeaderType[] VALUES = values();
    }
}
