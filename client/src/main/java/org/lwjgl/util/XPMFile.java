package org.lwjgl.util;

import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class XPMFile {
    private byte[] bytes;
    private static final int WIDTH = 0;
    private static final int HEIGHT = 1;
    private static final int NUMBER_OF_COLORS = 2;
    private static final int CHARACTERS_PER_PIXEL = 3;
    private static int[] format = new int[4];

    private XPMFile() {
    }

    public static XPMFile load(String file) throws IOException {
        return load(new FileInputStream(file));
    }

    public static XPMFile load(InputStream is) {
        XPMFile xpmFile = new XPMFile();
        xpmFile.readImage(is);
        return xpmFile;
    }

    public int getHeight() {
        return format[1];
    }

    public int getWidth() {
        return format[0];
    }

    public byte[] getBytes() {
        return this.bytes;
    }

    private void readImage(InputStream is) {
        try {
            LineNumberReader reader = new LineNumberReader(new InputStreamReader(is));
            HashMap colors = new HashMap();
            format = parseFormat(nextLineOfInterest(reader));

            for (int i = 0; i < format[2]; i++) {
                Object[] colorEntry = parseColor(nextLineOfInterest(reader));
                colors.put((String)colorEntry[0], (Integer)colorEntry[1]);
            }

            this.bytes = new byte[format[0] * format[1] * 4];

            for (int row = 0; row < format[1]; row++) {
                this.parseImageLine(nextLineOfInterest(reader), format, colors, row);
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            throw new IllegalArgumentException("Unable to parse XPM File");
        }
    }

    private static String nextLineOfInterest(LineNumberReader reader) throws IOException {
        String line;
        do {
            line = reader.readLine();
        } while (!line.startsWith("\""));

        return line.substring(1, line.lastIndexOf(34));
    }

    private static int[] parseFormat(String line) {
        StringTokenizer tokenizer = new StringTokenizer(line);
        return new int[]{
            Integer.parseInt(tokenizer.nextToken()), Integer.parseInt(tokenizer.nextToken()), Integer.parseInt(tokenizer.nextToken()), Integer.parseInt(tokenizer.nextToken())
        };
    }

    private static Object[] parseColor(String line) {
        String key = line.substring(0, format[3]);
        String colorHex = line.substring(format[3] + 4);
        return new Object[]{key, Integer.parseInt(colorHex, 16)};
    }

    private void parseImageLine(String line, int[] headerFormat, HashMap<String, Integer> colors, int row) {
        int offset = row * 4 * headerFormat[0];

        for (int col = 0; col < headerFormat[0]; col++) {
            String key = line.substring(col * headerFormat[3], col * headerFormat[3] + headerFormat[3]);
            int rgb = (Integer)colors.get(key);
            this.bytes[offset + col * 4] = (byte)((rgb & 0xFF0000) >> 16);
            this.bytes[offset + col * 4 + 1] = (byte)((rgb & 0xFF00) >> 8);
            this.bytes[offset + col * 4 + 2] = (byte)(rgb & 0xFF);
            this.bytes[offset + col * 4 + 3] = -1;
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("usage:\nXPMFile <file>");
        }

        try {
            String outFilename = args[0].substring(0, args[0].indexOf(".")) + ".raw";
            XPMFile xpmFile = load(args[0]);
            BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(outFilename));
            out.write(xpmFile.getBytes());
            out.close();
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
