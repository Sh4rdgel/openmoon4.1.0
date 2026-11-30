package com.moon.client.profiler;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class MoonClass_pp {
    private static final String Cx = "-";
    public static final double Cy = 1.0;

    private MoonClass_pp() {
    }

    public static String c(WindowFramesRecord_pn snapshot) {
        return String.format(
            Locale.ROOT,
            "Frame %.2f ms (%.0f fps), worst %.2f ms, %d frame window, GPU %s",
            snapshot.frameMillis(),
            snapshot.framesPerSecond(),
            snapshot.frameMaxMillis(),
            snapshot.windowFrames(),
            snapshot.gpuTiming() ? "timed" : "off"
        );
    }

    public static MoonClass_pp.HeaderData_b a(WindowFramesRecord_pn snapshot, double minMillis) {
        List sections = snapshot.sections();
        ArrayList rows = new ArrayList();

        for (int i = 0; i < sections.size(); i++) {
            if (a(sections, i, minMillis)) {
                WindowFramesRecord_pn.NameData_c section = (WindowFramesRecord_pn.NameData_c)sections.get(i);
                rows.add(
                    new MoonClass_pp.CellsData_a(
                        new String[]{
                            "  ".repeat(section.depth()) + section.name(),
                            r(section.cpuMillis()),
                            r(section.selfCpuMillis()),
                            r(section.cpuMaxMillis()),
                            section.hasGpu() ? r(section.gpuMillis()) : "-",
                            section.hasGpu() ? r(section.gpuMaxMillis()) : "-",
                            s(section.calls()),
                            s(section.draws()),
                            t(section.vertices())
                        },
                        section.depth() > 0 && a(section, 1.0)
                    )
                );
            }
        }

        return new MoonClass_pp.HeaderData_b(new String[]{"Section", "CPU ms", "Self ms", "CPU max", "GPU ms", "GPU max", "Calls", "Draws", "Vertices"}, rows);
    }

    public static MoonClass_pp.HeaderData_b d(WindowFramesRecord_pn snapshot) {
        ArrayList rows = new ArrayList();

        for (WindowFramesRecord_pn.NameData_b dispatcher : snapshot.dispatchers()) {
            rows.add(new MoonClass_pp.CellsData_a(new String[]{dispatcher.name(), r(dispatcher.cpuMillis()), s(dispatcher.draws()), t(dispatcher.vertices())}, dispatcher.cpuMillis() >= 1.0));
        }

        return new MoonClass_pp.HeaderData_b(new String[]{"Dispatcher", "CPU ms", "Draws", "Vertices"}, rows);
    }

    public static MoonClass_pp.HeaderData_b e(WindowFramesRecord_pn snapshot) {
        ArrayList rows = new ArrayList();

        for (WindowFramesRecord_pn.NameData_a counter : snapshot.counters()) {
            rows.add(new MoonClass_pp.CellsData_a(new String[]{counter.name(), a(counter.unit(), counter.average()), a(counter.unit(), counter.max())}, false));
        }

        return new MoonClass_pp.HeaderData_b(new String[]{"Counter", "Per frame", "Max"}, rows);
    }

    private static boolean a(List<WindowFramesRecord_pn.NameData_c> sections, int index, double minMillis) {
        WindowFramesRecord_pn.NameData_c section = (WindowFramesRecord_pn.NameData_c)sections.get(index);
        if (section.depth() != 0 && !a(section, minMillis)) {
            for (int childIndex = index + 1; childIndex < sections.size() && ((WindowFramesRecord_pn.NameData_c)sections.get(childIndex)).depth() > section.depth(); childIndex++) {
                if (a((WindowFramesRecord_pn.NameData_c)sections.get(childIndex), minMillis)) {
                    return true;
                }
            }

            return false;
        } else {
            return true;
        }
    }

    private static boolean a(WindowFramesRecord_pn.NameData_c section, double minMillis) {
        return section.cpuMillis() >= minMillis || section.gpuMillis() >= minMillis;
    }

    private static String r(double millis) {
        return String.format(Locale.ROOT, "%.3f", millis);
    }

    private static String s(double value) {
        return String.format(Locale.ROOT, "%.1f", value);
    }

    private static String t(double count) {
        if (count >= 1000000.0) {
            return String.format(Locale.ROOT, "%.2fM", count / 1000000.0);
        } else {
            return count >= 1000.0 ? String.format(Locale.ROOT, "%.1fk", count / 1000.0) : String.format(Locale.ROOT, "%.0f", count);
        }
    }

    private static String a(MoonClass_pq.CountType unit, double value) {
        return switch (unit) {
            case COUNT -> s(value);
            case PIXELS -> String.format(Locale.ROOT, "%.2f Mpx", value / 1000000.0);
            case BYTES -> String.format(Locale.ROOT, "%.2f MB", value / 1048576.0);
        };
    }

    public record CellsData_a(String[] cells, boolean heavy) {
    }

    public record HeaderData_b(String[] header, List<MoonClass_pp.CellsData_a> rows) {
        public List<String> toText() {
            int[] columnWidths = new int[this.header.length];

            for (int colIndex = 0; colIndex < this.header.length; colIndex++) {
                columnWidths[colIndex] = this.header[colIndex].length();
            }

            for (MoonClass_pp.CellsData_a measuredRow : this.rows) {
                for (int cellIndex = 0; cellIndex < measuredRow.cells().length; cellIndex++) {
                    columnWidths[cellIndex] = Math.max(columnWidths[cellIndex], measuredRow.cells()[cellIndex].length());
                }
            }

            ArrayList lines = new ArrayList();
            lines.add(line(this.header, columnWidths));

            for (MoonClass_pp.CellsData_a row : this.rows) {
                String formattedLine = line(row.cells(), columnWidths);
                lines.add(row.heavy() ? formattedLine + "  <" : formattedLine);
            }

            return lines;
        }

        private static String line(String[] cells, int[] columnWidths) {
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < cells.length; i++) {
                if (i == 0) {
                    builder.append(String.format("%-" + columnWidths[i] + "s", cells[i]));
                } else {
                    builder.append("  ").append(String.format("%" + columnWidths[i] + "s", cells[i]));
                }
            }

            return builder.toString();
        }
    }
}
