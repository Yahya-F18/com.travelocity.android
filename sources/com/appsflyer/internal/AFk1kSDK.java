package com.appsflyer.internal;

import com.expedia.bookings.data.SuggestionResultType;

/* loaded from: classes12.dex */
public final class AFk1kSDK {
    public int AFAdRevenueData;
    public int getCurrencyIso4217Code;
    public int getMonetizationNetwork;

    public static int AFAdRevenueData(int i14) {
        AFk1sSDK aFk1sSDK = AFk1sSDK.getMediationNetwork;
        int i15 = (i14 >>> 24) & SuggestionResultType.REGION;
        int i16 = (i14 >>> 16) & SuggestionResultType.REGION;
        int i17 = (i14 >>> 8) & SuggestionResultType.REGION;
        int i18 = i14 & SuggestionResultType.REGION;
        int[][] iArr = aFk1sSDK.getRevenue;
        return ((iArr[0][i15] + iArr[1][i16]) ^ iArr[2][i17]) + iArr[3][i18];
    }

    public static void getMediationNetwork(int[] iArr) {
        for (int i14 = 0; i14 < iArr.length / 2; i14++) {
            int i15 = iArr[i14];
            iArr[i14] = iArr[(iArr.length - i14) - 1];
            iArr[(iArr.length - i14) - 1] = i15;
        }
    }
}
