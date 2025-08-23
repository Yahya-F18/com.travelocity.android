package com.salesforce.marketingcloud.events;

import com.salesforce.marketingcloud.internal.C20164m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.events.e */
/* loaded from: classes11.dex */
public final class C20127e {

    /* renamed from: a */
    @NotNull
    private final String f68617a;

    /* renamed from: b */
    private final String f68618b;

    /* renamed from: c */
    @NotNull
    private final String f68619c;

    public C20127e(@NotNull String id4, String str, @NotNull String type) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f68617a = id4;
        this.f68618b = str;
        this.f68619c = type;
    }

    @NotNull
    /* renamed from: a */
    public final String m57867a() {
        return this.f68617a;
    }

    /* renamed from: b */
    public final String m57868b() {
        return this.f68618b;
    }

    @NotNull
    /* renamed from: c */
    public final String m57869c() {
        return this.f68619c;
    }

    /* renamed from: d */
    public final String m57870d() {
        return this.f68618b;
    }

    @NotNull
    /* renamed from: e */
    public final String m57871e() {
        return this.f68617a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20127e)) {
            return false;
        }
        C20127e c20127e = (C20127e) obj;
        return Intrinsics.m123810e(this.f68617a, c20127e.f68617a) && Intrinsics.m123810e(this.f68618b, c20127e.f68618b) && Intrinsics.m123810e(this.f68619c, c20127e.f68619c);
    }

    @NotNull
    /* renamed from: f */
    public final String m57872f() {
        return this.f68619c;
    }

    @NotNull
    /* renamed from: g */
    public final JSONObject m57873g() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.f68617a);
        String str = this.f68618b;
        if (str != null) {
            jSONObject.put("activityInstanceId", str);
        }
        jSONObject.put("type", this.f68619c);
        return jSONObject;
    }

    public int hashCode() {
        int iHashCode = this.f68617a.hashCode() * 31;
        String str = this.f68618b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f68619c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Outcome(id=" + this.f68617a + ", activityInstanceId=" + this.f68618b + ", type=" + this.f68619c + ")";
    }

    public /* synthetic */ C20127e(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, str3);
    }

    @NotNull
    /* renamed from: a */
    public final C20127e m57866a(@NotNull String id4, String str, @NotNull String type) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new C20127e(id4, str, type);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20127e(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        String string = json.getString("id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strOptString = json.optString("activityInstanceId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        String string2 = json.getString("type");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this(string, strM58132b, string2);
    }

    /* renamed from: a */
    public static /* synthetic */ C20127e m57865a(C20127e c20127e, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = c20127e.f68617a;
        }
        if ((i14 & 2) != 0) {
            str2 = c20127e.f68618b;
        }
        if ((i14 & 4) != 0) {
            str3 = c20127e.f68619c;
        }
        return c20127e.m57866a(str, str2, str3);
    }
}
