package org.lwjgl.opengl;

public class OpenGLException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public OpenGLException(int errorCode) {
        this(createErrorMessage(errorCode));
    }

    private static String createErrorMessage(int errorCode) {
        String errorString = Util.translateGLErrorString(errorCode);
        return errorString + " (" + errorCode + ")";
    }

    public OpenGLException() {
    }

    public OpenGLException(String message) {
        super(message);
    }

    public OpenGLException(String message, Throwable cause) {
        super(message, cause);
    }

    public OpenGLException(Throwable cause) {
        super(cause);
    }
}
