package com.moon.client.render;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MoonClass_sb {
    private static final String DR = "#version 120\n#extension GL_EXT_gpu_shader4 : enable\n";
    private static final Pattern DS = Pattern.compile("^\\s*#version\\b.*$");
    private static final Pattern DT = Pattern.compile("\\blayout\\s*\\([^)]*\\)\\s*");
    private static final Pattern DU = Pattern.compile("^(\\s*)((?:flat|smooth|noperspective)\\s+)?(in|out)\\s+(.*;\\s*)$");
    private static final Pattern DV = Pattern.compile("^\\s*\\w+\\s+(\\w+)\\s*;\\s*$");
    private static final Pattern DW = Pattern.compile("(?<![\\w.])texture(\\s*\\()");
    private static final Pattern DX = Pattern.compile("(?<![\\w.])texelFetch(\\s*\\()");
    private static final Pattern DY = Pattern.compile("(?<![\\w.])round\\s*\\(");
    private static final Pattern Ey = Pattern.compile("\\b(float|int|vec[234]|ivec[234]|mat[234])\\s*\\[\\s*(\\w+)\\s*]\\s+(\\w+)\\s*;");

    public static String b(int shaderType, String source) {
        if (source == null) {
            return null;
        }

        boolean isFragment = shaderType == 35632;
        LinkedHashMap fragOutputs = new LinkedHashMap();
        StringBuilder bodyBuilder = new StringBuilder(source.length() + 256);

        for (String line : source.split("\\r?\\n", -1)) {
            if (!DS.matcher(line).matches()) {
                line = DT.matcher(line).replaceAll("");
                Matcher ioMatcher = DU.matcher(line);
                if (ioMatcher.matches()) {
                    String indent = ioMatcher.group(1);
                    String qualifier = ioMatcher.group(2) == null ? "" : ioMatcher.group(2);
                    boolean isInput = ioMatcher.group(3).equals("in");
                    String declaration = ioMatcher.group(4);
                    if (isFragment && !isInput) {
                        Matcher outNameMatcher = DV.matcher(declaration);
                        if (outNameMatcher.matches()) {
                            fragOutputs.put(outNameMatcher.group(1), fragOutputs.size());
                            continue;
                        }
                    }

                    String storageKeyword = !isFragment && isInput ? "attribute " : "varying ";
                    line = indent + qualifier + storageKeyword + declaration;
                }

                line = Ey.matcher(line).replaceAll("$1 $3[$2];");
                line = DW.matcher(line).replaceAll("texture2D$1");
                line = DX.matcher(line).replaceAll("texelFetch2D$1");
                bodyBuilder.append(line).append('\n');
            }
        }

        StringBuilder headerBuilder = new StringBuilder(bodyBuilder.length() + 256).append("#version 120\n#extension GL_EXT_gpu_shader4 : enable\n");
        if (DY.matcher(bodyBuilder).find()) {
            headerBuilder.append("#define round(x) floor((x) + 0.5)\n");
        }

        for (Entry entry : (Iterable<Entry>)(Object)d(fragOutputs).entrySet()) {
            headerBuilder.append("#define ").append((String)entry.getKey()).append(" gl_FragData[").append(entry.getValue()).append("]\n");
        }

        return headerBuilder.append(bodyBuilder).toString();
    }

    private static Map<String, Integer> d(Map<String, Integer> outputs) {
        LinkedHashMap assigned = new LinkedHashMap();
        int nextIndex = 0;

        for (String name : outputs.keySet()) {
            if (name.equals("fragColor")) {
                assigned.put(name, 0);
            } else if (name.equals("optionalColor")) {
                assigned.put(name, 1);
            }
        }

        for (String remainingName : outputs.keySet()) {
            if (!assigned.containsKey(remainingName)) {
                while (assigned.containsValue(nextIndex)) {
                    nextIndex++;
                }

                assigned.put(remainingName, nextIndex);
            }
        }

        return assigned;
    }
}
