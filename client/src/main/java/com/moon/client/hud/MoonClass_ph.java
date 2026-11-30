package com.moon.client.hud;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class MoonClass_ph {
    public static final boolean BB = System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("mac");
    private static final String BC = "-XstartOnFirstThread";
    private static final String BD = "MOON_RELAUNCHED_ON_FIRST_THREAD";

    public static void a(Class<?> mainClass, String[] args) {
        if (BB) {
            System.setProperty("java.awt.headless", "true");
            if (!sa()) {
                List<String> jvmArgs = ManagementFactory.getRuntimeMXBean().getInputArguments();
                if (System.getenv("MOON_RELAUNCHED_ON_FIRST_THREAD") == null && !jvmArgs.stream().anyMatch(arg -> arg.startsWith("-agentlib:jdwp"))) {
                    System.exit(a(mainClass, args, jvmArgs));
                } else {
                    throw new IllegalStateException("GLFW needs the first thread on macOS, add -XstartOnFirstThread to the JVM arguments");
                }
            }
        }
    }

    private static boolean sa() {
        return "1".equals(System.getenv("JAVA_STARTED_ON_FIRST_THREAD_" + ProcessHandle.current().pid()))
            || ManagementFactory.getRuntimeMXBean().getInputArguments().contains("-XstartOnFirstThread");
    }

    private static int a(Class<?> mainClass, String[] args, List<String> jvmArgs) {
        ArrayList command = new ArrayList();
        command.add(System.getProperty("java.home") + File.separator + "bin" + File.separator + "java");
        command.add("-XstartOnFirstThread");
        command.addAll(jvmArgs);
        command.add("-cp");
        command.add(System.getProperty("java.class.path"));
        command.add(mainClass.getName());
        command.addAll(Arrays.asList(args));
        System.out.println("[Moon] Relaunching on the first thread (-XstartOnFirstThread)");

        try {
            ProcessBuilder processBuilder = new ProcessBuilder(command).inheritIO();
            processBuilder.environment().put("MOON_RELAUNCHED_ON_FIRST_THREAD", "1");
            Process process = processBuilder.start();
            Runtime.getRuntime().addShutdownHook(new Thread(process::destroy, "Moon Relaunch Shutdown"));
            return process.waitFor();
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to relaunch the client with -XstartOnFirstThread", exception);
        }
    }
}
