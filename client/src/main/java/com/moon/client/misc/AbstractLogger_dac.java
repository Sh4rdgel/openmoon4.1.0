package com.moon.client.misc;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.message.Message;
import org.apache.logging.log4j.spi.AbstractLogger;
import org.tinylog.format.LegacyMessageFormatter;
import org.tinylog.format.MessageFormatter;
import org.tinylog.provider.LoggingProvider;
import org.tinylog.provider.ProviderRegistry;

public class AbstractLogger_dac extends AbstractLogger {
    private static final int bGl = 9;
    private static final MessageFormatter bGm = new LegacyMessageFormatter();
    private static final LoggingProvider bGn = ProviderRegistry.getLoggingProvider();
    private final String bGo;

    public AbstractLogger_dac(String name) {
        this.bGo = name;
    }

    private static boolean a(Level level) {
        return bGn.getMinimumLevel().ordinal() <= level.intLevel();
    }

    private static boolean b(Level level) {
        return bGn.getMinimumLevel(null).ordinal() <= level.intLevel();
    }

    private static String a(Marker marker) {
        return marker == null ? null : marker.getName();
    }

    private static org.tinylog.Level c(Level level) {
        return switch (level.getStandardLevel()) {
            case OFF -> org.tinylog.Level.OFF;
            case FATAL, ERROR -> org.tinylog.Level.ERROR;
            case WARN -> org.tinylog.Level.WARN;
            case INFO -> org.tinylog.Level.INFO;
            case DEBUG -> org.tinylog.Level.DEBUG;
            case TRACE, ALL -> org.tinylog.Level.TRACE;
        };
    }

    private static Level a(org.tinylog.Level level) {
        return switch (level) {
            case TRACE -> Level.TRACE;
            case DEBUG -> Level.DEBUG;
            case INFO -> Level.INFO;
            case WARN -> Level.WARN;
            case ERROR -> Level.ERROR;
            case OFF -> Level.OFF;
        };
    }

    private static boolean a(Level level, Marker marker) {
        String tag = a(marker);
        org.tinylog.Level tinylogLevel = c(level);
        org.tinylog.Level minimumLevel = bGn.getMinimumLevel(tag);
        return tinylogLevel.ordinal() >= minimumLevel.ordinal();
    }

    @Override
    public String getName() {
        return this.bGo;
    }

    @Override
    public void logMessage(String fqcn, Level level, Marker marker, Message message, Throwable throwable) {
        Object[] parameters = message.getParameters();
        String tag = marker == null ? null : marker.getName();
        org.tinylog.Level tinylogLevel = c(level);
        bGn.log(9, tag, tinylogLevel, throwable, bGm, message.getFormat(), parameters);
    }

    @Override
    public Level getLevel() {
        return a(bGn.getMinimumLevel());
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, Message message, Throwable throwable) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, CharSequence message, Throwable throwable) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, Object message, Throwable throwable) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Throwable throwable) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object... params) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0, Object p1) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0, Object p1, Object p2) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0, Object p1, Object p2, Object p3) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0, Object p1, Object p2, Object p3, Object p4) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(Level level, Marker marker, String message, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(
        Level level, Marker marker, String message, Object p0, Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7
    ) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(
        Level level,
        Marker marker,
        String message,
        Object p0,
        Object p1,
        Object p2,
        Object p3,
        Object p4,
        Object p5,
        Object p6,
        Object p7,
        Object p8
    ) {
        return a(level, marker);
    }

    @Override
    public boolean isEnabled(
        Level level,
        Marker marker,
        String message,
        Object p0,
        Object p1,
        Object p2,
        Object p3,
        Object p4,
        Object p5,
        Object p6,
        Object p7,
        Object p8,
        Object p9
    ) {
        return a(level, marker);
    }
}
