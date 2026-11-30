package com.moon.client.event.impl;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.Event;

public class TimerUpdateTimerEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private int dp;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double dq;
    @Accessors(fluent = true)
    @Getter
    @Setter
    private double dr;

    public TimerUpdateTimerEvent(double value) {
        this.dr = value;
    }
}
