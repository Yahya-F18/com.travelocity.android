package com.salesforce.marketingcloud.analytics.piwama;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.e */
/* loaded from: classes11.dex */
public final class C20096e implements InterfaceC20094c {

    /* renamed from: a */
    @NotNull
    private final Date f68324a;

    /* renamed from: b */
    private final boolean f68325b;

    /* renamed from: c */
    @NotNull
    private final List<String> f68326c;

    public C20096e(@NotNull Date timestamp, boolean z14, @NotNull List<String> objectIds) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(objectIds, "objectIds");
        this.f68324a = timestamp;
        this.f68325b = z14;
        this.f68326c = objectIds;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: a */
    public String mo57674a() {
        return "app_open";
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
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("open_from_push", this.f68325b);
        if (!this.f68326c.isEmpty()) {
            jSONObject2.put("message_ids", new JSONArray((Collection) this.f68326c));
        }
        Unit unit = Unit.f159932a;
        jSONObject.put("details", jSONObject2);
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
        return this.f68324a;
    }
}
