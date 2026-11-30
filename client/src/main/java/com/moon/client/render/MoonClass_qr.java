package com.moon.client.render;

import java.io.IOException;
import java.io.InputStream;

public class MoonClass_qr {
    public static <T> T a(InputStream inputStream, Class<T> targetClass) {
        try {
            String content = new String(inputStream.readAllBytes());
            return a(content, targetClass);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public static <T> T a(String content, Class<T> targetClass) {
        return new MoonClass_qp<>(new ContentRecord_qq<>(content, targetClass)).up();
    }
}
