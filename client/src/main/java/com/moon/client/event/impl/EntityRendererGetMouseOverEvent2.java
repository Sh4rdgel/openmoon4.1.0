package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;

@AllArgsConstructor
public class EntityRendererGetMouseOverEvent2 extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double dk;
    @Accessors(fluent = true)
    @Getter
    @Setter
    @Nullable
    private Entity pointedEntity;
}
