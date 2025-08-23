package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFf1eSDK;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public final class AFf1gSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] component1 = {63633, 62277, 61193, 56317, 55253, 50050, 48743, 43590, 42524, 37626, 36515, 31377};
    private static long component3 = -7623911999770266845L;
    private static int copydefault = 0;
    private static int hashCode = 1;
    private long AFAdRevenueData;
    private volatile String component2;
    private volatile String component4;

    @NonNull
    private final AFf1eSDK getCurrencyIso4217Code;
    Map<String, Object> getMediationNetwork;

    @NonNull
    private final AFc1iSDK getRevenue;
    private boolean getMonetizationNetwork = false;
    private volatile boolean areAllFieldsValid = false;

    public AFf1gSDK(@NonNull AFc1iSDK aFc1iSDK, @NonNull AFf1eSDK aFf1eSDK) {
        this.getRevenue = aFc1iSDK;
        this.getCurrencyIso4217Code = aFf1eSDK;
    }

    /* renamed from: a */
    private static void m35058a(int i14, int i15, char c14, Object[] objArr) {
        int i16;
        AFk1hSDK aFk1hSDK = new AFk1hSDK();
        long[] jArr = new long[i14];
        aFk1hSDK.getMediationNetwork = 0;
        $10 = ($11 + 67) % 128;
        while (true) {
            int i17 = aFk1hSDK.getMediationNetwork;
            if (i17 >= i14) {
                break;
            }
            $11 = ($10 + 103) % 128;
            jArr[i17] = (((char) (component1[i15 + i17] ^ (-750476924154939152L))) ^ (i17 * ((-750476924154939152L) ^ component3))) ^ c14;
            aFk1hSDK.getMediationNetwork = i17 + 1;
        }
        char[] cArr = new char[i14];
        while (true) {
            aFk1hSDK.getMediationNetwork = 0;
            while (true) {
                i16 = aFk1hSDK.getMediationNetwork;
                if (i16 >= i14) {
                    objArr[0] = new String(cArr);
                    return;
                }
                int i18 = $10 + 83;
                $11 = i18 % 128;
                if (i18 % 2 == 0) {
                    break;
                }
                cArr[i16] = (char) jArr[i16];
                aFk1hSDK.getMediationNetwork = i16 + 1;
            }
            cArr[i16] = (char) jArr[i16];
        }
    }

    private boolean component1() {
        copydefault = (hashCode + 71) % 128;
        Map<String, Object> map = this.getMediationNetwork;
        if (map != null && !map.isEmpty()) {
            return true;
        }
        int i14 = hashCode + 117;
        copydefault = i14 % 128;
        if (i14 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private long component2() {
        int i14 = (copydefault + 59) % 128;
        hashCode = i14;
        long j14 = this.AFAdRevenueData;
        int i15 = i14 + 9;
        copydefault = i15 % 128;
        if (i15 % 2 == 0) {
            return j14;
        }
        throw null;
    }

    public static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr, int i14, int i15, int i16) {
        int i17 = ~i15;
        int i18 = ~i16;
        int i19 = (i14 * 46) + (i15 * 46) + (((~(i17 | i18)) | i14) * (-90)) + (((~(i15 | i14)) | (~(i17 | i16))) * (-45)) + (((~(i14 | i18)) | (~((~i14) | i16)) | i17) * 45);
        return i19 != 1 ? i19 != 2 ? getCurrencyIso4217Code(objArr) : getRevenue(objArr) : getMediationNetwork(objArr);
    }

    public final void AFAdRevenueData(String str) {
        copydefault = (hashCode + 105) % 128;
        this.component4 = str;
        copydefault = (hashCode + 85) % 128;
    }

    public final void areAllFieldsValid() {
        getCurrencyIso4217Code(new Object[]{this}, 2120438481, -2120438480, System.identityHashCode(this));
    }

    public final void getMediationNetwork(@NonNull String str) {
        int i14 = hashCode + 109;
        copydefault = i14 % 128;
        if (i14 % 2 == 0) {
            this.component2 = str;
        } else {
            this.component2 = str;
            int i15 = 29 / 0;
        }
    }

    public final Map<String, Object> getMonetizationNetwork(Map<String, Object> map) {
        try {
            try {
                Object[] objArr = {map, this.getRevenue.getMonetizationNetwork};
                Map map2 = AFa1kSDK.f43850i;
                Object declaredConstructor = map2.get(611220697);
                if (declaredConstructor == null) {
                    declaredConstructor = ((Class) AFa1kSDK.getCurrencyIso4217Code((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 122, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 36 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)))).getDeclaredConstructor(Map.class, Context.class);
                    map2.put(611220697, declaredConstructor);
                }
                Map<String, Object> map3 = (Map) ((Constructor) declaredConstructor).newInstance(objArr);
                int i14 = copydefault + 45;
                hashCode = i14 % 128;
                if (i14 % 2 != 0) {
                    return map3;
                }
                throw null;
            } catch (Throwable th4) {
                Throwable cause = th4.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th4;
            }
        } catch (Throwable th5) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", th5);
            return new HashMap();
        }
    }

    public final String getRevenue() {
        int i14 = hashCode + 43;
        copydefault = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
        String str = this.component2;
        copydefault = (hashCode + 69) % 128;
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007d A[Catch: Exception -> 0x005f, InvocationTargetException -> 0x0061, TRY_LEAVE, TryCatch #2 {InvocationTargetException -> 0x0061, Exception -> 0x005f, blocks: (B:12:0x0043, B:23:0x007d, B:19:0x0063), top: B:45:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object getCurrencyIso4217Code(java.lang.Object[] r9) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1gSDK.getCurrencyIso4217Code(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) throws Throwable {
        try {
            new AFb1sSDK((AFh1rSDK) objArr[0]).afInfoLog();
            copydefault = (hashCode + 3) % 128;
            return null;
        } catch (Exception e14) {
            AFLogger.afErrorLogForExcManagerOnly("native: reflection init failed", e14);
            return null;
        }
    }

    public final boolean AFAdRevenueData() {
        int i14 = copydefault + 59;
        hashCode = i14 % 128;
        if (i14 % 2 != 0) {
            return this.areAllFieldsValid;
        }
        throw null;
    }

    public static void getRevenue(Map<String, Object> map, AFc1pSDK aFc1pSDK) throws NumberFormatException {
        int i14 = hashCode + 15;
        copydefault = i14 % 128;
        if (i14 % 2 == 0) {
            int i15 = 0;
            if (AFk1ySDK.getMediationNetwork(aFc1pSDK.getMediationNetwork)) {
                String currencyIso4217Code = aFc1pSDK.getCurrencyIso4217Code("com.appsflyer.security.uuid");
                if (AFk1ySDK.getMediationNetwork(currencyIso4217Code)) {
                    int i16 = copydefault + 121;
                    hashCode = i16 % 128;
                    if (i16 % 2 != 0) {
                        currencyIso4217Code = AFc1pSDK.getRevenue();
                    } else {
                        AFc1pSDK.getRevenue();
                        throw null;
                    }
                }
                aFc1pSDK.getMediationNetwork = currencyIso4217Code.substring(0, 8);
            }
            String str = aFc1pSDK.getMediationNetwork;
            try {
                Object[] objArr = new Object[1];
                m35058a(12 - Color.argb(0, 0, 0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1, (char) TextUtils.indexOf("", "", 0), objArr);
                long j14 = Long.parseLong(String.valueOf(map.get(((String) objArr[0]).intern())));
                char[] charArray = str.toCharArray();
                int i17 = ((int) (j14 % 94)) + 33;
                while (i15 < charArray.length) {
                    int i18 = copydefault + 61;
                    hashCode = i18 % 128;
                    if (i18 % 2 == 0) {
                        charArray[i15] = (char) (charArray[i15] ^ i17);
                        i15 += 117;
                    } else {
                        charArray[i15] = (char) (charArray[i15] ^ i17);
                        i15++;
                    }
                }
                map.put("sbid", new String(charArray));
                int i19 = copydefault + 9;
                hashCode = i19 % 128;
                if (i19 % 2 == 0) {
                    throw null;
                }
                return;
            } catch (Exception e14) {
                AFLogger.INSTANCE.m35064e(AFg1cSDK.GENERAL, "Exception occurred while generating sbid ", e14);
                return;
            }
        }
        AFk1ySDK.getMediationNetwork(aFc1pSDK.getMediationNetwork);
        throw null;
    }

    public final Map<String, Object> AFAdRevenueData(Map<String, Object> map) {
        AFc1gSDK aFc1gSDK = new AFc1gSDK(map, this.getRevenue.getMonetizationNetwork);
        int i14 = copydefault + 19;
        hashCode = i14 % 128;
        if (i14 % 2 != 0) {
            return aFc1gSDK;
        }
        throw null;
    }

    public final String getMediationNetwork() {
        int i14 = copydefault + 39;
        hashCode = i14 % 128;
        if (i14 % 2 != 0) {
            return this.component4;
        }
        throw null;
    }

    public final void getMediationNetwork(boolean z14) {
        hashCode = (copydefault + 51) % 128;
        this.areAllFieldsValid = z14;
        int i14 = hashCode + 59;
        copydefault = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 58 / 0;
        }
    }

    public final void AFAdRevenueData(AFc1pSDK aFc1pSDK) {
        this.AFAdRevenueData = System.currentTimeMillis();
        this.getMonetizationNetwork = this.getCurrencyIso4217Code.getMediationNetwork(getMediationNetwork(aFc1pSDK), this.getRevenue.getMonetizationNetwork, new AFf1eSDK.AFa1vSDK() { // from class: com.appsflyer.internal.AFf1gSDK.5
            @Override // com.appsflyer.internal.AFf1eSDK.AFa1vSDK
            public final void AFAdRevenueData(@NonNull String str, @NonNull String str2) {
                AFf1gSDK.this.getMediationNetwork = new ConcurrentHashMap();
                AFf1gSDK.this.getMediationNetwork.put("signedData", str);
                AFf1gSDK.this.getMediationNetwork.put("signature", str2);
                AFf1gSDK aFf1gSDK = AFf1gSDK.this;
                AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK}, 2120438481, -2120438480, System.identityHashCode(aFf1gSDK));
                AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
            }

            @Override // com.appsflyer.internal.AFf1eSDK.AFa1vSDK
            public final void AFAdRevenueData(String str, Exception exc) {
                AFf1gSDK.this.getMediationNetwork = new ConcurrentHashMap();
                String message = exc.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                AFf1gSDK aFf1gSDK = AFf1gSDK.this;
                AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK}, 2120438481, -2120438480, System.identityHashCode(aFf1gSDK));
                AFf1gSDK.this.getMediationNetwork.put("error", message);
                AFLogger.afErrorLog(str, exc, true, true, false);
            }
        });
        hashCode = (copydefault + 33) % 128;
    }

    public final boolean getMonetizationNetwork() {
        int i14 = copydefault;
        hashCode = (i14 + 49) % 128;
        if (this.getMonetizationNetwork) {
            int i15 = i14 + 81;
            hashCode = i15 % 128;
            int i16 = i15 % 2;
            boolean zComponent1 = component1();
            if (i16 == 0) {
                int i17 = 94 / 0;
                if (!zComponent1) {
                    return true;
                }
            } else if (!zComponent1) {
                return true;
            }
        }
        int i18 = hashCode + 113;
        copydefault = i18 % 128;
        if (i18 % 2 == 0) {
            return false;
        }
        throw null;
    }

    private long getMediationNetwork(AFc1pSDK aFc1pSDK) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(AFb1iSDK.getRevenue(aFc1pSDK.getMonetizationNetwork));
        sb4.append(component2());
        long mediationNetwork = AFj1cSDK.getMediationNetwork(AFj1cSDK.getCurrencyIso4217Code(sb4.toString()));
        hashCode = (copydefault + 105) % 128;
        return mediationNetwork;
    }

    private static boolean getMonetizationNetwork(Context context) {
        if (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i14 = hashCode + 79;
            copydefault = i14 % 128;
            if (i14 % 2 == 0 ? (!AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) : !AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, true)) {
                if (!(!AFa1tSDK.getCurrencyIso4217Code(context))) {
                    return false;
                }
            }
        }
        hashCode = (copydefault + 53) % 128;
        return true;
    }

    public static void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        getCurrencyIso4217Code(new Object[]{aFh1rSDK}, -211782083, 211782085, (int) System.currentTimeMillis());
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFf1gSDK aFf1gSDK = (AFf1gSDK) objArr[0];
        copydefault = (hashCode + 89) % 128;
        aFf1gSDK.getMediationNetwork.put("ttr", Long.valueOf(System.currentTimeMillis() - aFf1gSDK.AFAdRevenueData));
        aFf1gSDK.getMediationNetwork.put("lvl_timestamp", Long.valueOf(aFf1gSDK.component2()));
        int i14 = hashCode + 15;
        copydefault = i14 % 128;
        if (i14 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final String getMediationNetwork(AFc1qSDK aFc1qSDK) {
        return (String) getCurrencyIso4217Code(new Object[]{this, aFc1qSDK}, -1198101809, 1198101809, System.identityHashCode(this));
    }

    @NonNull
    public final Map<String, Object> getCurrencyIso4217Code() {
        HashMap map = new HashMap();
        if (!component1()) {
            if (this.getMonetizationNetwork) {
                this.getMediationNetwork = new HashMap();
                getCurrencyIso4217Code(new Object[]{this}, 2120438481, -2120438480, System.identityHashCode(this));
                this.getMediationNetwork.put("error", "pending LVL response");
                map.put("lvl", this.getMediationNetwork);
                copydefault = (hashCode + 35) % 128;
            }
            return map;
        }
        int i14 = copydefault + 13;
        hashCode = i14 % 128;
        if (i14 % 2 != 0) {
            map.put("lvl", this.getMediationNetwork);
            return map;
        }
        map.put("lvl", this.getMediationNetwork);
        throw null;
    }
}
