package com.moon.client.core;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_a {
    private static final MoonClass_a c = new MoonClass_a();
    private final MoonClass_l d = new MoonClass_l();
    private final Map<String, Collection<MoonClass_a.Inner_a<?>>> e = new ConcurrentHashMap<>();
    private final Set<String> f = ConcurrentHashMap.newKeySet();
    private Set<String> g = Collections.emptySet();
    @Nullable
    private MoonClass_b i;

    public static MoonClass_a a() {
        return c;
    }

    private MoonClass_a() {
        this.b();
        this.c();
    }

    private void b() {
        this.d.b("rewound:hello").a(MoonClass_jImpl_o.class, MoonClass_jImpl_o::new).q();
        this.d.b("rewound:ping").a(MoonClass_q.class, MoonClass_q::new).b(MoonClass_aa.class, MoonClass_aa::new).q();
        this.d.b("rewound:party_info").a(MoonClass_p.class, MoonClass_p::new).b(MoonClass_ad_z.class, MoonClass_ad_z::new).q();
        this.d.b("rewound:player_info").a(MoonClass_r.class, MoonClass_r::new).b(MoonClass_ab.class, MoonClass_ab::new).q();
        this.d.b("rewound:register").b(MoonClass_ac.class, MoonClass_ac::new).q();
    }

    private void c() {
        this.d.b("rewound:location").a(1, MoonClass_mImpl_n_s_x.class, MoonClass_mImpl_n_s_x::new).q();
        this.d.b("rewound:game_start").a(1, MoonClass_mImpl_n_s_t_w.class, MoonClass_mImpl_n_s_t_w::new).q();
        this.d.b("rewound:game_finish").a(1, MoonClass_mImpl_n_s_t_u.class, MoonClass_mImpl_n_s_t_u::new).q();
        this.d.b("rewound:game_rejoin").a(1, MoonClass_mImpl_n_s_t_v.class, MoonClass_mImpl_n_s_t_v::new).q();
        this.d.b("rewound:pit_events").a(1, MoonClass_mImpl_n_s_y.class, MoonClass_mImpl_n_s_y::new).q();
    }

    private void d() {
        this.b(MoonClass_jImpl_o.class, packet -> this.a(true));
    }

    private void a(boolean force) {
        if (this.i != null && this.i.g()) {
            if (!this.g.equals(this.f) || force && !this.f.isEmpty()) {
                HashSet wantedPackets = new HashSet<>(this.f);
                if (this.a(new MoonClass_ac(this.d, wantedPackets))) {
                    this.g = wantedPackets;
                }
            }
        }
    }

    @Internal
    public MoonClass_l e() {
        return this.d;
    }

    @Internal
    public void a(String identifier, MoonClass_ae buffer) {
        if (!this.e.isEmpty()) {
            if (this.d.d(identifier)) {
                if (!buffer.readBoolean()) {
                    MoonClass_d errorReason = MoonClass_d.a(buffer.aa());
                    this.a(identifier, errorReason);
                } else {
                    MoonClass_j packet = this.d.b(identifier, buffer);
                    if (!(packet instanceof MoonClass_mImpl_n_s) || ((MoonClass_mImpl_n_s)packet).I()) {
                        this.handle(packet);
                    }
                }
            }
        }
    }

    @Internal
    public void handle(MoonClass_j packet) {
        Collection handlers = this.e.get(packet.h());
        if (handlers != null) {
            for (MoonClass_a.Inner_a handler : (Iterable<MoonClass_a.Inner_a>)(Object)handlers) {
                handler.handle(packet);
            }
        }
    }

    @Internal
    public void a(String identifier, MoonClass_d errorReason) {
        Collection handlers = this.e.get(identifier);
        if (handlers != null) {
            for (MoonClass_a.Inner_a handler : (Iterable<MoonClass_a.Inner_a>)(Object)handlers) {
                handler.a(errorReason);
            }
        }
    }

    @Internal
    public void a(MoonClass_b modImplementation) {
        if (this.i != null) {
            throw new IllegalStateException("Mod implementation already set");
        }

        if (modImplementation == null) {
            throw new NullPointerException("modImplementation cannot be null");
        }

        this.i = modImplementation;
        this.i.f();
        this.d();
    }

    @Deprecated
    public <T extends MoonClass_j> void a(Class<T> packetClass, MoonClass_g<T> handler) {
        this.b(packetClass, handler);
    }

    public <T extends MoonClass_j> MoonClass_i<T> b(Class<T> packetClass, MoonClass_g<T> handler) {
        if (packetClass == null) {
            throw new NullPointerException("packetClass cannot be null");
        }

        if (handler == null) {
            throw new NullPointerException("handler cannot be null");
        }

        MoonClass_a.Inner_a registeredHandler = new MoonClass_a.Inner_a(handler);
        this.e.computeIfAbsent(this.e().b(packetClass), identifier -> new CopyOnWriteArrayList<>()).add(registeredHandler);
        return registeredHandler;
    }

    public void a(Class<? extends MoonClass_jImpl_k> packetClass) {
        if (this.f.add(this.e().b(packetClass))) {
            this.a(false);
        }
    }

    public boolean a(MoonClass_m packet) {
        if (this.i == null) {
            throw new IllegalStateException("Mod implementation not set");
        } else {
            return this.i.a(packet);
        }
    }

    private static class Inner_a<T extends MoonClass_j> implements MoonClass_i<T> {
        private final MoonClass_g<T> j;
        private MoonClass_h k;

        Inner_a(MoonClass_g<T> handler) {
            this.j = handler;
        }

        @Override
        public void a(MoonClass_h errorHandler) {
            if (this.k != null) {
                throw new IllegalStateException("Error handler already set");
            }

            this.k = errorHandler;
        }

        void handle(MoonClass_j packet) {
            this.j.handle((T)packet);
        }

        void a(MoonClass_d errorReason) {
            if (this.k != null) {
                this.k.b(errorReason);
            }
        }
    }
}
