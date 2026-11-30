package com.moon.client.core;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class MoonClass_l {
    private final Map<String, MoonClass_l.Inner_a> o = new ConcurrentHashMap<>();
    private final Map<Class<? extends MoonClass_m>, String> p = new ConcurrentHashMap<>();

    private void a(
        String identifier,
        int version,
        Class<? extends MoonClass_j> clientboundClass,
        Function<MoonClass_ae, ? extends MoonClass_j> clientboundFactory,
        Class<? extends MoonClass_m> serverboundClass,
        Function<MoonClass_ae, ? extends MoonClass_m> serverboundFactory
    ) {
        this.o.put(identifier, new MoonClass_l.Inner_a(version, clientboundClass, clientboundFactory, serverboundClass, serverboundFactory));
        if (clientboundClass != null) {
            this.p.put(clientboundClass, identifier);
        }

        if (serverboundClass != null) {
            this.p.put(serverboundClass, identifier);
        }
    }

    public MoonClass_l.Inner_b b(String identifier) {
        return new MoonClass_l.Inner_b(this, identifier);
    }

    private MoonClass_l.Inner_a c(String identifier) {
        MoonClass_l.Inner_a registration = this.o.get(identifier);
        if (registration == null) {
            throw new IllegalArgumentException("Unknown packet identifier: " + identifier);
        } else {
            return registration;
        }
    }

    Collection<MoonClass_l.Inner_a> j() {
        return this.o.values();
    }

    public MoonClass_j b(String identifier, MoonClass_ae buffer) {
        return this.c(identifier).v.apply(buffer);
    }

    public MoonClass_m c(String identifier, MoonClass_ae buffer) {
        return this.c(identifier).B.apply(buffer);
    }

    public boolean d(String identifier) {
        return this.o.containsKey(identifier);
    }

    public String b(Class<? extends MoonClass_m> packetClass) {
        return this.p.get(packetClass);
    }

    public Set<String> k() {
        return Collections.unmodifiableSet(this.o.keySet());
    }

    public Set<String> l() {
        return Collections.unmodifiableSet(
            this.o.values().stream().filter(candidate -> candidate.o() != null).map(registration -> this.p.get(registration.o())).collect(Collectors.toSet())
        );
    }

    public Set<String> m() {
        return Collections.unmodifiableSet(
            this.o.values().stream().filter(candidate -> candidate.p() != null).map(registration -> this.p.get(registration.p())).collect(Collectors.toSet())
        );
    }

    public Map<String, Integer> a(Set<String> identifiers) {
        return identifiers.stream().filter(this::d).filter(identifier -> this.c(identifier).n() > 0).collect(Collectors.toMap(Function.identity(), identifier2 -> this.c(identifier2).n()));
    }

    static final class Inner_a {
        private final int version;
        private final Class<? extends MoonClass_j> u;
        private final Function<MoonClass_ae, ? extends MoonClass_j> v;
        private final Class<? extends MoonClass_m> A;
        private final Function<MoonClass_ae, ? extends MoonClass_m> B;

        public Inner_a(
            int version,
            Class<? extends MoonClass_j> clientboundClass,
            Function<MoonClass_ae, ? extends MoonClass_j> clientboundFactory,
            Class<? extends MoonClass_m> serverboundClass,
            Function<MoonClass_ae, ? extends MoonClass_m> serverboundFactory
        ) {
            this.version = version;
            this.u = clientboundClass;
            this.v = clientboundFactory;
            this.A = serverboundClass;
            this.B = serverboundFactory;
        }

        int n() {
            return this.version;
        }

        Class<? extends MoonClass_j> o() {
            return this.u;
        }

        Class<? extends MoonClass_m> p() {
            return this.A;
        }

        @Override
        public String toString() {
            return "Registration{clientboundClazz=" + this.u + ", serverboundClazz=" + this.A + "}";
        }
    }

    public static final class Inner_b {
        private final MoonClass_l C;
        private final String D;
        private Class<? extends MoonClass_j> u;
        private Function<MoonClass_ae, ? extends MoonClass_j> v;
        private Class<? extends MoonClass_m> A;
        private Function<MoonClass_ae, ? extends MoonClass_m> B;
        private int version = 0;

        Inner_b(MoonClass_l registry, String identifier) {
            this.C = registry;
            this.D = identifier;
        }

        public <T extends MoonClass_j> MoonClass_l.Inner_b a(int version, Class<T> packetClass, Function<MoonClass_ae, T> factory) {
            this.version = version;
            this.u = packetClass;
            this.v = factory;
            return this;
        }

        public <T extends MoonClass_j> MoonClass_l.Inner_b a(Class<T> packetClass, Function<MoonClass_ae, T> factory) {
            this.u = packetClass;
            this.v = factory;
            return this;
        }

        public <T extends MoonClass_m> MoonClass_l.Inner_b b(Class<T> packetClass, Function<MoonClass_ae, T> factory) {
            this.A = packetClass;
            this.B = factory;
            return this;
        }

        public void q() {
            this.C.a(this.D, this.version, this.u, this.v, this.A, this.B);
        }
    }
}
