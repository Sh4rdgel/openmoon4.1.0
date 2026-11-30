package org.lwjgl.openal;

import java.nio.IntBuffer;

public class EFX10 {
    public static final int bvN = 32769;
    public static final int bvO = 1;
    public static final int bvP = 4;
    public static final float bvQ = 0.0F;
    public static final int bvR = 3;
    public static final float bvS = 0.99F;
    public static final float bvT = 0.0F;
    public static final int bvU = 1;
    public static final float bvV = 0.207F;
    public static final float bvW = 0.0F;
    public static final int bvX = 4;
    public static final float bvY = 1.0F;
    public static final float bvZ = 0.0F;
    public static final int bwa = 2;
    public static final float bwb = 0.404F;
    public static final float bwc = -1.0F;
    public static final int bwd = 5;
    public static final float bwe = 1.0F;
    public static final int bwf = 1;
    public static final int bwg = 0;
    public static final int bwh = 1;
    public static final int bwi = 2;
    public static final int bwj = 9;
    public static final float bwk = 8000.0F;
    public static final int bwl = 1;
    public static final float bwm = 0.0F;
    public static final float bwn = 24000.0F;
    public static final int bwo = 2;
    public static final float bwp = 0.0F;
    public static final int bwq = 3;
    public static final int bwr = 32769;
    public static final int bws = 1;
    public static final int bwt = 1;
    public static final int bwu = 2;
    public static final int bwv = 0;
    public static final int bww = 0;
    public static final int bwx = 131078;
    public static final int bwy = 131077;
    public static final int bwz = 131075;
    public static final int bwA = 131073;
    public static final int bwB = 5;
    public static final int bwC = 2;
    public static final int bwD = 3;
    public static final int bwE = 0;
    public static final int bwF = 32768;
    public static final int bwG = 2;
    public static final int bwH = 3;
    public static final int bwI = 5;
    public static final int bwJ = 6;
    public static final int bwK = 7;
    public static final int bwL = 8;
    public static final int bwM = 10;
    public static final int bwN = 11;
    public static final int bwO = 12;

    public static int aRM() {
        return EXTEfx.alGenAuxiliaryEffectSlots();
    }

    public static int aRN() {
        return EXTEfx.alGenFilters();
    }

    public static void kV(int filter) {
        EXTEfx.alDeleteFilters(filter);
    }

    public static void alBufferi(int filter, int param, int value) {
        EXTEfx.alFilteri(filter, param, value);
    }

    public static void alBufferf(int filter, int param, float value) {
        EXTEfx.alFilterf(filter, param, value);
    }

    public static float alGetBufferf(int filter, int param) {
        return EXTEfx.alGetFilterf(filter, param);
    }

    public static int aRO() {
        return EXTEfx.alGenEffects();
    }

    public static void kW(int effectSlot) {
        EXTEfx.alDeleteAuxiliaryEffectSlots(effectSlot);
    }

    public static void kX(int effectSlot) {
        EXTEfx.alDeleteAuxiliaryEffectSlots(effectSlot);
    }

    public static void nalBufferi(int effect, int param, int value) {
        EXTEfx.alEffecti(effect, param, value);
    }

    public static float nalGetBufferf(int effect, int param) {
        return EXTEfx.alGetEffectf(effect, param);
    }

    public static int alGetBufferi(int effect, int param) {
        return EXTEfx.alGetEffecti(effect, param);
    }

    public static void nalBufferf(int effect, int param, float value) {
        EXTEfx.alEffectf(effect, param, value);
    }

    public static void av(int effectSlot, int param, int value) {
        EXTEfx.alAuxiliaryEffectSloti(effectSlot, param, value);
    }

    public static void g(IntBuffer effectSlots) {
        EXTEfx.alGenAuxiliaryEffectSlots(effectSlots);
    }

    public static void h(IntBuffer effects) {
        EXTEfx.alGenEffects(effects);
    }

    public static void i(IntBuffer effects) {
        EXTEfx.alDeleteEffects(effects);
    }

    public static void j(IntBuffer effectSlots) {
        EXTEfx.alDeleteAuxiliaryEffectSlots(effectSlots);
    }

    public static void k(IntBuffer filters) {
        EXTEfx.alGenFilters(filters);
    }

    public static void l(IntBuffer filters) {
        EXTEfx.alDeleteFilters(filters);
    }
}
