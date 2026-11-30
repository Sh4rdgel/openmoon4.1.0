package com.moon.client.core;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class MoonClass_ac extends MoonClass_ad {
    private static final int ap = 20;
    private static final int aq = 5;
    private static final int ar = 1;
    private Map<String, Integer> as;

    public MoonClass_ac(MoonClass_l registry, Set<String> identifiers) {
        super(1);
        this.as = registry.a(identifiers);
        if (this.as.size() > 5) {
            throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
        }
    }

    public MoonClass_ac(MoonClass_ae buffer) {
        super(buffer);
    }

    @Override
    protected boolean b(MoonClass_ae buffer) {
        super.b(buffer);
        int count = buffer.aa();
        if (count > 5) {
            throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
        }

        this.as = new HashMap<>(count);

        for (int i = 0; i < count; i++) {
            this.as.put(buffer.c(20), buffer.aa());
        }

        return true;
    }

    @Override
    public void a(MoonClass_ae buffer) {
        super.a(buffer);
        buffer.b(this.as.size());

        for (Entry entry : this.as.entrySet()) {
            buffer.a((String)entry.getKey(), 20);
            buffer.b((Integer)entry.getValue());
        }
    }

    public Map<String, Integer> Z() {
        return Collections.unmodifiableMap(this.as);
    }

    @Override
    public String toString() {
        return "ServerboundRegisterPacket{wantedPackets=" + this.as + "} " + super.toString();
    }
}
