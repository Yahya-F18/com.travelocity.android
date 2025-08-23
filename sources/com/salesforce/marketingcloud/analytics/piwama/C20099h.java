package com.salesforce.marketingcloud.analytics.piwama;

import android.text.TextUtils;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.internal.C20164m;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.h */
/* loaded from: classes11.dex */
public final class C20099h implements InterfaceC20094c {

    /* renamed from: a */
    @NotNull
    private final Date f68331a;

    /* renamed from: b */
    @NotNull
    private final String f68332b;

    /* renamed from: c */
    private final String f68333c;

    /* renamed from: d */
    private final String f68334d;

    /* renamed from: e */
    private final String f68335e;

    public C20099h(@NotNull String url, String str, String str2, String str3, @NotNull Date timestamp) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.f68331a = timestamp;
        this.f68332b = m57679a(url, "url", true);
        this.f68333c = str != null ? m57679a(str, "title", false) : null;
        this.f68334d = str2 != null ? m57679a(str2, "item", false) : null;
        this.f68335e = str3 != null ? m57679a(str3, ClickstreamConstants.SEARCH_CATEGORY, false) : null;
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
        return C20075b.f68251s;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: c */
    public JSONObject mo57676c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_endpoint", mo57677d());
        jSONObject.put("timestamp", C20164m.m58126a(mo57678e()));
        jSONObject.put("url", this.f68332b);
        if (!TextUtils.isEmpty(this.f68333c)) {
            jSONObject.put("title", this.f68333c);
        }
        if (!TextUtils.isEmpty(this.f68334d)) {
            jSONObject.put("item", this.f68334d);
        }
        if (!TextUtils.isEmpty(this.f68335e)) {
            jSONObject.put(ClickstreamConstants.SEARCH_CATEGORY, this.f68335e);
        }
        return jSONObject;
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: d */
    public String mo57677d() {
        return "track_view";
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.InterfaceC20094c
    @NotNull
    /* renamed from: e */
    public Date mo57678e() {
        return this.f68331a;
    }

    /* renamed from: f */
    public final String m57681f() {
        return this.f68334d;
    }

    /* renamed from: g */
    public final String m57682g() {
        return this.f68335e;
    }

    /* renamed from: h */
    public final String m57683h() {
        return this.f68333c;
    }

    @NotNull
    /* renamed from: i */
    public final String m57684i() {
        return this.f68332b;
    }
}
