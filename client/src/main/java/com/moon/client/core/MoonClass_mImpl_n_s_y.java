package com.moon.client.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public class MoonClass_mImpl_n_s_y extends MoonClass_mImpl_n_s implements MoonClass_jImpl_k {
    public static final int ai = 1;
    @Nullable
    private MoonClass_mImpl_n_s_y.Inner_a aj;
    private List<MoonClass_mImpl_n_s_y.Inner_a> ak;

    @Internal
    public MoonClass_mImpl_n_s_y(@Nullable MoonClass_mImpl_n_s_y.Inner_a current, List<MoonClass_mImpl_n_s_y.Inner_a> upcoming) {
        super(1);
        this.aj = current;
        this.ak = Collections.unmodifiableList(new ArrayList<>(upcoming));
    }

    @Internal
    public MoonClass_mImpl_n_s_y(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        if (!super.b(buffer)) {
            return false;
        }

        this.aj = buffer.b(MoonClass_mImpl_n_s_y.Inner_a::c);
        int upcomingCount = buffer.aa();
        ArrayList upcomingEvents = new ArrayList(Math.max(0, Math.min(upcomingCount, 16)));

        for (int i = 0; i < upcomingCount; i++) {
            upcomingEvents.add(MoonClass_mImpl_n_s_y.Inner_a.d(buffer));
        }

        this.ak = Collections.unmodifiableList(upcomingEvents);
        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.a(this.aj, (buf, currentEvent) -> currentEvent.e(buf));
        buffer.b(this.ak.size());

        for (MoonClass_mImpl_n_s_y.Inner_a upcomingEvent : this.ak) {
            upcomingEvent.f(buffer);
        }
    }

    @Override
    protected int t() {
        return 1;
    }

    public Optional<MoonClass_mImpl_n_s_y.Inner_a> T() {
        return Optional.ofNullable(this.aj);
    }

    public List<MoonClass_mImpl_n_s_y.Inner_a> U() {
        return this.ak;
    }

    public Optional<MoonClass_mImpl_n_s_y.Inner_a> b(boolean major) {
        for (MoonClass_mImpl_n_s_y.Inner_a event : this.ak) {
            if (event.W() == major) {
                return Optional.of(event);
            }
        }

        return Optional.empty();
    }

    @Override
    public String toString() {
        return "ClientboundPitEventsPacket{current=" + this.aj + ", upcoming=" + this.ak + "} " + super.toString();
    }

    public static final class Inner_a {
        private final String id;
        private final String name;
        private final boolean al;
        private final long startTime;
        private final long endTime;

        public Inner_a(String id, String name, boolean major, long startTime, long endTime) {
            this.id = id;
            this.name = name;
            this.al = major;
            this.startTime = startTime;
            this.endTime = endTime;
        }

        static MoonClass_mImpl_n_s_y.Inner_a c(MoonClass_ae buffer) {
            String id = buffer.ab();
            String name = buffer.ab();
            boolean major = buffer.readBoolean();
            long startTime = buffer.readLong();
            long endTime = buffer.readLong();
            return new MoonClass_mImpl_n_s_y.Inner_a(id, name, major, startTime, endTime);
        }

        static MoonClass_mImpl_n_s_y.Inner_a d(MoonClass_ae buffer) {
            String id = buffer.ab();
            String name = buffer.ab();
            boolean major = buffer.readBoolean();
            long startTime = buffer.readLong();
            return new MoonClass_mImpl_n_s_y.Inner_a(id, name, major, startTime, 0L);
        }

        void e(MoonClass_ae buffer) {
            this.f(buffer);
            buffer.a(this.endTime);
        }

        void f(MoonClass_ae buffer) {
            buffer.g(this.id);
            buffer.g(this.name);
            buffer.c(this.al);
            buffer.a(this.startTime);
        }

        public String V() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public boolean W() {
            return this.al;
        }

        public long X() {
            return this.startTime;
        }

        public long Y() {
            return this.endTime;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            } else if (obj != null && this.getClass() == obj.getClass()) {
                MoonClass_mImpl_n_s_y.Inner_a other = (MoonClass_mImpl_n_s_y.Inner_a)obj;
                return this.al == other.al
                    && this.startTime == other.startTime
                    && this.endTime == other.endTime
                    && Objects.equals(this.id, other.id)
                    && Objects.equals(this.name, other.name);
            } else {
                return false;
            }
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.id, this.name, this.al, this.startTime, this.endTime);
        }

        @Override
        public String toString() {
            return "PitEvent{id='"
                + this.id
                + "', name='"
                + this.name
                + "', major="
                + this.al
                + ", startTime="
                + this.startTime
                + ", endTime="
                + this.endTime
                + "}";
        }
    }
}
