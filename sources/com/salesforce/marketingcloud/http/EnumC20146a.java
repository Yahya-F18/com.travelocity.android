package com.salesforce.marketingcloud.http;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.util.C20354j;
import io.ably.lib.http.HttpConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.MessageFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'k' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.http.a */
/* loaded from: classes11.dex */
public final class EnumC20146a {

    /* renamed from: h */
    public static final EnumC20146a f68694h = new EnumC20146a("ET_ANALYTICS", 0, "POST", 1, "/device/v1/event/analytic", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "analytics_next_retry_time");

    /* renamed from: i */
    public static final EnumC20146a f68695i = new EnumC20146a("PI_ANALYTICS", 1, "POST", 2, "{0}", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "piwama_next_retry_time");

    /* renamed from: j */
    public static final EnumC20146a f68696j;

    /* renamed from: k */
    public static final EnumC20146a f68697k;

    /* renamed from: l */
    public static final EnumC20146a f68698l;

    /* renamed from: m */
    public static final EnumC20146a f68699m;

    /* renamed from: n */
    public static final EnumC20146a f68700n;

    /* renamed from: o */
    public static final EnumC20146a f68701o;

    /* renamed from: p */
    public static final EnumC20146a f68702p;

    /* renamed from: q */
    public static final EnumC20146a f68703q;

    /* renamed from: r */
    public static final EnumC20146a f68704r;

    /* renamed from: s */
    public static final String f68705s = "X-Subscriber-Token";

    /* renamed from: t */
    private static final String f68706t = "Bearer %s";

    /* renamed from: u */
    private static final String f68707u;

    /* renamed from: v */
    private static final long f68708v = 86400000;

    /* renamed from: w */
    private static final /* synthetic */ EnumC20146a[] f68709w;

    /* renamed from: a */
    public final int f68710a;

    /* renamed from: b */
    public final String f68711b;

    /* renamed from: c */
    public final String f68712c;

    /* renamed from: d */
    public final String f68713d;

    /* renamed from: e */
    public final String f68714e;

    /* renamed from: f */
    public final String f68715f;

    /* renamed from: g */
    public final long f68716g;

    /* renamed from: com.salesforce.marketingcloud.http.a$a */
    public static class a {

        /* renamed from: a */
        static final int f68717a = 1;

        /* renamed from: b */
        static final int f68718b = 2;

        private a() {
        }
    }

    static {
        EnumC20146a enumC20146a = new EnumC20146a("INBOX_MESSAGE", 2, "GET", 1, "/device/v1/{0}/message/?deviceid={1}&messagetype=8&contenttype=2", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "inbox_next_retry_time");
        f68696j = enumC20146a;
        f68697k = new EnumC20146a("USER_INITIATED_INBOX_MESSAGE", 3, enumC20146a.f68715f, enumC20146a.f68710a, enumC20146a.f68711b, enumC20146a.f68713d, enumC20146a.f68714e, enumC20146a.f68712c, 60000L);
        f68698l = new EnumC20146a("INBOX_STATUS", 4, "PATCH", 1, "/device/v1/{0}/message", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "inbox_status_next_retry_time");
        f68699m = new EnumC20146a("GEOFENCE_MESSAGE", 5, "GET", 1, "/device/v1/location/{0}/fence/?latitude={1,number,#.########}&longitude={2,number,#.########}&deviceid={3}", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "geofence_next_retry_time");
        f68700n = new EnumC20146a("PROXIMITY_MESSAGES", 6, "GET", 1, "/device/v1/location/{0}/proximity/?latitude={1,number,#.########}&longitude={2,number,#.########}&deviceid={3}", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "proximity_next_retry_time");
        f68701o = new EnumC20146a("REGISTRATION", 7, "POST", 1, "/device/v1/registration", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "registration_next_retry_time", 60000L);
        f68702p = new EnumC20146a("SYNC", 8, "POST", 1, "/device/v1/{0}/sync/{1}", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "sync_next_retry_time");
        f68703q = new EnumC20146a("DEVICE_STATS", 9, "POST", 1, "/devicestatistics/v1/analytic", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "et_device_stats_retry_after");
        f68704r = new EnumC20146a("EVENTS", 10, "POST", 1, "/devicestatistics/v1/event", HttpConstants.ContentTypes.JSON, HttpConstants.ContentTypes.JSON, "et_events_retry_after");
        f68709w = m57964a();
        f68707u = String.format(C20354j.f69696a, "MarketingCloudSdk/%s (Android %s; %%s; %s/%s) %%s/%%s", MarketingCloudSdk.getSdkVersionName(), Build.VERSION.RELEASE, Build.MANUFACTURER, Build.MODEL);
    }

    private EnumC20146a(String str, int i14, String str2, int i15, String str3, String str4, String str5, String str6) {
        this(str, i14, str2, i15, str3, str4, str5, str6, 0L);
    }

    /* renamed from: a */
    private static /* synthetic */ EnumC20146a[] m57964a() {
        return new EnumC20146a[]{f68694h, f68695i, f68696j, f68697k, f68698l, f68699m, f68700n, f68701o, f68702p, f68703q, f68704r};
    }

    /* renamed from: b */
    private String m57967b(MarketingCloudConfig marketingCloudConfig) {
        return String.format(C20354j.f69696a, f68707u, Locale.getDefault(), marketingCloudConfig.getAppPackageName(), marketingCloudConfig.getAppVersionName());
    }

    public static EnumC20146a valueOf(String str) {
        return (EnumC20146a) Enum.valueOf(EnumC20146a.class, str);
    }

    public static EnumC20146a[] values() {
        return (EnumC20146a[]) f68709w.clone();
    }

    /* renamed from: c */
    public long m57978c(SharedPreferences sharedPreferences) {
        return sharedPreferences.getLong(this.f68712c, 0L);
    }

    private EnumC20146a(String str, int i14, String str2, int i15, String str3, String str4, String str5, String str6, long j14) {
        this.f68715f = str2;
        this.f68710a = i15;
        this.f68711b = str3;
        this.f68713d = str4;
        this.f68714e = str5;
        this.f68712c = str6;
        this.f68716g = j14 < 0 ? 0L : j14;
    }

    /* renamed from: b */
    public static Object[] m57968b(String str, String str2) {
        return new Object[]{str, str2};
    }

    /* renamed from: c */
    public static Object[] m57969c(String str, String str2) {
        return new Object[]{str, str2};
    }

    /* renamed from: a */
    public long m57970a(SharedPreferences sharedPreferences) {
        if (this.f68716g <= 0) {
            return 0L;
        }
        return sharedPreferences.getLong(this.f68712c + "_device", 0L);
    }

    /* renamed from: a */
    private String m57961a(String str, String str2) throws MalformedURLException {
        if (str.endsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
            str = str.substring(0, str.length() - 1);
        }
        return new URL(String.format(C20354j.f69696a, "%s%s", str, str2)).toString();
    }

    /* renamed from: b */
    public void m57977b(@NonNull SharedPreferences sharedPreferences) {
        if (this.f68716g > 0) {
            sharedPreferences.edit().putLong(this.f68712c + "_device", this.f68716g + System.currentTimeMillis()).apply();
        }
    }

    @NonNull
    /* renamed from: a */
    private String m57960a(@NonNull MarketingCloudConfig marketingCloudConfig) {
        return this.f68710a == 1 ? marketingCloudConfig.marketingCloudServerUrl() : marketingCloudConfig.predictiveIntelligenceServerUrl();
    }

    /* renamed from: a */
    public static Object[] m57965a(String str) {
        return new Object[]{str};
    }

    /* renamed from: a */
    public void m57976a(@NonNull SharedPreferences sharedPreferences, @NonNull C20149d c20149d) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (c20149d.m58028g() && this.f68716g > 0) {
            editorEdit.putLong(this.f68712c + "_device", c20149d.m58024c() + this.f68716g);
        }
        List<String> list = c20149d.m58025d().get("Retry-After");
        if (list != null && !list.isEmpty()) {
            try {
                long j14 = Long.parseLong(list.get(0)) * 1000;
                String str = this.f68712c;
                long jM58024c = c20149d.m58024c();
                if (j14 > 86400000) {
                    j14 = 86400000;
                }
                editorEdit.putLong(str, jM58024c + j14);
            } catch (Exception e14) {
                C20144g.m57924a("MCRequest", e14, "Unable to parse Retry-After value.", new Object[0]);
            }
        }
        editorEdit.apply();
    }

    /* renamed from: a */
    public static Object[] m57966a(String str, String str2, LatLon latLon) {
        return new Object[]{str, Double.valueOf(latLon.latitude()), Double.valueOf(latLon.longitude()), str2};
    }

    /* renamed from: a */
    public static void m57962a(Map<String, List<String>> map, @NonNull InterfaceC20301b interfaceC20301b) {
        List<String> list;
        String str;
        if (map == null || map.isEmpty() || (list = map.get(f68705s)) == null || list.isEmpty() || (str = list.get(0)) == null || str.isEmpty()) {
            return;
        }
        interfaceC20301b.mo58657a(InterfaceC20301b.f69435j, str);
    }

    /* renamed from: a */
    public static boolean m57963a(@NonNull C20335h c20335h) {
        return c20335h.mo58976c().mo58658b(InterfaceC20301b.f69435j, null) != null;
    }

    /* renamed from: a */
    public C20147b m57971a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull InterfaceC20301b interfaceC20301b, String str) {
        return m57959a(marketingCloudConfig, interfaceC20301b, m57960a(marketingCloudConfig), this.f68711b, str, null);
    }

    /* renamed from: a */
    public C20147b m57972a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull InterfaceC20301b interfaceC20301b, String str, String str2) {
        String strM57960a = m57960a(marketingCloudConfig);
        if (str2 == null) {
            str2 = this.f68711b;
        }
        return m57959a(marketingCloudConfig, interfaceC20301b, strM57960a, str2, str, null);
    }

    /* renamed from: a */
    private C20147b m57959a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull InterfaceC20301b interfaceC20301b, @NonNull String str, @NonNull String str2, String str3, Map<String, String> map) {
        try {
            String strM57961a = m57961a(str, str2);
            C20144g.m57934d("MCRequest", "Executing %s request ...", strM57961a);
            C20147b.a aVarM58011d = C20147b.m57983b().m58009b(this.f68715f).m58004a(this).m58005a(this.f68713d).m58011d(strM57961a);
            if (str3 != null) {
                aVarM58011d.m58010c(str3);
            }
            aVarM58011d.m58006a("User-Agent", m57967b(marketingCloudConfig));
            aVarM58011d.m58006a(HttpConstants.Headers.AUTHORIZATION, String.format(C20354j.f69696a, f68706t, marketingCloudConfig.accessToken()));
            aVarM58011d.m58006a(HttpConstants.Headers.ACCEPT, this.f68714e);
            aVarM58011d.m58006a("X-SDK-Version", MarketingCloudSdk.getSdkVersionName());
            String strMo58658b = interfaceC20301b.mo58658b(InterfaceC20301b.f69435j, null);
            if (strMo58658b != null) {
                aVarM58011d.m58006a(f68705s, strMo58658b);
            }
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    aVarM58011d.m58006a(entry.getKey(), entry.getValue());
                }
            }
            return aVarM58011d.m58007a();
        } catch (Exception e14) {
            C20144g.m57928b("MCRequest", e14, "Failed to execute request.", new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public C20147b m57973a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull InterfaceC20301b interfaceC20301b, @NonNull Object[] objArr) {
        return m57959a(marketingCloudConfig, interfaceC20301b, m57960a(marketingCloudConfig), new MessageFormat(this.f68711b, C20354j.f69696a).format(objArr), null, null);
    }

    /* renamed from: a */
    public C20147b m57974a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull InterfaceC20301b interfaceC20301b, Object[] objArr, String str) {
        return m57959a(marketingCloudConfig, interfaceC20301b, m57960a(marketingCloudConfig), new MessageFormat(this.f68711b, C20354j.f69696a).format(objArr), str, null);
    }

    /* renamed from: a */
    public C20147b m57975a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull InterfaceC20301b interfaceC20301b, Object[] objArr, String str, Map<String, String> map) {
        return m57959a(marketingCloudConfig, interfaceC20301b, m57960a(marketingCloudConfig), new MessageFormat(this.f68711b, C20354j.f69696a).format(objArr), str, map);
    }
}
