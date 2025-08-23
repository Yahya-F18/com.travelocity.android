package com.salesforce.marketingcloud.config;

import android.content.SharedPreferences;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.C20167k;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.analytics.InterfaceC20090m;
import com.salesforce.marketingcloud.config.C20117b;
import com.salesforce.marketingcloud.events.C20125c;
import com.salesforce.marketingcloud.extensions.PushExtensionsKt;
import com.salesforce.marketingcloud.storage.C20335h;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.config.a */
/* loaded from: classes11.dex */
public final class C20116a extends AbstractC20143f implements C20167k.e {

    /* renamed from: A */
    @NotNull
    private static final String f68512A = "invalidConfigurationValue";

    /* renamed from: B */
    @NotNull
    private static final String f68513B = "event";

    /* renamed from: C */
    @NotNull
    private static final String f68514C = "activeEvents";

    /* renamed from: D */
    @NotNull
    private static final String f68515D = "enableEngagementEvents";

    /* renamed from: E */
    @NotNull
    private static final String f68516E = "enableSystemEvents";

    /* renamed from: F */
    @NotNull
    private static final String f68517F = "enableAppEvents";

    /* renamed from: G */
    @NotNull
    private static final String f68518G = "enableIdentityEvents";

    /* renamed from: H */
    @NotNull
    private static final String f68519H = "enableDebugInfo";

    /* renamed from: I */
    @NotNull
    private static final String f68520I = "enableTelemetryInfo";

    /* renamed from: J */
    @NotNull
    private static final String f68521J = "endpoints";

    /* renamed from: K */
    @NotNull
    private static final String f68522K = "dataTypes";

    /* renamed from: L */
    private static final int f68523L = 1000;

    /* renamed from: M */
    @NotNull
    private static final String f68524M = "version";

    /* renamed from: N */
    private static C20116a f68525N = null;

    /* renamed from: d */
    @NotNull
    public static final a f68526d = new a(null);

    /* renamed from: e */
    @NotNull
    public static final String f68527e = "correlationIds";

    /* renamed from: f */
    @NotNull
    public static final String f68528f = "gateEventProcessingMs";

    /* renamed from: g */
    public static final int f68529g = 0;

    /* renamed from: h */
    @NotNull
    public static final String f68530h = "eventName";

    /* renamed from: i */
    @NotNull
    public static final String f68531i = "endpoint";

    /* renamed from: j */
    @NotNull
    public static final String f68532j = "path";

    /* renamed from: k */
    @NotNull
    public static final String f68533k = "maxBatchSize";

    /* renamed from: l */
    @NotNull
    private static final EnumSet<C20167k.d> f68534l;

    /* renamed from: m */
    @NotNull
    private static final Object f68535m;

    /* renamed from: n */
    @NotNull
    private static final String f68536n = "~!ConfigComponent";

    /* renamed from: o */
    private static final int f68537o = 1;

    /* renamed from: p */
    private static final boolean f68538p = true;

    /* renamed from: q */
    private static final boolean f68539q = false;

    /* renamed from: r */
    private static final boolean f68540r = false;

    /* renamed from: s */
    private static final boolean f68541s = false;

    /* renamed from: t */
    private static final boolean f68542t = false;

    /* renamed from: u */
    private static final boolean f68543u = false;

    /* renamed from: v */
    @NotNull
    private static final String f68544v = "items";

    /* renamed from: w */
    @NotNull
    private static final String f68545w = "inApp";

    /* renamed from: x */
    @NotNull
    private static final String f68546x = "maxDisplay";

    /* renamed from: y */
    @NotNull
    private static final String f68547y = "timeBetweenDisplaySec";

    /* renamed from: z */
    @NotNull
    private static final String f68548z = "invalidConfigurationKey";

    /* renamed from: O */
    @NotNull
    private final C20167k f68549O;

    /* renamed from: P */
    @NotNull
    private final C20335h f68550P;

    /* renamed from: Q */
    @NotNull
    private final InterfaceC20090m f68551Q;

    /* renamed from: R */
    private Map<String, C20117b> f68552R;

    /* renamed from: S */
    private Boolean f68553S;

    /* renamed from: T */
    private Boolean f68554T;

    /* renamed from: U */
    private Boolean f68555U;

    /* renamed from: V */
    private Boolean f68556V;

    /* renamed from: W */
    private Boolean f68557W;

    /* renamed from: X */
    private Boolean f68558X;

    /* renamed from: Y */
    private Map<String, String> f68559Y;

    /* renamed from: com.salesforce.marketingcloud.config.a$a */
    public static final class a {
        private a() {
        }

        /* renamed from: a */
        public final C20116a m57801a() {
            return C20116a.f68525N;
        }

        @NotNull
        /* renamed from: c */
        public final Object m57803c() {
            return C20116a.f68535m;
        }

        @NotNull
        /* renamed from: d */
        public final EnumSet<C20167k.d> m57804d() {
            return C20116a.f68534l;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m57802a(C20116a c20116a) {
            C20116a.f68525N = c20116a;
        }

        @JvmStatic
        /* renamed from: b */
        public static /* synthetic */ void m57800b() {
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final b f68560a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to generate complete SDK state output for component.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final c f68561a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to parse [Endpoint Config] sync data.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final d f68562a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to parse [Event Config] sync data";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final e f68563a = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to parse [InApp Config] sync data";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68564a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f68564a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unknown endpoint '" + this.f68564a + "' in config.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final g f68565a = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to parse endpoint from sync response.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final h f68566a = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Unable to handle sync payload due to version mismatch";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: a */
        public static final i f68567a = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Could not process [AppConfig Node] from Sync.";
        }
    }

    /* renamed from: com.salesforce.marketingcloud.config.a$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: a */
        final /* synthetic */ String f68568a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str) {
            super(0);
            this.f68568a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Failed to log analytics for InvalidConfig [" + this.f68568a + "]";
        }
    }

    static {
        EnumSet<C20167k.d> enumSetOf = EnumSet.of(C20167k.d.appConfig);
        Intrinsics.checkNotNullExpressionValue(enumSetOf, "of(...)");
        f68534l = enumSetOf;
        f68535m = new Object();
    }

    public C20116a(@NotNull C20167k syncRouteComponent, @NotNull C20335h storage, @NotNull InterfaceC20090m triggerAnalytics) {
        Intrinsics.checkNotNullParameter(syncRouteComponent, "syncRouteComponent");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(triggerAnalytics, "triggerAnalytics");
        this.f68549O = syncRouteComponent;
        this.f68550P = storage;
        this.f68551Q = triggerAnalytics;
        f68525N = this;
    }

    /* renamed from: e */
    public static final C20116a m57787e() {
        return f68526d.m57801a();
    }

    /* renamed from: f */
    private final Map<String, String> m57788f() {
        return PushExtensionsKt.toMap(new JSONArray(this.f68550P.mo58978e().getString(f68514C, new JSONArray().toString())));
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NotNull
    public String componentName() {
        return "ConfigComponent";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NotNull
    public JSONObject componentState() {
        JSONObject jSONObject = new JSONObject();
        synchronized (f68535m) {
            try {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(f68515D, this.f68550P.mo58978e().getBoolean(f68515D, true));
                    jSONObject2.put(f68516E, this.f68550P.mo58978e().getBoolean(f68516E, false));
                    jSONObject2.put(f68517F, this.f68550P.mo58978e().getBoolean(f68517F, false));
                    jSONObject2.put(f68518G, this.f68550P.mo58978e().getBoolean(f68518G, false));
                    jSONObject2.put(f68520I, this.f68550P.mo58978e().getBoolean(f68520I, false));
                    jSONObject2.put(f68519H, this.f68550P.mo58978e().getBoolean(f68519H, false));
                    Map<String, String> mapM123590j = this.f68559Y;
                    if (mapM123590j == null) {
                        mapM123590j = C41077t.m123590j();
                    }
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : mapM123590j.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("eventName", entry.getKey());
                        String value = entry.getValue();
                        if (value != null) {
                            jSONObject3.put(f68527e, value);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    Unit unit = Unit.f159932a;
                    jSONObject2.put(f68514C, jSONArray);
                    jSONObject.put("event", jSONObject2);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(f68528f, this.f68550P.mo58978e().getInt(f68528f, 0));
                    jSONObject4.put(f68546x, this.f68550P.mo58978e().getInt(f68546x, Integer.MAX_VALUE));
                    jSONObject4.put(f68547y, this.f68550P.mo58978e().getInt(f68547y, 0));
                    jSONObject.put(f68545w, jSONObject4);
                    Map<String, C20117b> mapM123590j2 = this.f68552R;
                    if (mapM123590j2 == null) {
                        mapM123590j2 = C41077t.m123590j();
                    }
                    jSONObject.put(f68521J, PushExtensionsKt.toJSONArray(mapM123590j2));
                } catch (Exception unused) {
                    C20144g.m57936e(C20144g.f68663a, f68536n, null, b.f68560a, 2, null);
                }
                Unit unit2 = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return jSONObject;
    }

    /* renamed from: d */
    public final Map<String, String> m57793d() {
        return this.f68559Y;
    }

    /* renamed from: g */
    public final boolean m57794g() {
        boolean zBooleanValue;
        synchronized (f68535m) {
            try {
                Boolean bool = this.f68555U;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean z14 = this.f68550P.mo58978e().getBoolean(f68517F, false);
                    this.f68555U = Boolean.valueOf(z14);
                    zBooleanValue = z14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: h */
    public final boolean m57795h() {
        boolean zBooleanValue;
        synchronized (f68535m) {
            try {
                Boolean bool = this.f68558X;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean z14 = this.f68550P.mo58978e().getBoolean(f68519H, false);
                    this.f68558X = Boolean.valueOf(z14);
                    zBooleanValue = z14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: i */
    public final boolean m57796i() {
        boolean zBooleanValue;
        synchronized (f68535m) {
            try {
                Boolean bool = this.f68553S;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean z14 = this.f68550P.mo58978e().getBoolean(f68515D, true);
                    this.f68553S = Boolean.valueOf(z14);
                    zBooleanValue = z14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: j */
    public final boolean m57797j() {
        boolean zBooleanValue;
        synchronized (f68535m) {
            try {
                Boolean bool = this.f68556V;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean z14 = this.f68550P.mo58978e().getBoolean(f68518G, false);
                    this.f68556V = Boolean.valueOf(z14);
                    zBooleanValue = z14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: k */
    public final boolean m57798k() {
        boolean zBooleanValue;
        synchronized (f68535m) {
            try {
                Boolean bool = this.f68554T;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean z14 = this.f68550P.mo58978e().getBoolean(f68516E, false);
                    this.f68554T = Boolean.valueOf(z14);
                    zBooleanValue = z14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    /* renamed from: l */
    public final boolean m57799l() {
        boolean zBooleanValue;
        synchronized (f68535m) {
            try {
                Boolean bool = this.f68557W;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    boolean z14 = this.f68550P.mo58978e().getBoolean(f68520I, false);
                    this.f68557W = Boolean.valueOf(z14);
                    zBooleanValue = z14;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zBooleanValue;
    }

    @Override // com.salesforce.marketingcloud.C20167k.e
    public void onSyncReceived(@NotNull C20167k.d node, @NotNull JSONObject data) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(data, "data");
        if (f68534l.contains(node)) {
            if (data.optInt(f68524M) != 1) {
                C20144g.m57926b(C20144g.f68663a, f68536n, null, h.f68566a, 2, null);
                return;
            }
            try {
                if (node == C20167k.d.appConfig) {
                    m57792c(data);
                }
            } catch (Throwable th4) {
                C20144g.f68663a.m57944b(f68536n, th4, i.f68567a);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        this.f68549O.m58170a(f68534l, (C20167k.e) null);
        f68525N = null;
    }

    /* renamed from: b */
    private final void m57785b(JSONObject jSONObject) {
        synchronized (f68535m) {
            try {
                try {
                    int iOptInt = jSONObject.optInt(f68528f, 0);
                    int iOptInt2 = jSONObject.optInt(f68546x, Integer.MAX_VALUE);
                    int iOptInt3 = jSONObject.optInt(f68547y, 0);
                    SharedPreferences.Editor editorEdit = this.f68550P.mo58978e().edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
                    if (iOptInt >= 0) {
                        editorEdit.putInt(C20125c.f68581r, iOptInt);
                    }
                    if (iOptInt2 >= 0) {
                        editorEdit.putInt(C20125c.f68582s, iOptInt2);
                    }
                    if (iOptInt3 >= 0) {
                        editorEdit.putInt(C20125c.f68583t, iOptInt3);
                    }
                    editorEdit.apply();
                    if (iOptInt < 0) {
                        m57779a(f68528f, String.valueOf(iOptInt));
                    }
                    if (iOptInt2 < 0) {
                        m57779a(f68546x, String.valueOf(iOptInt2));
                    }
                    if (iOptInt3 < 0) {
                        m57779a(f68547y, String.valueOf(iOptInt3));
                    }
                } catch (Exception e14) {
                    C20144g.f68663a.m57944b(f68536n, e14, e.f68563a);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: c */
    public final void m57792c(@NotNull JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject(f68544v);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("event");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        } else {
            Intrinsics.m123812g(jSONObjectOptJSONObject2);
        }
        m57781a(jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(f68545w);
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject3 = new JSONObject();
        } else {
            Intrinsics.m123812g(jSONObjectOptJSONObject3);
        }
        m57785b(jSONObjectOptJSONObject3);
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(f68521J);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        } else {
            Intrinsics.m123812g(jSONArrayOptJSONArray);
        }
        m57780a(jSONArrayOptJSONArray);
    }

    /* renamed from: b */
    private final Map<String, C20117b> m57783b(JSONArray jSONArray) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONArray.length() != 0) {
            int length = jSONArray.length();
            for (int i14 = 0; i14 < length; i14++) {
                try {
                    Object obj = jSONArray.get(i14);
                    Intrinsics.m123813h(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject = (JSONObject) obj;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(f68522K);
                    if (jSONArrayOptJSONArray != null) {
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i15 = 0; i15 < length2; i15++) {
                            Object obj2 = jSONArrayOptJSONArray.get(i15);
                            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (Intrinsics.m123810e(str, "EVENTS")) {
                                C20117b.a aVar = C20117b.f68569d;
                                String stringOrNull = PushExtensionsKt.getStringOrNull(jSONObject, "path");
                                Integer intOrNull = PushExtensionsKt.getIntOrNull(jSONObject, f68533k);
                                linkedHashMap.put(str, aVar.m57825a(str, stringOrNull, Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 1000)));
                            } else {
                                C20144g.m57936e(C20144g.f68663a, f68536n, null, new f(str), 2, null);
                            }
                        }
                    }
                } catch (Exception e14) {
                    C20144g.f68663a.m57947e(f68536n, e14, g.f68565a);
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    public final C20117b m57789a(C20335h c20335h, String str) {
        C20117b c20117b;
        if (c20335h == null || str == null || str.length() == 0) {
            return null;
        }
        synchronized (f68535m) {
            try {
                Map<String, C20117b> map = this.f68552R;
                if (map == null || (c20117b = map.get(str)) == null) {
                    Map<String, C20117b> mapM57783b = m57783b(new JSONArray(c20335h.mo58978e().getString(f68521J, new JSONArray().toString())));
                    this.f68552R = mapM57783b;
                    c20117b = mapM57783b.get(str);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c20117b;
    }

    /* renamed from: b */
    public static final void m57784b(C20116a c20116a) {
        f68526d.m57802a(c20116a);
    }

    /* renamed from: a */
    public final String m57790a(@NotNull String eventName) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        synchronized (f68535m) {
            try {
                Map<String, String> map = this.f68559Y;
                if (map != null) {
                    String lowerCase = eventName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    str = map.get(lowerCase);
                    if (str == null) {
                        Map<String, String> mapM57788f = m57788f();
                        this.f68559Y = mapM57788f;
                        String lowerCase2 = eventName.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        str = mapM57788f.get(lowerCase2);
                    }
                } else {
                    Map<String, String> mapM57788f2 = m57788f();
                    this.f68559Y = mapM57788f2;
                    String lowerCase22 = eventName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase22, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    str = mapM57788f2.get(lowerCase22);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return str;
    }

    /* renamed from: a */
    private final void m57780a(JSONArray jSONArray) {
        synchronized (f68535m) {
            try {
                this.f68552R = m57783b(jSONArray);
                this.f68550P.mo58978e().edit().putString(f68521J, jSONArray.toString()).apply();
            } catch (Exception e14) {
                C20144g.f68663a.m57944b(f68536n, e14, c.f68561a);
            }
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: b */
    public final boolean m57791b(@NotNull String eventName) {
        String lowerCase;
        String str;
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        synchronized (f68535m) {
            try {
                Map<String, String> mapM57788f = this.f68559Y;
                if (mapM57788f != null) {
                    lowerCase = eventName.toLowerCase(Locale.ROOT);
                    str = "this as java.lang.String).toLowerCase(Locale.ROOT)";
                } else {
                    mapM57788f = m57788f();
                    this.f68559Y = mapM57788f;
                    lowerCase = eventName.toLowerCase(Locale.ROOT);
                    str = "this as java.lang.String).toLowerCase(Locale.ROOT)";
                }
                Intrinsics.checkNotNullExpressionValue(lowerCase, str);
                zContainsKey = mapM57788f.containsKey(lowerCase);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zContainsKey;
    }

    /* renamed from: a */
    private final void m57781a(JSONObject jSONObject) {
        synchronized (f68535m) {
            try {
                try {
                    SharedPreferences.Editor editorEdit = this.f68550P.mo58978e().edit();
                    Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
                    boolean zOptBoolean = jSONObject.optBoolean(f68515D, true);
                    Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
                    editorEdit.putBoolean(f68515D, zOptBoolean);
                    this.f68553S = boolValueOf;
                    boolean zOptBoolean2 = jSONObject.optBoolean(f68516E, false);
                    Boolean boolValueOf2 = Boolean.valueOf(zOptBoolean2);
                    editorEdit.putBoolean(f68516E, zOptBoolean2);
                    this.f68554T = boolValueOf2;
                    boolean zOptBoolean3 = jSONObject.optBoolean(f68517F, false);
                    Boolean boolValueOf3 = Boolean.valueOf(zOptBoolean3);
                    editorEdit.putBoolean(f68517F, zOptBoolean3);
                    this.f68555U = boolValueOf3;
                    boolean zOptBoolean4 = jSONObject.optBoolean(f68518G, false);
                    Boolean boolValueOf4 = Boolean.valueOf(zOptBoolean4);
                    editorEdit.putBoolean(f68518G, zOptBoolean4);
                    this.f68556V = boolValueOf4;
                    boolean zOptBoolean5 = jSONObject.optBoolean(f68519H, false);
                    Boolean boolValueOf5 = Boolean.valueOf(zOptBoolean5);
                    editorEdit.putBoolean(f68519H, zOptBoolean5);
                    this.f68558X = boolValueOf5;
                    boolean zOptBoolean6 = jSONObject.optBoolean(f68520I, false);
                    Boolean boolValueOf6 = Boolean.valueOf(zOptBoolean6);
                    editorEdit.putBoolean(f68520I, zOptBoolean6);
                    this.f68557W = boolValueOf6;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(f68514C);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    } else {
                        Intrinsics.m123812g(jSONArrayOptJSONArray);
                    }
                    this.f68559Y = PushExtensionsKt.toMap(jSONArrayOptJSONArray);
                    editorEdit.putString(f68514C, jSONArrayOptJSONArray.toString());
                    editorEdit.apply();
                } catch (Exception e14) {
                    C20144g.f68663a.m57944b(f68536n, e14, d.f68562a);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public void mo57578a(@NotNull InitializationStatus.C20051a statusBuilder) {
        Intrinsics.checkNotNullParameter(statusBuilder, "statusBuilder");
        this.f68549O.m58170a(f68534l, this);
    }

    /* renamed from: a */
    private final void m57779a(String str, String str2) throws JSONException {
        try {
            if (m57795h()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(f68548z, str);
                jSONObject.put(f68512A, str2);
                this.f68551Q.mo57667a(jSONObject);
            }
        } catch (Exception e14) {
            C20144g.f68663a.m57944b(f68536n, e14, new j(str));
        }
    }
}
