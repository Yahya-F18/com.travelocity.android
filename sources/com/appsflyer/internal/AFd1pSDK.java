package com.appsflyer.internal;

import android.content.pm.PackageManager;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public interface AFd1pSDK {
    void AFAdRevenueData();

    boolean component4();

    void getCurrencyIso4217Code();

    void getCurrencyIso4217Code(String str, @NotNull String str2);

    void getMediationNetwork();

    void getMediationNetwork(@NotNull String str, @NotNull String... strArr);

    void getMonetizationNetwork(@NotNull String str, @NotNull String str2);

    void getMonetizationNetwork(@NotNull Throwable th4);

    boolean getMonetizationNetwork();

    void getRevenue();

    void getRevenue(@NotNull String str, int i14, @NotNull String str2);

    /* renamed from: o_ */
    void mo35049o_(String str, PackageManager packageManager);
}
