package net.optifine.util;

public class LockCounter {
    private int lockCount;

    public boolean unlock() {
        this.lockCount++;
        return this.lockCount == 1;
    }

    public boolean lock() {
        if (this.lockCount <= 0) {
            return false;
        }

        this.lockCount--;
        return this.lockCount == 0;
    }

    public boolean isLocked() {
        return this.lockCount > 0;
    }

    public int getLockCount() {
        return this.lockCount;
    }

    @Override
    public String toString() {
        return "lockCount: " + this.lockCount;
    }
}
