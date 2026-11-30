package com.moon.client.event.impl;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import com.moon.client.event.CancellableEvent;
import net.minecraft.scoreboard.ScoreObjective;

@RequiredArgsConstructor
public class GuiIngameRenderGameOverlayEvent2 extends CancellableEvent {
    @Getter
    private final ScoreObjective dx;
}
