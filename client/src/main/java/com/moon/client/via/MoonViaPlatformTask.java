package com.moon.client.via;

import com.viaversion.viaversion.api.platform.PlatformTask;
import java.util.concurrent.Future;

public class MoonViaPlatformTask implements PlatformTask<Future<?>> {
    private final Future<?> abx;

    public MoonViaPlatformTask(Future<?> future) {
        this.abx = future;
    }

    public Future<?> getObject() {
        return this.abx;
    }

    @Override
    public void cancel() {
        this.abx.cancel(false);
    }
}
