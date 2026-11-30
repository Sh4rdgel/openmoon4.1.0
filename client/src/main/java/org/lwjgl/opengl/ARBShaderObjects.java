package org.lwjgl.opengl;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.APIUtil;
import org.lwjgl.system.Checks;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.NativeType;

public class ARBShaderObjects {
    public static final int GL_PROGRAM_OBJECT_ARB = 35648;
    public static final int GL_OBJECT_TYPE_ARB = 35662;
    public static final int GL_OBJECT_SUBTYPE_ARB = 35663;
    public static final int GL_OBJECT_DELETE_STATUS_ARB = 35712;
    public static final int GL_OBJECT_COMPILE_STATUS_ARB = 35713;
    public static final int GL_OBJECT_LINK_STATUS_ARB = 35714;
    public static final int GL_OBJECT_VALIDATE_STATUS_ARB = 35715;
    public static final int GL_OBJECT_INFO_LOG_LENGTH_ARB = 35716;
    public static final int GL_OBJECT_ATTACHED_OBJECTS_ARB = 35717;
    public static final int GL_OBJECT_ACTIVE_UNIFORMS_ARB = 35718;
    public static final int GL_OBJECT_ACTIVE_UNIFORM_MAX_LENGTH_ARB = 35719;
    public static final int GL_OBJECT_SHADER_SOURCE_LENGTH_ARB = 35720;
    public static final int GL_SHADER_OBJECT_ARB = 35656;
    public static final int GL_FLOAT_VEC2_ARB = 35664;
    public static final int GL_FLOAT_VEC3_ARB = 35665;
    public static final int GL_FLOAT_VEC4_ARB = 35666;
    public static final int GL_INT_VEC2_ARB = 35667;
    public static final int GL_INT_VEC3_ARB = 35668;
    public static final int GL_INT_VEC4_ARB = 35669;
    public static final int GL_BOOL_ARB = 35670;
    public static final int GL_BOOL_VEC2_ARB = 35671;
    public static final int GL_BOOL_VEC3_ARB = 35672;
    public static final int GL_BOOL_VEC4_ARB = 35673;
    public static final int GL_FLOAT_MAT2_ARB = 35674;
    public static final int GL_FLOAT_MAT3_ARB = 35675;
    public static final int GL_FLOAT_MAT4_ARB = 35676;
    public static final int GL_SAMPLER_1D_ARB = 35677;
    public static final int GL_SAMPLER_2D_ARB = 35678;
    public static final int GL_SAMPLER_3D_ARB = 35679;
    public static final int GL_SAMPLER_CUBE_ARB = 35680;
    public static final int GL_SAMPLER_1D_SHADOW_ARB = 35681;
    public static final int GL_SAMPLER_2D_SHADOW_ARB = 35682;
    public static final int GL_SAMPLER_2D_RECT_ARB = 35683;
    public static final int GL_SAMPLER_2D_RECT_SHADOW_ARB = 35684;

    protected ARBShaderObjects() {
        throw new UnsupportedOperationException();
    }

    static boolean isAvailable(GLCapabilities caps) {
        return Checks.checkFunctions(
            caps.glDeleteObjectARB,
            caps.glGetHandleARB,
            caps.glDetachObjectARB,
            caps.glCreateShaderObjectARB,
            caps.glShaderSourceARB,
            caps.glCompileShaderARB,
            caps.glCreateProgramObjectARB,
            caps.glAttachObjectARB,
            caps.glLinkProgramARB,
            caps.glUseProgramObjectARB,
            caps.glValidateProgramARB,
            caps.glUniform1fARB,
            caps.glUniform2fARB,
            caps.glUniform3fARB,
            caps.glUniform4fARB,
            caps.glUniform1iARB,
            caps.glUniform2iARB,
            caps.glUniform3iARB,
            caps.glUniform4iARB,
            caps.glUniform1fvARB,
            caps.glUniform2fvARB,
            caps.glUniform3fvARB,
            caps.glUniform4fvARB,
            caps.glUniform1ivARB,
            caps.glUniform2ivARB,
            caps.glUniform3ivARB,
            caps.glUniform4ivARB,
            caps.glUniformMatrix2fvARB,
            caps.glUniformMatrix3fvARB,
            caps.glUniformMatrix4fvARB,
            caps.glGetObjectParameterfvARB,
            caps.glGetObjectParameterivARB,
            caps.glGetInfoLogARB,
            caps.glGetAttachedObjectsARB,
            caps.glGetUniformLocationARB,
            caps.glGetActiveUniformARB,
            caps.glGetUniformfvARB,
            caps.glGetUniformivARB,
            caps.glGetShaderSourceARB
        );
    }

    public static void glShaderSourceARB(int shaderObj, ByteBuffer string) {
        byte[] bytes = new byte[string.remaining()];
        string.get(bytes);
        glShaderSourceARB(shaderObj, new String(bytes));
    }

    public static void b(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        glUniform4ARB(location, values);
    }

    public static void c(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        glUniform1ARB(location, values);
    }

    public static void d(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        glUniform2ARB(location, values);
    }

    public static void e(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        glUniform3ARB(location, values);
    }

    public static void a(@NativeType("GLint") int location, @NativeType("GLfloat const *") IntBuffer values) {
        glUniform4ARB(location, values);
    }

    public static void b(@NativeType("GLint") int location, @NativeType("GLfloat const *") IntBuffer values) {
        glUniform1ARB(location, values);
    }

    public static void c(@NativeType("GLint") int location, @NativeType("GLfloat const *") IntBuffer values) {
        glUniform2ARB(location, values);
    }

    public static void d(@NativeType("GLint") int location, @NativeType("GLfloat const *") IntBuffer values) {
        glUniform3ARB(location, values);
    }

    public static void c(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        glGetObjectParameterARB(obj, pname, params);
    }

    public static native void glDeleteObjectARB(@NativeType("GLhandleARB") int obj);

    @NativeType("GLhandleARB")
    public static native int glGetHandleARB(@NativeType("GLenum") int pname);

    public static native void glDetachObjectARB(@NativeType("GLhandleARB") int containerObj, @NativeType("GLhandleARB") int attachedObj);

    @NativeType("GLhandleARB")
    public static native int glCreateShaderObjectARB(@NativeType("GLenum") int shaderType);

    public static native void nglShaderSourceARB(int shaderObj, int count, long string, long length);

    public static void a(
        @NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") PointerBuffer string, @Nullable @NativeType("GLint const *") IntBuffer length
    ) {
        if (Checks.CHECKS) {
            Checks.checkSafe(length, string.remaining());
        }

        nglShaderSourceARB(shaderObj, string.remaining(), MemoryUtil.memAddress(string), MemoryUtil.memAddressSafe(length));
    }

    public static void glShaderSourceARB(@NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") CharSequence... string) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            long stringAddress = APIUtil.apiArrayi(stack, MemoryUtil::memUTF8, string);
            nglShaderSourceARB(shaderObj, string.length, stringAddress, stringAddress - ((long)string.length << 2));
            APIUtil.apiArrayFree(stringAddress, string.length);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static void glShaderSourceARB(@NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") CharSequence string) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            long stringAddress = APIUtil.apiArrayi(stack, MemoryUtil::memUTF8, string);
            nglShaderSourceARB(shaderObj, 1, stringAddress, stringAddress - 4L);
            APIUtil.apiArrayFree(stringAddress, 1);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void glCompileShaderARB(@NativeType("GLhandleARB") int shaderObj);

    @NativeType("GLhandleARB")
    public static native int glCreateProgramObjectARB();

    public static native void glAttachObjectARB(@NativeType("GLhandleARB") int containerObj, @NativeType("GLhandleARB") int obj);

    public static native void glLinkProgramARB(@NativeType("GLhandleARB") int programObj);

    public static native void glUseProgramObjectARB(@NativeType("GLhandleARB") int programObj);

    public static native void glValidateProgramARB(@NativeType("GLhandleARB") int programObj);

    public static native void glUniform1fARB(@NativeType("GLint") int location, @NativeType("GLfloat") float v0);

    public static native void glUniform2fARB(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1);

    public static native void glUniform3fARB(
        @NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2
    );

    public static native void glUniform4fARB(
        @NativeType("GLint") int location,
        @NativeType("GLfloat") float v0,
        @NativeType("GLfloat") float v1,
        @NativeType("GLfloat") float v2,
        @NativeType("GLfloat") float v3
    );

    public static native void glUniform1iARB(@NativeType("GLint") int location, @NativeType("GLint") int v0);

    public static native void glUniform2iARB(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1);

    public static native void glUniform3iARB(
        @NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1, @NativeType("GLint") int v2
    );

    public static native void glUniform4iARB(
        @NativeType("GLint") int location,
        @NativeType("GLint") int v0,
        @NativeType("GLint") int v1,
        @NativeType("GLint") int v2,
        @NativeType("GLint") int v3
    );

    public static native void nglUniform1fvARB(int location, int count, long value);

    public static void glUniform4ARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        nglUniform1fvARB(location, values.remaining(), MemoryUtil.memAddress(values));
    }

    public static native void nglUniform2fvARB(int location, int count, long value);

    public static void glUniform1ARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        nglUniform2fvARB(location, values.remaining() >> 1, MemoryUtil.memAddress(values));
    }

    public static native void nglUniform3fvARB(int location, int count, long value);

    public static void glUniform2ARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        nglUniform3fvARB(location, values.remaining() / 3, MemoryUtil.memAddress(values));
    }

    public static native void nglUniform4fvARB(int location, int count, long value);

    public static void glUniform3ARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer values) {
        nglUniform4fvARB(location, values.remaining() >> 2, MemoryUtil.memAddress(values));
    }

    public static native void nglUniform1ivARB(int location, int count, long value);

    public static void glUniform4ARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer values) {
        nglUniform1ivARB(location, values.remaining(), MemoryUtil.memAddress(values));
    }

    public static native void nglUniform2ivARB(int location, int count, long value);

    public static void glUniform1ARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer values) {
        nglUniform2ivARB(location, values.remaining() >> 1, MemoryUtil.memAddress(values));
    }

    public static native void nglUniform3ivARB(int location, int count, long value);

    public static void glUniform2ARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer values) {
        nglUniform3ivARB(location, values.remaining() / 3, MemoryUtil.memAddress(values));
    }

    public static native void nglUniform4ivARB(int location, int count, long value);

    public static void glUniform3ARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer values) {
        nglUniform4ivARB(location, values.remaining() >> 2, MemoryUtil.memAddress(values));
    }

    public static native void nglUniformMatrix2fvARB(int location, int count, boolean transpose, long value);

    public static void glUniformMatrix2ARB(
        @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer matrices
    ) {
        nglUniformMatrix2fvARB(location, matrices.remaining() >> 2, transpose, MemoryUtil.memAddress(matrices));
    }

    public static native void nglUniformMatrix3fvARB(int location, int count, boolean transpose, long value);

    public static void glUniformMatrix3ARB(
        @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer matrices
    ) {
        nglUniformMatrix3fvARB(location, matrices.remaining() / 9, transpose, MemoryUtil.memAddress(matrices));
    }

    public static native void nglUniformMatrix4fvARB(int location, int count, boolean transpose, long value);

    public static void glUniformMatrix4ARB(
        @NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer matrices
    ) {
        nglUniformMatrix4fvARB(location, matrices.remaining() >> 4, transpose, MemoryUtil.memAddress(matrices));
    }

    public static native void nglGetObjectParameterfvARB(int obj, int pname, long params);

    public static void glGetObjectParameterARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetObjectParameterfvARB(obj, pname, MemoryUtil.memAddress(params));
    }

    public static native void nglGetObjectParameterivARB(int obj, int pname, long params);

    public static void glGetObjectParameterARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetObjectParameterivARB(obj, pname, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static int glGetObjectParameteriARB(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer params = stack.callocInt(1);
            nglGetObjectParameterivARB(obj, pname, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetInfoLogARB(int obj, int maxLength, long length, long infoLog);

    public static void glGetInfoLogARB(
        @NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLcharARB *") ByteBuffer infoLog
    ) {
        if (Checks.CHECKS) {
            Checks.checkSafe(length, 1);
        }

        nglGetInfoLogARB(obj, infoLog.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(infoLog));
    }

    @NativeType("void")
    public static String glGetInfoLogARB(@NativeType("GLhandleARB") int obj, @NativeType("GLsizei") int maxLength) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();
        ByteBuffer infoLog = MemoryUtil.memAlloc(maxLength);

        try {
            IntBuffer length = stack.ints(0);
            nglGetInfoLogARB(obj, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(infoLog));
            return MemoryUtil.memUTF8(infoLog, length.get(0));
        } finally {
            MemoryUtil.memFree(infoLog);
            stack.setPointer(stackPointer);
        }
    }

    @NativeType("void")
    public static String la(@NativeType("GLhandleARB") int obj) {
        return glGetInfoLogARB(obj, glGetObjectParameteriARB(obj, 35716));
    }

    public static native void nglGetAttachedObjectsARB(int containerObj, int maxCount, long count, long obj);

    public static void glGetAttachedObjectsARB(
        @NativeType("GLhandleARB") int containerObj, @Nullable @NativeType("GLsizei *") IntBuffer count, @NativeType("GLhandleARB *") IntBuffer obj
    ) {
        if (Checks.CHECKS) {
            Checks.checkSafe(count, 1);
        }

        nglGetAttachedObjectsARB(containerObj, obj.remaining(), MemoryUtil.memAddressSafe(count), MemoryUtil.memAddress(obj));
    }

    public static native int nglGetUniformLocationARB(int programObj, long name);

    @NativeType("GLint")
    public static int glGetUniformLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLcharARB const *") ByteBuffer name) {
        if (Checks.CHECKS) {
            Checks.checkNT1(name);
        }

        return nglGetUniformLocationARB(programObj, MemoryUtil.memAddress(name));
    }

    @NativeType("GLint")
    public static int glGetUniformLocationARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLcharARB const *") CharSequence name) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            stack.nUTF8(name, true);
            long nameAddress = stack.getPointerAddress();
            return nglGetUniformLocationARB(programObj, nameAddress);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetActiveUniformARB(int programObj, int index, int maxLength, long length, long size, long type, long name);

    public static void glGetActiveUniformARB(
        @NativeType("GLhandleARB") int programObj,
        @NativeType("GLuint") int index,
        @Nullable @NativeType("GLsizei *") IntBuffer length,
        @NativeType("GLint *") IntBuffer size,
        @NativeType("GLenum *") IntBuffer type,
        @NativeType("GLcharARB *") ByteBuffer name
    ) {
        if (Checks.CHECKS) {
            Checks.checkSafe(length, 1);
            Checks.check(size, 1);
            Checks.check(type, 1);
        }

        nglGetActiveUniformARB(
            programObj,
            index,
            name.remaining(),
            MemoryUtil.memAddressSafe(length),
            MemoryUtil.memAddress(size),
            MemoryUtil.memAddress(type),
            MemoryUtil.memAddress(name)
        );
    }

    @NativeType("void")
    public static String c(
        @NativeType("GLhandleARB") int programObj,
        @NativeType("GLuint") int index,
        @NativeType("GLsizei") int maxLength,
        @NativeType("GLint *") IntBuffer size,
        @NativeType("GLenum *") IntBuffer type
    ) {
        if (Checks.CHECKS) {
            Checks.check(size, 1);
            Checks.check(type, 1);
        }

        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer length = stack.ints(0);
            ByteBuffer name = stack.malloc(maxLength);
            nglGetActiveUniformARB(
                programObj, index, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(size), MemoryUtil.memAddress(type), MemoryUtil.memAddress(name)
            );
            return MemoryUtil.memUTF8(name, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    @NativeType("void")
    public static String a(
        @NativeType("GLhandleARB") int programObj, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type
    ) {
        return c(programObj, index, glGetObjectParameteriARB(programObj, 35719), size, type);
    }

    public static native void nglGetUniformfvARB(int programObj, int location, long params);

    public static void glGetUniformARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetUniformfvARB(programObj, location, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static float glGetObjectParameterfARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            FloatBuffer params = stack.callocFloat(1);
            nglGetUniformfvARB(programObj, location, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetUniformivARB(int programObj, int location, long params);

    public static void glGetUniformARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
        if (Checks.CHECKS) {
            Checks.check(params, 1);
        }

        nglGetUniformivARB(programObj, location, MemoryUtil.memAddress(params));
    }

    @NativeType("void")
    public static int glGetActiveUniformSizeARB(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();

        try {
            IntBuffer params = stack.callocInt(1);
            nglGetUniformivARB(programObj, location, MemoryUtil.memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    public static native void nglGetShaderSourceARB(int obj, int maxLength, long length, long source);

    public static void glGetShaderSourceARB(
        @NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLcharARB *") ByteBuffer source
    ) {
        if (Checks.CHECKS) {
            Checks.checkSafe(length, 1);
        }

        nglGetShaderSourceARB(obj, source.remaining(), MemoryUtil.memAddressSafe(length), MemoryUtil.memAddress(source));
    }

    @NativeType("void")
    public static String glGetShaderSourceARB(@NativeType("GLhandleARB") int obj, @NativeType("GLsizei") int maxLength) {
        MemoryStack stack = MemoryStack.stackGet();
        int stackPointer = stack.getPointer();
        ByteBuffer source = MemoryUtil.memAlloc(maxLength);

        try {
            IntBuffer length = stack.ints(0);
            nglGetShaderSourceARB(obj, maxLength, MemoryUtil.memAddress(length), MemoryUtil.memAddress(source));
            return MemoryUtil.memUTF8(source, length.get(0));
        } finally {
            MemoryUtil.memFree(source);
            stack.setPointer(stackPointer);
        }
    }

    @NativeType("void")
    public static String lb(@NativeType("GLhandleARB") int obj) {
        return glGetShaderSourceARB(obj, glGetObjectParameteriARB(obj, 35720));
    }

    public static void a(
        @NativeType("GLhandleARB") int shaderObj, @NativeType("GLcharARB const **") PointerBuffer string, @Nullable @NativeType("GLint const *") int[] length
    ) {
        long functionAddress = GL.getICD().glShaderSourceARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.checkSafe(length, string.remaining());
        }

        JNI.callPPV(shaderObj, string.remaining(), MemoryUtil.memAddress(string), length, functionAddress);
    }

    public static void b(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] values) {
        long functionAddress = GL.getICD().glUniform1fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length, values, functionAddress);
    }

    public static void c(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] values) {
        long functionAddress = GL.getICD().glUniform2fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length >> 1, values, functionAddress);
    }

    public static void d(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] values) {
        long functionAddress = GL.getICD().glUniform3fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length / 3, values, functionAddress);
    }

    public static void e(@NativeType("GLint") int location, @NativeType("GLfloat const *") float[] values) {
        long functionAddress = GL.getICD().glUniform4fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length >> 2, values, functionAddress);
    }

    public static void f(@NativeType("GLint") int location, @NativeType("GLint const *") int[] values) {
        long functionAddress = GL.getICD().glUniform1ivARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length, values, functionAddress);
    }

    public static void g(@NativeType("GLint") int location, @NativeType("GLint const *") int[] values) {
        long functionAddress = GL.getICD().glUniform2ivARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length >> 1, values, functionAddress);
    }

    public static void h(@NativeType("GLint") int location, @NativeType("GLint const *") int[] values) {
        long functionAddress = GL.getICD().glUniform3ivARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length / 3, values, functionAddress);
    }

    public static void i(@NativeType("GLint") int location, @NativeType("GLint const *") int[] values) {
        long functionAddress = GL.getICD().glUniform4ivARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, values.length >> 2, values, functionAddress);
    }

    public static void a(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] matrices) {
        long functionAddress = GL.getICD().glUniformMatrix2fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, matrices.length >> 2, transpose, matrices, functionAddress);
    }

    public static void b(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] matrices) {
        long functionAddress = GL.getICD().glUniformMatrix3fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, matrices.length / 9, transpose, matrices, functionAddress);
    }

    public static void c(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") float[] matrices) {
        long functionAddress = GL.getICD().glUniformMatrix4fvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
        }

        JNI.callPV(location, matrices.length >> 4, transpose, matrices, functionAddress);
    }

    public static void a(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLfloat *") float[] params) {
        long functionAddress = GL.getICD().glGetObjectParameterfvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(obj, pname, params, functionAddress);
    }

    public static void a(@NativeType("GLhandleARB") int obj, @NativeType("GLenum") int pname, @NativeType("GLint *") int[] params) {
        long functionAddress = GL.getICD().glGetObjectParameterivARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(obj, pname, params, functionAddress);
    }

    public static void a(@NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLcharARB *") ByteBuffer infoLog) {
        long functionAddress = GL.getICD().glGetInfoLogARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.checkSafe(length, 1);
        }

        JNI.callPPV(obj, infoLog.remaining(), length, MemoryUtil.memAddress(infoLog), functionAddress);
    }

    public static void a(@NativeType("GLhandleARB") int containerObj, @Nullable @NativeType("GLsizei *") int[] count, @NativeType("GLhandleARB *") int[] obj) {
        long functionAddress = GL.getICD().glGetAttachedObjectsARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.checkSafe(count, 1);
        }

        JNI.callPPV(containerObj, obj.length, count, obj, functionAddress);
    }

    public static void a(
        @NativeType("GLhandleARB") int programObj,
        @NativeType("GLuint") int index,
        @Nullable @NativeType("GLsizei *") int[] length,
        @NativeType("GLint *") int[] size,
        @NativeType("GLenum *") int[] type,
        @NativeType("GLcharARB *") ByteBuffer name
    ) {
        long functionAddress = GL.getICD().glGetActiveUniformARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.checkSafe(length, 1);
            Checks.check(size, 1);
            Checks.check(type, 1);
        }

        JNI.callPPPPV(programObj, index, name.remaining(), length, size, type, MemoryUtil.memAddress(name), functionAddress);
    }

    public static void b(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLfloat *") float[] params) {
        long functionAddress = GL.getICD().glGetUniformfvARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(programObj, location, params, functionAddress);
    }

    public static void b(@NativeType("GLhandleARB") int programObj, @NativeType("GLint") int location, @NativeType("GLint *") int[] params) {
        long functionAddress = GL.getICD().glGetUniformivARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.check(params, 1);
        }

        JNI.callPV(programObj, location, params, functionAddress);
    }

    public static void b(@NativeType("GLhandleARB") int obj, @Nullable @NativeType("GLsizei *") int[] length, @NativeType("GLcharARB *") ByteBuffer source) {
        long functionAddress = GL.getICD().glGetShaderSourceARB;
        if (Checks.CHECKS) {
            Checks.check(functionAddress);
            Checks.checkSafe(length, 1);
        }

        JNI.callPPV(obj, source.remaining(), length, MemoryUtil.memAddress(source), functionAddress);
    }

    static {
        GL.initialize();
    }
}
