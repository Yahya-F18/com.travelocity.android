package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFg1uSDK;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AFg1oSDK implements AFg1qSDK {
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: d */
    private static int f43865d = 1;

    /* renamed from: w */
    private static int f43866w;

    @NotNull
    private final AFj1lSDK AFAdRevenueData;

    @NotNull
    private final Lazy AFLogger;

    @NotNull
    private final AFh1vSDK areAllFieldsValid;

    @NotNull
    private final AFi1tSDK component1;

    @NotNull
    private final AFg1vSDK component2;

    @NotNull
    private final AFc1pSDK component3;

    @NotNull
    private final AFc1qSDK component4;

    @NotNull
    private final AFc1kSDK copy;

    @NotNull
    private final Lazy copydefault;

    @NotNull
    private final AFf1gSDK equals;

    @NotNull
    private final String getCurrencyIso4217Code;

    @NotNull
    private final AFg1uSDK getMediationNetwork;

    @NotNull
    private final Context getMonetizationNetwork;

    @NotNull
    private final AFi1lSDK getRevenue;

    @NotNull
    private final AFg1xSDK hashCode;

    @NotNull
    private final AFc1iSDK toString;
    private static char[] registerClient = {8582, 8581, 8594, 8595, 8592, 8312, 8589, 8593, 8606, 8579, 8580, 8288, 8577, 8578, 8576};
    private static int AFKeystoreWrapper = -771284948;
    private static boolean AFInAppEventParameterName = true;
    private static boolean AFInAppEventType = true;

    public AFg1oSDK(@NotNull String str, @NotNull Context context, @NotNull AFi1lSDK aFi1lSDK, @NotNull AFg1uSDK aFg1uSDK, @NotNull AFj1lSDK aFj1lSDK, @NotNull AFg1vSDK aFg1vSDK, @NotNull AFh1vSDK aFh1vSDK, @NotNull AFc1qSDK aFc1qSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFi1tSDK aFi1tSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFg1xSDK aFg1xSDK, @NotNull AFc1kSDK aFc1kSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1uSDK, "");
        Intrinsics.checkNotNullParameter(aFj1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1vSDK, "");
        Intrinsics.checkNotNullParameter(aFh1vSDK, "");
        Intrinsics.checkNotNullParameter(aFc1qSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFi1tSDK, "");
        Intrinsics.checkNotNullParameter(aFf1gSDK, "");
        Intrinsics.checkNotNullParameter(aFc1iSDK, "");
        Intrinsics.checkNotNullParameter(aFg1xSDK, "");
        Intrinsics.checkNotNullParameter(aFc1kSDK, "");
        this.getCurrencyIso4217Code = str;
        this.getMonetizationNetwork = context;
        this.getRevenue = aFi1lSDK;
        this.getMediationNetwork = aFg1uSDK;
        this.AFAdRevenueData = aFj1lSDK;
        this.component2 = aFg1vSDK;
        this.areAllFieldsValid = aFh1vSDK;
        this.component4 = aFc1qSDK;
        this.component3 = aFc1pSDK;
        this.component1 = aFi1tSDK;
        this.equals = aFf1gSDK;
        this.toString = aFc1iSDK;
        this.hashCode = aFg1xSDK;
        this.copy = aFc1kSDK;
        this.copydefault = LazyKt__LazyJVMKt.m122956b(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1oSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.AFLogger = LazyKt__LazyJVMKt.m122956b(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1oSDK.1
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        boolean zM123810e = false;
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        AFh1rSDK aFh1rSDK = (AFh1rSDK) objArr[1];
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        if (aFg1oSDK.component3.component4()) {
            AdvertisingIdData advertisingIdData = aFg1oSDK.component3.getCurrencyIso4217Code.component3;
            if (advertisingIdData == null) {
                return null;
            }
            String str = advertisingIdData.gaidError;
            if (str != null) {
                f43865d = (f43866w + 109) % 128;
                if (str.length() != 0) {
                    aFh1rSDK.getMediationNetwork("gaidError", advertisingIdData.gaidError);
                    f43866w = (f43865d + 31) % 128;
                }
            }
            String str2 = advertisingIdData.advertisingId;
            if (str2 != null && advertisingIdData.isEnabled != null) {
                aFh1rSDK.getMediationNetwork("advertiserId", str2);
                aFh1rSDK.getMediationNetwork("advertiserIdEnabled", String.valueOf(advertisingIdData.isEnabled));
                aFh1rSDK.getMediationNetwork("isGaidWithGps", String.valueOf(advertisingIdData.isGaidWithGps));
            }
        } else {
            Map<String, Object> revenue = AFa1tSDK.getRevenue(aFh1rSDK.AFAdRevenueData);
            Intrinsics.checkNotNullExpressionValue(revenue, "");
            revenue.put("ad_ids_disabled", Boolean.TRUE);
        }
        AdvertisingIdData advertisingIdData2 = aFg1oSDK.component3.getCurrencyIso4217Code.component3;
        if (advertisingIdData2 != null) {
            int i14 = f43865d + 23;
            f43866w = i14 % 128;
            if (i14 % 2 != 0) {
                Intrinsics.m123810e(advertisingIdData2.retry, Boolean.TRUE);
                throw null;
            }
            zM123810e = Intrinsics.m123810e(advertisingIdData2.retry, Boolean.TRUE);
        }
        aFh1rSDK.getMediationNetwork("GAID_retry", String.valueOf(zM123810e));
        if (C41063f.m123530q(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH).contains(aFh1rSDK.getCurrencyIso4217Code())) {
            f43865d = (f43866w + 97) % 128;
            AFd1hSDK aFd1hSDK = aFg1oSDK.copy.component4;
            if (aFd1hSDK != null) {
                Map<String, Object> revenue2 = AFa1tSDK.getRevenue(aFh1rSDK.AFAdRevenueData);
                Intrinsics.checkNotNullExpressionValue(revenue2, "");
                revenue2.put("fetchAdIdLatency", Long.valueOf(aFd1hSDK.getRevenue));
                return null;
            }
        }
        int i15 = f43866w + 35;
        f43865d = i15 % 128;
        if (i15 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void AFInAppEventParameterName(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.appsflyer.internal.AFc1pSDK r1 = r6.component3
            java.lang.String r1 = r1.component2()
            com.appsflyer.internal.AFc1qSDK r2 = r6.component4
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r1}
            long r3 = java.lang.System.currentTimeMillis()
            int r3 = (int) r3
            r4 = 381318279(0x16ba7487, float:3.012346E-25)
            r5 = -381318268(0xffffffffe9458b84, float:-1.4926077E25)
            java.lang.Object r2 = getMediationNetwork(r2, r4, r5, r3)
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L2e
            boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r1)
            if (r5 != 0) goto L2e
            r5 = r4
            goto L2f
        L2e:
            r5 = r3
        L2f:
            if (r2 != 0) goto L3c
            int r2 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r2 = r2 + 67
            int r2 = r2 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r2
            if (r1 == 0) goto L3c
            r3 = r4
        L3c:
            if (r5 != 0) goto L48
            int r2 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r2 = r2 + 9
            int r2 = r2 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r2
            if (r3 == 0) goto L4d
        L48:
            java.lang.String r2 = "af_latestchannel"
            r7.put(r2, r1)
        L4d:
            java.lang.String r1 = r6.areAllFieldsValid()
            if (r1 == 0) goto L86
            int r2 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r2 = r2 + 101
            int r3 = r2 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r3
            int r2 = r2 % 2
            java.lang.String r3 = "af_installstore"
            if (r2 == 0) goto L73
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = r1.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r7.put(r3, r1)
            goto L86
        L73:
            java.util.Locale r6 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            java.lang.String r6 = r1.toLowerCase(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r7.put(r3, r6)
            r6 = 0
            throw r6
        L86:
            java.lang.String r1 = r6.copy()
            if (r1 == 0) goto L9f
            java.util.Locale r2 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = r1.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r2 = "af_preinstall_name"
            r7.put(r2, r1)
        L9f:
            java.lang.String r6 = r6.component2()
            if (r6 == 0) goto Lb8
            java.util.Locale r1 = java.util.Locale.getDefault()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r6 = r6.toLowerCase(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            java.lang.String r0 = "af_currentstore"
            r7.put(r0, r6)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1oSDK.AFInAppEventParameterName(java.util.Map):void");
    }

    private static void AFInAppEventType(@NotNull Map<String, Object> map) {
        int i14 = f43865d + 109;
        f43866w = i14 % 128;
        if (i14 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFa1zSDK.getCurrencyIso4217Code();
            AFa1zSDK.getRevenue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        Object currencyIso4217Code = AFa1zSDK.getCurrencyIso4217Code();
        String revenue = AFa1zSDK.getRevenue();
        if (currencyIso4217Code == null || revenue == null || Integer.parseInt(revenue) <= 0) {
            return;
        }
        int i15 = f43866w + 27;
        f43865d = i15 % 128;
        if (i15 % 2 != 0) {
            map.put("reinstallCounter", revenue);
            map.put("originalAppsflyerId", currencyIso4217Code);
        } else {
            map.put("reinstallCounter", revenue);
            map.put("originalAppsflyerId", currencyIso4217Code);
            throw null;
        }
    }

    private void AFKeystoreWrapper(@NotNull Map<String, Object> map) {
        int i14 = f43866w + OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
        f43865d = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.EXTENSION);
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.EXTENSION);
        if (string != null) {
            f43866w = (f43865d + TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION) % 128;
            if (string.length() == 0) {
                return;
            }
            map.put(AppsFlyerProperties.EXTENSION, string);
        }
    }

    private void AFLogger(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -140518465, 140518471, System.identityHashCode(this));
    }

    /* renamed from: a */
    private static void m35071a(String str, int[] iArr, String str2, int i14, Object[] objArr) throws UnsupportedEncodingException {
        int i15;
        char[] charArray = str2;
        if (str2 != null) {
            $11 = ($10 + 17) % 128;
            charArray = str2.toCharArray();
        }
        char[] cArr = charArray;
        byte[] bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = bytes;
        AFk1nSDK aFk1nSDK = new AFk1nSDK();
        char[] cArr2 = registerClient;
        if (cArr2 != null) {
            $11 = ($10 + 113) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i16 = 0; i16 < length; i16++) {
                cArr3[i16] = (char) (cArr2[i16] ^ (-5879130172463570806L));
            }
            cArr2 = cArr3;
        }
        int i17 = (int) ((-5879130172463570806L) ^ AFKeystoreWrapper);
        if (AFInAppEventType) {
            int length2 = bArr.length;
            aFk1nSDK.getMonetizationNetwork = length2;
            char[] cArr4 = new char[length2];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i18 = aFk1nSDK.AFAdRevenueData;
                int i19 = aFk1nSDK.getMonetizationNetwork;
                if (i18 >= i19) {
                    objArr[0] = new String(cArr4);
                    return;
                } else {
                    cArr4[i18] = (char) (cArr2[bArr[(i19 - 1) - i18] + i14] - i17);
                    aFk1nSDK.AFAdRevenueData = i18 + 1;
                }
            }
        } else if (AFInAppEventParameterName) {
            $10 = ($11 + 81) % 128;
            int length3 = cArr.length;
            aFk1nSDK.getMonetizationNetwork = length3;
            char[] cArr5 = new char[length3];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i24 = aFk1nSDK.AFAdRevenueData;
                int i25 = aFk1nSDK.getMonetizationNetwork;
                if (i24 >= i25) {
                    objArr[0] = new String(cArr5);
                    return;
                }
                int i26 = $10 + 13;
                $11 = i26 % 128;
                if (i26 % 2 == 0) {
                    cArr5[i24] = (char) (cArr2[cArr[i25 * i24] - i14] / i17);
                    i15 = i24 % 0;
                } else {
                    cArr5[i24] = (char) (cArr2[cArr[(i25 - 1) - i24] - i14] - i17);
                    i15 = i24 + 1;
                }
                aFk1nSDK.AFAdRevenueData = i15;
            }
        } else {
            int length4 = iArr.length;
            aFk1nSDK.getMonetizationNetwork = length4;
            char[] cArr6 = new char[length4];
            aFk1nSDK.AFAdRevenueData = 0;
            while (true) {
                int i27 = aFk1nSDK.AFAdRevenueData;
                int i28 = aFk1nSDK.getMonetizationNetwork;
                if (i27 >= i28) {
                    objArr[0] = new String(cArr6);
                    return;
                } else {
                    cArr6[i27] = (char) (cArr2[iArr[(i28 - 1) - i27] - i14] - i17);
                    aFk1nSDK.AFAdRevenueData = i27 + 1;
                }
            }
        }
    }

    private void afDebugLog(@NotNull Map<String, Object> map) {
        String currencyIso4217Code;
        int i14 = f43866w + OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
        f43865d = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
                return;
            }
        }
        try {
            this.getMonetizationNetwork.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
            currencyIso4217Code = this.component3.getCurrencyIso4217Code(this.getMonetizationNetwork);
        } catch (Throwable unused) {
            currencyIso4217Code = null;
        }
        if (currencyIso4217Code != null) {
            int i15 = f43865d + 113;
            f43866w = i15 % 128;
            if (i15 % 2 == 0) {
                map.put("fb", currencyIso4217Code);
            } else {
                map.put("fb", currencyIso4217Code);
                throw null;
            }
        }
    }

    private void afErrorLog(@NotNull Map<String, Object> map) {
        int i14 = f43865d + 89;
        f43866w = i14 % 128;
        if (i14 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            this.copy.AFAdRevenueData();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        if (!this.copy.AFAdRevenueData()) {
            AFb1gSDK aFb1gSDK = this.copy.toString;
            if (aFb1gSDK != null) {
                f43866w = (f43865d + 89) % 128;
                map.put("app_set_id", C41077t.m123594n(TuplesKt.m122991a("scope", Integer.valueOf(aFb1gSDK.AFAdRevenueData)), TuplesKt.m122991a("id", aFb1gSDK.getMonetizationNetwork)));
                return;
            }
            return;
        }
        map.put("app_set_id", C41076s.m123584f(TuplesKt.m122991a("app_set_id_disabled", Boolean.TRUE)));
        if (this.copy.toString == null) {
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set ID collection is disabled. Skipping inclusion in the event payload.", false, 4, null);
            return;
        }
        AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.APP_SET_ID, "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK.", false, 4, null);
        int i15 = f43865d + 109;
        f43866w = i15 % 128;
        if (i15 % 2 != 0) {
            throw null;
        }
    }

    private void afInfoLog(@NotNull Map<String, Object> map) {
        f43865d = (f43866w + 11) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        if (this.component4.getMediationNetwork("is_stop_tracking_used")) {
            map.put("istu", String.valueOf(this.component4.getMediationNetwork("is_stop_tracking_used", false)));
        }
        f43865d = (f43866w + 87) % 128;
    }

    private void areAllFieldsValid(@NotNull Map<String, Object> map) throws NumberFormatException {
        f43866w = (f43865d + 59) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        AFf1gSDK.getRevenue(map, this.component3);
        int i14 = f43865d + 85;
        f43866w = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
    }

    private void component1(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFh1vSDK aFh1vSDK = this.areAllFieldsValid;
        HashMap map2 = new HashMap(aFh1vSDK.getRevenue);
        aFh1vSDK.getRevenue.clear();
        this.areAllFieldsValid.getCurrencyIso4217Code.getMonetizationNetwork("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (map2.isEmpty()) {
            f43865d = (f43866w + 113) % 128;
            return;
        }
        f43866w = (f43865d + 71) % 128;
        Map<String, Object> revenue = AFa1tSDK.getRevenue(map);
        Intrinsics.checkNotNullExpressionValue(revenue, "");
        revenue.put("gcd", map2);
    }

    private String component2() {
        int i14 = f43865d + 119;
        f43866w = i14 % 128;
        if (i14 % 2 != 0) {
            ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
            throw null;
        }
        String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string == null) {
            string = AFAdRevenueData("AF_STORE");
        }
        int i15 = f43865d + 11;
        f43866w = i15 % 128;
        if (i15 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @NotNull
    private static String component3() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + AgentHeaderCreator.AGENT_DIVIDER + ((long) (blockCountLong / dPow));
        f43866w = (f43865d + 67) % 128;
        return str;
    }

    private String component4() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException, CertificateException {
        f43866w = (f43865d + 65) % 128;
        String strM35086N_ = AFj1iSDK.m35086N_(this.getMonetizationNetwork.getApplicationContext().getPackageManager(), this.getMonetizationNetwork.getApplicationContext().getPackageName());
        int i14 = f43866w + 19;
        f43865d = i14 % 128;
        if (i14 % 2 != 0) {
            return strM35086N_;
        }
        throw null;
    }

    private String copy() {
        f43866w = (f43865d + 21) % 128;
        String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getString("preInstallName");
        if (string != null) {
            int i14 = f43866w + 77;
            f43865d = i14 % 128;
            if (i14 % 2 != 0) {
                return string;
            }
            throw null;
        }
        if (this.component4.getMediationNetwork("preInstallName")) {
            f43865d = (f43866w + 91) % 128;
            string = this.component4.AFAdRevenueData("preInstallName", (String) null);
        } else {
            if (copydefault() && (string = (String) getMediationNetwork(new Object[]{this}, -1713193940, 1713193943, System.identityHashCode(this))) == null) {
                int i15 = f43866w + 119;
                f43865d = i15 % 128;
                if (i15 % 2 == 0) {
                    AFAdRevenueData("AF_PRE_INSTALL_NAME");
                    throw null;
                }
                string = AFAdRevenueData("AF_PRE_INSTALL_NAME");
            }
            if (string != null) {
                this.component4.getMediationNetwork("preInstallName", string);
            }
        }
        if (string != null) {
            ((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).set("preInstallName", string);
        }
        return string;
    }

    private boolean copydefault() {
        int i14 = f43866w + 93;
        f43865d = i14 % 128;
        int i15 = i14 % 2;
        AFc1pSDK aFc1pSDK = this.component3;
        if (i15 != 0 ? aFc1pSDK.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) > 1 : aFc1pSDK.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 1) > 1) {
            return false;
        }
        f43865d = (f43866w + 91) % 128;
        return true;
    }

    /* renamed from: d */
    private void m35072d(@NotNull Map<String, Object> map) {
        f43865d = (f43866w + 13) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String revenue = AFb1iSDK.getRevenue(this.component3.getMonetizationNetwork);
        if (revenue != null) {
            int i14 = f43865d + 13;
            f43866w = i14 % 128;
            if (i14 % 2 != 0) {
                map.put("uid", revenue);
                boolean mediationNetwork = this.component3.getMonetizationNetwork.getMediationNetwork("CUSTOM_INSTALL_ID_APPLIED", true);
                Intrinsics.checkNotNullExpressionValue(Boolean.valueOf(mediationNetwork), "");
                if (!mediationNetwork) {
                    return;
                }
            } else {
                map.put("uid", revenue);
                boolean mediationNetwork2 = this.component3.getMonetizationNetwork.getMediationNetwork("CUSTOM_INSTALL_ID_APPLIED", false);
                Intrinsics.checkNotNullExpressionValue(Boolean.valueOf(mediationNetwork2), "");
                if (!mediationNetwork2) {
                    return;
                }
            }
            int i15 = f43866w + 117;
            f43865d = i15 % 128;
            if (i15 % 2 != 0) {
                map.put("custom_install_id", Boolean.TRUE);
            } else {
                map.put("custom_install_id", Boolean.TRUE);
                throw null;
            }
        }
    }

    /* renamed from: e */
    private void m35073e(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        boolean monetizationNetwork = AFg1ySDK.getMonetizationNetwork(this.getMonetizationNetwork);
        AFLogger.afDebugLog("didConfigureTokenRefreshService=" + monetizationNetwork);
        if (!monetizationNetwork) {
            f43865d = (f43866w + 55) % 128;
            map.put("tokenRefreshConfigured", Boolean.FALSE);
            f43866w = (f43865d + TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION) % 128;
        }
        map.put("registeredUninstall", Boolean.valueOf(AFg1ySDK.getMonetizationNetwork(this.component4)));
    }

    private boolean equals() {
        f43865d = (f43866w + 89) % 128;
        boolean z14 = Boolean.parseBoolean(this.component4.AFAdRevenueData("sentSuccessfully", (String) null));
        int i14 = f43865d + 49;
        f43866w = i14 % 128;
        if (i14 % 2 == 0) {
            return z14;
        }
        throw null;
    }

    private void force(@NotNull Map<String, Object> map) {
        f43865d = (f43866w + 113) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String mediationNetwork = this.equals.getMediationNetwork();
        if (mediationNetwork != null) {
            int i14 = f43866w + 109;
            f43865d = i14 % 128;
            if (i14 % 2 == 0) {
                mediationNetwork.length();
                throw null;
            }
            if (mediationNetwork.length() == 0) {
                return;
            }
            int i15 = f43865d + 41;
            f43866w = i15 % 128;
            if (i15 % 2 == 0) {
                map.put("appsflyerKey", mediationNetwork);
            } else {
                map.put("appsflyerKey", mediationNetwork);
                throw null;
            }
        }
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i14, int i15, int i16) throws PackageManager.NameNotFoundException {
        int i17 = ~i16;
        int i18 = (i14 * 522) + (i15 * (-520)) + (((~(i17 | i15)) | i14) * (-1042)) + ((i15 | i16) * 521);
        int i19 = ~i14;
        switch (i18 + (((~(i14 | i17 | i15)) | (~(i16 | i19)) | (~((~i15) | i19))) * 521)) {
            case 1:
                File file = (File) objArr[0];
                int i24 = f43865d;
                f43866w = (i24 + 43) % 128;
                if (file != null) {
                    f43866w = (i24 + 95) % 128;
                    if (file.exists()) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            case 2:
                PackageManager packageManager = (PackageManager) objArr[0];
                String str = (String) objArr[1];
                f43865d = (f43866w + 91) % 128;
                if (Build.VERSION.SDK_INT < 33) {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
                    Intrinsics.checkNotNullExpressionValue(packageInfo, "");
                    return packageInfo;
                }
                PackageInfo packageInfo2 = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                Intrinsics.checkNotNullExpressionValue(packageInfo2, "");
                f43866w = (f43865d + 21) % 128;
                return packageInfo2;
            case 3:
                AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
                File currencyIso4217Code = getCurrencyIso4217Code(getMediationNetwork("ro.appsflyer.preinstall.path"));
                if (getMediationNetwork(currencyIso4217Code)) {
                    currencyIso4217Code = getCurrencyIso4217Code(aFg1oSDK.AFAdRevenueData("AF_PRE_INSTALL_PATH"));
                }
                if (getMediationNetwork(currencyIso4217Code)) {
                    f43865d = (f43866w + 1) % 128;
                    currencyIso4217Code = getCurrencyIso4217Code("/data/local/tmp/pre_install.appsflyer");
                    f43865d = (f43866w + 79) % 128;
                }
                if (getMediationNetwork(currencyIso4217Code)) {
                    currencyIso4217Code = getCurrencyIso4217Code("/etc/pre_install.appsflyer");
                }
                if (getMediationNetwork(currencyIso4217Code)) {
                    return null;
                }
                String packageName = aFg1oSDK.getMonetizationNetwork.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "");
                String str2 = (String) getMediationNetwork(new Object[]{currencyIso4217Code, packageName}, -2094417185, 2094417192, (int) System.currentTimeMillis());
                f43865d = (f43866w + 89) % 128;
                return str2;
            case 4:
                return AFAdRevenueData(objArr);
            case 5:
                return getCurrencyIso4217Code(objArr);
            case 6:
                return getMonetizationNetwork(objArr);
            case 7:
                return getRevenue(objArr);
            case 8:
                AFg1oSDK aFg1oSDK2 = (AFg1oSDK) objArr[0];
                Map map = (Map) objArr[1];
                f43866w = (f43865d + 115) % 128;
                Intrinsics.checkNotNullParameter(map, "");
                AFb1mSDK aFb1mSDKM35029k_ = AFb1jSDK.m35029k_(aFg1oSDK2.getMonetizationNetwork.getContentResolver());
                if (aFb1mSDKM35029k_ != null) {
                    f43866w = (f43865d + 15) % 128;
                    map.put("amazon_aid", aFb1mSDKM35029k_.getMonetizationNetwork);
                    map.put("amazon_aid_limit", String.valueOf(aFb1mSDKM35029k_.getMediationNetwork));
                }
                return null;
            case 9:
                return component1(objArr);
            case 10:
                f43865d = (f43866w + 13) % 128;
                long jCurrentTimeMillis = System.currentTimeMillis();
                f43866w = (f43865d + 7) % 128;
                return Long.valueOf(jCurrentTimeMillis);
            case 11:
                return areAllFieldsValid(objArr);
            case 12:
                AFg1oSDK aFg1oSDK3 = (AFg1oSDK) objArr[0];
                f43866w = (f43865d + 59) % 128;
                AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) aFg1oSDK3.copydefault.getValue();
                f43865d = (f43866w + 23) % 128;
                return appsFlyerProperties;
            default:
                return getMediationNetwork(objArr);
        }
    }

    private final SimpleDateFormat getMonetizationNetwork() {
        f43865d = (f43866w + 93) % 128;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.AFLogger.getValue();
        int i14 = f43865d + 91;
        f43866w = i14 % 128;
        if (i14 % 2 == 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    private final void hashCode(Map<String, Object> map) {
        int i14 = f43865d + 49;
        f43866w = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 74 / 0;
            if (!AFg1kSDK.getMediationNetwork(this.getMonetizationNetwork)) {
                return;
            }
        } else if (!AFg1kSDK.getMediationNetwork(this.getMonetizationNetwork)) {
            return;
        }
        map.put("inst_app", Boolean.TRUE);
        f43866w = (f43865d + 85) % 128;
    }

    /* renamed from: i */
    private void m35074i(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -1753918152, 1753918160, System.identityHashCode(this));
    }

    private void registerClient(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        long j14 = this.areAllFieldsValid.toString;
        if (j14 != 0) {
            int i14 = f43866w + 97;
            f43865d = i14 % 128;
            if (i14 % 2 == 0) {
                map.put("prev_session_dur", Long.valueOf(j14));
                throw null;
            }
            map.put("prev_session_dur", Long.valueOf(j14));
        }
        f43866w = (f43865d + 105) % 128;
    }

    /* renamed from: s_ */
    private static PackageInfo m35075s_(PackageManager packageManager, String str) {
        return (PackageInfo) getMediationNetwork(new Object[]{packageManager, str}, 1014234820, -1014234818, (int) System.currentTimeMillis());
    }

    private final void toString(Map<String, Object> map) {
        f43865d = (f43866w + 33) % 128;
        if (((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).isOtherSdkStringDisabled()) {
            return;
        }
        f43865d = (f43866w + 69) % 128;
        map.put("batteryLevel", String.valueOf(this.getMediationNetwork.getRevenue(this.getMonetizationNetwork).getRevenue));
        f43866w = (f43865d + 103) % 128;
    }

    private void unregisterClient(@NotNull Map<String, Object> map) {
        int i14 = f43865d + 27;
        f43866w = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(AFc1pSDK.AFAdRevenueData(this.getMonetizationNetwork)));
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("af_preinstalled", String.valueOf(AFc1pSDK.AFAdRevenueData(this.getMonetizationNetwork)));
            throw null;
        }
    }

    /* renamed from: w */
    private static void m35076w(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        try {
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            f43865d = (f43866w + 103) % 128;
        } catch (Exception e14) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e14);
        }
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
            f43866w = (f43865d + 119) % 128;
        } catch (Exception e15) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e15);
        }
        try {
            map.put("country", Locale.getDefault().getCountry());
            f43865d = (f43866w + 103) % 128;
        } catch (Exception e16) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e16);
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getCurrencyIso4217Code(@NotNull AFh1rSDK aFh1rSDK) {
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        map.put("open_referrer", aFh1rSDK.getMediationNetwork);
        String str = aFh1rSDK.component4;
        if (str != null) {
            int i14 = f43866w + 43;
            f43865d = i14 % 128;
            if (i14 % 2 == 0) {
                StringsKt.m130339n0(str);
                throw null;
            }
            if (StringsKt.m130339n0(str)) {
                return;
            }
            int i15 = f43866w + 119;
            f43865d = i15 % 128;
            if (i15 % 2 != 0) {
                map.put("af_web_referrer", aFh1rSDK.component4);
            } else {
                map.put("af_web_referrer", aFh1rSDK.component4);
                int i16 = 26 / 0;
            }
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull Map<String, Object> map, int i14, int i15) {
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i14));
        map.put("iaecounter", String.valueOf(i15));
        boolean z14 = false;
        if (!equals()) {
            int i16 = f43865d + 19;
            f43866w = i16 % 128;
            if (i16 % 2 == 0) {
                z14 = true;
            }
        }
        map.put("isFirstCall", String.valueOf(z14));
        f43866w = (f43865d + 107) % 128;
    }

    private final void component4(Map<String, Object> map) {
        AFg1uSDK.AFa1uSDK revenue = this.getMediationNetwork.getRevenue(this.getMonetizationNetwork);
        float f14 = revenue.getRevenue;
        String str = revenue.getMediationNetwork;
        map.put("btl", String.valueOf(f14));
        if (str != null) {
            f43866w = (f43865d + 67) % 128;
            map.put("btch", str);
            f43866w = (f43865d + 109) % 128;
        }
    }

    private void equals(@NotNull Map<String, Object> map) {
        int i14 = f43866w + 101;
        f43865d = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("is_pc", Boolean.valueOf(this.getMonetizationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("is_pc", Boolean.valueOf(this.getMonetizationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        int i15 = f43866w + 99;
        f43865d = i15 % 128;
        if (i15 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK) throws JSONException, PackageManager.NameNotFoundException, NumberFormatException {
        f43866w = (f43865d + 53) % 128;
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        if (aFh1rSDK.getMediationNetwork()) {
            String str = aFh1rSDK.component3;
            AFc1kSDK aFc1kSDK = this.copy;
            getMonetizationNetwork(aFh1rSDK, str, aFc1kSDK.getMediationNetwork, aFc1kSDK.getMonetizationNetwork);
            f43866w = (f43865d + 107) % 128;
        } else if (!(aFh1rSDK instanceof AFh1hSDK)) {
            int i14 = f43865d + 7;
            f43866w = i14 % 128;
            if (i14 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(map, "");
                String str2 = aFh1rSDK.areAllFieldsValid;
                Intrinsics.checkNotNullExpressionValue(str2, "");
                getMediationNetwork(map, str2);
                int i15 = 48 / 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(map, "");
                String str3 = aFh1rSDK.areAllFieldsValid;
                Intrinsics.checkNotNullExpressionValue(str3, "");
                getMediationNetwork(map, str3);
            }
        }
        if (C41063f.m123530q(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP).contains(aFh1rSDK.getCurrencyIso4217Code())) {
            f43865d = (f43866w + 103) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            equals(map);
        }
        if (aFh1rSDK.getRevenue()) {
            f43865d = (f43866w + 15) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            areAllFieldsValid(map);
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        force(map);
        AFInAppEventType(map);
        getMediationNetwork(new Object[]{this, map}, -140518465, 140518471, System.identityHashCode(this));
        AFKeystoreWrapper(map);
        m35072d(map);
        getMediationNetwork(map, aFh1rSDK.getMediationNetwork());
        m35073e(map);
        afInfoLog(map);
        getRevenue(map, aFh1rSDK);
        map.put("af_events_api", "1");
    }

    private final void copydefault(Map<String, Object> map) {
        f43866w = (f43865d + 33) % 128;
        int i14 = f43866w + 97;
        f43865d = i14 % 128;
        if (i14 % 2 != 0) {
            UiModeManager uiModeManager = (UiModeManager) this.getMonetizationNetwork.getSystemService(UiModeManager.class);
            if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
                return;
            }
            map.put("tv", Boolean.TRUE);
            return;
        }
        throw null;
    }

    private String areAllFieldsValid() {
        String strComponent2 = null;
        if (!(!this.component4.getMediationNetwork("INSTALL_STORE"))) {
            return this.component4.AFAdRevenueData("INSTALL_STORE", (String) null);
        }
        if (copydefault()) {
            int i14 = f43865d + 123;
            f43866w = i14 % 128;
            if (i14 % 2 == 0) {
                strComponent2 = component2();
            } else {
                component2();
                throw null;
            }
        } else {
            f43865d = (f43866w + 67) % 128;
        }
        this.component4.getMediationNetwork("INSTALL_STORE", strComponent2);
        return strComponent2;
    }

    private static void component2(@NotNull Map<String, Object> map) throws UnsupportedEncodingException {
        f43865d = (f43866w + 37) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        m35071a("\u008f\u0089\u0087\u0083\u008e", null, null, 127 - ExpandableListView.getPackedPositionType(0L), objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i14 = f43866w + 95;
        f43865d = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006f A[PHI: r0 r6
  0x006f: PHI (r0v7 java.lang.String) = (r0v6 java.lang.String), (r0v12 java.lang.String) binds: [B:8:0x006d, B:5:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x006f: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v10 java.lang.String) binds: [B:8:0x006d, B:5:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void component3(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            int r0 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r0 = r0 + 63
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r1
            int r0 = r0 % 2
            java.lang.String r1 = "onelinkVersion"
            java.lang.String r2 = "oneLinkSlug"
            r3 = -2080605426(0xffffffff83fc7b0e, float:-1.4839481E-36)
            r4 = 2080605438(0x7c0384fe, float:2.7315532E36)
            java.lang.String r5 = ""
            if (r0 != 0) goto L46
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r6}
            int r5 = java.lang.System.identityHashCode(r6)
            java.lang.Object r0 = getMediationNetwork(r0, r4, r3, r5)
            com.appsflyer.AppsFlyerProperties r0 = (com.appsflyer.AppsFlyerProperties) r0
            java.lang.String r0 = r0.getString(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            int r6 = java.lang.System.identityHashCode(r6)
            java.lang.Object r6 = getMediationNetwork(r2, r4, r3, r6)
            com.appsflyer.AppsFlyerProperties r6 = (com.appsflyer.AppsFlyerProperties) r6
            java.lang.String r6 = r6.getString(r1)
            r1 = 69
            int r1 = r1 / 0
            if (r0 == 0) goto L7c
            goto L6f
        L46:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r6}
            int r5 = java.lang.System.identityHashCode(r6)
            java.lang.Object r0 = getMediationNetwork(r0, r4, r3, r5)
            com.appsflyer.AppsFlyerProperties r0 = (com.appsflyer.AppsFlyerProperties) r0
            java.lang.String r0 = r0.getString(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            int r6 = java.lang.System.identityHashCode(r6)
            java.lang.Object r6 = getMediationNetwork(r2, r4, r3, r6)
            com.appsflyer.AppsFlyerProperties r6 = (com.appsflyer.AppsFlyerProperties) r6
            java.lang.String r6 = r6.getString(r1)
            if (r0 == 0) goto L7c
        L6f:
            int r1 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r1 = r1 + 121
            int r1 = r1 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r1
            java.lang.String r1 = "onelink_id"
            r7.put(r1, r0)
        L7c:
            if (r6 == 0) goto L83
            java.lang.String r0 = "onelink_ver"
            r7.put(r0, r6)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1oSDK.component3(java.util.Map):void");
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull AFh1rSDK aFh1rSDK) throws PackageManager.NameNotFoundException, UnsupportedEncodingException {
        f43866w = (f43865d + 35) % 128;
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        getCurrencyIso4217Code(map, aFh1rSDK.getMediationNetwork());
        component2(map);
        m35076w(map);
        getMediationNetwork(new Object[]{this, map}, -1412383531, 1412383531, System.identityHashCode(this));
        getCurrencyIso4217Code(map, this.copy.AFAdRevenueData);
        getMediationNetwork(new Object[]{this, map}, -1753918152, 1753918160, System.identityHashCode(this));
        map.put("cell", C41077t.m123594n(TuplesKt.m122991a("mcc", Integer.valueOf(this.getMonetizationNetwork.getResources().getConfiguration().mcc)), TuplesKt.m122991a("mnc", Integer.valueOf(this.getMonetizationNetwork.getResources().getConfiguration().mnc))));
        map.put("sig", component4());
        map.put("last_boot_time", Long.valueOf(component1()));
        map.put("disk", component3());
        int i14 = f43866w + 25;
        f43865d = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    private final boolean AFKeystoreWrapper() {
        if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false)) {
            int i14 = f43866w + 23;
            f43865d = i14 % 128;
            if (i14 % 2 != 0 ? !((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false) : !((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false)) {
                return !AFa1tSDK.getCurrencyIso4217Code(this.getMonetizationNetwork);
            }
        }
        f43866w = (f43865d + 115) % 128;
        return true;
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFc1qSDK aFc1qSDK = (AFc1qSDK) objArr[0];
        String str = (String) objArr[1];
        f43866w = (f43865d + 1) % 128;
        String strAFAdRevenueData = aFc1qSDK.AFAdRevenueData("CACHED_CHANNEL", (String) null);
        if (strAFAdRevenueData != null) {
            int i14 = f43865d + 27;
            f43866w = i14 % 128;
            if (i14 % 2 == 0) {
                return strAFAdRevenueData;
            }
            throw null;
        }
        aFc1qSDK.getMediationNetwork("CACHED_CHANNEL", str);
        f43865d = (f43866w + 19) % 128;
        return str;
    }

    private static long component1() {
        f43866w = (f43865d + 11) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        int i14 = f43866w + 67;
        f43865d = i14 % 128;
        if (i14 % 2 != 0) {
            return jCurrentTimeMillis;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ java.lang.Object component1(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            com.appsflyer.internal.AFg1oSDK r1 = (com.appsflyer.internal.AFg1oSDK) r1
            r2 = 1
            r2 = r8[r2]
            java.util.Map r2 = (java.util.Map) r2
            r3 = 2
            r8 = r8[r3]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            java.lang.String r4 = "referrer"
            if (r8 == 0) goto L3f
            int r5 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r5 = r5 + 53
            int r6 = r5 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r6
            int r5 = r5 % r3
            if (r5 != 0) goto L2d
            int r5 = r8.length()
            r6 = 87
            int r6 = r6 / r0
            if (r5 != 0) goto L34
            goto L3f
        L2d:
            int r0 = r8.length()
            if (r0 != 0) goto L34
            goto L3f
        L34:
            r2.put(r4, r8)
            int r8 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r8 = r8 + 103
            int r8 = r8 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r8
        L3f:
            com.appsflyer.internal.AFc1qSDK r8 = r1.component4
            java.lang.String r0 = "extraReferrers"
            r5 = 0
            java.lang.String r8 = r8.AFAdRevenueData(r0, r5)
            if (r8 == 0) goto L4d
            r2.put(r0, r8)
        L4d:
            java.lang.Object[] r8 = new java.lang.Object[]{r1}
            int r0 = java.lang.System.identityHashCode(r1)
            r6 = 2080605438(0x7c0384fe, float:2.7315532E36)
            r7 = -2080605426(0xffffffff83fc7b0e, float:-1.4839481E-36)
            java.lang.Object r8 = getMediationNetwork(r8, r6, r7, r0)
            com.appsflyer.AppsFlyerProperties r8 = (com.appsflyer.AppsFlyerProperties) r8
            com.appsflyer.internal.AFc1qSDK r0 = r1.component4
            java.lang.String r8 = r8.getReferrer(r0)
            if (r8 == 0) goto L81
            int r0 = r8.length()
            if (r0 != 0) goto L70
            goto L81
        L70:
            java.lang.Object r0 = r2.get(r4)
            if (r0 != 0) goto L81
            int r0 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r0 = r0 + 33
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r0
            r2.put(r4, r8)
        L81:
            int r8 = com.appsflyer.internal.AFg1oSDK.f43865d
            int r8 = r8 + 15
            int r0 = r8 % 128
            com.appsflyer.internal.AFg1oSDK.f43866w = r0
            int r8 = r8 % r3
            if (r8 != 0) goto L8d
            return r5
        L8d:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1oSDK.component1(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[PHI: r0 r5
  0x0041: PHI (r0v5 long) = (r0v4 long), (r0v11 long) binds: [B:8:0x003f, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r5v1 long) = (r5v0 long), (r5v3 long) binds: [B:8:0x003f, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void copy(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r8) {
        /*
            r7 = this;
            int r0 = com.appsflyer.internal.AFg1oSDK.f43865d
            int r0 = r0 + 97
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1oSDK.f43866w = r1
            int r0 = r0 % 2
            java.lang.String r1 = ""
            java.lang.String r2 = "AppsFlyerTimePassedSincePrevLaunch"
            if (r0 == 0) goto L29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            com.appsflyer.internal.AFc1qSDK r0 = r7.component4
            r3 = 1
            long r0 = r0.getCurrencyIso4217Code(r2, r3)
            long r5 = java.lang.System.currentTimeMillis()
            com.appsflyer.internal.AFc1qSDK r7 = r7.component4
            r7.getMonetizationNetwork(r2, r5)
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 <= 0) goto L51
            goto L41
        L29:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            com.appsflyer.internal.AFc1qSDK r0 = r7.component4
            r3 = 0
            long r0 = r0.getCurrencyIso4217Code(r2, r3)
            long r5 = java.lang.System.currentTimeMillis()
            com.appsflyer.internal.AFc1qSDK r7 = r7.component4
            r7.getMonetizationNetwork(r2, r5)
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 <= 0) goto L51
        L41:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r5 = r5 - r0
            long r0 = r7.toSeconds(r5)
            int r7 = com.appsflyer.internal.AFg1oSDK.f43865d
            int r7 = r7 + 81
            int r7 = r7 % 128
            com.appsflyer.internal.AFg1oSDK.f43866w = r7
            goto L53
        L51:
            r0 = -1
        L53:
            java.lang.String r7 = "timepassedsincelastlaunch"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r8.put(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1oSDK.copy(java.util.Map):void");
    }

    private final String AFInAppEventType() {
        return (String) getMediationNetwork(new Object[]{this}, -1713193940, 1713193943, System.identityHashCode(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"HardwareIds"})
    private final String AFInAppEventParameterName() {
        String str;
        int i14 = f43866w + 67;
        f43865d = i14 % 128;
        int i15 = i14 % 2;
        try {
        } catch (Exception e14) {
            AFLogger.afErrorLog(e14.getMessage(), e14);
            str = i15;
        }
        if (i15 != 0) {
            String strAFAdRevenueData = this.component4.AFAdRevenueData("androidIdCached", (String) null);
            String string = Settings.Secure.getString(this.getMonetizationNetwork.getContentResolver(), "android_id");
            str = strAFAdRevenueData;
            if (string != null) {
                return string;
            }
            if (str == 0) {
                return null;
            }
            f43865d = (f43866w + 73) % 128;
            AFLogger.afDebugLog("use cached AndroidId: " + str);
            int i16 = f43865d + TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION;
            f43866w = i16 % 128;
            if (i16 % 2 != 0) {
                int i17 = 82 / 0;
            }
            return str;
        }
        this.component4.AFAdRevenueData("androidIdCached", (String) null);
        Settings.Secure.getString(this.getMonetizationNetwork.getContentResolver(), "android_id");
        throw null;
    }

    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(map, "");
        if (((AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this))).getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i14 = f43865d + 89;
            f43866w = i14 % 128;
            if (i14 % 2 == 0) {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, InterfaceC20301b.a.f69438p);
                return;
            } else {
                map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, InterfaceC20301b.a.f69438p);
                int i15 = 33 / 0;
                return;
            }
        }
        AFf1gSDK aFf1gSDK = this.equals;
        String str2 = (String) AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK, this.component4}, -1198101809, 1198101809, System.identityHashCode(aFf1gSDK));
        if (!(str2 == null || str2.length() == 0)) {
            map.put("imei", str2);
        }
        String monetizationNetwork = getMonetizationNetwork(str);
        if (monetizationNetwork != null) {
            this.component4.getMediationNetwork("androidIdCached", monetizationNetwork);
            map.put("android_id", monetizationNetwork);
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
            f43865d = (f43866w + 39) % 128;
        }
        AFb1mSDK mediationNetwork = AFb1jSDK.getMediationNetwork(this.getMonetizationNetwork);
        if (mediationNetwork != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = mediationNetwork.AFAdRevenueData;
            Intrinsics.checkNotNullExpressionValue(bool, "");
            linkedHashMap.put("isManual", bool);
            String str3 = mediationNetwork.getMonetizationNetwork;
            Intrinsics.checkNotNullExpressionValue(str3, "");
            linkedHashMap.put("val", str3);
            Boolean bool2 = mediationNetwork.getMediationNetwork;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        InputStreamReader inputStreamReader;
        File file = (File) objArr[0];
        String str = (String) objArr[1];
        try {
            try {
                if (file == null) {
                    f43865d = (f43866w + 43) % 128;
                    return null;
                }
                try {
                    Properties properties = new Properties();
                    inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                    try {
                        properties.load(inputStreamReader);
                        AFLogger.afInfoLog("Found PreInstall property!");
                        String property = properties.getProperty(str);
                        try {
                            inputStreamReader.close();
                            return property;
                        } catch (Throwable th4) {
                            AFLogger.afErrorLog(th4.getMessage(), th4);
                            return property;
                        }
                    } catch (FileNotFoundException unused) {
                        AFLogger.afDebugLog("PreInstall file wasn't found: " + file.getAbsolutePath());
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                            f43865d = (f43866w + 31) % 128;
                        }
                        return null;
                    } catch (Throwable th5) {
                        th = th5;
                        AFLogger.afErrorLog(th.getMessage(), th);
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        return null;
                    }
                } catch (FileNotFoundException unused2) {
                    inputStreamReader = null;
                } catch (Throwable th6) {
                    th = th6;
                    inputStreamReader = null;
                }
            } catch (Throwable th7) {
                AFLogger.afErrorLog(th7.getMessage(), th7);
            }
        } catch (Throwable th8) {
            if (inputStreamReader != null) {
                try {
                    inputStreamReader.close();
                    f43866w = (f43865d + 91) % 128;
                } catch (Throwable th9) {
                    AFLogger.afErrorLog(th9.getMessage(), th9);
                }
            }
            throw th8;
        }
    }

    private final void getMonetizationNetwork(Map<String, Object> map) {
        PackageInfo packageInfo;
        int i14 = f43866w + 41;
        f43865d = i14 % 128;
        try {
            if (i14 % 2 == 0) {
                packageInfo = this.getMonetizationNetwork.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 1);
                if (packageInfo.versionCode > this.component4.AFAdRevenueData("versionCode", 1)) {
                    this.component4.getMediationNetwork("versionCode", packageInfo.versionCode);
                }
            } else {
                packageInfo = this.getMonetizationNetwork.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 0);
                if (packageInfo.versionCode > this.component4.AFAdRevenueData("versionCode", 0)) {
                    this.component4.getMediationNetwork("versionCode", packageInfo.versionCode);
                }
            }
            map.put("app_version_code", String.valueOf(packageInfo.versionCode));
            Context context = this.component3.getRevenue.getMonetizationNetwork;
            map.put("app_version_name", AFj1iSDK.getMediationNetwork(context, context.getPackageName()));
            map.put("targetSDKver", Integer.valueOf(this.component3.getRevenue.getMonetizationNetwork.getApplicationInfo().targetSdkVersion));
            long j14 = packageInfo.firstInstallTime;
            long j15 = packageInfo.lastUpdateTime;
            map.put("date1", getMonetizationNetwork().format(new Date(j14)));
            map.put("date2", getMonetizationNetwork().format(new Date(j15)));
            Object[] objArr = new Object[1];
            m35071a("\u008d\u0085\u0087\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, null, 127 - TextUtils.getTrimmedLength(""), objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat monetizationNetwork = getMonetizationNetwork();
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
            map.put(strIntern, getMediationNetwork(monetizationNetwork));
            f43866w = (f43865d + 47) % 128;
        } catch (Throwable th4) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th4, true);
        }
    }

    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, boolean z14) {
        Intrinsics.checkNotNullParameter(map, "");
        HashMap map2 = new HashMap();
        map2.put("cpu_abi", getMediationNetwork("ro.product.cpu.abi"));
        map2.put("cpu_abi2", getMediationNetwork("ro.product.cpu.abi2"));
        map2.put("arch", getMediationNetwork("os.arch"));
        map2.put("build_display_id", getMediationNetwork("ro.build.display.id"));
        if (z14) {
            f43866w = (f43865d + 13) % 128;
            component4(map2);
            if (this.component3.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) <= 2) {
                map2.putAll(this.AFAdRevenueData.AFAdRevenueData());
            }
        }
        map2.put("dim", this.component2.AFAdRevenueData(this.getMonetizationNetwork));
        map.put("deviceData", map2);
        f43865d = (f43866w + 1) % 128;
    }

    private final String AFAdRevenueData(String str) {
        int i14 = f43865d + 5;
        f43866w = i14 % 128;
        int i15 = i14 % 2;
        String currencyIso4217Code = this.component3.getCurrencyIso4217Code(str);
        if (i15 != 0) {
            int i16 = 38 / 0;
        }
        return currencyIso4217Code;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFAdRevenueData(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -1412383531, 1412383531, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final long AFAdRevenueData() {
        return ((Long) getMediationNetwork(new Object[]{this}, 1094427935, -1094427925, System.identityHashCode(this))).longValue();
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getMediationNetwork(@NotNull AFh1rSDK aFh1rSDK) {
        f43865d = (f43866w + 11) % 128;
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map, "");
        getMediationNetwork(map);
        Map<String, Object> map2 = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        getMonetizationNetwork(map2);
        Map<String, Object> map3 = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map3, "");
        AFInAppEventParameterName(map3);
        Map<String, Object> map4 = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map4, "");
        unregisterClient(map4);
        Map<String, Object> map5 = aFh1rSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(map5, "");
        afDebugLog(map5);
        if (getMediationNetwork().contains(aFh1rSDK.getCurrencyIso4217Code())) {
            f43865d = (f43866w + TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION) % 128;
            Map<String, Object> map6 = aFh1rSDK.AFAdRevenueData;
            Intrinsics.checkNotNullExpressionValue(map6, "");
            afErrorLog(map6);
            f43865d = (f43866w + 17) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void AFAdRevenueData(@NotNull AFh1rSDK aFh1rSDK) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, aFh1rSDK}, 840096269, -840096265, System.identityHashCode(this));
    }

    private static void getRevenue(@NotNull Map<String, Object> map, @NotNull AFh1rSDK aFh1rSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        String str = aFh1rSDK.areAllFieldsValid;
        if (str != null) {
            map.put("eventName", str);
            Map map2 = aFh1rSDK.getMonetizationNetwork;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", new JSONObject(map2).toString());
        }
    }

    private void getRevenue(@NotNull Map<String, Object> map, String str) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map, str}, 1763970144, -1763970135, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getRevenue(@NotNull Map<String, Object> map) throws PackageManager.NameNotFoundException {
        getMediationNetwork(new Object[]{this, map}, -1435534785, 1435534790, System.identityHashCode(this));
    }

    private final AppsFlyerProperties getRevenue() {
        return (AppsFlyerProperties) getMediationNetwork(new Object[]{this}, 2080605438, -2080605426, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        String[] strArr;
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i14 = f43865d + 51;
        f43866w = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            String string = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.APP_ID);
            if (string != null) {
                f43866w = (f43865d + 31) % 128;
                map.put(AppsFlyerProperties.APP_ID, string);
            }
            String string2 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString("currencyCode");
            if (string2 != null) {
                if (string2.length() != 3) {
                    StringBuilder sb4 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                    sb4.append(string2);
                    sb4.append("' is not a legal value.");
                    String string3 = sb4.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "");
                    AFLogger.afWarnLog(string3);
                }
                map.put("currency", string2);
            }
            String string4 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.IS_UPDATE);
            if (string4 != null) {
                map.put("isUpdate", string4);
            }
            String string5 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
            if (string5 != null) {
                int i15 = f43866w + 5;
                f43865d = i15 % 128;
                if (i15 % 2 != 0) {
                    map.put("customData", string5);
                } else {
                    map.put("customData", string5);
                    throw null;
                }
            }
            String string6 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.APP_USER_ID);
            if (string6 != null) {
                int i16 = f43866w + 69;
                f43865d = i16 % 128;
                if (i16 % 2 != 0) {
                    map.put("appUserId", string6);
                } else {
                    map.put("appUserId", string6);
                    throw null;
                }
            }
            String string7 = ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.USER_EMAILS);
            if (string7 != null) {
                map.put("user_emails", string7);
            }
            AFb1uSDK aFb1uSDK = aFg1oSDK.copy.getRevenue;
            if (aFb1uSDK != null && (strArr = aFb1uSDK.getMediationNetwork) != null) {
                f43866w = (f43865d + 107) % 128;
                map.put("sharing_filter", strArr);
            }
            return null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        ((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getString(AppsFlyerProperties.APP_ID);
        throw null;
    }

    private static List<AFe1mSDK> getMediationNetwork() {
        f43866w = (f43865d + 109) % 128;
        List<AFe1mSDK> listM123530q = C41063f.m123530q(AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP, AFe1mSDK.MANUAL_PURCHASE_VALIDATION, AFe1mSDK.ARS_VALIDATE, AFe1mSDK.PURCHASE_VALIDATE, AFe1mSDK.ADREVENUE);
        int i14 = f43866w + 75;
        f43865d = i14 % 128;
        if (i14 % 2 != 0) {
            return listM123530q;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002e, code lost:
    
        if (r5.length() == 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getMonetizationNetwork(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            int r1 = java.lang.System.identityHashCode(r4)
            r2 = 2080605438(0x7c0384fe, float:2.7315532E36)
            r3 = -2080605426(0xffffffff83fc7b0e, float:-1.4839481E-36)
            java.lang.Object r0 = getMediationNetwork(r0, r2, r3, r1)
            com.appsflyer.AppsFlyerProperties r0 = (com.appsflyer.AppsFlyerProperties) r0
            java.lang.String r1 = "collectAndroidId"
            r2 = 0
            boolean r0 = r0.getBoolean(r1, r2)
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L20
            goto L31
        L20:
            if (r5 == 0) goto L35
            int r0 = com.appsflyer.internal.AFg1oSDK.f43866w
            int r0 = r0 + 119
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1oSDK.f43865d = r0
            int r0 = r5.length()
            if (r0 != 0) goto L31
            goto L35
        L31:
            if (r5 == 0) goto L34
            return r5
        L34:
            return r2
        L35:
            boolean r5 = r4.AFKeystoreWrapper()
            if (r5 == 0) goto L50
            int r5 = com.appsflyer.internal.AFg1oSDK.f43865d
            int r5 = r5 + 35
            int r5 = r5 % 128
            com.appsflyer.internal.AFg1oSDK.f43866w = r5
            java.lang.String r4 = r4.AFInAppEventParameterName()
            int r5 = com.appsflyer.internal.AFg1oSDK.f43865d
            int r5 = r5 + 81
            int r5 = r5 % 128
            com.appsflyer.internal.AFg1oSDK.f43866w = r5
            return r4
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1oSDK.getMonetizationNetwork(java.lang.String):java.lang.String");
    }

    private final void getMediationNetwork(Map<String, Object> map) {
        try {
            long j14 = this.getMonetizationNetwork.getPackageManager().getPackageInfo(this.getMonetizationNetwork.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j14)));
            int i14 = f43865d + OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
            f43866w = i14 % 128;
            if (i14 % 2 != 0) {
                int i15 = 79 / 0;
            }
        } catch (Exception e14) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e14);
        }
    }

    private void getMonetizationNetwork(@NotNull AFh1rSDK aFh1rSDK, String str, String str2, AFb1qSDK aFb1qSDK) throws PackageManager.NameNotFoundException {
        f43866w = (f43865d + 121) % 128;
        Intrinsics.checkNotNullParameter(aFh1rSDK, "");
        Map<String, Object> map = aFh1rSDK.AFAdRevenueData;
        if (aFh1rSDK.getCurrencyIso4217Code() == AFe1mSDK.CONVERSION) {
            int i14 = f43865d + 107;
            f43866w = i14 % 128;
            if (i14 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(map, "");
                toString(map);
                copydefault(map);
                hashCode(map);
                AFa1zSDK.AFAdRevenueData(this.toString, this.component3);
                int i15 = 38 / 0;
            } else {
                Intrinsics.checkNotNullExpressionValue(map, "");
                toString(map);
                copydefault(map);
                hashCode(map);
                AFa1zSDK.AFAdRevenueData(this.toString, this.component3);
            }
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        copy(map);
        component3(map);
        component1((Map<String, ? extends Object>) map);
        getMonetizationNetwork(map, str2);
        getMediationNetwork(new Object[]{this, map, str}, 1763970144, -1763970135, System.identityHashCode(this));
        registerClient(map);
        if (aFb1qSDK != null) {
            aFb1qSDK.getRevenue(map);
        }
    }

    private void getMediationNetwork(@NotNull Map<String, Object> map, boolean z14) {
        f43865d = (f43866w + 29) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.getCurrencyIso4217Code);
        if (z14) {
            f43866w = (f43865d + 83) % 128;
            map.put("platform_extension_v2", this.getRevenue.getMediationNetwork());
        }
        f43865d = (f43866w + 5) % 128;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        Intrinsics.checkNotNullParameter(map, "");
        AFi1pSDK aFi1pSDK = aFg1oSDK.component1.getMediationNetwork;
        AFi1rSDK mediationNetwork = aFi1pSDK != null ? aFi1pSDK.getMediationNetwork() : null;
        if (mediationNetwork != null) {
            map.put("network", mediationNetwork.getCurrencyIso4217Code);
            map.put("ivc", Boolean.valueOf(mediationNetwork.getMediationNetwork()));
            if (!((AppsFlyerProperties) getMediationNetwork(new Object[]{aFg1oSDK}, 2080605438, -2080605426, System.identityHashCode(aFg1oSDK))).getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                int i14 = (f43866w + 109) % 128;
                f43865d = i14;
                String str = mediationNetwork.AFAdRevenueData;
                if (str != null) {
                    int i15 = i14 + 115;
                    f43866w = i15 % 128;
                    if (i15 % 2 != 0) {
                        map.put("operator", str);
                        int i16 = 74 / 0;
                    } else {
                        map.put("operator", str);
                    }
                }
                String str2 = mediationNetwork.getRevenue;
                if (str2 != null) {
                    int i17 = f43866w + 105;
                    f43865d = i17 % 128;
                    if (i17 % 2 != 0) {
                        map.put("carrier", str2);
                        return null;
                    }
                    map.put("carrier", str2);
                    throw null;
                }
            }
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final Long getCurrencyIso4217Code() {
        int i14 = f43866w + 43;
        int i15 = i14 % 128;
        f43865d = i15;
        if (i14 % 2 != 0) {
            Context context = this.toString.getMonetizationNetwork;
            if (context == null) {
                return null;
            }
            int i16 = i15 + 49;
            f43866w = i16 % 128;
            if (i16 % 2 == 0) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    String packageName = context.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "");
                    PackageInfo packageInfo = (PackageInfo) getMediationNetwork(new Object[]{packageManager, packageName}, 1014234820, -1014234818, (int) System.currentTimeMillis());
                    if (packageInfo != null) {
                        Long lValueOf = Long.valueOf(packageInfo.firstInstallTime);
                        f43865d = (f43866w + 47) % 128;
                        return lValueOf;
                    }
                }
                int i17 = f43865d + 51;
                f43866w = i17 % 128;
                if (i17 % 2 != 0) {
                    int i18 = 27 / 0;
                }
                return null;
            }
            context.getPackageManager();
            throw null;
        }
        Context context2 = this.toString.getMonetizationNetwork;
        throw null;
    }

    private static void getMonetizationNetwork(@NotNull Map<String, Object> map, String str) {
        int i14 = f43865d + 117;
        f43866w = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            if (str != null) {
                f43865d = (f43866w + 99) % 128;
                map.put(ULScreensKt.PHONE, str);
            }
            f43866w = (f43865d + 15) % 128;
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1qSDK
    public final void getCurrencyIso4217Code(@NotNull Map<String, Object> map) {
        Object objM122974b;
        int i14 = f43866w + 115;
        f43865d = i14 % 128;
        if (i14 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            String str = this.copy.getCurrencyIso4217Code;
            if (str != null) {
                f43865d = (f43866w + 39) % 128;
                if (map.get("af_deeplink") != null) {
                    int i15 = f43866w + 97;
                    f43865d = i15 % 128;
                    if (i15 % 2 == 0) {
                        AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                        throw null;
                    }
                    AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("isPush", InterfaceC20301b.a.f69438p);
                        map.put("af_deeplink", jSONObject.toString());
                        objM122974b = Result.m122974b(Unit.f159932a);
                    } catch (Throwable th4) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM122974b = Result.m122974b(ResultKt.m122983a(th4));
                    }
                    Throwable thM122977e = Result.m122977e(objM122974b);
                    if (thM122977e != null) {
                        AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "Exception while trying to create JSONObject from pushPayload", thM122977e, false, false, false, false, Constants.SWIPE_MIN_DISTANCE, null);
                    } else {
                        f43866w = (f43865d + 119) % 128;
                    }
                    Result.m122973a(objM122974b);
                }
            }
            this.copy.getCurrencyIso4217Code = null;
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        String str2 = this.copy.getCurrencyIso4217Code;
        throw null;
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFg1oSDK aFg1oSDK = (AFg1oSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i14 = f43865d + 65;
        f43866w = i14 % 128;
        if (i14 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(aFg1oSDK.hashCode.getCurrencyIso4217Code());
            int i15 = 13 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(aFg1oSDK.hashCode.getCurrencyIso4217Code());
        }
        f43865d = (f43866w + 87) % 128;
        return null;
    }

    private void getMediationNetwork(@NotNull Map<String, Object> map, @NotNull String str) throws JSONException {
        int i14 = f43865d + 7;
        f43866w = i14 % 128;
        try {
            if (i14 % 2 == 0) {
                Intrinsics.checkNotNullParameter(map, "");
                Intrinsics.checkNotNullParameter(str, "");
                String strAFAdRevenueData = this.component4.AFAdRevenueData("prev_event_name", (String) null);
                if (strAFAdRevenueData != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("prev_event_timestamp", this.component4.getCurrencyIso4217Code("prev_event_timestamp", -1L));
                    jSONObject.put("prev_event_name", strAFAdRevenueData);
                    map.put("prev_event", jSONObject);
                    f43866w = (f43865d + 27) % 128;
                }
                this.component4.getMediationNetwork("prev_event_name", str);
                this.component4.getMonetizationNetwork("prev_event_timestamp", System.currentTimeMillis());
                return;
            }
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.component4.AFAdRevenueData("prev_event_name", (String) null);
            throw null;
        } catch (Exception e14) {
            AFLogger.afErrorLog("Error while processing previous event.", e14);
        }
    }

    private static String getMonetizationNetwork(AFc1qSDK aFc1qSDK, String str) {
        return (String) getMediationNetwork(new Object[]{aFc1qSDK, str}, 381318279, -381318268, (int) System.currentTimeMillis());
    }

    @NotNull
    private String getMediationNetwork(@NotNull SimpleDateFormat simpleDateFormat) {
        int i14 = f43865d + 113;
        f43866w = i14 % 128;
        if (i14 % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleDateFormat, "");
            String strAFAdRevenueData = this.component4.AFAdRevenueData("appsFlyerFirstInstall", (String) null);
            if (strAFAdRevenueData == null) {
                if (copydefault()) {
                    AFLogger.afDebugLog("AppsFlyer: first launch detected");
                    strAFAdRevenueData = simpleDateFormat.format(new Date());
                } else {
                    f43866w = (f43865d + 11) % 128;
                    strAFAdRevenueData = "";
                }
                this.component4.getMediationNetwork("appsFlyerFirstInstall", strAFAdRevenueData);
            }
            AFg1gSDK.i$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "AppsFlyer: first launch date: " + strAFAdRevenueData, false, 4, null);
            Intrinsics.checkNotNullExpressionValue(strAFAdRevenueData, "");
            return strAFAdRevenueData;
        }
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        this.component4.AFAdRevenueData("appsFlyerFirstInstall", (String) null);
        throw null;
    }

    private static File getCurrencyIso4217Code(String str) {
        int i14 = (f43866w + 97) % 128;
        f43865d = i14;
        if (str != null) {
            int i15 = i14 + 105;
            f43866w = i15 % 128;
            try {
                if (i15 % 2 == 0) {
                    if (StringsKt.m130352t1(str).toString().length() > 0) {
                        f43865d = (f43866w + 107) % 128;
                        return new File(StringsKt.m130352t1(str).toString());
                    }
                } else {
                    StringsKt.m130352t1(str).toString().length();
                    throw null;
                }
            } catch (Throwable th4) {
                AFLogger.afErrorLog(th4.getMessage(), th4);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static String getMediationNetwork(String str) {
        f43866w = (f43865d + 91) % 128;
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            Intrinsics.m123813h(objInvoke, "");
            String str2 = (String) objInvoke;
            f43866w = (f43865d + 43) % 128;
            return str2;
        } catch (Throwable th4) {
            AFLogger.afErrorLog(th4.getMessage(), th4);
            return null;
        }
    }

    private static String getMediationNetwork(File file, String str) {
        return (String) getMediationNetwork(new Object[]{file, str}, -2094417185, 2094417192, (int) System.currentTimeMillis());
    }

    private static boolean getMediationNetwork(File file) {
        return ((Boolean) getMediationNetwork(new Object[]{file}, 1334456290, -1334456289, (int) System.currentTimeMillis())).booleanValue();
    }
}
