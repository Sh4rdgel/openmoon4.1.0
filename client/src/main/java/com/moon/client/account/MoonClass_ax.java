package com.moon.client.account;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moon.client.command.MoonClass_bf;
import com.moon.client.command.MoonClass_bh;
import com.moon.client.command.MoonClass_bi;
import com.moon.client.command.MoonClass_bj;
import com.moon.client.command.MoonClass_bk;
import com.moon.client.command.MoonClass_bl;
import com.moon.client.command.MoonClass_bm;
import com.moon.client.command.MoonClass_bn;
import com.moon.client.hud.Notification;
import com.moon.client.hud.SuccessEnum_pc;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.Tuple;
import org.htmlunit.BrowserVersion;
import org.htmlunit.WebClient;
import org.htmlunit.html.DomElement;
import org.htmlunit.html.HtmlPage;
import org.htmlunit.http.Cookie;
import org.jetbrains.annotations.NotNull;

public class MoonClass_ax {
    private static final String bF = "54fd49e4-2103-4044-9603-2b028c814ec3";
    private static final String bG = "http://localhost:42000";
    private static final Gson bH = new GsonBuilder().create();
    private static final CookieManager bI = new CookieManager(null, CookiePolicy.ACCEPT_ALL);
    public static final HttpClient bJ = HttpClient.newBuilder().version(Version.HTTP_1_1).build();
    private static final String bK = "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36";
    private static final String bL = "https://login.live.com/oauth20_authorize.srf?redirect_uri=https://sisu.xboxlive.com/connect/oauth/XboxLive&response_type=code&state=LAAAAAEB2OQKA4AphougPWXz6j8KrT_KxS1BLPFjAd7VgjpBw60PmPFt0diwZWZkMzMwZmY5ZjgzNDU2YWEzZTdiMWYyYmQ4NWNkMWMx&client_id=000000004420578E&scope=XboxLive.Signin&lw=1&fl=dob,easi2&xsup=1&cobrandid=8058f65d-ce06-4c30-9559-473c9275a65d";
    private static final String bM = "https://login.microsoftonline.com/consumers/oauth2/v2.0/authorize";
    public static final String bN = "https://login.live.com/oauth20_desktop.srf";
    public static final String bO = "000000004C12AE6F";
    public static final String bP = "service::user.auth.xboxlive.com::MBI_SSL";

    public static void a(MoonClass_az cookieAccount) throws IOException, InterruptedException {
        o(cookieAccount.bo());
        b(cookieAccount);
    }

    public static void o(String cookieHeader) throws IOException, InterruptedException {
        Builder requestBuilder = HttpRequest.newBuilder(
            URI.create(
                "https://login.live.com/oauth20_authorize.srf?redirect_uri=https://sisu.xboxlive.com/connect/oauth/XboxLive&response_type=code&state=LAAAAAEB2OQKA4AphougPWXz6j8KrT_KxS1BLPFjAd7VgjpBw60PmPFt0diwZWZkMzMwZmY5ZjgzNDU2YWEzZTdiMWYyYmQ4NWNkMWMx&client_id=000000004420578E&scope=XboxLive.Signin&lw=1&fl=dob,easi2&xsup=1&cobrandid=8058f65d-ce06-4c30-9559-473c9275a65d"
            )
        );
        requestBuilder.setHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8");
        requestBuilder.setHeader("Accept-Encoding", "gzip, deflate, br");
        requestBuilder.setHeader("Accept-Language", "en-US,en;q=0.5");
        requestBuilder.setHeader("Cache-Control", "no-cache");
        requestBuilder.setHeader("Cookie", cookieHeader);
        requestBuilder.setHeader("Pragma", "no-cache");
        requestBuilder.setHeader("Sec-Fetch-Dest", "document");
        requestBuilder.setHeader("Sec-Fetch-Mode", "navigate");
        requestBuilder.setHeader("Sec-Fetch-Site", "none");
        requestBuilder.setHeader("Sec-Fetch-User", "?1");
        requestBuilder.setHeader("Upgrade-Insecure-Requests", "1");
        requestBuilder.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:105.0) Gecko/20100101 Firefox/105.0");
        HttpResponse response = bJ.send(requestBuilder.build(), BodyHandlers.ofString());
        Optional locationHeader = response.headers().firstValue("location");
        if (locationHeader.isPresent() && response.statusCode() == 302) {
            a((String)locationHeader.get(), response, cookieHeader);
        }
    }

    public static void b(MoonClass_az cookieAccount) {
        String authUrl = "https://login.live.com/oauth20_authorize.srf?client_id=54fd49e4-2103-4044-9603-2b028c814ec3&response_type=code&scope=XboxLive.signin%20XboxLive.offline_access&redirect_uri=http://localhost:42000";

        try {
            try (WebClient webClient = new WebClient(BrowserVersion.FIREFOX)) {
                org.htmlunit.CookieManager cookieManager = new org.htmlunit.CookieManager();
                cookieAccount.getCookies().forEach((cookieName, cookieValue) -> cookieManager.addCookie(new Cookie(".live.com", cookieName, cookieValue)));
                webClient.setCookieManager(cookieManager);
                HtmlPage page = webClient.getPage(authUrl);
                DomElement acceptButton = page.getElementById("idBtn_Accept");
                if (acceptButton != null) {
                    acceptButton.click();
                    return;
                }

                MoonClass_ah.aJ().ai().info("Got page title while logging into cookie account: " + page.getTitleText());
                MoonClass_ah.aJ()
                    .bc()
                    .a(
                        Notification.builder()
                            .title("Account Manager")
                            .message("The account you provided might be locked, cannot log in")
                            .type(SuccessEnum_pc.ERROR)
                            .duration(4000L)
                            .build()
                    );
            }

            return;
        } catch (ClassCastException castException) {
        } catch (Exception exception) {
            MoonClass_ah.aJ().ai().error("Failed to create cookie auth-flow!");
            MoonClass_ah.aJ().ai().error(exception);
            MoonClass_ah.aJ()
                .bc()
                .a(
                    Notification.builder()
                        .title("Account Manager")
                        .message("Unable to create cookie login auth flow, please create a ticket")
                        .type(SuccessEnum_pc.ERROR)
                        .duration(4000L)
                        .build()
                );
        }
    }

    public static MoonClass_bj p(String authCode) throws IOException, InterruptedException {
        return a(authCode, "authorization_code");
    }

    public static MoonClass_bj q(String refreshToken) throws IOException, InterruptedException {
        return a(refreshToken, "refresh_token");
    }

    private static MoonClass_bj a(String tokenOrCode, String grantType) throws IOException, InterruptedException {
        bI.getCookieStore().removeAll();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://login.live.com/oauth20_token.srf"))
            .headers("Content-Type", "application/x-www-form-urlencoded")
            .timeout(Duration.ofSeconds(15L))
            .POST(
                BodyPublishers.ofString(
                    new MoonClass_bf("54fd49e4-2103-4044-9603-2b028c814ec3", tokenOrCode, grantType, "http://localhost:42000", "XboxLive.signin%20XboxLive.offline_access")
                        .bB()
                )
            )
            .build();
        HttpResponse response = bJ.send(request, BodyHandlers.ofString());
        if (h(response.statusCode())) {
            throw new IllegalStateException("OAuth token request for Microsoft failed (" + response.statusCode() + " / " + (String)response.body() + ")");
        }

        String responseBody = (String)response.body();
        return bH.fromJson(responseBody, MoonClass_bj.class);
    }

    public static MoonClass_bk a(MoonClass_bj oauthTokens, boolean omitPrefix) throws IOException, InterruptedException {
        bI.getCookieStore().removeAll();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://user.auth.xboxlive.com/user/authenticate"))
            .headers("Content-Type", "application/json", "Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .POST(
                BodyPublishers.ofString(
                    bH.toJson(
                        new MoonClass_bd(
                            new MoonClass_bd.Inner_a("RPS", "user.auth.xboxlive.com", (omitPrefix ? "" : "d=") + oauthTokens.accessToken()), "http://auth.xboxlive.com", "JWT"
                        )
                    )
                )
            )
            .build();
        HttpResponse response = bJ.send(request, BodyHandlers.ofString());
        if (h(response.statusCode())) {
            throw new IllegalStateException("Xbl token request for Microsoft failed (" + response.statusCode() + " / " + (String)response.body() + ")");
        }

        String responseBody = (String)response.body();
        return bH.fromJson(responseBody, MoonClass_bk.class);
    }

    public static MoonClass_bl a(@NotNull MoonClass_bk xblToken) throws IOException, InterruptedException {
        bI.getCookieStore().removeAll();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://xsts.auth.xboxlive.com/xsts/authorize"))
            .headers("Content-Type", "application/json", "Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .POST(
                BodyPublishers.ofString(
                    bH.toJson(new MoonClass_be(new MoonClass_be.Inner_a(new String[]{xblToken.token()}, "RETAIL"), "rp://api.minecraftservices.com/", "JWT"))
                )
            )
            .build();
        HttpResponse response = bJ.send(request, BodyHandlers.ofString());
        if (h(response.statusCode())) {
            throw new IllegalStateException("XstsXuiUhs token request for Microsoft failed (" + response.statusCode() + " / " + (String)response.body() + ")");
        }

        String responseBody = (String)response.body();
        return bH.fromJson(responseBody, MoonClass_bl.class);
    }

    public static MoonClass_bh b(String uhs, String xstsToken) throws IOException, InterruptedException {
        bI.getCookieStore().removeAll();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/authentication/login_with_xbox"))
            .headers("Content-Type", "application/json", "Accept", "application/json")
            .timeout(Duration.ofSeconds(15L))
            .POST(BodyPublishers.ofString(bH.toJson(new MoonClass_bb("XBL3.0 x=" + uhs + ";" + xstsToken))))
            .build();
        HttpResponse response = bJ.send(request, BodyHandlers.ofString());
        if (h(response.statusCode())) {
            throw new IllegalStateException("Access token request for Minecraft failed (" + response.statusCode() + " / " + (String)response.body() + ")");
        }

        String responseBody = (String)response.body();
        return bH.fromJson(responseBody, MoonClass_bh.class);
    }

    public static MoonClass_bm a(@NotNull MoonClass_bn accountTokens) throws IOException, InterruptedException {
        bI.getCookieStore().removeAll();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
            .header("Authorization", "Bearer " + accountTokens.accessToken())
            .timeout(Duration.ofSeconds(15L))
            .GET()
            .build();
        HttpResponse response = bJ.send(request, BodyHandlers.ofString());
        if (h(response.statusCode())) {
            throw new IllegalStateException("Profile request to Minecraft failed (" + response.statusCode() + " / " + (String)response.body() + ")");
        }

        String responseBody = (String)response.body();
        MoonClass_bi profile = bH.fromJson(responseBody, MoonClass_bi.class);
        return new MoonClass_bm(r(profile.id()), profile.name(), accountTokens);
    }

    public static void a(@NotNull MoonClass_bn accountTokens, String newUsername) throws IOException, InterruptedException {
        bI.getCookieStore().removeAll();

        try {
            HttpRequest entitlementsRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.minecraftservices.com/entitlements/mcstore"))
                .header("Authorization", "Bearer " + accountTokens.accessToken())
                .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
                .header("Accept", "*/*")
                .header("Accept-Encoding", "gzip, deflate")
                .GET()
                .build();
            HttpResponse entitlementsResponse = bJ.send(entitlementsRequest, BodyHandlers.ofString());
            if (h(entitlementsResponse.statusCode())) {
                throw new IllegalStateException("Profile set request to Minecraft failed (" + entitlementsResponse.statusCode() + " / " + (String)entitlementsResponse.body() + ")");
            }

            HttpRequest availabilityRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.minecraftservices.com/minecraft/profile/name/" + newUsername + "/available"))
                .header("Authorization", "Bearer " + accountTokens.accessToken())
                .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
                .header("Accept", "*/*")
                .header("Accept-Encoding", "gzip, deflate")
                .GET()
                .build();
            HttpResponse availabilityResponse = bJ.send(availabilityRequest, BodyHandlers.ofString());
            if (h(availabilityResponse.statusCode())) {
                throw new IllegalStateException("Profile set request to Minecraft failed (" + availabilityResponse.statusCode() + " / " + (String)availabilityResponse.body() + ")");
            }

            HttpRequest profileUpdateRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.minecraftservices.com/minecraft/profile"))
                .header("Authorization", "Bearer " + accountTokens.accessToken())
                .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
                .header("Accept", "*/*")
                .header("Accept-Encoding", "gzip, deflate")
                .POST(BodyPublishers.ofString(bH.toJson(new MoonClass_bc(newUsername))))
                .build();
            HttpResponse profileUpdateResponse = bJ.send(profileUpdateRequest, BodyHandlers.ofString());
            if (h(profileUpdateResponse.statusCode())) {
                throw new IllegalStateException("Profile set request to Minecraft failed (" + profileUpdateResponse.statusCode() + " / " + (String)profileUpdateResponse.body() + ")");
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static boolean h(int statusCode) {
        return statusCode < 200 || statusCode > 299;
    }

    private static UUID r(String rawUuid) {
        return UUID.fromString(rawUuid.replaceFirst("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
    }

    private static Tuple<String, HttpResponse<String>> a(String currentUrl, HttpResponse<String> currentResponse, String cookieHeader) throws IOException, InterruptedException {
        Optional locationHeader = currentResponse.headers().firstValue("Location");
        if (locationHeader.isPresent()) {
            String redirectUrl = (String)locationHeader.get();
            HttpRequest redirectRequest = HttpRequest.newBuilder()
                .uri(URI.create(redirectUrl))
                .header("User-Agent", "Mozilla/5.0 (XboxReplay; XboxLiveAuth/3.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/71.0.3578.98 Safari/537.36")
                .header("Cookie", cookieHeader)
                .build();
            HttpResponse redirectResponse = bJ.send(redirectRequest, BodyHandlers.ofString());
            return a(redirectUrl, redirectResponse, cookieHeader);
        } else {
            return new Tuple<>(currentUrl, currentResponse);
        }
    }

    private static String c(String regex, String input) {
        Matcher matcher = Pattern.compile(regex).matcher(input);
        return !matcher.find() ? null : matcher.group(1);
    }

    private static String b(Map<String, String> params) {
        StringBuilder queryBuilder = new StringBuilder();
        params.forEach((key, value) -> {
            if (queryBuilder.length() > 0) {
                queryBuilder.append('&');
            }

            queryBuilder.append(key).append('=').append(URLEncoder.encode(value, StandardCharsets.UTF_8));
        });
        return queryBuilder.toString();
    }

    private static String d(String queryString, String paramName) throws IllegalStateException {
        String encodedValue = c(paramName + "=([^&]*)", queryString);
        if (encodedValue == null) {
            throw new IllegalStateException("Invalid credentials or tokens");
        }

        try {
            return URLDecoder.decode(encodedValue, "UTF-8");
        } catch (UnsupportedEncodingException exception) {
            throw new IllegalStateException(exception);
        }
    }
}
