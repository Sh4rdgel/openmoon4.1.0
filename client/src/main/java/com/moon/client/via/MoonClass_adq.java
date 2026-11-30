package com.moon.client.via;
import lombok.Getter;
import lombok.Setter;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.moon.client.util.Logger_ads;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import io.netty.channel.EventLoop;
import io.netty.channel.local.LocalEventLoopGroup;
import java.io.File;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;
import lombok.Generated;
import org.apache.logging.log4j.LogManager;

public class MoonClass_adq {
    @Getter
    private static MoonClass_adq abp = new MoonClass_adq();
    private final int abq = 47;
    @Getter
    private final Logger abr = new Logger_ads(LogManager.getLogger("MoonProtocol"));
    @Getter
    private final CompletableFuture<Void> abs = new CompletableFuture<>();
    @Getter
    @Setter
    private ExecutorService aV;
    @Getter
    @Setter
    private EventLoop abt;
    @Getter
    @Setter
    private File abu;
    @Getter
    @Setter
    private int abv;

    public void init(File baseDir) {
        ThreadFactory threadFactory = new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Moon-Protocol-(%d)").build();
        this.aV = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors(), threadFactory);
        this.abt = new LocalEventLoopGroup(1, threadFactory).next();
        this.abt.submit(this.abs::join);
        this.setAbv(47);
        this.abu = new File(baseDir, "Moon 4.0/protocol");
        if (!this.abu.exists()) {
            this.abu.mkdirs();
        }

        Via.init(ViaManagerImpl.builder().injector(new MoonViaInjector()).loader(new MoonViaPlatformLoader()).platform(new MoonViaPlatform(this.abu)).build());
        MappingDataLoader.enableMappingsCache();
        ((ViaManagerImpl)Via.getManager()).init();
        new MoonViaBackwardsPlatform(this.abu);
        new MoonViaRewindPlatform(this.abu);
        this.abs.complete(null);
    }

    @Generated
    public int n() {
        return 47;
    }
}
