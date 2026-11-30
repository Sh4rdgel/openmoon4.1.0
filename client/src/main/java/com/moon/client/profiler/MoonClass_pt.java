package com.moon.client.profiler;

import com.moon.client.event.impl.EntityRendererRenderWorldPassEvent;
import com.moon.events.subscription.Subscribe;
import java.util.ArrayList;
import java.util.List;

public class MoonClass_pt {
    private final List<MoonClass_ps> CR = new ArrayList<>();

    @Subscribe
    public void a(EntityRendererRenderWorldPassEvent event) {
        if (event.getDX() == EntityRendererRenderWorldPassEvent.PreType.PRE) {
            for (MoonClass_ps task : this.CR) {
                task.sA();
            }
        }
    }

    public void init() {
        this.CR.add(new MoonClass_psImpl_pu());
    }
}
