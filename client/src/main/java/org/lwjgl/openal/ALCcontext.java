package org.lwjgl.openal;

import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;

public final class ALCcontext {
    final long context;
    private boolean valid;

    ALCcontext(long context) {
        this.context = context;
        this.valid = true;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof ALCcontext ? ((ALCcontext)obj).context == this.context : super.equals(obj);
    }

    static IntBuffer createAttributeList(int contextFrequency, int contextRefresh, int contextSynchronized) {
        IntBuffer attribList = BufferUtils.createIntBuffer(7);
        attribList.put(4103);
        attribList.put(contextFrequency);
        attribList.put(4104);
        attribList.put(contextRefresh);
        attribList.put(4105);
        attribList.put(contextSynchronized);
        attribList.put(0);
        return attribList;
    }

    void setInvalid() {
        this.valid = false;
    }

    public boolean isValid() {
        return this.valid;
    }
}
