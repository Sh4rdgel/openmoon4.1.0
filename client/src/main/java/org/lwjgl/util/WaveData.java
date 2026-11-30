package org.lwjgl.util;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import org.lwjgl.system.APIUtil;

public class WaveData {
    public final ByteBuffer data;
    public final int format;
    public final int samplerate;

    private WaveData(ByteBuffer data, int format, int samplerate) {
        this.data = data;
        this.format = format;
        this.samplerate = samplerate;
    }

    public void dispose() {
        this.data.clear();
    }

    public static WaveData create(URL path) {
        try {
            return create(AudioSystem.getAudioInputStream(path));
        } catch (Exception exception) {
            APIUtil.apiLog("Unable to create from: " + path + ", " + exception.getMessage());
            return null;
        }
    }

    public static WaveData create(String path) {
        return create(Thread.currentThread().getContextClassLoader().getResource(path));
    }

    public static WaveData create(InputStream input) {
        try {
            return create(AudioSystem.getAudioInputStream(input));
        } catch (Exception exception) {
            APIUtil.apiLog("Unable to create from inputstream, " + exception.getMessage());
            return null;
        }
    }

    public static WaveData create(byte[] buffer) {
        try {
            return create(AudioSystem.getAudioInputStream(new BufferedInputStream(new ByteArrayInputStream(buffer))));
        } catch (Exception exception) {
            APIUtil.apiLog("Unable to create from byte array, " + exception.getMessage());
            return null;
        }
    }

    public static WaveData create(ByteBuffer buffer) {
        try {
            byte[] bytes = null;
            if (buffer.hasArray()) {
                bytes = buffer.array();
            } else {
                bytes = new byte[buffer.capacity()];
                buffer.get(bytes);
            }

            return create(bytes);
        } catch (Exception exception) {
            APIUtil.apiLog("Unable to create from ByteBuffer, " + exception.getMessage());
            return null;
        }
    }

    public static WaveData create(AudioInputStream ais) {
        AudioFormat audioFormat = ais.getFormat();
        short channels = 0;
        if (audioFormat.getChannels() == 1) {
            if (audioFormat.getSampleSizeInBits() == 8) {
                channels = 4352;
            } else if (audioFormat.getSampleSizeInBits() == 16) {
                channels = 4353;
            } else {
                assert false : "Illegal sample size";
            }
        } else if (audioFormat.getChannels() == 2) {
            if (audioFormat.getSampleSizeInBits() == 8) {
                channels = 4354;
            } else if (audioFormat.getSampleSizeInBits() == 16) {
                channels = 4355;
            } else {
                assert false : "Illegal sample size";
            }
        } else {
            assert false : "Only mono or stereo is supported";
        }

        ByteBuffer buffer = null;

        try {
            int available = ais.available();
            if (available <= 0) {
                available = ais.getFormat().getChannels() * (int)ais.getFrameLength() * ais.getFormat().getSampleSizeInBits() / 8;
            }

            byte[] buf = new byte[ais.available()];
            int read = 0;
            int total = 0;

            while ((read = ais.read(buf, total, buf.length - total)) != -1 && total < buf.length) {
                total += read;
            }

            buffer = convertAudioBytes(buf, audioFormat.getSampleSizeInBits() == 16, audioFormat.isBigEndian() ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        } catch (IOException readException) {
            return null;
        }

        WaveData waveData = new WaveData(buffer, channels, (int)audioFormat.getSampleRate());

        try {
            ais.close();
        } catch (IOException closeException) {
        }

        return waveData;
    }

    private static ByteBuffer convertAudioBytes(byte[] audioBytes, boolean twoBytesData, ByteOrder order) {
        ByteBuffer dest = ByteBuffer.allocateDirect(audioBytes.length);
        dest.order(ByteOrder.nativeOrder());
        ByteBuffer src = ByteBuffer.wrap(audioBytes);
        src.order(order);
        if (twoBytesData) {
            ShortBuffer destShort = dest.asShortBuffer();
            ShortBuffer srcShort = src.asShortBuffer();

            while (srcShort.hasRemaining()) {
                destShort.put(srcShort.get());
            }
        } else {
            while (src.hasRemaining()) {
                dest.put(src.get());
            }
        }

        dest.rewind();
        return dest;
    }
}
