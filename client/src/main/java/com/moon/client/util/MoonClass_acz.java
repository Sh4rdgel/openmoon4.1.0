package com.moon.client.util;
import lombok.Getter;

import com.moon.client.event.impl.NetHandlerPlayClientEvent;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.play.server.S03PacketTimeUpdate;

public class MoonClass_acz {
    @Getter
    private static float aag = 0.0F;
    private static long aah;
    private final List<Float> aai = new ArrayList<>();

    @Subscribe
    public void a(NetHandlerPlayClientEvent event) {
        if (event.dD() instanceof S03PacketTimeUpdate) {
            float average = 0.0F;

            for (Float sample : this.aai) {
                average += sample;
            }

            average /= this.aai.size();
            aag = (float)MoonClass_acl.a(average, 2);
            if (this.aai.size() >= 5) {
                this.aai.clear();
            }

            this.aai.add((float)(System.currentTimeMillis() - aah) / 50.0F);
            aah = System.currentTimeMillis();
        }
    }
}
