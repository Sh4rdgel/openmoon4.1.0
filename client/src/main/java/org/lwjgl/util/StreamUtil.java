package org.lwjgl.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.lwjgl.BufferUtils;

public class StreamUtil {
    public static ByteBuffer H(String resource, int bufferSize) throws IOException {
        Path path = Paths.get(resource);
        ByteBuffer buffer;
        if (Files.isReadable(path)) {
            try (SeekableByteChannel fileChannel = Files.newByteChannel(path)) {
                buffer = BufferUtils.createByteBuffer((int)fileChannel.size() + 1);

                while (fileChannel.read(buffer) != -1) {
                }
            }
        } else {
            try (
                InputStream inputStream = StreamUtil.class.getClassLoader().getResourceAsStream(resource);
                ReadableByteChannel channel = Channels.newChannel(inputStream);
            ) {
                buffer = BufferUtils.createByteBuffer(bufferSize);

                while (true) {
                    int bytesRead = channel.read(buffer);
                    if (bytesRead == -1) {
                        break;
                    }

                    if (buffer.remaining() == 0) {
                        buffer = c(buffer, buffer.capacity() * 3 / 2);
                    }
                }
            }
        }

        buffer.flip();
        return buffer;
    }

    private static ByteBuffer c(ByteBuffer buffer, int newCapacity) {
        ByteBuffer newBuffer = BufferUtils.createByteBuffer(newCapacity);
        buffer.flip();
        newBuffer.put(buffer);
        return newBuffer;
    }
}
