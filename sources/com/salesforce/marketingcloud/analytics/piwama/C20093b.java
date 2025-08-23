package com.salesforce.marketingcloud.analytics.piwama;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.analytics.piwama.b */
/* loaded from: classes11.dex */
public final class C20093b implements InterfaceC20094c {

    /* renamed from: a */
    @NotNull
    private final Date f68322a;

    public C20093b(@NotNull Date timestamp) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.f68322a = timestamp;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: a */
    public String mo57674a() {
        return "app_close";
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    /* renamed from: b */
    public int mo57675b() {
        return 0;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: c */
    public JSONObject mo57676c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m57680a(jSONObject);
        return jSONObject;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: d */
    public String mo57677d() {
        return "track_event";
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: e */
    public Date mo57678e() {
        return this.f68322a;
    }
}
