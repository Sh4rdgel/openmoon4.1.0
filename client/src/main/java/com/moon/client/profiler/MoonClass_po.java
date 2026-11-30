package com.moon.client.profiler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public final class MoonClass_po {
    private static final DateTimeFormatter Cv = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter Cw = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private MoonClass_po() {
    }

    public static Path a(WindowFramesRecord_pn snapshot, Path directory) throws IOException {
        LocalDateTime now = LocalDateTime.now();
        Files.createDirectories(directory);
        Path outputFile = directory.resolve("render-" + Cv.format(now) + ".txt");
        Files.write(outputFile, a(snapshot, now), StandardCharsets.UTF_8);
        return outputFile;
    }

    private static List<String> a(WindowFramesRecord_pn snapshot, LocalDateTime timestamp) {
        ArrayList lines = new ArrayList();
        lines.add("Moon render profile - " + Cw.format(timestamp));
        lines.add(MoonClass_pp.c(snapshot));
        if (snapshot.gpuTiming()) {
            lines.add("GPU times are averaged over the last " + snapshot.gpuWindowFrames() + " frames with resolved timer queries");
        }

        lines.add("");
        lines.add("Sections (per frame averages, CPU times are inclusive unless marked self, < marks sections above 1.0 ms)");
        lines.addAll(MoonClass_pp.a(snapshot, 0.0).toText());
        lines.add("");
        lines.add("Draw calls by dispatcher (per frame averages)");
        lines.addAll(MoonClass_pp.d(snapshot).toText());
        lines.add("");
        lines.add("Counters");
        lines.addAll(MoonClass_pp.e(snapshot).toText());
        return lines;
    }
}
