package com.expedia.bookings.utils;

import androidx.annotation.NonNull;
import com.expedia.bookings.featureconfig.C11257b;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expedia.util.migration.VrboHomeAwayBrandMigration;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

@Deprecated(since = "This class is deprecated and should not be used. EGCookieHandler instead")
/* loaded from: classes5.dex */
public class PersistentCookieManager implements CookieJar {
    private static final String ABOV_COOKIE = "abov";
    private static final List<String> COOKIES_TO_IGNORE = Arrays.asList("MC1", "DUAID", "guid");
    private static final String DUAID_COOKIE_NAME = "DUAID";
    private static final String EG_SESSION_TOKEN = "EG_SESSIONTOKEN";
    private static final String GUID_COOKIE_NAME = "guid";
    private static final String HAV_COOKIE_NAME = "hav";
    private static final String HA_DEVICE_ID_COOKIE_NAME = "ha-device-id";
    private static final String IABTCF_TCSTRING_COOKIE_NAME = "eupubconsent-v2";
    private static final String MC1_COOKIE_NAME = "MC1";
    private static final String OIP_COOKIE = "OIP";
    private BaseFeatureConfigurationInterface baseFeatureConfiguration;
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;
    private NonFatalLogger exceptionLoggingProvider;
    private final CookieManager jdkCookieManager;
    private ICookieManager webkitCookieManager;

    public PersistentCookieManager(ICookieManager iCookieManager, NonFatalLogger nonFatalLogger, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, CookieManager cookieManager, DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        this.webkitCookieManager = iCookieManager;
        this.exceptionLoggingProvider = nonFatalLogger;
        this.baseFeatureConfiguration = baseFeatureConfigurationInterface;
        this.jdkCookieManager = cookieManager;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
    }

    @NonNull
    private Cookie checkCookie(Cookie cookie, String str, String str2, Runnable runnable) {
        if (!str.equals(cookie.name()) || str2.equals(cookie.value())) {
            return cookie;
        }
        Cookie cookieBuild = new Cookie.Builder().name(cookie.name()).value(str2).domain(cookie.domain().replace("www.", "")).path(cookie.path()).expiresAt(fiveYearsFromNowInMilliseconds()).build();
        runnable.run();
        return cookieBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Cookie checkDUAIDCookie(final Cookie cookie) {
        return checkCookie(cookie, "DUAID", this.deviceUserAgentIdProvider.getDuaid(), new Runnable() { // from class: com.expedia.bookings.utils.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f49493d.lambda$checkDUAIDCookie$0(cookie);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Cookie checkGuidCookie(final Cookie cookie) {
        return checkCookie(cookie, "guid", this.deviceUserAgentIdProvider.getDuaid(), new Runnable() { // from class: com.expedia.bookings.utils.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f49487d.lambda$checkGuidCookie$2(cookie);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Cookie checkHavCookie(final Cookie cookie) {
        return checkCookie(cookie, "hav", this.deviceUserAgentIdProvider.getDuaid(), new Runnable() { // from class: com.expedia.bookings.utils.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f49489d.lambda$checkHavCookie$3(cookie);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Cookie checkMC1Cookie(final Cookie cookie) {
        return checkCookie(cookie, "MC1", String.format("GUID=%s", this.deviceUserAgentIdProvider.getGuid()), new Runnable() { // from class: com.expedia.bookings.utils.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f49491d.lambda$checkMC1Cookie$1(cookie);
            }
        });
    }

    private void extractAndSaveCookiesFromHeaders(URI uri, Map<String, List<String>> map) {
        String string = uri.toString();
        for (String str : map.keySet()) {
            if (str != null && str.equalsIgnoreCase("Set-Cookie")) {
                for (String str2 : map.get(str)) {
                    if (Strings.isNotEmpty(str2)) {
                        this.webkitCookieManager.setCookie(string, str2);
                    }
                }
            }
        }
    }

    private static String extractEgSessionToken(String str) {
        for (String str2 : str.split(";")) {
            String strTrim = str2.trim();
            if (strTrim.startsWith("EG_SESSIONTOKEN")) {
                return strTrim.substring(16);
            }
        }
        return null;
    }

    private long fiveYearsFromNowInMilliseconds() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(1, 5);
        calendar.getTime();
        return calendar.getTimeInMillis();
    }

    private String generateLongLivedCookie(String str, String str2, String str3) {
        Cookie.Builder builder = new Cookie.Builder();
        builder.domain(str3.replace("www.", ""));
        builder.expiresAt(fiveYearsFromNowInMilliseconds());
        builder.name(str);
        if (str2 == null) {
            str2 = "";
        }
        builder.value(str2);
        return builder.build().toString();
    }

    @NonNull
    private List<Function<Cookie, Cookie>> getCookieCheckers() {
        return Arrays.asList(new Function() { // from class: com.expedia.bookings.utils.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f49439a.checkDUAIDCookie((Cookie) obj);
            }
        }, new Function() { // from class: com.expedia.bookings.utils.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f49441a.checkMC1Cookie((Cookie) obj);
            }
        }, new Function() { // from class: com.expedia.bookings.utils.c0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f49443a.checkGuidCookie((Cookie) obj);
            }
        }, new Function() { // from class: com.expedia.bookings.utils.d0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f49445a.checkHavCookie((Cookie) obj);
            }
        });
    }

    private Map<String, List<String>> getCookiesFromStoreAndAddCookieHeaders(URI uri, Map<String, List<String>> map) {
        String cookie = this.webkitCookieManager.getCookie(uri.toString());
        List<HttpCookie> list = this.jdkCookieManager.getCookieStore().get(uri);
        if (list != null && !list.isEmpty()) {
            cookie = mergeCookies(cookie, list);
        }
        if (cookie != null) {
            map.put("Cookie", Arrays.asList(cookie));
        }
        return map;
    }

    private String getExpiredCookieDateString() {
        return "Fri, 01 Feb 1901 00:00:00 GMT";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkDUAIDCookie$0(Cookie cookie) {
        setDUAIDCookie(this.deviceUserAgentIdProvider.getDuaid(), cookie.domain());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkGuidCookie$2(Cookie cookie) {
        setGuidCookie(this.deviceUserAgentIdProvider.getDuaid(), cookie.domain());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkHavCookie$3(Cookie cookie) {
        setHavAndHaDeviceIdCookie(this.deviceUserAgentIdProvider.getDuaid(), cookie.domain());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkMC1Cookie$1(Cookie cookie) {
        setMC1Cookie(String.format("GUID=%s", this.deviceUserAgentIdProvider.getGuid()), cookie.domain());
    }

    private String mergeCookies(String str, @NonNull List<HttpCookie> list) {
        try {
            HashMap map = new HashMap(list.size());
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.split("=");
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    } else if (strArrSplit.length > 2) {
                        map.put(strArrSplit[0].trim(), String.join("=", Arrays.asList(strArrSplit).subList(1, strArrSplit.length)).trim());
                    }
                }
            }
            for (HttpCookie httpCookie : list) {
                map.put(httpCookie.getName(), httpCookie.getValue());
            }
            StringBuilder sb4 = new StringBuilder(map.size() * 64);
            for (Map.Entry entry : map.entrySet()) {
                sb4.append((String) entry.getKey());
                sb4.append("=");
                sb4.append((String) entry.getValue());
                sb4.append(";");
            }
            return sb4.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    private void removeFromInMemoryCookieStore(Set<String> set, HttpUrl httpUrl) {
        for (HttpCookie httpCookie : this.jdkCookieManager.getCookieStore().get(httpUrl.uri())) {
            if (set.contains(httpCookie.getName())) {
                this.jdkCookieManager.getCookieStore().remove(httpUrl.uri(), httpCookie);
            }
        }
    }

    private void removeFromWebKitCookieManager(String str, Set<String> set, HttpUrl httpUrl) {
        String cookie = this.webkitCookieManager.getCookie(str);
        if (Strings.isEmpty(cookie)) {
            return;
        }
        String strHost = httpUrl.host();
        if (strHost.contains("www.")) {
            strHost = strHost.split("www.")[1];
        }
        for (String str2 : cookie.split(";")) {
            String strTrim = str2.split("=")[0].trim();
            if (set.contains(strTrim)) {
                this.webkitCookieManager.setCookie(str, strTrim + "=; domain=" + strHost + "; Expires=" + getExpiredCookieDateString() + ";");
            }
        }
    }

    private void removeOipCookie(String str) {
        removeNamedCookies(str, new HashSet(C11257b.m41003a(new Object[]{"OIP"})));
    }

    private void setLongLivedCookie(String str, String str2, String str3, URI uri) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(generateLongLivedCookie(str, str2, str3));
        map.put("Set-Cookie", arrayList);
        try {
            put(uri, map);
        } catch (IOException e14) {
            Log.m41489e("Error adding cookies through okhttp" + e14.toString());
        }
    }

    private boolean shouldIgnoreServerCookie(String str) {
        return str != null && COOKIES_TO_IGNORE.contains(str);
    }

    public void clear() {
        this.webkitCookieManager.removeAllCookies();
        this.jdkCookieManager.getCookieStore().removeAll();
    }

    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) throws IOException {
        if (uri == null || map == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        return getCookiesFromStoreAndAddCookieHeaders(uri, map);
    }

    public String getABOVCookieValue(HttpUrl httpUrl) {
        return getCookieValue(httpUrl, "abov");
    }

    public String getCookieValue(@NonNull HttpUrl httpUrl, @NonNull String str) {
        for (Cookie cookie : loadForRequest(httpUrl)) {
            if (cookie.name().equalsIgnoreCase(str)) {
                return cookie.value();
            }
        }
        return "";
    }

    public String getHaDeviceId() {
        for (HttpCookie httpCookie : this.jdkCookieManager.getCookieStore().getCookies()) {
            if (Objects.equals(httpCookie.getName(), "ha-device-id")) {
                return httpCookie.getValue();
            }
        }
        return null;
    }

    public List<HttpCookie> getInMemoryCookies(@NonNull URI uri) {
        return this.jdkCookieManager.getCookieStore().get(uri);
    }

    public CookieStore getJdkCookieStore() {
        return this.jdkCookieManager.getCookieStore();
    }

    public String getMC1CookieValue(HttpUrl httpUrl) {
        return getCookieValue(httpUrl, "MC1");
    }

    public String getOipCookieValue(HttpUrl httpUrl) {
        return getCookieValue(httpUrl, "OIP");
    }

    @Override // okhttp3.CookieJar
    @NonNull
    public List<Cookie> loadForRequest(@NonNull HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<List<String>> it = get(httpUrl.uri(), new HashMap()).values().iterator();
            while (it.hasNext()) {
                Iterator<String> it4 = it.next().iterator();
                while (it4.hasNext()) {
                    for (String str : it4.next().split(";")) {
                        Cookie cookieApply = Cookie.parse(httpUrl, str);
                        if (cookieApply == null) {
                            this.exceptionLoggingProvider.logException(new Exception("Cookie Exception: " + str));
                        } else {
                            Iterator<Function<Cookie, Cookie>> it5 = getCookieCheckers().iterator();
                            while (it5.hasNext()) {
                                cookieApply = it5.next().apply(cookieApply);
                            }
                            arrayList.add(cookieApply);
                        }
                    }
                }
            }
            return arrayList;
        } catch (IOException e14) {
            Log.m41490e("error making cookie!", e14.toString());
            return arrayList;
        }
    }

    public void put(URI uri, Map<String, List<String>> map) throws IOException {
        this.jdkCookieManager.put(uri, map);
        if (uri == null || map == null) {
            return;
        }
        extractAndSaveCookiesFromHeaders(uri, map);
    }

    public void removeChatBotCookies(String str) {
        Log.m41488d("Cookies: Removing chat bot cookies");
        removeNamedCookies(str, new HashSet(Arrays.asList("jwtToken", "chatToken", "chatUser", "legacyJwtToken", "legacyChatToken", "legacyChatUser", "webToken", "ak_bmsc", "bm_mi", "bm_sv")));
    }

    public void removeCookieForGivenEndpoint(String str, String str2) {
        HttpUrl httpUrl;
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || (httpUrl = HttpUrl.parse(str)) == null) {
            return;
        }
        this.webkitCookieManager.setCookie(str, str2 + "=; domain=" + httpUrl.host() + "; Expires=" + getExpiredCookieDateString() + ";");
        ICookieManager iCookieManager = this.webkitCookieManager;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str2);
        sb4.append("=; Expires=");
        sb4.append(getExpiredCookieDateString());
        sb4.append(";");
        iCookieManager.setCookie(str, sb4.toString());
    }

    public void removeCookieFromInMemoryStore(@NonNull URI uri, @NonNull HttpCookie httpCookie) {
        this.jdkCookieManager.getCookieStore().remove(uri, httpCookie);
    }

    public void removeHavAndHaDeviceIdCookie(String str) {
        removeNamedCookies(str, new HashSet(Arrays.asList("hav", "ha-device-id")));
        this.webkitCookieManager.setCookie(str, "hav=; Expires=" + getExpiredCookieDateString() + ";");
        this.webkitCookieManager.setCookie(str, "ha-device-id=; Expires=" + getExpiredCookieDateString() + ";");
    }

    public void removeNamedCookies(String str, Set<String> set) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            return;
        }
        removeFromWebKitCookieManager(str, set, httpUrl);
        removeFromInMemoryCookieStore(set, httpUrl);
    }

    public void removeUserLoginCookies(String str) {
        Log.m41488d("Cookies: Removing user login cookies");
        removeNamedCookies(str, new HashSet(Arrays.asList(RewardsTrackingProviderFactoryKt.USER, "minfo", "accttype", "EG_SESSIONTOKEN", "HASESSIONV3", "HASESSIONV3_STG", VrboHomeAwayBrandMigration.HATGC_LOTC_COOKIE, "SESSID")));
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(@NonNull HttpUrl httpUrl, @NonNull List<Cookie> list) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Cookie cookie : list) {
            if (!shouldIgnoreServerCookie(cookie.name())) {
                arrayList.add(cookie.toString());
            }
        }
        map.put("Set-Cookie", arrayList);
        try {
            put(httpUrl.uri(), map);
        } catch (IOException e14) {
            Log.m41489e("Error adding cookies through okhttp" + e14.toString());
        }
    }

    public void setABOVCookie(String str, String str2) {
        setLongLivedCookie("abov", str, str2);
    }

    public void setAnalyticsCookie(String str, String str2, String str3) {
        setLongLivedCookie(str, str2, str3);
    }

    public void setDUAIDCookie(String str, String str2) {
        setLongLivedCookie("DUAID", str, str2);
    }

    public void setGuidCookie(String str, String str2) {
        setLongLivedCookie("guid", str, str2);
    }

    public void setHavAndHaDeviceIdCookie(String str, String str2) {
        setLongLivedCookie("hav", str, str2);
        setLongLivedCookie("ha-device-id", str, str2);
    }

    public void setMC1Cookie(String str, String str2) {
        setLongLivedCookie("MC1", str, str2);
    }

    public void setOipCookie(String str, HttpUrl httpUrl) {
        if (this.baseFeatureConfiguration.shouldRemoveOIPCookie()) {
            removeOipCookie(httpUrl.getUrl());
        }
        setLongLivedCookie("OIP", str, httpUrl.host(), URI.create(httpUrl.getUrl()));
    }

    public void setSoakCookie(String str, String str2) {
        setLongLivedCookie(str2, "soak", str);
    }

    public void setTransparencyConsentCookie(@NonNull String str, @NonNull String str2) {
        setLongLivedCookie(IABTCF_TCSTRING_COOKIE_NAME, str, str2);
    }

    public void syncWebCookiesWithNative(String str) {
        try {
            String cookie = this.webkitCookieManager.getCookie(str);
            if (cookie != null && !cookie.isEmpty()) {
                URI uriCreate = URI.create(str);
                CookieStore cookieStore = this.jdkCookieManager.getCookieStore();
                String strExtractEgSessionToken = extractEgSessionToken(cookie);
                if (strExtractEgSessionToken != null) {
                    HttpCookie httpCookie = new HttpCookie("EG_SESSIONTOKEN", strExtractEgSessionToken);
                    httpCookie.setPath(AgentHeaderCreator.AGENT_DIVIDER);
                    httpCookie.setDomain(uriCreate.getHost());
                    cookieStore.add(uriCreate, httpCookie);
                }
            }
        } catch (Exception unused) {
        }
    }

    private void setLongLivedCookie(String str, String str2, String str3) {
        setLongLivedCookie(str, str2, str3, URI.create(str3));
    }
}
