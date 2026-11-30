package org.lwjgl.openal;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashSet;
import java.util.StringTokenizer;
import javax.annotation.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.LWJGLException;
import org.lwjgl.system.APIUtil;
import org.lwjgl.system.Checks;
import org.lwjgl.system.FunctionProvider;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.ThreadLocalUtil;
import org.lwjgl.system.APIUtil.APIVersion;

public final class AL {
    static long alContext;
    static ALCdevice device;
    static ALCCapabilities alContextCaps;
    static ALCapabilities alCaps;
    private static boolean created = false;
    @Nullable
    private static FunctionProvider functionProvider;
    @Nullable
    private static ALCapabilities processCaps;
    private static final ThreadLocal<ALCapabilities> capabilitiesTLS = new ThreadLocal<>();
    private static AL.ShimA icd = new AL.ShimB();

    public static void create() throws LWJGLException {
        if (alContext == 0L) {
            long deviceHandle = ALC10.alcOpenDevice((ByteBuffer)null);
            if (deviceHandle == 0L) {
                throw new LWJGLException("Cannot open the device");
            }

            IntBuffer attribs = BufferUtils.createIntBuffer(16);
            attribs.put(4103);
            attribs.put(44100);
            attribs.put(4104);
            attribs.put(60);
            attribs.put(4105);
            attribs.put(0);
            attribs.put(0);
            attribs.flip();
            long contextHandle = ALC10.alcCreateContext(deviceHandle, attribs);
            ALC10.alcMakeContextCurrent(contextHandle);
            alContext = ALC10.alcCreateContext(contextHandle, (IntBuffer)null);
            alContextCaps = ALC.createCapabilities(alContext);
            alCaps = createCapabilities(alContextCaps);
            device = new ALCdevice(deviceHandle);
            created = true;
        }
    }

    public static boolean isCreated() {
        return created;
    }

    public static ALCdevice getDevice() {
        return device;
    }

    private AL() {
    }

    static void init() {
        functionProvider = new FunctionProvider() {
            private final long bvH = ALC.getFunctionProvider().getFunctionAddress("alGetProcAddress");

            @Override
            public long getFunctionAddress(ByteBuffer functionName) {
                long address = JNI.invokePP(MemoryUtil.memAddress(functionName), this.bvH);
                if (address == 0L && Checks.DEBUG_FUNCTIONS) {
                    APIUtil.apiLog("Failed to locate address for AL function " + MemoryUtil.memASCII(functionName));
                }

                return address;
            }
        };
    }

    public static void destroy() {
        if (functionProvider != null) {
            if (created) {
                ALC10.alcMakeContextCurrent(0L);
                ALC10.alcDestroyContext(alContext);
                ALC10.alcCloseDevice(device.device);
                alContext = -1L;
                device = null;
                created = false;
            }

            setCurrentProcess(null);
            functionProvider = null;
        }
    }

    public static void setCurrentProcess(@Nullable ALCapabilities caps) {
        processCaps = caps;
        capabilitiesTLS.set(null);
        icd.a(caps);
    }

    public static void setCurrentThread(@Nullable ALCapabilities caps) {
        capabilitiesTLS.set(caps);
        icd.a(caps);
    }

    public static ALCapabilities getCapabilities() {
        ALCapabilities caps = capabilitiesTLS.get();
        if (caps == null) {
            caps = processCaps;
        }

        return checkCapabilities(caps);
    }

    private static ALCapabilities checkCapabilities(@Nullable ALCapabilities caps) {
        if (caps == null) {
            throw new IllegalStateException(
                "No ALCapabilities instance set for the current thread or process. Possible solutions:\n\ta) Call AL.createCapabilities() after making a context current.\n\tb) Call AL.setCurrentProcess() or AL.setCurrentThread() if an ALCapabilities instance already exists."
            );
        } else {
            return caps;
        }
    }

    public static ALCapabilities createCapabilities(ALCCapabilities alcCaps) {
        FunctionProvider provider = ALC.check(functionProvider);
        ALCapabilities caps = null;

        try {
            long alGetString = provider.getFunctionAddress("alGetString");
            long alGetError = provider.getFunctionAddress("alGetError");
            long alIsExtensionPresent = provider.getFunctionAddress("alIsExtensionPresent");
            if (alGetString != 0L && alGetError != 0L && alIsExtensionPresent != 0L) {
                String versionString = MemoryUtil.memASCIISafe(JNI.invokeP(45058, alGetString));
                if (versionString != null && JNI.invokeI(alGetError) == 0) {
                    APIVersion version = APIUtil.apiParseVersion(versionString);
                    int majorVersion = version.major;
                    int minorVersion = version.minor;
                    int[][] versions = new int[][]{{0, 1}};
                    HashSet supportedExtensions = new HashSet(32);

                    for (int major = 1; major <= versions.length; major++) {
                        int[] minors = versions[major - 1];

                        for (int minor : minors) {
                            if (major < majorVersion || major == majorVersion && minor <= minorVersion) {
                                supportedExtensions.add("OpenAL" + major + minor);
                            }
                        }
                    }

                    String extensionsList = MemoryUtil.memASCIISafe(JNI.invokeP(45060, alGetString));
                    if (extensionsList != null) {
                        MemoryStack stack = MemoryStack.stackGet();
                        StringTokenizer tokenizer = new StringTokenizer(extensionsList);

                        while (tokenizer.hasMoreTokens()) {
                            String ext = tokenizer.nextToken();

                            try (MemoryStack frame = stack.push()) {
                                if (JNI.invokePZ(MemoryUtil.memAddress(frame.ASCII(ext, true)), alIsExtensionPresent)) {
                                    supportedExtensions.add(ext);
                                }
                            }
                        }
                    }

                    if (alcCaps.ALC_EXT_EFX) {
                        supportedExtensions.add("ALC_EXT_EFX");
                    }

                    return caps = new ALCapabilities(provider, supportedExtensions, BufferUtils::createPointerBuffer);
                } else {
                    throw new IllegalStateException("There is no OpenAL context current in the current thread or process.");
                }
            } else {
                throw new IllegalStateException("Core OpenAL functions could not be found. Make sure that the OpenAL library has been loaded correctly.");
            }
        } finally {
            if (alcCaps.ALC_EXT_thread_local_context && EXTThreadLocalContext.alcGetThreadContext() != 0L) {
                setCurrentThread(caps);
            } else {
                setCurrentProcess(caps);
            }
        }
    }

    static ALCapabilities getICD() {
        return ALC.check(icd.get());
    }

    private interface ShimA {
        default void a(@Nullable ALCapabilities caps) {
        }

        @Nullable
        ALCapabilities get();
    }

    private static class ShimB implements AL.ShimA {
        @Nullable
        private static ALCapabilities bvI;

        @Override
        public void a(@Nullable ALCapabilities caps) {
            if (bvI == null) {
                bvI = caps;
            } else if (caps != null && caps != bvI && ThreadLocalUtil.areCapabilitiesDifferent(bvI.addresses, caps.addresses)) {
                APIUtil.apiLog("[WARNING] Incompatible context detected. Falling back to thread/process lookup for AL contexts.");
                AL.icd = AL::getCapabilities;
            }
        }

        @Nullable
        @Override
        public ALCapabilities get() {
            return AL.ShimB.ShimA.bvJ;
        }

        private static final class ShimA {
            @Nullable
            static final ALCapabilities bvJ = AL.ShimB.bvI;

            static {
                if (bvJ == null) {
                    throw new IllegalStateException("No ALCapabilities instance has been set");
                }
            }
        }
    }
}
