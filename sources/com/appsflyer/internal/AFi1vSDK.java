package com.appsflyer.internal;

import androidx.annotation.NonNull;

/* loaded from: classes12.dex */
public final class AFi1vSDK {

    @NonNull
    public final String AFAdRevenueData;
    public final Throwable component1;
    public final String component3;
    public final AFi1ySDK component4;
    public final String getCurrencyIso4217Code;
    public final long getMediationNetwork;
    public final int getMonetizationNetwork;
    public final long getRevenue;

    public AFi1vSDK(String str, @NonNull String str2, long j14, long j15, int i14, AFi1ySDK aFi1ySDK, String str3, Throwable th4) {
        this.getCurrencyIso4217Code = str;
        this.AFAdRevenueData = str2;
        this.getRevenue = j14;
        this.getMediationNetwork = j15;
        this.getMonetizationNetwork = i14;
        this.component4 = aFi1ySDK;
        this.component3 = str3;
        this.component1 = th4;
    }
}
