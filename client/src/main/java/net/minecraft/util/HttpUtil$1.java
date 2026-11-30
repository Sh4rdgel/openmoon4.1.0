package net.minecraft.util;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HttpUtil$1 {
    public static final ListeningExecutorService aJb = MoreExecutors.listeningDecorator(
        Executors.newCachedThreadPool(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Downloader %d").build())
    );
    private static final AtomicInteger aJc = new AtomicInteger(0);
    private static final Logger aJd = LogManager.getLogger();

    public static String t(Map<String, Object> dataMap) {
        StringBuilder stringBuilder = new StringBuilder();

        for (Entry entry : dataMap.entrySet()) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append('&');
            }

            stringBuilder.append(URLEncoder.encode((String)entry.getKey(), StandardCharsets.UTF_8));
            if (entry.getValue() != null) {
                stringBuilder.append('=');
                stringBuilder.append(URLEncoder.encode(entry.getValue().toString(), StandardCharsets.UTF_8));
            }
        }

        return stringBuilder.toString();
    }

    public static String a(URL url, Map<String, Object> dataMap, boolean skipLogging) {
        return a(url, t(dataMap), skipLogging);
    }

    private static String a(URL url, String content, boolean skipLogging) {
        try {
            Proxy proxy = MinecraftServer.getServer() == null ? null : MinecraftServer.getServer().getServerProxy();
            if (proxy == null) {
                proxy = Proxy.NO_PROXY;
            }

            HttpURLConnection connection = (HttpURLConnection)url.openConnection(proxy);
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            connection.setRequestProperty("Content-Length", content.getBytes().length + "");
            connection.setRequestProperty("Content-Language", "en-US");
            connection.setUseCaches(false);
            connection.setDoInput(true);
            connection.setDoOutput(true);
            DataOutputStream outputStream = new DataOutputStream(connection.getOutputStream());
            outputStream.writeBytes(content);
            outputStream.flush();
            outputStream.close();
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();

            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
                response.append('\r');
            }

            reader.close();
            return response.toString();
        } catch (Exception exception) {
            if (!skipLogging) {
                aJd.error("Could not post to " + url, exception);
            }

            return "";
        }
    }

    public static ListenableFuture<Object> a(File saveFile, String packUrl, Map<String, String> headers, int maxSize, IProgressUpdate progress, Proxy proxy) {
        return (ListenableFuture<Object>)aJb.submit(() -> {
            HttpURLConnection connection = null;
            InputStream inputStream = null;
            DataOutputStream outputStream = null;
            if (progress != null) {
                progress.resetProgressAndMessage("Downloading Resource Pack");
                progress.displayLoadingString("Making Request...");
            }

            try {
                byte[] buffer = new byte[4096];
                URL url = new URL(packUrl);
                connection = (HttpURLConnection)url.openConnection(proxy);
                float floatVal1 = 0.0F;
                float floatVal2 = headers.entrySet().size();

                for (Entry headerEntry : headers.entrySet()) {
                    connection.setRequestProperty((String)headerEntry.getKey(), (String)headerEntry.getValue());
                    if (progress != null) {
                        progress.setLoadingProgress((int)(++floatVal1 / floatVal2 * 100.0F));
                    }
                }

                inputStream = connection.getInputStream();
                floatVal2 = connection.getContentLength();
                int intVal1 = connection.getContentLength();
                if (progress != null) {
                    progress.displayLoadingString(String.format("Downloading file (%.2f MB)...", floatVal2 / 1000.0F / 1000.0F));
                }

                if (saveFile.exists()) {
                    long longVal = saveFile.length();
                    if (longVal == intVal1) {
                        if (progress != null) {
                            progress.setDoneWorking();
                        }

                        return;
                    }

                    aJd.warn("Deleting " + saveFile + " as it does not match what we currently have (" + intVal1 + " vs our " + longVal + ").");
                    FileUtils.deleteQuietly(saveFile);
                } else if (saveFile.getParentFile() != null) {
                    saveFile.getParentFile().mkdirs();
                }

                outputStream = new DataOutputStream(new FileOutputStream(saveFile));
                if (maxSize > 0 && floatVal2 > maxSize) {
                    if (progress != null) {
                        progress.setDoneWorking();
                    }

                    throw new IOException("Filesize is bigger than maximum allowed (file is " + floatVal1 + ", limit is " + maxSize + ")");
                }

                int intVal2 = 0;

                while (true) {
                    if ((intVal2 = inputStream.read(buffer)) < 0) {
                        if (progress != null) {
                            progress.setDoneWorking();
                        }

                        return;
                    }

                    floatVal1 += intVal2;
                    if (progress != null) {
                        progress.setLoadingProgress((int)(floatVal1 / floatVal2 * 100.0F));
                    }

                    if (maxSize > 0 && floatVal1 > maxSize) {
                        if (progress != null) {
                            progress.setDoneWorking();
                        }

                        throw new IOException("Filesize was bigger than maximum allowed (got >= " + floatVal1 + ", limit was " + maxSize + ")");
                    }

                    if (Thread.interrupted()) {
                        aJd.error("INTERRUPTED");
                        if (progress != null) {
                            progress.setDoneWorking();
                        }
                        break;
                    }

                    outputStream.write(buffer, 0, intVal2);
                }
            } catch (Throwable throwable) {
                throwable.printStackTrace();
                if (connection != null) {
                    InputStream secondaryStream = connection.getErrorStream();

                    try {
                        aJd.error(IOUtils.toString(secondaryStream));
                    } catch (IOException ioException) {
                        ioException.printStackTrace();
                    }
                }

                if (progress != null) {
                    progress.setDoneWorking();
                }

                return;
            } finally {
                IOUtils.closeQuietly(inputStream);
                IOUtils.closeQuietly(outputStream);
            }
        });
    }

    public static int aBh() throws IOException {
        ServerSocket serverSocket = null;
        int port = -1;

        try {
            serverSocket = new ServerSocket(0);
            port = serverSocket.getLocalPort();
        } finally {
            try {
                if (serverSocket != null) {
                    serverSocket.close();
                }
            } catch (IOException ioException) {
            }
        }

        return port;
    }

    public static String a(URL url) throws IOException {
        HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        connection.setRequestMethod("GET");
        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();

        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
            response.append('\r');
        }

        reader.close();
        return response.toString();
    }
}
