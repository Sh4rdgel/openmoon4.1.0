package com.moon.client.core;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import io.netty.util.CharsetUtil;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class MoonClass_ae {
    private static final int at = (int)CharsetUtil.getEncoder(CharsetUtil.UTF_8).maxBytesPerChar();
    private static final int au = 32767;
    private final ByteBuf av;

    public MoonClass_ae(ByteBuf byteBuf) {
        this.av = byteBuf;
    }

    public boolean readBoolean() {
        return this.av.readBoolean();
    }

    public MoonClass_ae c(boolean value) {
        this.av.writeBoolean(value);
        return this;
    }

    public int aa() {
        int result = 0;
        int bytesRead = 0;

        byte currentByte;
        do {
            currentByte = this.av.readByte();
            result |= (currentByte & 127) << bytesRead++ * 7;
            if (bytesRead > 5) {
                throw new RuntimeException("VarInt too big");
            }
        } while ((currentByte & 128) == 128);

        return result;
    }

    public MoonClass_ae b(int value) {
        if ((value & -128) == 0) {
            this.av.writeByte(value);
        } else if ((value & -16384) == 0) {
            this.av.writeShort((value & 127 | 128) << 8 | value >>> 7 & 127);
        } else if ((value & -2097152) == 0) {
            this.av.writeMedium((value & 127 | 128) << 16 | (value >>> 7 & 127 | 128) << 8 | value >>> 14 & 127);
        } else if ((value & -268435456) == 0) {
            this.av.writeInt((value & 127 | 128) << 24 | (value >>> 7 & 127 | 128) << 16 | (value >>> 14 & 127 | 128) << 8 | value >>> 21 & 127);
        } else {
            this.av.writeInt((value & 127 | 128) << 24 | (value >>> 7 & 127 | 128) << 16 | (value >>> 14 & 127 | 128) << 8 | value >>> 21 & 127 | 128);
            this.av.writeByte(value >>> 28);
        }

        return this;
    }

    public long readLong() {
        return this.av.readLong();
    }

    public MoonClass_ae a(long value) {
        this.av.writeLong(value);
        return this;
    }

    public double readDouble() {
        return this.av.readDouble();
    }

    public MoonClass_ae a(double value) {
        this.av.writeDouble(value);
        return this;
    }

    public String ab() {
        return this.c(32767);
    }

    public String c(int maxLength) {
        int maxBytes = maxLength * at;
        int length = this.aa();
        if (length > maxBytes) {
            throw new DecoderException("String too long (length " + length + ", max " + maxBytes + ")");
        } else if (length < 0) {
            throw new DecoderException("String length is less than zero!");
        } else {
            int readableBytes = this.av.readableBytes();
            if (length > readableBytes) {
                throw new DecoderException("Not enough readable bytes - bytes: " + readableBytes + " length: " + length);
            } else {
                String value = this.av.toString(this.av.readerIndex(), length, CharsetUtil.UTF_8);
                this.av.readerIndex(this.av.readerIndex() + length);
                if (value.length() > maxLength) {
                    throw new DecoderException("String length " + value.length() + " is longer than maximum allowed " + maxLength);
                } else {
                    return value;
                }
            }
        }
    }

    public MoonClass_ae g(String value) {
        return this.a(value, 32767);
    }

    public MoonClass_ae a(String value, int maxLength) {
        if (value.length() > maxLength) {
            throw new EncoderException("String too long (length " + value.length() + ", max " + maxLength + ")");
        }

        int maxBytes = maxLength * at;
        byte[] bytes = value.getBytes(CharsetUtil.UTF_8);
        if (bytes.length > maxBytes) {
            throw new EncoderException("String too long (bytes " + bytes.length + ", max " + maxBytes + ")");
        }

        this.b(bytes.length);
        this.av.writeBytes(bytes);
        return this;
    }

    public UUID ac() {
        return new UUID(this.av.readLong(), this.av.readLong());
    }

    public MoonClass_ae a(UUID uuid) {
        this.av.writeLong(uuid.getMostSignificantBits());
        this.av.writeLong(uuid.getLeastSignificantBits());
        return this;
    }

    public <T> Optional<T> a(Function<MoonClass_ae, T> reader) {
        return this.readBoolean() ? Optional.of((T)reader.apply(this)) : Optional.empty();
    }

    @Nullable
    public <T> T b(Function<MoonClass_ae, T> reader) {
        return (T)(this.readBoolean() ? reader.apply(this) : null);
    }

    public <T> MoonClass_ae a(Optional<T> optional, BiConsumer<MoonClass_ae, T> writer) {
        return this.a(optional.orElse(null), writer);
    }

    public <T> MoonClass_ae a(@Nullable T value, BiConsumer<MoonClass_ae, T> writer) {
        this.c(value != null);
        if (value != null) {
            writer.accept(this, value);
        }

        return this;
    }

    public void ad() {
        this.av.readerIndex(this.av.writerIndex());
    }
}
