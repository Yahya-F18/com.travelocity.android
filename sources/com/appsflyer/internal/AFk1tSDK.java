package com.appsflyer.internal;

import com.expedia.bookings.data.SuggestionResultType;

/* loaded from: classes12.dex */
public final class AFk1tSDK {
    public static void AFAdRevenueData(int i14, int i15, boolean z14, int i16, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z14) {
            getCurrencyIso4217Code(iArr);
        }
        int i17 = 0;
        while (i17 < i16) {
            int i18 = i14 ^ iArr[i17];
            int mediationNetwork = i15 ^ getMediationNetwork(i18, iArr2);
            i17++;
            i15 = i18;
            i14 = mediationNetwork;
        }
        int i19 = i14 ^ iArr[iArr.length - 2];
        int i24 = i15 ^ iArr[iArr.length - 1];
        if (!z14) {
            getCurrencyIso4217Code(iArr);
        }
        iArr3[0] = i24;
        iArr3[1] = i19;
    }

    private static void getCurrencyIso4217Code(int[] iArr) {
        for (int i14 = 0; i14 < iArr.length / 2; i14++) {
            int i15 = iArr[i14];
            iArr[i14] = iArr[(iArr.length - i14) - 1];
            iArr[(iArr.length - i14) - 1] = i15;
        }
    }

    private static int getMediationNetwork(int i14, int[][] iArr) {
        return ((iArr[0][i14 >>> 24] + iArr[1][(i14 >>> 16) & SuggestionResultType.REGION]) ^ iArr[2][(i14 >>> 8) & SuggestionResultType.REGION]) + iArr[3][i14 & SuggestionResultType.REGION];
    }
}
