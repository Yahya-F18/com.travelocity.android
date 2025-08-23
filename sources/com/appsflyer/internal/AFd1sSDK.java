package com.appsflyer.internal;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class AFd1sSDK {
    public static boolean getMediationNetwork(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        int monetizationNetwork = AFj1aSDK.getMonetizationNetwork(str);
        int monetizationNetwork2 = AFj1aSDK.getMonetizationNetwork(str2);
        Pair<Integer, Integer> revenue = AFd1rSDK.getRevenue(str2);
        Pair<Integer, Integer> mediationNetwork = AFd1rSDK.getMediationNetwork(str2);
        return (monetizationNetwork2 == -1 || revenue != null) ? mediationNetwork != null ? mediationNetwork.m122970e().intValue() <= monetizationNetwork && monetizationNetwork <= mediationNetwork.m122971f().intValue() : revenue != null && revenue.m122970e().intValue() <= monetizationNetwork && monetizationNetwork <= revenue.m122971f().intValue() : monetizationNetwork2 == monetizationNetwork;
    }
}
