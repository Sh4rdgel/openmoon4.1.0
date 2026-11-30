package org.lwjgl.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import org.lwjgl.LWJGLException;
import org.lwjgl.LWJGLUtil;
import org.lwjgl.opengl.DisplayMode;

public final class Display {
    private static final boolean DEBUG = false;

    public static DisplayMode[] getAvailableDisplayModes(int minWidth, int minHeight, int maxWidth, int maxHeight, int minBPP, int maxBPP, int minFreq, int maxFreq) throws LWJGLException {
        DisplayMode[] modes = org.lwjgl.opengl.Display.getAvailableDisplayModes();
        if (LWJGLUtil.DEBUG) {
            System.out.println("Available screen modes:");

            for (DisplayMode mode : modes) {
                System.out.println(mode);
            }
        }

        ArrayList matches = new ArrayList(modes.length);

        for (int i = 0; i < modes.length; i++) {
            assert modes[i] != null : i + " " + modes.length;
            if ((minWidth == -1 || modes[i].getWidth() >= minWidth)
                && (maxWidth == -1 || modes[i].getWidth() <= maxWidth)
                && (minHeight == -1 || modes[i].getHeight() >= minHeight)
                && (maxHeight == -1 || modes[i].getHeight() <= maxHeight)
                && (minBPP == -1 || modes[i].getBitsPerPixel() >= minBPP)
                && (maxBPP == -1 || modes[i].getBitsPerPixel() <= maxBPP)
                && (modes[i].getFrequency() == 0 || (minFreq == -1 || modes[i].getFrequency() >= minFreq) && (maxFreq == -1 || modes[i].getFrequency() <= maxFreq))
                )
             {
                matches.add(modes[i]);
            }
        }

        DisplayMode[] ret = new DisplayMode[matches.size()];
        matches.toArray(ret);
        if (LWJGLUtil.DEBUG) {
        }

        return ret;
    }

    public static DisplayMode setDisplayMode(DisplayMode[] dm, final String[] param) throws Exception {
        class FieldAccessor {
            final String fieldName;
            final int order;
            final int preferred;
            final boolean usePreferred;

            FieldAccessor(String name, int sortOrder, int preferredValue, boolean preferExact) {
                this.fieldName = name;
                this.order = sortOrder;
                this.preferred = preferredValue;
                this.usePreferred = preferExact;
            }

            int getInt(DisplayMode dm) {
                if ("width".equals(this.fieldName)) {
                    return dm.getWidth();
                } else if ("height".equals(this.fieldName)) {
                    return dm.getHeight();
                } else if ("freq".equals(this.fieldName)) {
                    return dm.getFrequency();
                } else if ("bpp".equals(this.fieldName)) {
                    return dm.getBitsPerPixel();
                } else {
                    throw new IllegalArgumentException("Unknown field " + this.fieldName);
                }
            }
        }

        class Sorter implements Comparator<DisplayMode> {
            final FieldAccessor[] accessors = new FieldAccessor[param.length];

            Sorter() {
                for (int i = 0; i < this.accessors.length; i++) {
                    int eqIndex = param[i].indexOf(61);
                    if (eqIndex > 0) {
                        this.accessors[i] = new FieldAccessor(param[i].substring(0, eqIndex), 0, Integer.parseInt(param[i].substring(eqIndex + 1)), true);
                    } else if (param[i].charAt(0) == '-') {
                        this.accessors[i] = new FieldAccessor(param[i].substring(1), -1, 0, false);
                    } else {
                        this.accessors[i] = new FieldAccessor(param[i], 1, 0, false);
                    }
                }
            }

            public int compare(DisplayMode dm1, DisplayMode dm2) {
                for (FieldAccessor accessor : this.accessors) {
                    int val1 = accessor.getInt(dm1);
                    int val2 = accessor.getInt(dm2);
                    if (accessor.usePreferred && val1 != val2) {
                        if (val1 == accessor.preferred) {
                            return -1;
                        }

                        if (val2 == accessor.preferred) {
                            return 1;
                        }

                        int absDiff1 = Math.abs(val1 - accessor.preferred);
                        int absDiff2 = Math.abs(val2 - accessor.preferred);
                        if (absDiff1 < absDiff2) {
                            return -1;
                        }

                        if (absDiff1 > absDiff2) {
                            return 1;
                        }
                    } else {
                        if (val1 < val2) {
                            return accessor.order;
                        }

                        if (val1 != val2) {
                            return -accessor.order;
                        }
                    }
                }

                return 0;
            }
        }

        Arrays.sort(dm, new Sorter());
        if (LWJGLUtil.DEBUG) {
            System.out.println("Sorted display modes:");

            for (DisplayMode mode : dm) {
                System.out.println(mode);
            }
        }

        for (DisplayMode candidate : dm) {
            try {
                if (LWJGLUtil.DEBUG) {
                    System.out.println("Attempting to set displaymode: " + candidate);
                }

                org.lwjgl.opengl.Display.setDisplayMode(candidate);
                return candidate;
            } catch (Exception exception) {
                if (LWJGLUtil.DEBUG) {
                    System.out.println("Failed to set display mode to " + candidate);
                    exception.printStackTrace();
                }
            }
        }

        throw new Exception("Failed to set display mode.");


    }
}
