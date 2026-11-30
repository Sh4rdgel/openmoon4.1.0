package org.lwjgl.openal;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import javax.annotation.Nullable;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class ALC10 {
    public static final int ALC_INVALID = -1;
    public static final int ALC_FALSE = 0;
    public static final int ALC_TRUE = 1;
    public static final int ALC_FREQUENCY = 4103;
    public static final int ALC_REFRESH = 4104;
    public static final int ALC_SYNC = 4105;
    public static final int ALC_NO_ERROR = 0;
    public static final int ALC_INVALID_DEVICE = 40961;
    public static final int ALC_INVALID_CONTEXT = 40962;
    public static final int ALC_INVALID_ENUM = 40963;
    public static final int ALC_INVALID_VALUE = 40964;
    public static final int ALC_OUT_OF_MEMORY = 40965;
    public static final int ALC_DEFAULT_DEVICE_SPECIFIER = 4100;
    public static final int ALC_DEVICE_SPECIFIER = 4101;
    public static final int ALC_EXTENSIONS = 4102;
    public static final int ALC_MAJOR_VERSION = 4096;
    public static final int ALC_MINOR_VERSION = 4097;
    public static final int ALC_ATTRIBUTES_SIZE = 4098;
    public static final int ALC_ALL_ATTRIBUTES = 4099;
    static ALCcontext alcContext;

    protected ALC10() {
        throw new UnsupportedOperationException();
    }

    static boolean isAvailable(ALCCapabilities caps) {
        return Checks.checkFunctions(
            caps.alcOpenDevice,
            caps.alcCloseDevice,
            caps.alcCreateContext,
            caps.alcMakeContextCurrent,
            caps.alcProcessContext,
            caps.alcSuspendContext,
            caps.alcDestroyContext,
            caps.alcGetCurrentContext,
            caps.alcGetContextsDevice,
            caps.alcIsExtensionPresent,
            caps.alcGetProcAddress,
            caps.alcGetEnumValue,
            caps.alcGetError,
            caps.alcGetString,
            caps.alcGetIntegerv
        );
    }

    public static ALCcontext alcCreateContext(ALCdevice device, IntBuffer attrList) {
        long contextHandle = alcCreateContext(device.device, attrList);
        alcContext = new ALCcontext(contextHandle);
        return alcContext;
    }

    public static ALCdevice alcGetContextsDevice(ALCcontext context) {
        return AL.device;
    }

    public static void alcGetInteger(ALCdevice device, int pname, IntBuffer integerData) {
        int value = alcGetInteger(device.device, pname);
        integerData.put(0, value);
    }

    public static long nalcOpenDevice(long deviceSpecifier) {
        long funcAddress = ALC.getICD().alcOpenDevice;
        return JNI.invokePP(deviceSpecifier, funcAddress);
    }

    @NativeType("ALCdevice *")
    public static long alcOpenDevice(@Nullable @NativeType("ALCchar const *") ByteBuffer deviceSpecifier) {
        if (Checks.CHECKS) {
            Checks.checkNT1Safe(deviceSpecifier);
        }

        return nalcOpenDevice(MemoryUtil.memAddressSafe(deviceSpecifier));
    }

    @NativeType("ALCdevice *")
    public static long alcOpenDevice(@Nullable @NativeType("ALCchar const *") CharSequence deviceSpecifier) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            stack.nUTF8Safe(deviceSpecifier, true);
            long specifierPtr = deviceSpecifier == null ? 0L : stack.getPointerAddress();
            return nalcOpenDevice(specifierPtr);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    @NativeType("ALCboolean")
    public static boolean alcCloseDevice(@NativeType("ALCdevice const *") long deviceHandle) {
        long funcAddress = ALC.getICD().alcCloseDevice;
        if (Checks.CHECKS) {
            Checks.check(deviceHandle);
        }

        return JNI.invokePZ(deviceHandle, funcAddress);
    }

    public static long nalcCreateContext(long deviceHandle, long attrList) {
        long funcAddress = ALC.getICD().alcCreateContext;
        if (Checks.CHECKS) {
            Checks.check(deviceHandle);
        }

        return JNI.invokePPP(deviceHandle, attrList, funcAddress);
    }

    @NativeType("ALCcontext *")
    public static long alcCreateContext(@NativeType("ALCdevice const *") long deviceHandle, @Nullable @NativeType("ALCint const *") IntBuffer attrList) {
        if (Checks.CHECKS) {
            Checks.checkNTSafe(attrList);
        }

        return nalcCreateContext(deviceHandle, MemoryUtil.memAddressSafe(attrList));
    }

    @NativeType("ALCboolean")
    public static boolean alcMakeContextCurrent(@NativeType("ALCcontext *") long contextHandle) {
        long funcAddress = ALC.getICD().alcMakeContextCurrent;
        return JNI.invokePZ(contextHandle, funcAddress);
    }

    @NativeType("ALCvoid")
    public static void alcProcessContext(@NativeType("ALCcontext *") long contextHandle) {
        long funcAddress = ALC.getICD().alcProcessContext;
        if (Checks.CHECKS) {
            Checks.check(contextHandle);
        }

        JNI.invokePV(contextHandle, funcAddress);
    }

    @NativeType("ALCvoid")
    public static void alcSuspendContext(@NativeType("ALCcontext *") long contextHandle) {
        long funcAddress = ALC.getICD().alcSuspendContext;
        if (Checks.CHECKS) {
            Checks.check(contextHandle);
        }

        JNI.invokePV(contextHandle, funcAddress);
    }

    @NativeType("ALCvoid")
    public static void alcDestroyContext(@NativeType("ALCcontext *") long contextHandle) {
        long funcAddress = ALC.getICD().alcDestroyContext;
        if (Checks.CHECKS) {
            Checks.check(contextHandle);
        }

        JNI.invokePV(contextHandle, funcAddress);
    }

    @NativeType("ALCcontext *")
    public static long alcGetCurrentContext() {
        long funcAddress = ALC.getICD().alcGetCurrentContext;
        return JNI.invokeP(funcAddress);
    }

    @NativeType("ALCdevice *")
    public static long alcGetContextsDevice(@NativeType("ALCcontext *") long contextHandle) {
        long funcAddress = ALC.getICD().alcGetContextsDevice;
        if (Checks.CHECKS) {
            Checks.check(contextHandle);
        }

        return JNI.invokePP(contextHandle, funcAddress);
    }

    public static boolean nalcIsExtensionPresent(long deviceHandle, long extName) {
        long funcAddress = ALC.getICD().alcIsExtensionPresent;
        return JNI.invokePPZ(deviceHandle, extName, funcAddress);
    }

    @NativeType("ALCboolean")
    public static boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") ByteBuffer extName) {
        if (Checks.CHECKS) {
            Checks.checkNT1(extName);
        }

        return nalcIsExtensionPresent(deviceHandle, MemoryUtil.memAddress(extName));
    }

    @NativeType("ALCboolean")
    public static boolean alcIsExtensionPresent(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") CharSequence extName) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            stack.nASCII(extName, true);
            long extNamePtr = stack.getPointerAddress();
            return nalcIsExtensionPresent(deviceHandle, extNamePtr);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static long nalcGetProcAddress(long deviceHandle, long funcName) {
        long funcAddress = ALC.getICD().alcGetProcAddress;
        return JNI.invokePPP(deviceHandle, funcName, funcAddress);
    }

    @NativeType("void *")
    public static long alcGetProcAddress(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALchar const *") ByteBuffer funcName) {
        if (Checks.CHECKS) {
            Checks.checkNT1(funcName);
        }

        return nalcGetProcAddress(deviceHandle, MemoryUtil.memAddress(funcName));
    }

    @NativeType("void *")
    public static long alcGetProcAddress(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALchar const *") CharSequence funcName) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            stack.nASCII(funcName, true);
            long funcNamePtr = stack.getPointerAddress();
            return nalcGetProcAddress(deviceHandle, funcNamePtr);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static int nalcGetEnumValue(long deviceHandle, long enumName) {
        long funcAddress = ALC.getICD().alcGetEnumValue;
        return JNI.invokePPI(deviceHandle, enumName, funcAddress);
    }

    @NativeType("ALCenum")
    public static int alcGetEnumValue(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") ByteBuffer enumName) {
        if (Checks.CHECKS) {
            Checks.checkNT1(enumName);
        }

        return nalcGetEnumValue(deviceHandle, MemoryUtil.memAddress(enumName));
    }

    @NativeType("ALCenum")
    public static int alcGetEnumValue(@NativeType("ALCdevice const *") long deviceHandle, @NativeType("ALCchar const *") CharSequence enumName) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            stack.nASCII(enumName, true);
            long enumNamePtr = stack.getPointerAddress();
            return nalcGetEnumValue(deviceHandle, enumNamePtr);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    @NativeType("ALCenum")
    public static int alcGetError(@NativeType("ALCdevice *") long deviceHandle) {
        long funcAddress = ALC.getICD().alcGetError;
        return JNI.invokePI(deviceHandle, funcAddress);
    }

    public static long nalcGetString(long deviceHandle, int param) {
        long funcAddress = ALC.getICD().alcGetString;
        return JNI.invokePP(deviceHandle, param, funcAddress);
    }

    @Nullable
    @NativeType("ALCchar const *")
    public static String alcGetString(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int param) {
        long resultPtr = nalcGetString(deviceHandle, param);
        return MemoryUtil.memUTF8Safe(resultPtr);
    }

    public static void nalcGetIntegerv(long deviceHandle, int param, int size, long values) {
        long funcAddress = ALC.getICD().alcGetIntegerv;
        JNI.invokePPV(deviceHandle, param, size, values, funcAddress);
    }

    @NativeType("ALCvoid")
    public static void alcGetIntegerv(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int param, @NativeType("ALCint *") IntBuffer values) {
        nalcGetIntegerv(deviceHandle, param, values.remaining(), MemoryUtil.memAddress(values));
    }

    @NativeType("ALCvoid")
    public static int alcGetInteger(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int param) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer values = stack.callocInt(1);
            nalcGetIntegerv(deviceHandle, param, 1, MemoryUtil.memAddress(values));
            return values.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    @NativeType("ALCcontext *")
    public static long alcCreateContext(@NativeType("ALCdevice const *") long deviceHandle, @Nullable @NativeType("ALCint const *") int[] attrList) {
        long funcAddress = ALC.getICD().alcCreateContext;
        if (Checks.CHECKS) {
            Checks.check(deviceHandle);
            Checks.checkNTSafe(attrList);
        }

        return JNI.invokePPP(deviceHandle, attrList, funcAddress);
    }

    @NativeType("ALCvoid")
    public static void alcGetIntegerv(@NativeType("ALCdevice *") long deviceHandle, @NativeType("ALCenum") int param, @NativeType("ALCint *") int[] values) {
        long funcAddress = ALC.getICD().alcGetIntegerv;
        JNI.invokePPV(deviceHandle, param, values.length, values, funcAddress);
    }
}
