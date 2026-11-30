package com.moon.client.misc;

import java.net.URI;
import org.apache.logging.log4j.spi.LoggerContext;
import org.apache.logging.log4j.spi.LoggerContextFactory;
import org.apache.logging.log4j.status.StatusLogger;

public class LoggerContextFactoryImpl_dae implements LoggerContextFactory {
    private static final StatusLogger bGs = StatusLogger.getLogger();
    private static final LoggerContext bGt = new LoggerContextImpl_dad();

    @Override
    public void shutdown(String fqcn, ClassLoader loader, boolean currentContext, boolean allContexts) {
    }

    @Override
    public boolean hasContext(String fqcn, ClassLoader loader, boolean currentContext) {
        return true;
    }

    @Override
    public LoggerContext getContext(String fqcn, ClassLoader loader, Object externalContext, boolean currentContext) {
        return bGt;
    }

    @Override
    public LoggerContext getContext(String fqcn, ClassLoader loader, Object externalContext, boolean currentContext, URI configLocation, String name) {
        return bGt;
    }

    @Override
    public void removeContext(LoggerContext context) {
    }
}
