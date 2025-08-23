package com.salesforce.marketingcloud.analytics;

import com.salesforce.marketingcloud.messages.push.PushMessageManager;
import com.salesforce.marketingcloud.registration.C20264f;
import com.salesforce.marketingcloud.sfmcsdk.components.identity.Identity;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.e */
/* loaded from: classes11.dex */
public final class C20078e {

    /* renamed from: a */
    @NotNull
    private final C20264f f68268a;

    /* renamed from: b */
    private final PushMessageManager f68269b;

    /* renamed from: c */
    private final boolean f68270c;

    /* renamed from: d */
    private final Identity f68271d;

    public C20078e(@NotNull C20264f registrationMeta, PushMessageManager pushMessageManager, boolean z14, Identity identity) {
        Intrinsics.checkNotNullParameter(registrationMeta, "registrationMeta");
        this.f68268a = registrationMeta;
        this.f68269b = pushMessageManager;
        this.f68270c = z14;
        this.f68271d = identity;
    }

    /* renamed from: a */
    private final C20264f m57628a() {
        return this.f68268a;
    }

    /* renamed from: b */
    private final PushMessageManager m57629b() {
        return this.f68269b;
    }

    /* renamed from: c */
    private final boolean m57630c() {
        return this.f68270c;
    }

    /* renamed from: d */
    private final Identity m57631d() {
        return this.f68271d;
    }

    @NotNull
    /* renamed from: e */
    public final JSONObject m57633e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceID", this.f68268a.m58696f());
        jSONObject.put("etAppId", this.f68268a.m58694d());
        jSONObject.put(C20314k.a.f69541m, this.f68268a.m58697g());
        jSONObject.put(C20314k.a.f69530b, this.f68268a.m58698h());
        jSONObject.put("platform_Version", this.f68268a.m58699i());
        jSONObject.put("sdk_Version", this.f68268a.m58700j());
        jSONObject.put("app_Version", this.f68268a.m58695e());
        jSONObject.put(C20314k.a.f69542n, Locale.getDefault().toString());
        jSONObject.put("timeZone", C20354j.m59079b());
        jSONObject.put("location_Enabled", this.f68270c);
        PushMessageManager pushMessageManager = this.f68269b;
        if (pushMessageManager != null) {
            jSONObject.put("backgroundRefreshEnabled", pushMessageManager.isPushEnabled());
            jSONObject.put("push_Enabled", pushMessageManager.isPushEnabled());
        }
        Identity identity = this.f68271d;
        if (identity != null) {
            jSONObject.put("identity", identity.toJson());
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20078e)) {
            return false;
        }
        C20078e c20078e = (C20078e) obj;
        return Intrinsics.m123810e(this.f68268a, c20078e.f68268a) && Intrinsics.m123810e(this.f68269b, c20078e.f68269b) && this.f68270c == c20078e.f68270c && Intrinsics.m123810e(this.f68271d, c20078e.f68271d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.f68268a.hashCode() * 31;
        PushMessageManager pushMessageManager = this.f68269b;
        int iHashCode2 = (iHashCode + (pushMessageManager == null ? 0 : pushMessageManager.hashCode())) * 31;
        boolean z14 = this.f68270c;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        int i15 = (iHashCode2 + i14) * 31;
        Identity identity = this.f68271d;
        return i15 + (identity != null ? identity.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EventMetaData(registrationMeta=" + this.f68268a + ", pushMessageManager=" + this.f68269b + ", locationEnabled=" + this.f68270c + ", identity=" + this.f68271d + ")";
    }

    @NotNull
    /* renamed from: a */
    public final C20078e m57632a(@NotNull C20264f registrationMeta, PushMessageManager pushMessageManager, boolean z14, Identity identity) {
        Intrinsics.checkNotNullParameter(registrationMeta, "registrationMeta");
        return new C20078e(registrationMeta, pushMessageManager, z14, identity);
    }

    /* renamed from: a */
    public static /* synthetic */ C20078e m57627a(C20078e c20078e, C20264f c20264f, PushMessageManager pushMessageManager, boolean z14, Identity identity, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c20264f = c20078e.f68268a;
        }
        if ((i14 & 2) != 0) {
            pushMessageManager = c20078e.f68269b;
        }
        if ((i14 & 4) != 0) {
            z14 = c20078e.f68270c;
        }
        if ((i14 & 8) != 0) {
            identity = c20078e.f68271d;
        }
        return c20078e.m57632a(c20264f, pushMessageManager, z14, identity);
    }
}
