package com.moon.client.event.impl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import com.moon.client.event.CancellableEvent;
import com.moon.client.util.MoonClass_adh;
import lombok.Generated;

@AllArgsConstructor
public class NetHandlerPlayClientHandleEntityVelocityEvent extends CancellableEvent {
    @Accessors(fluent = true)
    @Getter
    private MoonClass_adh du;
    @Accessors(fluent = true)
    @Getter
    private boolean explosion;
    @Accessors(fluent = true)
    @Setter
    private boolean dv;
    @Accessors(fluent = true)
    @Setter
    private boolean dw;

    @Generated
    public boolean dw() {
        return this.dv;
    }

    @Generated
    public boolean dx() {
        return this.dw;
    }
}
