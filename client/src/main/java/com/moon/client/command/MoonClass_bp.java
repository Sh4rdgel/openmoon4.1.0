package com.moon.client.command;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.impl.MinecraftRunTickEvent5;
import com.moon.client.event.impl.MinecraftRunTickEvent6;
import com.moon.events.subscription.Subscribe;
import java.util.List;

@RequiredArgsConstructor
public class MoonClass_bp {
    private final List<MoonClass_bq> bU;

    @Subscribe
    public void a(MinecraftRunTickEvent5 event) {
        for (MoonClass_bq binding : this.bU) {
            boolean triggered = binding.bP() == KeyboardEnum_br.KEYBOARD && binding.bO() == event.getDy() && (event.isDz() || binding.bQ() == PressEnum_bs.HOLD);
            if (triggered) {
                binding.bR();
            }
        }
    }

    @Subscribe
    public void a(MinecraftRunTickEvent6 event) {
        for (MoonClass_bq binding : this.bU) {
            boolean triggered = binding.bP() == KeyboardEnum_br.MOUSE && binding.bO() == event.getDA() && (event.isDB() || binding.bQ() == PressEnum_bs.HOLD);
            if (triggered) {
                binding.bR();
            }
        }
    }
}
