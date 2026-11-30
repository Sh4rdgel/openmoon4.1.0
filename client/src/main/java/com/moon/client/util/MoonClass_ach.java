package com.moon.client.util;

import com.moon.client.hud.MoonClass_ph;
import java.awt.Desktop;
import java.awt.FileDialog;
import java.awt.Frame;
import java.io.File;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class MoonClass_ach {
    public static void n(File file) throws IOException {
        if (MoonClass_ph.BB) {
            c("open", file.getAbsolutePath());
        } else {
            Desktop.getDesktop().open(file);
        }
    }

    public static File[] c(String prompt, boolean allowMultiple) {
        if (MoonClass_ph.BB) {
            return d(prompt, allowMultiple);
        }

        FileDialog dialog = new FileDialog((Frame)null, prompt);
        dialog.setMultipleMode(allowMultiple);
        dialog.setVisible(true);
        return dialog.getFiles();
    }

    private static File[] d(String prompt, boolean allowMultiple) {
        String script = "set picked to (choose file with prompt "
            + co(prompt)
            + (allowMultiple ? " with multiple selections allowed" : "")
            + ") as list\nset output to \"\"\nrepeat with picked_file in picked\nset output to output & POSIX path of picked_file & linefeed\nend repeat\nreturn output";

        try {
            Process process = new ProcessBuilder("osascript", "-e", script).redirectError(Redirect.DISCARD).start();
            String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            return process.waitFor() != 0 ? new File[0] : Arrays.stream(output.split("\n")).filter(line -> !line.isBlank()).map(File::new).toArray(File[]::new);
        } catch (IOException ioException) {
            return new File[0];
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            return new File[0];
        }
    }

    private static String co(String value) {
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    private static void c(String... command) throws IOException {
        try {
            Process process = new ProcessBuilder(command).redirectOutput(Redirect.DISCARD).redirectError(Redirect.DISCARD).start();
            if (process.waitFor() != 0) {
                throw new IOException(String.join(" ", command) + " exited with " + process.exitValue());
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while running " + String.join(" ", command), exception);
        }
    }
}
