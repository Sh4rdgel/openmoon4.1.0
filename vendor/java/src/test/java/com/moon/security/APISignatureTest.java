package com.moon.security;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class APISignatureTest {

    @Test
    void exactFourNativeMethodsPresent() throws Exception {
        Set<String> declared = Arrays.stream(API.class.getDeclaredMethods())
                .map(Method::getName)
                .collect(Collectors.toSet());
        assertEquals(Set.of("initialize", "getHWID", "getHost", "getSparkyDisabler"), declared);

        Method init = API.class.getDeclaredMethod("initialize", String.class);
        assertEquals(void.class, init.getReturnType());
        assertTrue(Modifier.isPublic(init.getModifiers()));
        assertTrue(Modifier.isStatic(init.getModifiers()));
        assertTrue(Modifier.isNative(init.getModifiers()));

        Method hwid = API.class.getDeclaredMethod("getHWID", boolean.class);
        assertEquals(String.class, hwid.getReturnType());
        assertTrue(Modifier.isPublic(hwid.getModifiers()));
        assertTrue(Modifier.isStatic(hwid.getModifiers()));
        assertTrue(Modifier.isNative(hwid.getModifiers()));

        Method host = API.class.getDeclaredMethod("getHost");
        assertEquals(String.class, host.getReturnType());
        assertTrue(Modifier.isPublic(host.getModifiers()));
        assertTrue(Modifier.isStatic(host.getModifiers()));
        assertTrue(Modifier.isNative(host.getModifiers()));

        Method sparky = API.class.getDeclaredMethod("getSparkyDisabler");
        assertEquals(String.class, sparky.getReturnType());
        assertTrue(Modifier.isPublic(sparky.getModifiers()));
        assertTrue(Modifier.isStatic(sparky.getModifiers()));
        assertTrue(Modifier.isNative(sparky.getModifiers()));
    }

    @Test
    void classInitializesWithoutLoadingAnyNativeLibrary() {
        assertDoesNotThrow(() -> Class.forName("com.moon.security.API", true, API.class.getClassLoader()));
    }
}
