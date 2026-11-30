package com.moon.client.ui;

import com.moon.client.account.MoonClass_ah;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import com.moon.client.render.MoonClass_un;
import com.moon.client.util.MoonClass_ach;
import com.moon.client.via.MoonClass_qg;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;

public final class MoonClass_abe {
    public static void k(File file) {
        if (file != null) {
            Thread thread = new Thread(() -> {
                try {
                    MoonClass_ach.n(file);
                } catch (Exception exception) {
                    Minecraft.getMinecraft().addScheduledTask(() -> a("Files", "Unable to open " + file.getName(), SuccessEnum_pc.ERROR));
                }
            }, "Moon File Opener");
            thread.setDaemon(true);
            thread.start();
        }
    }

    public static String r(long timestamp) {
        if (timestamp <= 0L) {
            return "Unknown";
        } else {
            long elapsedSeconds = Math.max(0L, (System.currentTimeMillis() - timestamp) / 1000L);
            if (elapsedSeconds < 60L) {
                return "Just now";
            } else if (elapsedSeconds < 3600L) {
                return elapsedSeconds / 60L + " min ago";
            } else if (elapsedSeconds < 86400L) {
                return elapsedSeconds / 3600L + " h ago";
            } else if (elapsedSeconds < 604800L) {
                long days = elapsedSeconds / 86400L;
                return days + (days == 1L ? " day ago" : " days ago");
            } else {
                return new SimpleDateFormat("MMM d, yyyy", Locale.ENGLISH).format(new Date(timestamp));
            }
        }
    }

    public static String s(long timestamp) {
        if (timestamp <= 0L) {
            return "?";
        } else {
            long elapsedSeconds = Math.max(0L, (System.currentTimeMillis() - timestamp) / 1000L);
            if (elapsedSeconds < 60L) {
                return "now";
            } else if (elapsedSeconds < 3600L) {
                return elapsedSeconds / 60L + "m";
            } else if (elapsedSeconds < 86400L) {
                return elapsedSeconds / 3600L + "h";
            } else {
                return elapsedSeconds < 604800L ? elapsedSeconds / 86400L + "d" : new SimpleDateFormat("MMM d", Locale.ENGLISH).format(new Date(timestamp));
            }
        }
    }

    public static void a(String title, String message, SuccessEnum_pc type) {
        MoonClass_ah.aJ().bc().a(Notification.builder().title(title).message(message).type(type).duration(3000L).build());
    }

    public static List<String> a(MoonClass_un font, String text, float fontSize, float maxWidth, int maxLines) {
        ArrayList lines = new ArrayList();
        if (text == null) {
            return lines;
        }

        for (String paragraph : text.replace("\t", " ").split("\n")) {
            StringBuilder currentLine = new StringBuilder();

            for (String word : paragraph.split(" ")) {
                String candidate = currentLine.length() == 0 ? word : currentLine + " " + word;
                if (font.a(candidate, fontSize) <= maxWidth) {
                    currentLine = new StringBuilder(candidate);
                } else {
                    if (currentLine.length() > 0) {
                        lines.add(currentLine.toString());
                    }

                    String remaining = word;

                    while (font.a(remaining, fontSize) > maxWidth && remaining.length() > 1) {
                        String chunk = font.a(remaining, (int)maxWidth, fontSize, false);
                        if (chunk.isEmpty()) {
                            chunk = remaining.substring(0, 1);
                        }

                        lines.add(chunk);
                        remaining = remaining.substring(chunk.length());
                    }

                    currentLine = new StringBuilder(remaining);
                }
            }

            lines.add(currentLine.toString());
        }

        if (lines.size() > maxLines) {
            ArrayList truncated = new ArrayList(lines.subList(0, maxLines));
            String lastLine = (String)truncated.get(maxLines - 1);
            truncated.set(maxLines - 1, font.a(lastLine, (int)(maxWidth - font.a("...", fontSize)), fontSize, false) + "...");
            return truncated;
        } else {
            return lines;
        }
    }

    public static void c(MoonClass_un font, MoonClass_qg renderer, String text, float size, float x, float y, int color) {
        font.c(renderer, text, size, x, MoonClass_aah.a(font, size, y), color);
    }

    public static void d(MoonClass_un font, MoonClass_qg renderer, String text, float size, float x, float y, int color) {
        font.c(renderer, text, size, x, MoonClass_aah.a(font, text, size, y), color);
    }
}
