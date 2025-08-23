package com.salesforce.marketingcloud.analytics.piwama;

import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.analytics.PiCart;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.f */
/* loaded from: classes11.dex */
public final class C20097f implements InterfaceC20094c {

    /* renamed from: a */
    @NotNull
    private final PiCart f68327a;

    /* renamed from: b */
    @NotNull
    private final Date f68328b;

    public C20097f(@NotNull PiCart piCart, @NotNull Date timestamp) {
        Intrinsics.checkNotNullParameter(piCart, "piCart");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.f68327a = piCart;
        this.f68328b = timestamp;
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
        return C20075b.f68250r;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: c */
    public JSONObject mo57676c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        m57680a(jSONObject);
        if (this.f68327a.cartItems().isEmpty()) {
            jSONObject.put("clear_cart", true);
            return jSONObject;
        }
        jSONObject.put("cart", this.f68327a.m280124toJson());
        return jSONObject;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: d */
    public String mo57677d() {
        return "track_cart";
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: e */
    public Date mo57678e() {
        return this.f68328b;
    }
}
