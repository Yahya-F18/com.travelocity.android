package io.branch.referral;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;

/* compiled from: Defines.java */
/* renamed from: io.branch.referral.w */
/* loaded from: classes11.dex */
public enum EnumC35160w {
    Tags(C20314k.a.f69535g),
    Alias("alias"),
    Type("type"),
    Duration(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY),
    Channel(AppsFlyerProperties.CHANNEL),
    Feature("feature"),
    Stage("stage"),
    Campaign("campaign"),
    Data("data"),
    URL("url");


    /* renamed from: d */
    public final String f134146d;

    EnumC35160w(String str) {
        this.f134146d = str;
    }

    /* renamed from: b */
    public String m105253b() {
        return this.f134146d;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f134146d;
    }
}
