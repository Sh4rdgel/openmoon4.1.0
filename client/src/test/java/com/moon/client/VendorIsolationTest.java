package com.moon.client;

import org.junit.jupiter.api.Test;
import org.objectweb.asm.*;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies via ASM bytecode inspection that `:client` and `:libs:*` have zero
 * references to the isolated `:vendor` module and perform no native library loading.
 */
public class VendorIsolationTest {

    private static final List<String> FORBIDDEN_STRINGS = List.of(
        "com.moon.security",
        "com/moon/security",
        "moon-api",
        "api_native",
        "backend.moonclient.xyz",
        "natives/"
    );

    private static void checkString(String owner, String ctx, String s, List<String> violations) {
        if (s == null) return;
        for (String bad : FORBIDDEN_STRINGS) {
            if (s.contains(bad)) {
                violations.add(owner + " [" + ctx + "] contains forbidden '" + bad + "': " + s);
            }
        }
    }

    private static void scanClassBytes(byte[] bytes, List<String> violations) {
        ClassReader cr = new ClassReader(bytes);
        String className = cr.getClassName();
        checkString(className, "className", className, violations);
        checkString(className, "superName", cr.getSuperName(), violations);
        for (String itf : cr.getInterfaces()) checkString(className, "interface", itf, violations);

        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            @Override
            public FieldVisitor visitField(int access, String name, String desc, String sig, Object val) {
                checkString(className, "field:" + name, desc, violations);
                checkString(className, "fieldSig:" + name, sig, violations);
                if (val instanceof String sv) checkString(className, "fieldVal:" + name, sv, violations);
                return super.visitField(access, name, desc, sig, val);
            }

            @Override
            public MethodVisitor visitMethod(int access, String mname, String mdesc, String sig, String[] excs) {
                checkString(className, "method:" + mname, mdesc, violations);
                checkString(className, "methodSig:" + mname, sig, violations);
                return new MethodVisitor(Opcodes.ASM9) {
                    @Override
                    public void visitTypeInsn(int opcode, String type) {
                        checkString(className + "." + mname, "typeInsn", type, violations);
                    }

                    @Override
                    public void visitFieldInsn(int opcode, String owner, String name, String desc) {
                        checkString(className + "." + mname, "fieldOwner", owner, violations);
                        checkString(className + "." + mname, "fieldDesc", desc, violations);
                    }

                    @Override
                    public void visitMethodInsn(int opcode, String owner, String name, String desc, boolean isItf) {
                        checkString(className + "." + mname, "callOwner", owner, violations);
                        checkString(className + "." + mname, "callDesc", desc, violations);
                        if (("java/lang/System".equals(owner) || "java/lang/Runtime".equals(owner))
                                && ("load".equals(name) || "loadLibrary".equals(name))) {
                            violations.add(className + "." + mname + " invokes " + owner + "." + name + desc);
                        }
                        if ("com/sun/jna/Native".equals(owner) && "load".equals(name)) {
                            violations.add(className + "." + mname + " invokes Native.load" + desc);
                        }
                        if ("com/sun/jna/NativeLibrary".equals(owner) && "getInstance".equals(name)) {
                            violations.add(className + "." + mname + " invokes NativeLibrary.getInstance" + desc);
                        }
                    }

                    @Override
                    public void visitLdcInsn(Object value) {
                        if (value instanceof String s) {
                            checkString(className + "." + mname, "ldc", s, violations);
                        } else if (value instanceof Type t) {
                            checkString(className + "." + mname, "ldcType", t.getDescriptor(), violations);
                        }
                    }

                    @Override
                    public void visitInvokeDynamicInsn(String name, String desc, Handle bsm, Object... bsmArgs) {
                        checkString(className + "." + mname, "indyDesc", desc, violations);
                        for (Object a : bsmArgs) {
                            if (a instanceof String s) checkString(className + "." + mname, "indyArg", s, violations);
                            else if (a instanceof Handle h) checkString(className + "." + mname, "indyHandle", h.getOwner(), violations);
                        }
                    }
                };
            }
        }, 0);
    }

    @Test
    void vendorHasZeroInboundBytecodeEdges() throws IOException {
        String pathsProp = System.getProperty("moon.isolation.scanPaths");
        assertNotNull(pathsProp, "moon.isolation.scanPaths system property must be set");
        List<String> violations = new ArrayList<>();
        int scannedClasses = 0;

        for (String entry : pathsProp.split(java.io.File.pathSeparator)) {
            if (entry.isBlank()) continue;
            Path p = Path.of(entry);
            assertTrue(Files.exists(p), "Expected compiled output to exist: " + p);
            if (Files.isDirectory(p)) {
                try (var walk = Files.walk(p)) {
                    for (Path f : walk.filter(x -> x.toString().endsWith(".class")).toList()) {
                        scanClassBytes(Files.readAllBytes(f), violations);
                        scannedClasses++;
                    }
                }
            } else if (entry.endsWith(".jar")) {
                try (ZipFile zf = new ZipFile(p.toFile())) {
                    var en = zf.entries();
                    while (en.hasMoreElements()) {
                        ZipEntry ze = en.nextElement();
                        if (ze.getName().endsWith(".class")) {
                            scanClassBytes(zf.getInputStream(ze).readAllBytes(), violations);
                            scannedClasses++;
                        }
                    }
                }
            }
        }

        assertTrue(scannedClasses >= 3900, "Expected to scan >= 3900 client + moon-lib classes, got " + scannedClasses);
        assertTrue(violations.isEmpty(), "Vendor isolation bytecode violations:\n" + String.join("\n", violations));
    }
}
