package com.moon.client.account;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.tinylog.Logger;
import org.tinylog.TaggedLogger;

public class MoonClass_ba {
    private static final TaggedLogger bS = Logger.tag("cookies/parser");

    public static MoonClass_az b(File cookieFile) {
        try {
            MoonClass_az cookieAccount = new MoonClass_az();
            String content = Files.readString(cookieFile.toPath());
            String[] lines = content.split("\n");

            for (String line : lines) {
                String[] fields = line.split("\t");
                if (fields.length != 7) {
                    bS.error("The cookie file provided has an unsupported format!");
                    return null;
                }

                String cookieName = fields[5].replaceAll("\n", "");
                String cookieValue = fields[6].replace("\r", "").replace("\n", "");
                cookieAccount.getCookies().put(cookieName, cookieValue);
            }

            return cookieAccount;
        } catch (IOException exception) {
            bS.error(exception, "Failed to parse cookie alt file");
            return null;
        }
    }
}
