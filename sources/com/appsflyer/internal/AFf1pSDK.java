package com.appsflyer.internal;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes12.dex */
public final class AFf1pSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFAdRevenueData = 0;
    private static int getCurrencyIso4217Code = 1;
    private static int[] getMediationNetwork;

    static {
        getMediationNetwork();
        ViewConfiguration.getLongPressTimeout();
        int i14 = getCurrencyIso4217Code + 3;
        AFAdRevenueData = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 75 / 0;
        }
    }

    private static String AFAdRevenueData(String str, String str2, String str3, String str4, String str5) throws NoSuchAlgorithmException, InvalidKeyException {
        String revenue;
        int i14 = AFAdRevenueData + 85;
        getCurrencyIso4217Code = i14 % 128;
        if (i14 % 2 == 0) {
            String[] strArr = new String[2];
            strArr[0] = str2;
            strArr[1] = str3;
            strArr[5] = str4;
            strArr[5] = str5;
            strArr[4] = "";
            revenue = AFj1cSDK.getRevenue(TextUtils.join("\u2063", strArr), str);
            if (revenue.length() < 63) {
                return revenue;
            }
        } else {
            revenue = AFj1cSDK.getRevenue(TextUtils.join("\u2063", new String[]{str2, str3, str4, str5, ""}), str);
            if (revenue.length() < 12) {
                return revenue;
            }
        }
        String strSubstring = revenue.substring(0, 12);
        int i15 = AFAdRevenueData + 47;
        getCurrencyIso4217Code = i15 % 128;
        if (i15 % 2 != 0) {
            return strSubstring;
        }
        throw null;
    }

    /* renamed from: a */
    private static void m35059a(int[] iArr, int i14, Object[] objArr) {
        AFk1kSDK aFk1kSDK = new AFk1kSDK();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = getMediationNetwork;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            $10 = ($11 + 59) % 128;
            int i15 = 0;
            while (i15 < length) {
                int i16 = $10 + 39;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    iArr3[i15] = (int) (iArr2[i15] * 3670241895213185600L);
                    i15 %= 1;
                } else {
                    iArr3[i15] = (int) (iArr2[i15] ^ 3670241895213185600L);
                    i15++;
                }
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = getMediationNetwork;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            for (int i17 = 0; i17 < length3; i17++) {
                $11 = ($10 + 79) % 128;
                iArr6[i17] = (int) (iArr5[i17] ^ 3670241895213185600L);
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        aFk1kSDK.getCurrencyIso4217Code = 0;
        while (true) {
            int i18 = aFk1kSDK.getCurrencyIso4217Code;
            if (i18 >= iArr.length) {
                objArr[0] = new String(cArr2, 0, i14);
                return;
            }
            $11 = ($10 + 51) % 128;
            int i19 = iArr[i18];
            char c14 = (char) (i19 >> 16);
            cArr[0] = c14;
            char c15 = (char) i19;
            cArr[1] = c15;
            char c16 = (char) (iArr[i18 + 1] >> 16);
            cArr[2] = c16;
            char c17 = (char) iArr[i18 + 1];
            cArr[3] = c17;
            aFk1kSDK.AFAdRevenueData = (c14 << 16) + c15;
            aFk1kSDK.getMonetizationNetwork = (c16 << 16) + c17;
            AFk1kSDK.getMediationNetwork(iArr4);
            for (int i24 = 0; i24 < 16; i24++) {
                $10 = ($11 + 9) % 128;
                int i25 = aFk1kSDK.AFAdRevenueData ^ iArr4[i24];
                aFk1kSDK.AFAdRevenueData = i25;
                int iAFAdRevenueData = AFk1kSDK.AFAdRevenueData(i25) ^ aFk1kSDK.getMonetizationNetwork;
                int i26 = aFk1kSDK.AFAdRevenueData;
                aFk1kSDK.AFAdRevenueData = iAFAdRevenueData;
                aFk1kSDK.getMonetizationNetwork = i26;
            }
            int i27 = aFk1kSDK.AFAdRevenueData;
            int i28 = aFk1kSDK.getMonetizationNetwork;
            aFk1kSDK.AFAdRevenueData = i28;
            aFk1kSDK.getMonetizationNetwork = i27;
            int i29 = i27 ^ iArr4[16];
            aFk1kSDK.getMonetizationNetwork = i29;
            int i34 = i28 ^ iArr4[17];
            aFk1kSDK.AFAdRevenueData = i34;
            cArr[0] = (char) (i34 >>> 16);
            cArr[1] = (char) i34;
            cArr[2] = (char) (i29 >>> 16);
            cArr[3] = (char) i29;
            AFk1kSDK.getMediationNetwork(iArr4);
            int i35 = aFk1kSDK.getCurrencyIso4217Code;
            cArr2[i35 * 2] = cArr[0];
            cArr2[(i35 * 2) + 1] = cArr[1];
            cArr2[(i35 * 2) + 2] = cArr[2];
            cArr2[(i35 * 2) + 3] = cArr[3];
            aFk1kSDK.getCurrencyIso4217Code = i35 + 2;
        }
    }

    @NonNull
    private static AFi1uSDK getMediationNetwork(@NonNull AFi1wSDK aFi1wSDK, String str, @NonNull String str2, @NonNull String str3) {
        String string;
        if (str == null) {
            return new AFi1uSDK(aFi1wSDK.AFAdRevenueData == AFh1aSDK.DEFAULT, AFi1ySDK.NA);
        }
        Object[] objArr = new Object[1];
        m35059a(new int[]{-643013363, -1773125790, -901337036, 656549561, -1731661770, 1258424067, -1532942264, 934407696, -1450123275, -1059473533, 82834636, 73705576, -1221507016, 1763733418, -1711569501, 1840946075, -1493249449, -1523654642, 594617170, -836811800, 1195240337, 1166309858, 1004762227, 96245697, 395058159, 64877192, 56299164, -104828535, -4786395, 2101942765, -285338731, 1554123850}, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 64, objArr);
        String strIntern = ((String) objArr[0]).intern();
        if (aFi1wSDK.AFAdRevenueData == AFh1aSDK.CUSTOM) {
            string = new StringBuilder(str2).reverse().toString();
        } else {
            string = "";
            str3 = strIntern;
        }
        boolean zEquals = AFAdRevenueData(new StringBuilder(str3).reverse().toString(), aFi1wSDK.getCurrencyIso4217Code, "android", "v1", string).equals(str);
        return new AFi1uSDK(zEquals, zEquals ? AFi1ySDK.SUCCESS : AFi1ySDK.FAILURE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.appsflyer.internal.AFi1uSDK getRevenue(@androidx.annotation.NonNull com.appsflyer.internal.AFi1wSDK r4, java.lang.String r5, @androidx.annotation.NonNull java.lang.String r6, @androidx.annotation.NonNull java.lang.String r7) {
        /*
            r3 = this;
            r3 = 0
            if (r4 == 0) goto L33
            int r0 = com.appsflyer.internal.AFf1pSDK.AFAdRevenueData
            int r1 = r0 + 29
            int r2 = r1 % 128
            com.appsflyer.internal.AFf1pSDK.getCurrencyIso4217Code = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L15
            r1 = 9
            int r1 = r1 / r3
            if (r6 == 0) goto L33
            goto L17
        L15:
            if (r6 == 0) goto L33
        L17:
            if (r7 == 0) goto L33
            int r0 = r0 + 67
            int r0 = r0 % 128
            com.appsflyer.internal.AFf1pSDK.getCurrencyIso4217Code = r0
            com.appsflyer.internal.AFi1uSDK r4 = getMediationNetwork(r4, r5, r6, r7)
            int r5 = com.appsflyer.internal.AFf1pSDK.getCurrencyIso4217Code
            int r5 = r5 + 51
            int r6 = r5 % 128
            com.appsflyer.internal.AFf1pSDK.AFAdRevenueData = r6
            int r5 = r5 % 2
            if (r5 == 0) goto L32
            r5 = 27
            int r5 = r5 / r3
        L32:
            return r4
        L33:
            int r4 = com.appsflyer.internal.AFf1pSDK.AFAdRevenueData
            int r4 = r4 + 21
            int r4 = r4 % 128
            com.appsflyer.internal.AFf1pSDK.getCurrencyIso4217Code = r4
            com.appsflyer.internal.AFi1uSDK r4 = new com.appsflyer.internal.AFi1uSDK
            com.appsflyer.internal.AFi1ySDK r5 = com.appsflyer.internal.AFi1ySDK.INTERNAL_ERROR
            r4.<init>(r3, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1pSDK.getRevenue(com.appsflyer.internal.AFi1wSDK, java.lang.String, java.lang.String, java.lang.String):com.appsflyer.internal.AFi1uSDK");
    }

    public static void getMediationNetwork() {
        getMediationNetwork = new int[]{-1667361725, -1699441632, 432593808, 251732126, -1427520749, -699397331, 585070146, 1483439762, 1609066215, 453290560, -192666392, -1278453714, -213940739, 2102241028, -1309214613, 1294459639, 1092066826, -1216170440};
    }
}
