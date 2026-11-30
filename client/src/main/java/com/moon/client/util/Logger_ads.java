package com.moon.client.util;

import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class Logger_ads extends Logger {
    private final org.apache.logging.log4j.Logger abw;

    public Logger_ads(org.apache.logging.log4j.Logger logger) {
        super("Moon-Protocol", null);
        this.abw = logger;
    }

    @Override
    public void log(LogRecord logRecord) {
        this.log(logRecord.getLevel(), logRecord.getMessage());
    }

    @Override
    public void log(Level level, String msg) {
        if (level == Level.FINE) {
            this.abw.debug(msg);
        } else if (level == Level.WARNING) {
            this.abw.warn(msg);
        } else if (level == Level.SEVERE) {
            this.abw.error(msg);
        } else if (level == Level.INFO) {
            this.abw.info(msg);
        } else {
            this.abw.trace(msg);
        }
    }

    @Override
    public void log(Level level, String msg, Object param1) {
        if (level == Level.FINE) {
            this.abw.debug(msg, param1);
        } else if (level == Level.WARNING) {
            this.abw.warn(msg, param1);
        } else if (level == Level.SEVERE) {
            this.abw.error(msg, param1);
        } else if (level == Level.INFO) {
            this.abw.info(msg, param1);
        } else {
            this.abw.trace(msg, param1);
        }
    }

    @Override
    public void log(Level level, String msg, Object[] params) {
        this.log(level, MessageFormat.format(msg, params));
    }

    @Override
    public void log(Level level, String msg, Throwable thrown) {
        if (level == Level.FINE) {
            this.abw.debug(msg, thrown);
        } else if (level == Level.WARNING) {
            this.abw.warn(msg, thrown);
        } else if (level == Level.SEVERE) {
            this.abw.error(msg, thrown);
        } else if (level == Level.INFO) {
            this.abw.info(msg, thrown);
        } else {
            this.abw.trace(msg, thrown);
        }
    }
}
