package com.appsflyer.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public interface AFc1aSDK {
    String AFAdRevenueData(@NotNull Throwable th4, @NotNull String str);

    void AFAdRevenueData(int i14, int i15);

    int getCurrencyIso4217Code();

    @NotNull
    List<ExceptionInfo> getMediationNetwork();

    boolean getMonetizationNetwork();

    boolean getRevenue(@NotNull String... strArr);
}
