package com.moon.client.event;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

public class CancellableEvent extends Event {
    @Accessors(fluent = true)
    @Getter
    @Setter
    private boolean cP;
}
