package com.salesforce.marketingcloud.events;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.events.g */
/* loaded from: classes11.dex */
public final class C20129g {

    /* renamed from: a */
    private final int f68620a;

    /* renamed from: b */
    @NotNull
    private final String f68621b;

    /* renamed from: c */
    @NotNull
    private final a f68622c;

    /* renamed from: d */
    @NotNull
    private final b f68623d;

    /* renamed from: e */
    @NotNull
    private final String f68624e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.salesforce.marketingcloud.events.g$a */
    public static final class a {

        /* renamed from: a */
        public static final a f68625a = new a("EQ", 0);

        /* renamed from: b */
        public static final a f68626b = new a("NEQ", 1);

        /* renamed from: c */
        public static final a f68627c = new a("LT", 2);

        /* renamed from: d */
        public static final a f68628d = new a("GT", 3);

        /* renamed from: e */
        public static final a f68629e = new a("LTEQ", 4);

        /* renamed from: f */
        public static final a f68630f = new a("GTEQ", 5);

        /* renamed from: g */
        public static final a f68631g = new a("REGEX", 6);

        /* renamed from: h */
        private static final /* synthetic */ a[] f68632h;

        /* renamed from: i */
        private static final /* synthetic */ EnumEntries f68633i;

        static {
            a[] aVarArrM57887a = m57887a();
            f68632h = aVarArrM57887a;
            f68633i = EnumEntriesKt.m123683a(aVarArrM57887a);
        }

        private a(String str, int i14) {
        }

        /* renamed from: a */
        private static final /* synthetic */ a[] m57887a() {
            return new a[]{f68625a, f68626b, f68627c, f68628d, f68629e, f68630f, f68631g};
        }

        @NotNull
        /* renamed from: b */
        public static EnumEntries<a> m57888b() {
            return f68633i;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f68632h.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.salesforce.marketingcloud.events.g$b */
    public static final class b {

        /* renamed from: a */
        public static final b f68634a = new b("INT", 0);

        /* renamed from: b */
        public static final b f68635b = new b("DOUBLE", 1);

        /* renamed from: c */
        public static final b f68636c = new b("BOOL", 2);

        /* renamed from: d */
        public static final b f68637d = new b("STRING", 3);

        /* renamed from: e */
        private static final /* synthetic */ b[] f68638e;

        /* renamed from: f */
        private static final /* synthetic */ EnumEntries f68639f;

        static {
            b[] bVarArrM57889a = m57889a();
            f68638e = bVarArrM57889a;
            f68639f = EnumEntriesKt.m123683a(bVarArrM57889a);
        }

        private b(String str, int i14) {
        }

        /* renamed from: a */
        private static final /* synthetic */ b[] m57889a() {
            return new b[]{f68634a, f68635b, f68636c, f68637d};
        }

        @NotNull
        /* renamed from: b */
        public static EnumEntries<b> m57890b() {
            return f68639f;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f68638e.clone();
        }
    }

    public C20129g(int i14, @NotNull String key, @NotNull a operator, @NotNull b valueType, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f68620a = i14;
        this.f68621b = key;
        this.f68622c = operator;
        this.f68623d = valueType;
        this.f68624e = value;
    }

    /* renamed from: a */
    public final int m57875a() {
        return this.f68620a;
    }

    @NotNull
    /* renamed from: b */
    public final String m57877b() {
        return this.f68621b;
    }

    @NotNull
    /* renamed from: c */
    public final a m57878c() {
        return this.f68622c;
    }

    @NotNull
    /* renamed from: d */
    public final b m57879d() {
        return this.f68623d;
    }

    @NotNull
    /* renamed from: e */
    public final String m57880e() {
        return this.f68624e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20129g)) {
            return false;
        }
        C20129g c20129g = (C20129g) obj;
        return this.f68620a == c20129g.f68620a && Intrinsics.m123810e(this.f68621b, c20129g.f68621b) && this.f68622c == c20129g.f68622c && this.f68623d == c20129g.f68623d && Intrinsics.m123810e(this.f68624e, c20129g.f68624e);
    }

    /* renamed from: f */
    public final int m57881f() {
        return this.f68620a;
    }

    @NotNull
    /* renamed from: g */
    public final String m57882g() {
        return this.f68621b;
    }

    @NotNull
    /* renamed from: h */
    public final a m57883h() {
        return this.f68622c;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f68620a) * 31) + this.f68621b.hashCode()) * 31) + this.f68622c.hashCode()) * 31) + this.f68623d.hashCode()) * 31) + this.f68624e.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final String m57884i() {
        return this.f68624e;
    }

    @NotNull
    /* renamed from: j */
    public final b m57885j() {
        return this.f68623d;
    }

    @NotNull
    /* renamed from: k */
    public final JSONObject m57886k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, this.f68620a);
        jSONObject.put(Element.JSON_PROPERTY_KEY, this.f68621b);
        jSONObject.put("operator", this.f68622c.name());
        jSONObject.put("valueType", this.f68623d.name());
        jSONObject.put("value", this.f68624e);
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "Rule(index=" + this.f68620a + ", key=" + this.f68621b + ", operator=" + this.f68622c + ", valueType=" + this.f68623d + ", value=" + this.f68624e + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20129g(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        int iOptInt = json.optInt(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, 0);
        String string = json.getString(Element.JSON_PROPERTY_KEY);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = json.getString("operator");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        a aVarValueOf = a.valueOf(string2);
        String string3 = json.getString("valueType");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        b bVarValueOf = b.valueOf(string3);
        String string4 = json.getString("value");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this(iOptInt, string, aVarValueOf, bVarValueOf, string4);
    }

    @NotNull
    /* renamed from: a */
    public final C20129g m57876a(int i14, @NotNull String key, @NotNull a operator, @NotNull b valueType, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(value, "value");
        return new C20129g(i14, key, operator, valueType, value);
    }

    /* renamed from: a */
    public static /* synthetic */ C20129g m57874a(C20129g c20129g, int i14, String str, a aVar, b bVar, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = c20129g.f68620a;
        }
        if ((i15 & 2) != 0) {
            str = c20129g.f68621b;
        }
        if ((i15 & 4) != 0) {
            aVar = c20129g.f68622c;
        }
        if ((i15 & 8) != 0) {
            bVar = c20129g.f68623d;
        }
        if ((i15 & 16) != 0) {
            str2 = c20129g.f68624e;
        }
        String str3 = str2;
        a aVar2 = aVar;
        return c20129g.m57876a(i14, str, aVar2, bVar, str3);
    }
}
