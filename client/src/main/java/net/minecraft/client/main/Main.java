package net.minecraft.client.main;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.properties.PropertyMap.Serializer;
import com.moon.client.MoonMinecraft;
import com.moon.client.hud.MoonClass_ph;
import java.io.File;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.Proxy.Type;
import java.util.List;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.NonOptionArgumentSpec;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public class Main {
    public static void main(String[] p_main_0_) {
        MoonClass_ph.a(Main.class, p_main_0_);
        System.setProperty("java.net.preferIPv4Stack", "true");
        OptionParser optionparser = new OptionParser();
        optionparser.allowsUnrecognizedOptions();
        optionparser.accepts("demo");
        optionparser.accepts("fullscreen");
        optionparser.accepts("checkGlErrors");
        ArgumentAcceptingOptionSpec<String> serverSpec = optionparser.accepts("server").withRequiredArg();
        ArgumentAcceptingOptionSpec<Integer> portSpec = optionparser.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo(25565);
        ArgumentAcceptingOptionSpec<File> gameDirSpec = optionparser.accepts("gameDir").withRequiredArg().ofType(File.class).defaultsTo(new File("."));
        ArgumentAcceptingOptionSpec<File> assetsDirSpec = optionparser.accepts("assetsDir").withRequiredArg().ofType(File.class);
        ArgumentAcceptingOptionSpec<File> resourcePackDirSpec = optionparser.accepts("resourcePackDir").withRequiredArg().ofType(File.class);
        ArgumentAcceptingOptionSpec<String> proxyHostSpec = optionparser.accepts("proxyHost").withRequiredArg();
        ArgumentAcceptingOptionSpec<Integer> proxyPortSpec = optionparser.accepts("proxyPort").withRequiredArg().defaultsTo("8080").ofType(Integer.class);
        ArgumentAcceptingOptionSpec<String> proxyUserSpec = optionparser.accepts("proxyUser").withRequiredArg();
        ArgumentAcceptingOptionSpec<String> proxyPassSpec = optionparser.accepts("proxyPass").withRequiredArg();
        ArgumentAcceptingOptionSpec<String> usernameSpec = optionparser.accepts("username").withRequiredArg().defaultsTo("Player" + Minecraft.getSystemTime() % 1000L);
        ArgumentAcceptingOptionSpec<String> uuidSpec = optionparser.accepts("uuid").withRequiredArg();
        ArgumentAcceptingOptionSpec<String> accessTokenSpec = optionparser.accepts("accessToken").withRequiredArg().required();
        ArgumentAcceptingOptionSpec<String> versionSpec = optionparser.accepts("version").withRequiredArg().required();
        ArgumentAcceptingOptionSpec<Integer> widthSpec = optionparser.accepts("width").withRequiredArg().ofType(Integer.class).defaultsTo(854);
        ArgumentAcceptingOptionSpec<Integer> heightSpec = optionparser.accepts("height").withRequiredArg().ofType(Integer.class).defaultsTo(480);
        ArgumentAcceptingOptionSpec<String> userPropertiesSpec = optionparser.accepts("userProperties").withRequiredArg().defaultsTo("{}");
        ArgumentAcceptingOptionSpec<String> profilePropertiesSpec = optionparser.accepts("profileProperties").withRequiredArg().defaultsTo("{}");
        ArgumentAcceptingOptionSpec<String> assetIndexSpec = optionparser.accepts("assetIndex").withRequiredArg();
        ArgumentAcceptingOptionSpec<String> userTypeSpec = optionparser.accepts("userType").withRequiredArg().defaultsTo("legacy");
        NonOptionArgumentSpec<String> nonOptionsSpec = optionparser.nonOptions();
        OptionSet optionset = optionparser.parse(p_main_0_);
        List list = optionset.valuesOf(nonOptionsSpec);
        if (!list.isEmpty()) {
            System.out.println("Completely ignored arguments: " + list);
        }

        String s = optionset.valueOf(proxyHostSpec);
        Proxy proxy = Proxy.NO_PROXY;
        if (s != null) {
            try {
                proxy = new Proxy(Type.SOCKS, new InetSocketAddress(s, optionset.valueOf(proxyPortSpec)));
            } catch (Exception exception) {
            }
        }

        final String s1 = optionset.valueOf(proxyUserSpec);
        final String s2 = optionset.valueOf(proxyPassSpec);
        if (!proxy.equals(Proxy.NO_PROXY) && isNullOrEmpty(s1) && isNullOrEmpty(s2)) {
            Authenticator.setDefault(new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(s1, s2.toCharArray());
                }
            });
        }

        int i = optionset.valueOf(widthSpec);
        int j = optionset.valueOf(heightSpec);
        boolean flag = optionset.has("fullscreen");
        boolean flag1 = optionset.has("checkGlErrors");
        boolean flag2 = optionset.has("demo");
        String s3 = optionset.valueOf(versionSpec);
        Gson gson = new GsonBuilder().registerTypeAdapter(PropertyMap.class, new Serializer()).create();
        PropertyMap propertymap = gson.fromJson(optionset.valueOf(userPropertiesSpec), PropertyMap.class);
        PropertyMap propertymap1 = gson.fromJson(optionset.valueOf(profilePropertiesSpec), PropertyMap.class);
        File file1 = optionset.valueOf(gameDirSpec);
        File file2 = optionset.has(assetsDirSpec) ? optionset.valueOf(assetsDirSpec) : new File(file1, "assets/");
        File file3 = optionset.has(resourcePackDirSpec) ? optionset.valueOf(resourcePackDirSpec) : new File(file1, "resourcepacks/");
        String s4 = optionset.has(uuidSpec) ? (String)uuidSpec.value(optionset) : (String)usernameSpec.value(optionset);
        String s5 = optionset.has(assetIndexSpec) ? (String)assetIndexSpec.value(optionset) : null;
        String s6 = optionset.valueOf(serverSpec);
        Integer integer = optionset.valueOf(portSpec);
        Session session = new Session((String)usernameSpec.value(optionset), s4, (String)accessTokenSpec.value(optionset), (String)userTypeSpec.value(optionset));
        GameConfiguration gameconfiguration = new GameConfiguration(
            new GameConfiguration.UserInformation(session, propertymap, propertymap1, proxy),
            new GameConfiguration.DisplayInformation(i, j, flag, flag1),
            new GameConfiguration.FolderInformation(file1, file3, file2, s5),
            new GameConfiguration.GameInformation(flag2, s3),
            new GameConfiguration.ServerInformation(s6, integer)
        );
        Runtime.getRuntime().addShutdownHook(new Thread("Client Shutdown Thread") {
            @Override
            public void run() {
                Minecraft.stopIntegratedServer();
            }
        });
        Thread.currentThread().setName("Client thread");
        new MoonMinecraft(gameconfiguration).run();
    }

    private static boolean isNullOrEmpty(String str) {
        return str != null && !str.isEmpty();
    }
}
