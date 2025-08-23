package com.salesforce.marketingcloud.http;

import android.os.Bundle;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.internal.C20164m;
import io.ably.lib.http.HttpConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntProgression;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.http.b */
/* loaded from: classes11.dex */
public final class C20147b {

    /* renamed from: i */
    @NotNull
    public static final b f68719i = new b(null);

    /* renamed from: j */
    @NotNull
    private static final String f68720j = C20144g.m57918a("Request");

    /* renamed from: k */
    @NotNull
    public static final String f68721k = "GET";

    /* renamed from: l */
    @NotNull
    public static final String f68722l = "POST";

    /* renamed from: m */
    @NotNull
    public static final String f68723m = "PATCH";

    /* renamed from: n */
    public static final int f68724n = -100;

    /* renamed from: o */
    private static final int f68725o = 30000;

    /* renamed from: a */
    @NotNull
    private final String f68726a;

    /* renamed from: b */
    private final String f68727b;

    /* renamed from: c */
    private final int f68728c;

    /* renamed from: d */
    @NotNull
    private final String f68729d;

    /* renamed from: e */
    @NotNull
    private final String f68730e;

    /* renamed from: f */
    @NotNull
    private final List<String> f68731f;

    /* renamed from: g */
    @NotNull
    private final EnumC20146a f68732g;

    /* renamed from: h */
    private String f68733h;

    @SourceDebugExtension
    /* renamed from: com.salesforce.marketingcloud.http.b$a */
    public static final class a {

        /* renamed from: a */
        private String f68734a;

        /* renamed from: b */
        private String f68735b;

        /* renamed from: d */
        private String f68737d;

        /* renamed from: e */
        private String f68738e;

        /* renamed from: f */
        private EnumC20146a f68739f;

        /* renamed from: h */
        private List<String> f68741h;

        /* renamed from: c */
        private int f68736c = C20147b.f68725o;

        /* renamed from: g */
        @NotNull
        private Map<String, String> f68740g = new LinkedHashMap();

        @NotNull
        /* renamed from: a */
        public final a m58006a(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f68740g.put(key, StringsKt.m130352t1(value).toString());
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m58009b(@NotNull String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f68734a = method;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m58010c(@NotNull String requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            this.f68737d = requestBody;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m58011d(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f68735b = url;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final C20147b m58007a() {
            List<String> list;
            List<String> listM123527n = this.f68741h;
            if (listM123527n != null) {
                list = listM123527n;
            } else if (this.f68740g.isEmpty()) {
                listM123527n = C41063f.m123527n();
                list = listM123527n;
            } else {
                Map<String, String> map = this.f68740g;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    C41068k.m123544E(arrayList, CollectionsKt.m123320W0(C41062e.m123518e(key), entry.getValue()));
                }
                list = arrayList;
            }
            String str = this.f68737d;
            if (str == null) {
                this.f68738e = "";
            }
            String str2 = this.f68734a;
            if (str2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            String str3 = this.f68735b;
            if (str3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int i14 = this.f68736c;
            String str4 = this.f68738e;
            if (str4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            EnumC20146a enumC20146a = this.f68739f;
            if (enumC20146a != null) {
                return new C20147b(str2, str, i14, str4, str3, list, enumC20146a);
            }
            throw new IllegalStateException("Required value was null.");
        }

        @NotNull
        /* renamed from: a */
        public final a m58003a(int i14) {
            this.f68736c = i14;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final a m58005a(@NotNull String contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.f68738e = contentType;
            return this;
        }

        /* renamed from: a */
        public final void m58008a(@NotNull List<String> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.f68741h = headers;
        }

        @NotNull
        /* renamed from: a */
        public final a m58004a(@NotNull EnumC20146a requestId) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            this.f68739f = requestId;
            return this;
        }
    }

    @SourceDebugExtension
    /* renamed from: com.salesforce.marketingcloud.http.b$b */
    public static final class b {
        private b() {
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m58012a() {
            return new a();
        }

        @NotNull
        /* renamed from: b */
        public final String m58014b() {
            return C20147b.f68720j;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C20147b m58013a(@NotNull Bundle data) {
            Intrinsics.checkNotNullParameter(data, "data");
            a aVarM58012a = C20147b.f68719i.m58012a();
            String string = data.getString("method");
            if (string != null) {
                Intrinsics.m123812g(string);
                aVarM58012a.m58009b(string);
            }
            String string2 = data.getString("requestBody");
            if (string2 != null) {
                Intrinsics.m123812g(string2);
                aVarM58012a.m58010c(string2);
            }
            aVarM58012a.m58003a(data.getInt("connectionTimeout"));
            String string3 = data.getString("contentType");
            if (string3 != null) {
                Intrinsics.m123812g(string3);
                aVarM58012a.m58005a(string3);
            }
            String string4 = data.getString("url");
            if (string4 != null) {
                Intrinsics.m123812g(string4);
                aVarM58012a.m58011d(string4);
            }
            ArrayList<String> stringArrayList = data.getStringArrayList("headers");
            if (stringArrayList != null) {
                Intrinsics.m123812g(stringArrayList);
                aVarM58012a.m58008a(stringArrayList);
            }
            aVarM58012a.m58004a(EnumC20146a.values()[data.getInt("mcRequestId", 0)]);
            C20147b c20147bM58007a = aVarM58012a.m58007a();
            c20147bM58007a.m57985a(data.getString("tag"));
            return c20147bM58007a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    /* renamed from: com.salesforce.marketingcloud.http.b$c */
    public @interface c {
    }

    /* renamed from: com.salesforce.marketingcloud.http.b$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final d f68742a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to complete request";
        }
    }

    public C20147b(@NotNull String method, String str, int i14, @NotNull String contentType, @NotNull String url, @NotNull List<String> headers, @NotNull EnumC20146a requestId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.f68726a = method;
        this.f68727b = str;
        this.f68728c = i14;
        this.f68729d = contentType;
        this.f68730e = url;
        this.f68731f = headers;
        this.f68732g = requestId;
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final a m57983b() {
        return f68719i.m58012a();
    }

    @NotNull
    /* renamed from: c */
    public final String m57986c() {
        return this.f68726a;
    }

    /* renamed from: d */
    public final String m57987d() {
        return this.f68727b;
    }

    /* renamed from: e */
    public final int m57988e() {
        return this.f68728c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20147b)) {
            return false;
        }
        C20147b c20147b = (C20147b) obj;
        return Intrinsics.m123810e(this.f68726a, c20147b.f68726a) && Intrinsics.m123810e(this.f68727b, c20147b.f68727b) && this.f68728c == c20147b.f68728c && Intrinsics.m123810e(this.f68729d, c20147b.f68729d) && Intrinsics.m123810e(this.f68730e, c20147b.f68730e) && Intrinsics.m123810e(this.f68731f, c20147b.f68731f) && this.f68732g == c20147b.f68732g;
    }

    @NotNull
    /* renamed from: f */
    public final String m57989f() {
        return this.f68729d;
    }

    @NotNull
    /* renamed from: g */
    public final String m57990g() {
        return this.f68730e;
    }

    @NotNull
    /* renamed from: h */
    public final List<String> m57991h() {
        return this.f68731f;
    }

    public int hashCode() {
        int iHashCode = this.f68726a.hashCode() * 31;
        String str = this.f68727b;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f68728c)) * 31) + this.f68729d.hashCode()) * 31) + this.f68730e.hashCode()) * 31) + this.f68731f.hashCode()) * 31) + this.f68732g.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final EnumC20146a m57992i() {
        return this.f68732g;
    }

    @NotNull
    /* renamed from: j */
    public final C20149d m57993j() throws Throwable {
        C20149d c20149dM58038a;
        HttpsURLConnection httpsURLConnection;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            try {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.f68730e).openConnection());
                Intrinsics.m123813h(uRLConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                httpsURLConnection = (HttpsURLConnection) uRLConnection;
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            httpsURLConnection.setRequestMethod(this.f68726a);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setAllowUserInteraction(false);
            httpsURLConnection.setConnectTimeout(this.f68728c);
            IntProgression intProgressionM123964B = C41123b.m123964B(C41123b.m123966D(0, this.f68731f.size()), 2);
            int first = intProgressionM123964B.getFirst();
            int last = intProgressionM123964B.getLast();
            int step = intProgressionM123964B.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    httpsURLConnection.setRequestProperty(this.f68731f.get(first), this.f68731f.get(first + 1));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            String str = this.f68727b;
            if (str != null) {
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestProperty(HttpConstants.Headers.CONTENT_TYPE, this.f68729d);
                OutputStream outputStream = httpsURLConnection.getOutputStream();
                try {
                    byte[] bytes = str.getBytes(C20164m.m58133b());
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    outputStream.write(bytes);
                    Unit unit = Unit.f159932a;
                    CloseableKt.m123703a(outputStream, null);
                } finally {
                }
            }
            C20149d.a aVarM58037a = C20149d.f68760g.m58037a();
            aVarM58037a.m58030a(httpsURLConnection.getResponseCode());
            String responseMessage = httpsURLConnection.getResponseMessage();
            Intrinsics.checkNotNullExpressionValue(responseMessage, "getResponseMessage(...)");
            aVarM58037a.m58036b(responseMessage);
            Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
            Intrinsics.checkNotNullExpressionValue(headerFields, "getHeaderFields(...)");
            aVarM58037a.m58033a(headerFields);
            try {
                String strM57982a = m57982a(httpsURLConnection.getInputStream());
                if (strM57982a != null) {
                    aVarM58037a.m58032a(strM57982a);
                }
            } catch (IOException unused) {
                String strM57982a2 = m57982a(httpsURLConnection.getErrorStream());
                if (strM57982a2 != null) {
                    aVarM58037a.m58032a(strM57982a2);
                }
            }
            aVarM58037a.m58035b(jCurrentTimeMillis);
            aVarM58037a.m58031a(System.currentTimeMillis());
            c20149dM58038a = aVarM58037a.m58034a();
            httpsURLConnection.disconnect();
        } catch (Exception e15) {
            e = e15;
            httpsURLConnection2 = httpsURLConnection;
            C20144g.f68663a.m57944b(f68720j, e, d.f68742a);
            c20149dM58038a = C20149d.f68760g.m58038a("ERROR", -100);
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            return c20149dM58038a;
        } catch (Throwable th5) {
            th = th5;
            httpsURLConnection2 = httpsURLConnection;
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            throw th;
        }
        return c20149dM58038a;
    }

    /* renamed from: k */
    public final int m57994k() {
        return this.f68728c;
    }

    @NotNull
    /* renamed from: l */
    public final String m57995l() {
        return this.f68729d;
    }

    @NotNull
    /* renamed from: m */
    public final List<String> m57996m() {
        return this.f68731f;
    }

    @NotNull
    /* renamed from: n */
    public final String m57997n() {
        return this.f68726a;
    }

    /* renamed from: o */
    public final String m57998o() {
        return this.f68727b;
    }

    @NotNull
    /* renamed from: p */
    public final EnumC20146a m57999p() {
        return this.f68732g;
    }

    /* renamed from: q */
    public final String m58000q() {
        return this.f68733h;
    }

    @NotNull
    /* renamed from: r */
    public final String m58001r() {
        return this.f68730e;
    }

    @NotNull
    /* renamed from: s */
    public final Bundle m58002s() {
        Bundle bundle = new Bundle();
        bundle.putString("method", this.f68726a);
        bundle.putString("requestBody", this.f68727b);
        bundle.putInt("connectionTimeout", this.f68728c);
        bundle.putString("contentType", this.f68729d);
        bundle.putString("url", this.f68730e);
        List<String> list = this.f68731f;
        bundle.putStringArrayList("headers", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(this.f68731f));
        bundle.putInt("mcRequestId", this.f68732g.ordinal());
        bundle.putString("tag", this.f68733h);
        return bundle;
    }

    @NotNull
    public String toString() {
        return "Request(method=" + this.f68726a + ", requestBody=" + this.f68727b + ", connectionTimeout=" + this.f68728c + ", contentType=" + this.f68729d + ", url=" + this.f68730e + ", headers=" + this.f68731f + ", requestId=" + this.f68732g + ")";
    }

    @NotNull
    /* renamed from: a */
    public final C20147b m57984a(@NotNull String method, String str, int i14, @NotNull String contentType, @NotNull String url, @NotNull List<String> headers, @NotNull EnumC20146a requestId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new C20147b(method, str, i14, contentType, url, headers, requestId);
    }

    /* renamed from: a */
    public static /* synthetic */ C20147b m57980a(C20147b c20147b, String str, String str2, int i14, String str3, String str4, List list, EnumC20146a enumC20146a, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = c20147b.f68726a;
        }
        if ((i15 & 2) != 0) {
            str2 = c20147b.f68727b;
        }
        if ((i15 & 4) != 0) {
            i14 = c20147b.f68728c;
        }
        if ((i15 & 8) != 0) {
            str3 = c20147b.f68729d;
        }
        if ((i15 & 16) != 0) {
            str4 = c20147b.f68730e;
        }
        if ((i15 & 32) != 0) {
            list = c20147b.f68731f;
        }
        if ((i15 & 64) != 0) {
            enumC20146a = c20147b.f68732g;
        }
        List list2 = list;
        EnumC20146a enumC20146a2 = enumC20146a;
        String str5 = str4;
        int i16 = i14;
        return c20147b.m57984a(str, str2, i16, str3, str5, list2, enumC20146a2);
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final C20147b m57979a(@NotNull Bundle bundle) {
        return f68719i.m58013a(bundle);
    }

    /* renamed from: a */
    private final String m57982a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C20164m.m58133b()));
        try {
            StringBuilder sb4 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = sb4.toString();
                    CloseableKt.m123703a(bufferedReader, null);
                    return string;
                }
                sb4.append(line);
                sb4.append('\n');
            }
        } finally {
        }
    }

    /* renamed from: a */
    public final void m57985a(String str) {
        this.f68733h = str;
    }
}
