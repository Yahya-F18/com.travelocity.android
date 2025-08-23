package com.salesforce.marketingcloud.analytics.piwama;

import com.expedia.communications.activity.ConversationActivityKt;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.analytics.PiOrder;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.g */
/* loaded from: classes11.dex */
public final class C20098g implements InterfaceC20094c {

    /* renamed from: a */
    @NotNull
    private final PiOrder f68329a;

    /* renamed from: b */
    @NotNull
    private final Date f68330b;

    public C20098g(@NotNull PiOrder piOrder, @NotNull Date timestamp) {
        Intrinsics.checkNotNullParameter(piOrder, "piOrder");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.f68329a = piOrder;
        this.f68330b = timestamp;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: a */
    public String mo57674a() {
        return "";
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    /* renamed from: b */
    public int mo57675b() {
        return C20075b.f68249q;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: c */
    public JSONObject mo57676c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m57680a(jSONObject);
        PiOrder piOrder = this.f68329a;
        jSONObject.put("shipping", piOrder.shipping());
        jSONObject.put(ConversationActivityKt.ORDER_NUMBER_ARG, piOrder.orderNumber());
        jSONObject.put("discount", piOrder.discount());
        jSONObject.put("cart", piOrder.cart().m280124toJson());
        return jSONObject;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: d */
    public String mo57677d() {
        return "track_conversion";
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: e */
    public Date mo57678e() {
        return this.f68330b;
    }
}
