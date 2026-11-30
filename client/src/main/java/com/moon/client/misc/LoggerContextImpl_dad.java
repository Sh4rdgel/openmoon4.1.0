package com.moon.client.misc;

import org.apache.logging.log4j.message.MessageFactory;
import org.apache.logging.log4j.spi.ExtendedLogger;
import org.apache.logging.log4j.spi.LoggerContext;
import org.apache.logging.log4j.spi.LoggerRegistry;

public class LoggerContextImpl_dad implements LoggerContext {
    private final LoggerRegistry<ExtendedLogger> bGr = new LoggerRegistry<>();

    @Override
    public Object getExternalContext() {
        return null;
    }

    @Override
    public ExtendedLogger getLogger(String name) {
        if (!this.bGr.hasLogger(name)) {
            this.bGr.putIfAbsent(name, null, new AbstractLogger_dac(name));
        }

        return this.bGr.getLogger(name);
    }

    @Override
    public ExtendedLogger getLogger(String name, MessageFactory messageFactory) {
        if (!this.bGr.hasLogger(name)) {
            this.bGr.putIfAbsent(name, null, new AbstractLogger_dac(name));
        }

        return this.bGr.getLogger(name);
    }

    @Override
    public boolean hasLogger(String name) {
        return this.bGr.hasLogger(name);
    }

    @Override
    public boolean hasLogger(String name, MessageFactory messageFactory) {
        return this.bGr.hasLogger(name, messageFactory);
    }

    @Override
    public boolean hasLogger(String name, Class<? extends MessageFactory> messageFactoryClass) {
        return this.bGr.hasLogger(name, messageFactoryClass);
    }
}
