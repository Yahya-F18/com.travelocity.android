package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;
import okio.GzipSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.dt */
/* loaded from: classes11.dex */
public final class C20008dt {

    /* renamed from: a */
    private static List<String> f67660a;

    /* renamed from: b */
    private static boolean f67661b;

    /* renamed from: c */
    private static final List<String> f67662c = Arrays.asList(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "video", "audio");

    /* renamed from: f */
    private List<String> f67665f;

    /* renamed from: g */
    private List<String> f67666g;

    /* renamed from: h */
    private final List<Pattern> f67667h;

    /* renamed from: k */
    private final Map<String, List<d>> f67670k;

    /* renamed from: l */
    private final Map<Integer, String> f67671l;

    /* renamed from: p */
    private boolean f67675p;

    /* renamed from: m */
    private long f67672m = 5242880;

    /* renamed from: n */
    private int f67673n = AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS;

    /* renamed from: o */
    private boolean f67674o = true;

    /* renamed from: d */
    private List<String> f67663d = new ArrayList();

    /* renamed from: e */
    private List<String> f67664e = new ArrayList();

    /* renamed from: i */
    private List<String> f67668i = new ArrayList();

    /* renamed from: j */
    private List<String> f67669j = new ArrayList();

    /* renamed from: com.quantummetric.instrument.internal.dt$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f67676a;

        static {
            int[] iArr = new int[b.values$479c2372().length];
            f67676a = iArr;
            try {
                iArr[b.f67683a - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67676a[b.f67684b - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67676a[b.f67685c - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.dt$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private final C19970cj f67677a;

        /* renamed from: b */
        private c f67678b;

        /* renamed from: c */
        private C20008dt f67679c;

        /* renamed from: d */
        private C20000dl f67680d;

        /* renamed from: e */
        private C19997di f67681e;

        /* renamed from: f */
        private C20011dw f67682f;

        public a(c cVar, C20008dt c20008dt, C20000dl c20000dl, C19997di c19997di, C20011dw c20011dw) {
            this.f67677a = C20029j.m57336c() ? new C19970cj() : null;
            this.f67678b = cVar;
            this.f67679c = c20008dt;
            this.f67680d = c20000dl;
            this.f67681e = c19997di;
            this.f67682f = c20011dw;
        }

        @NonNull
        /* renamed from: a */
        private static String m57105a(Object obj) {
            Buffer buffer;
            if (obj instanceof String) {
                String str = (String) obj;
                if (!C20020ed.m57232b(str)) {
                    return str;
                }
            }
            if (C20029j.m57329a(obj)) {
                try {
                    Request request = (Request) obj;
                    if (!request.method().equalsIgnoreCase("GET") && request.body() != null) {
                        Buffer buffer2 = null;
                        try {
                            buffer = new Buffer();
                        } catch (Exception unused) {
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        try {
                            request.body().writeTo(buffer);
                            String utf8 = buffer.readUtf8();
                            buffer.close();
                            return utf8;
                        } catch (Exception unused2) {
                            buffer2 = buffer;
                            if (buffer2 != null) {
                                buffer2.close();
                            }
                            return "";
                        } catch (Throwable th5) {
                            th = th5;
                            buffer2 = buffer;
                            if (buffer2 != null) {
                                buffer2.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable unused3) {
                }
            }
            return "";
        }

        @Override // java.lang.Runnable
        public final void run() {
            String strM57105a;
            String strM57106a;
            if (C20014dz.m57169b()) {
                return;
            }
            try {
                c cVar = this.f67678b;
                if (cVar != null) {
                    boolean zM57087b = C20008dt.m57087b(cVar.f67687a);
                    boolean z14 = false;
                    if (zM57087b) {
                        strM57105a = m57105a(this.f67678b.f67692f);
                        c cVar2 = this.f67678b;
                        strM57106a = m57106a(cVar2.f67693g, cVar2.f67694h);
                        this.f67680d.m57005a(this.f67678b, strM57105a, strM57106a);
                        if (!this.f67679c.m57102a(this.f67678b.f67687a, false)) {
                            return;
                        }
                    } else {
                        strM57105a = "";
                        strM57106a = strM57105a;
                    }
                    boolean zM57104c = this.f67679c.m57104c(this.f67678b.f67687a);
                    boolean z15 = zM57104c || this.f67681e.m56927b(this.f67678b.f67687a);
                    c cVar3 = this.f67678b;
                    C20008dt c20008dt = this.f67679c;
                    if (c20008dt != null) {
                        Iterator it = c20008dt.f67667h.iterator();
                        while (it.hasNext()) {
                            cVar3.f67687a = C20020ed.m57199a((Pattern) it.next(), cVar3.f67687a, "");
                            z14 = z14;
                        }
                    }
                    boolean z16 = z14;
                    String str = this.f67678b.f67687a.split("\\?")[z16 ? 1 : 0];
                    if (z15 && !zM57087b) {
                        strM57105a = m57105a(this.f67678b.f67692f);
                        c cVar4 = this.f67678b;
                        strM57106a = m57106a(cVar4.f67693g, cVar4.f67694h);
                    }
                    int length = !C20020ed.m57232b(strM57105a) ? strM57105a.length() : z16 ? 1 : 0;
                    int length2 = !C20020ed.m57232b(strM57106a) ? strM57106a.length() : z16 ? 1 : 0;
                    if (zM57104c) {
                        C20006dr c20006dr = new C20006dr();
                        c20006dr.put("m", this.f67678b.f67688b);
                        c20006dr.put(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, Integer.valueOf(this.f67678b.f67691e));
                        c20006dr.put("r", Long.valueOf(this.f67678b.f67689c));
                        c20006dr.put("ts", Long.valueOf(System.currentTimeMillis() / 1000));
                        c20006dr.put("s", Integer.valueOf(length));
                        c20006dr.put("S", Integer.valueOf(length2));
                        c20006dr.put("u", str);
                        this.f67682f.m57138a("x", c20006dr);
                        C20006dr c20006dr2 = new C20006dr();
                        c20006dr2.put("t", "xhr");
                        c20006dr2.put("m", this.f67678b.f67688b);
                        c20006dr2.put("u", this.f67678b.f67687a);
                        c20006dr2.put("r", Long.valueOf(this.f67678b.f67689c));
                        c20006dr2.put("s", Long.valueOf(this.f67678b.f67690d));
                        c20006dr2.put("st", Integer.valueOf(this.f67678b.f67691e));
                        c20006dr2.put("reqHeaders", m57108a(this.f67678b.f67695i, true));
                        c20006dr2.put("req", m57107a(strM57105a, this.f67678b.f67687a, true));
                        c20006dr2.put("resHeaders", m57108a(this.f67678b.f67696j, z16));
                        c20006dr2.put("res", m57107a(strM57106a, this.f67678b.f67687a, z16));
                        this.f67682f.m57136a(c20006dr2);
                    }
                    if (!C20020ed.m57216a(this.f67678b.f67687a, C20008dt.f67660a)) {
                        int i14 = this.f67678b.f67691e;
                        if (i14 >= 500) {
                            C20011dw c20011dw = this.f67682f;
                            C20006dr c20006dr3 = new C20006dr();
                            c20006dr3.put(Defaults.ABLY_VERSION_PARAM, str);
                            c20006dr3.put(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, Integer.valueOf(this.f67678b.f67691e));
                            c20006dr3.put("t", Long.valueOf(System.currentTimeMillis()));
                            c20011dw.m57139a("ape", (Object) c20006dr3);
                            C20011dw c20011dw2 = this.f67682f;
                            C20006dr c20006dr4 = new C20006dr();
                            c20006dr4.put("i", -3);
                            c20006dr4.put(Defaults.ABLY_VERSION_PARAM, str);
                            c20006dr4.put(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, Integer.valueOf(this.f67678b.f67691e));
                            c20006dr4.put("t", "oe");
                            c20006dr4.put("tt", Long.valueOf(System.currentTimeMillis()));
                            c20011dw2.m57136a(c20006dr4);
                        } else if (i14 == 403 || i14 == 401) {
                            C20012dx.m57161a(-13, str, null, new C19991dc[0]);
                        } else if (i14 == 404) {
                            C20012dx.m57161a(-14, str, null, new C19991dc[0]);
                        } else if (i14 >= 400) {
                            C20012dx.m57161a(-15, str, null, new C19991dc[0]);
                        } else if (i14 == 310) {
                            C20012dx.m57161a(-16, str, null, new C19991dc[0]);
                        } else if (i14 >= 300) {
                            C20012dx.m57161a(-17, str, null, new C19991dc[0]);
                        } else if (i14 == 0) {
                            C20012dx.m57161a(-11, str, null, new C19991dc[0]);
                        }
                        if (this.f67678b.f67689c > this.f67679c.f67673n) {
                            C20012dx.m57161a(-7, str, null, new C19991dc[0]);
                        }
                    }
                    c cVar5 = this.f67678b;
                    cVar5.f67692f = strM57105a;
                    cVar5.f67693g = strM57106a;
                    this.f67681e.m56919a(cVar5);
                }
            } catch (Throwable unused) {
            }
        }

        @NonNull
        /* renamed from: a */
        private String m57106a(Object obj, Buffer buffer) {
            if (obj instanceof String) {
                String str = (String) obj;
                if (!C20020ed.m57232b(str)) {
                    return str;
                }
            }
            if (!C20029j.m57334b(obj)) {
                return "";
            }
            try {
                Response response = (Response) obj;
                if (response.body() == null) {
                    return "";
                }
                long jContentLength = response.body().getContentLength();
                if (buffer == null) {
                    return "";
                }
                String strHeader = response.header("Content-Encoding");
                if ("gzip".equalsIgnoreCase(strHeader)) {
                    buffer = m57109a(buffer);
                } else if ("br".equalsIgnoreCase(strHeader) && this.f67677a != null) {
                    buffer = C19970cj.m56639a(buffer);
                }
                Charset charset = C20020ed.f67766a;
                MediaType mediaTypeContentType = response.body().get$contentType();
                if (mediaTypeContentType != null) {
                    charset = mediaTypeContentType.charset(C20020ed.f67766a);
                }
                return (charset == null || jContentLength == 0) ? "" : buffer.readString(charset);
            } catch (Throwable unused) {
                return "";
            }
        }

        @NonNull
        /* renamed from: a */
        private String m57107a(String str, String str2, boolean z14) {
            if (!C19985cy.m56806a().m56816b()) {
                return str;
            }
            boolean zM57110a = m57110a(str2, z14);
            if (str.length() >= this.f67679c.f67672m || zM57110a) {
                return C20008dt.m57082a(str.length(), zM57110a ? b.f67683a : b.f67684b);
            }
            Set<Map.Entry> setEntrySet = this.f67679c.f67670k.entrySet();
            Collection<String> collectionValues = this.f67679c.f67671l.values();
            for (Map.Entry entry : setEntrySet) {
                if (C20020ed.m57232b((String) entry.getKey()) || C20020ed.m57214a(str2, (String) entry.getKey())) {
                    for (d dVar : (List) entry.getValue()) {
                        if (C20020ed.m57232b(dVar.f67698b) || str.contains(dVar.f67698b)) {
                            str = C20020ed.m57199a(dVar.f67697a, str, C19994df.f67398f);
                        }
                    }
                }
            }
            for (String str3 : collectionValues) {
                if (str.contains(str3)) {
                    str = str.replace(str3, C19994df.f67398f);
                }
            }
            return str;
        }

        /* renamed from: a */
        private String m57108a(Map<String, ?> map, boolean z14) {
            C20006dr c20006dr = new C20006dr();
            if (map != null && map.size() > 0) {
                Set<String> setKeySet = map.keySet();
                C20008dt c20008dt = this.f67679c;
                List list = z14 ? c20008dt.f67663d : c20008dt.f67664e;
                for (String str : setKeySet) {
                    if (!C20020ed.m57216a(str, list)) {
                        c20006dr.put(str, map.get(str) == null ? "" : C20020ed.m57261k(map.get(str).toString()));
                    }
                }
            }
            return C20020ed.m57226b(c20006dr);
        }

        /* renamed from: a */
        private static Buffer m57109a(Buffer buffer) throws IOException {
            Buffer buffer2 = new Buffer();
            GzipSource gzipSource = new GzipSource(buffer);
            try {
                buffer2.writeAll(gzipSource);
                gzipSource.close();
                return buffer2;
            } catch (Throwable th4) {
                try {
                    gzipSource.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }

        /* renamed from: a */
        private boolean m57110a(String str, boolean z14) {
            C20008dt c20008dt = this.f67679c;
            Iterator it = (z14 ? c20008dt.f67668i : c20008dt.f67669j).iterator();
            while (it.hasNext()) {
                if (C20020ed.m57214a(str, (String) it.next())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: com.quantummetric.instrument.internal.dt$b */
    public static final class b {

        /* renamed from: a */
        public static final int f67683a = 1;

        /* renamed from: b */
        public static final int f67684b = 2;

        /* renamed from: c */
        public static final int f67685c = 3;

        /* renamed from: d */
        private static final /* synthetic */ int[] f67686d = {1, 2, 3};

        public static int[] values$479c2372() {
            return (int[]) f67686d.clone();
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.dt$c */
    public static class c {

        /* renamed from: a */
        public String f67687a;

        /* renamed from: b */
        public String f67688b;

        /* renamed from: c */
        public long f67689c;

        /* renamed from: d */
        long f67690d;

        /* renamed from: e */
        public int f67691e;

        /* renamed from: f */
        public Object f67692f;

        /* renamed from: g */
        public Object f67693g;

        /* renamed from: h */
        Buffer f67694h;

        /* renamed from: i */
        public Map<String, ?> f67695i;

        /* renamed from: j */
        public Map<String, ?> f67696j;

        public c() {
        }

        private c(String str, String str2, long j14, long j15, int i14, Object obj, Object obj2, Buffer buffer, Map<String, ?> map, Map<String, ?> map2) {
            this.f67687a = str;
            this.f67688b = str2;
            this.f67689c = j14;
            this.f67690d = j15;
            this.f67691e = i14;
            this.f67692f = obj;
            this.f67693g = obj2;
            this.f67694h = buffer;
            this.f67695i = map;
            this.f67696j = map2;
        }

        public /* synthetic */ c(String str, String str2, long j14, long j15, int i14, Object obj, Object obj2, Buffer buffer, Map map, Map map2, byte b14) {
            this(str, str2, j14, j15, i14, obj, obj2, buffer, map, map2);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.dt$d */
    public static class d {

        /* renamed from: a */
        Pattern f67697a;

        /* renamed from: b */
        String f67698b;

        public d(Pattern pattern, String str) {
            this.f67697a = pattern;
            this.f67698b = str;
        }
    }

    public C20008dt() {
        f67660a = new ArrayList();
        this.f67670k = new ConcurrentHashMap();
        this.f67671l = new ConcurrentHashMap();
        this.f67665f = new ArrayList();
        this.f67666g = new ArrayList();
        this.f67667h = new ArrayList();
    }

    /* renamed from: b */
    public final long m57103b() {
        return this.f67672m;
    }

    /* renamed from: a */
    public static c m57080a(String str, String str2, long j14, long j15, int i14, Object obj, Object obj2, Buffer buffer, Map<String, ?> map, Map<String, ?> map2) {
        return new c(str, str2, j14, j15, i14, obj, obj2, buffer, map, map2, (byte) 0);
    }

    /* renamed from: a */
    public static String m57081a(int i14) {
        return m57082a(0L, i14);
    }

    /* renamed from: b */
    public static boolean m57087b(String str) {
        return str.contains("graphql") || str.contains("gql");
    }

    /* renamed from: c */
    public final boolean m57104c(String str) {
        return m57085a(str, this.f67665f);
    }

    /* renamed from: a */
    public static String m57082a(long j14, int i14) {
        int i15 = AnonymousClass1.f67676a[i14 - 1];
        if (i15 == 1) {
            return "QM: API Body was blocked via configuration.";
        }
        if (i15 != 2) {
            return i15 != 3 ? "" : "QM: API response body type (image, video, audio) is not captured.";
        }
        return "QM: API Body length of " + j14 + " exceeds configured limit of " + C19985cy.m56806a().m56822h().f67672m;
    }

    /* renamed from: b */
    public static boolean m57088b(List<String> list) {
        if (list != null && list.size() > 0) {
            String str = list.get(0);
            for (String str2 : f67662c) {
                if (str != null && str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static void m57083a(c cVar) {
        C19985cy c19985cyM56806a = C19985cy.m56806a();
        C19911ag.m56194a(new a(cVar, c19985cyM56806a.m56822h(), c19985cyM56806a.m56823i(), c19985cyM56806a.m56831q(), c19985cyM56806a.m56819e()));
    }

    /* renamed from: a */
    public final void m57097a(String str) {
        this.f67663d.add(str);
        this.f67664e.add(str);
    }

    /* renamed from: a */
    public final void m57098a(String str, int i14) {
        if (this.f67674o) {
            if (C20020ed.m57232b(str) || str.length() <= 2) {
                this.f67671l.remove(Integer.valueOf(i14));
            } else {
                this.f67671l.put(Integer.valueOf(i14), str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m57099a(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            boolean r0 = com.quantummetric.instrument.internal.C20020ed.m57232b(r5)
            if (r0 != 0) goto L48
            boolean r0 = r3.f67675p
            if (r0 == 0) goto L25
            java.lang.String r0 = "\""
            boolean r1 = r5.startsWith(r0)
            if (r1 == 0) goto L25
            java.lang.String r1 = "\":\"([^\"]+)\""
            boolean r1 = r5.endsWith(r1)
            if (r1 == 0) goto L25
            java.lang.String[] r0 = r5.split(r0)
            int r1 = r0.length
            r2 = 1
            if (r1 <= r2) goto L25
            r0 = r0[r2]
            goto L27
        L25:
            java.lang.String r0 = ""
        L27:
            java.util.Map<java.lang.String, java.util.List<com.quantummetric.instrument.internal.dt$d>> r1 = r3.f67670k
            java.lang.Object r1 = r1.get(r4)
            java.util.List r1 = (java.util.List) r1
            if (r1 != 0) goto L3b
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Map<java.lang.String, java.util.List<com.quantummetric.instrument.internal.dt$d>> r3 = r3.f67670k
            r3.put(r4, r1)
        L3b:
            com.quantummetric.instrument.internal.dt$d r3 = new com.quantummetric.instrument.internal.dt$d
            r4 = 2
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r5, r4)
            r3.<init>(r4, r0)
            r1.add(r3)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20008dt.m57099a(java.lang.String, java.lang.String):void");
    }

    /* renamed from: a */
    public final void m57100a(List<String> list) {
        this.f67665f = list;
    }

    /* renamed from: a */
    public final void m57101a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                this.f67673n = jSONObject.optInt("slow_threshold_ms", this.f67673n);
                this.f67665f = C19973cm.m56649a(jSONObject, "url_regex");
                this.f67666g = C19973cm.m56649a(jSONObject, "block_url_regex");
                this.f67672m = jSONObject.optLong("max_data_length", this.f67672m);
                this.f67668i = C19973cm.m56649a(jSONObject, "bl_bodies_req");
                this.f67669j = C19973cm.m56649a(jSONObject, "bl_bodies_res");
                this.f67674o = jSONObject.optBoolean("auto_mask_password", true);
                f67661b = jSONObject.optBoolean("mask_all_input");
                this.f67675p = jSONObject.optBoolean("scrub_optimization", true);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("exclude_headers");
                if (jSONObjectOptJSONObject != null) {
                    this.f67663d = new CopyOnWriteArrayList(C19973cm.m56649a(jSONObjectOptJSONObject, ReqResponseLog.KEY_REQUEST));
                    this.f67664e = new CopyOnWriteArrayList(C19973cm.m56649a(jSONObjectOptJSONObject, ReqResponseLog.KEY_RESPONSE));
                }
                Iterator<String> it = C19973cm.m56649a(jSONObject, "url_sanitize").iterator();
                while (it.hasNext()) {
                    try {
                        this.f67667h.add(Pattern.compile(it.next()));
                    } catch (Exception unused) {
                    }
                }
                JSONArray jSONArray = jSONObject.getJSONArray("data_scrub");
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i14);
                    m57099a(jSONObjectOptJSONObject2.optString("url_regex"), jSONObjectOptJSONObject2.optString("regex"));
                }
                f67660a = C19973cm.m56649a(jSONObject, "ignore_errors");
            } catch (Exception unused2) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m57084a() {
        return f67661b;
    }

    /* renamed from: a */
    private static boolean m57085a(String str, Collection<String> collection) {
        for (String str2 : collection) {
            if (!C20020ed.m57232b(str2) && C20020ed.m57214a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m57102a(String str, boolean z14) {
        return (C20014dz.m57169b() || str.contains("quantum") || str.contains(".png") || str.contains(".jpg") || str.contains(".jpeg") || str.contains(".gif") || str.contains(".mp4") || str.contains(".mov") || str.contains(".webm") || str.contains(".m4s") || str.contains(".aac") || str.contains(".mp3") || str.contains(".wav") || str.contains(".flac") || ((!z14 || (!str.contains("graphql") && !str.contains("gql"))) && m57085a(str, this.f67666g))) ? false : true;
    }
}
