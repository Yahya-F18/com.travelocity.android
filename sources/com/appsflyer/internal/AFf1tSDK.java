package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes12.dex */
public final class AFf1tSDK extends AFf1rSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFKeystoreWrapper = 1;
    private static int AFLogger;
    private final AFg1qSDK AFInAppEventType;
    private final AFc1pSDK copydefault;
    private final String equals;
    private final AFc1iSDK hashCode;
    private static char[] AFInAppEventParameterName = {10790, 10789, 10800, 10806, 10786, 10791, 10805, 10788, 10810};
    private static char registerClient = 8141;

    public AFf1tSDK(@NonNull String str, @NonNull AFc1dSDK aFc1dSDK) {
        super(new AFg1wSDK(), aFc1dSDK, str);
        this.copydefault = aFc1dSDK.getRevenue();
        this.hashCode = aFc1dSDK.AFInAppEventType();
        this.equals = str;
        this.AFInAppEventType = aFc1dSDK.component3();
    }

    public static /* synthetic */ Object AFAdRevenueData(Object[] objArr, int i14, int i15, int i16) {
        return getRevenue(objArr);
    }

    /* renamed from: a */
    private static void m35060a(byte b14, String str, int i14, Object[] objArr) {
        int i15;
        char[] charArray = str != null ? str.toCharArray() : str;
        AFk1mSDK aFk1mSDK = new AFk1mSDK();
        char[] cArr = AFInAppEventParameterName;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            for (int i16 = 0; i16 < length; i16++) {
                cArr2[i16] = (char) (cArr[i16] ^ (-374623853307093042L));
            }
            cArr = cArr2;
        }
        char c14 = (char) ((-374623853307093042L) ^ registerClient);
        char[] cArr3 = new char[i14];
        if (i14 % 2 != 0) {
            int i17 = $10 + 67;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                i15 = i14 + 123;
                cArr3[i15] = (char) (charArray[i15] - b14);
            } else {
                i15 = i14 - 1;
                cArr3[i15] = (char) (charArray[i15] - b14);
            }
        } else {
            i15 = i14;
        }
        if (i15 > 1) {
            aFk1mSDK.AFAdRevenueData = 0;
            $11 = ($10 + 113) % 128;
            while (true) {
                int i18 = aFk1mSDK.AFAdRevenueData;
                if (i18 >= i15) {
                    break;
                }
                char c15 = charArray[i18];
                aFk1mSDK.getMonetizationNetwork = c15;
                char c16 = charArray[i18 + 1];
                aFk1mSDK.getCurrencyIso4217Code = c16;
                if (c15 == c16) {
                    cArr3[i18] = (char) (c15 - b14);
                    cArr3[i18 + 1] = (char) (c16 - b14);
                } else {
                    int i19 = c15 / c14;
                    aFk1mSDK.getMediationNetwork = i19;
                    int i24 = c15 % c14;
                    aFk1mSDK.component1 = i24;
                    int i25 = c16 / c14;
                    aFk1mSDK.getRevenue = i25;
                    int i26 = c16 % c14;
                    aFk1mSDK.component2 = i26;
                    if (i24 == i26) {
                        $11 = ($10 + 83) % 128;
                        int i27 = ((i19 + c14) - 1) % c14;
                        aFk1mSDK.getMediationNetwork = i27;
                        int i28 = ((i25 + c14) - 1) % c14;
                        aFk1mSDK.getRevenue = i28;
                        cArr3[i18] = cArr[(i27 * c14) + i24];
                        cArr3[i18 + 1] = cArr[(i28 * c14) + i26];
                    } else if (i19 == i25) {
                        int i29 = ((i24 + c14) - 1) % c14;
                        aFk1mSDK.component1 = i29;
                        int i34 = ((i26 + c14) - 1) % c14;
                        aFk1mSDK.component2 = i34;
                        cArr3[i18] = cArr[(i19 * c14) + i29];
                        cArr3[i18 + 1] = cArr[(i25 * c14) + i34];
                        $11 = ($10 + 69) % 128;
                    } else {
                        cArr3[i18] = cArr[(i19 * c14) + i26];
                        cArr3[i18 + 1] = cArr[(i25 * c14) + i24];
                    }
                }
                aFk1mSDK.AFAdRevenueData = i18 + 2;
            }
        }
        $10 = ($11 + 33) % 128;
        int i35 = 0;
        while (i35 < i14) {
            int i36 = $11 + 67;
            $10 = i36 % 128;
            if (i36 % 2 != 0) {
                cArr3[i35] = (char) (cArr3[i35] ^ 31812);
                i35 += 84;
            } else {
                cArr3[i35] = (char) (cArr3[i35] ^ 13722);
                i35++;
            }
        }
        objArr[0] = new String(cArr3);
    }

    private void copy() {
        AFc1qSDK aFc1qSDK;
        boolean z14;
        int i14 = AFLogger + 101;
        AFKeystoreWrapper = i14 % 128;
        if (i14 % 2 == 0) {
            aFc1qSDK = this.copy;
            z14 = false;
        } else {
            aFc1qSDK = this.copy;
            z14 = true;
        }
        aFc1qSDK.getCurrencyIso4217Code("sentRegisterRequestToAF", z14);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        AFLogger = (AFKeystoreWrapper + 81) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void component3(AFh1rSDK aFh1rSDK) {
        int i14 = AFKeystoreWrapper + OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED;
        AFLogger = i14 % 128;
        if (i14 % 2 != 0) {
            this.copydefault.AFAdRevenueData();
            throw null;
        }
        String strAFAdRevenueData = this.copydefault.AFAdRevenueData();
        if (strAFAdRevenueData != null) {
            AFLogger = (AFKeystoreWrapper + 103) % 128;
            aFh1rSDK.getMediationNetwork("advertiserId", strAFAdRevenueData);
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        int i14 = AFKeystoreWrapper + 95;
        int i15 = i14 % 128;
        AFLogger = i15;
        boolean z14 = !(i14 % 2 == 0);
        int i16 = i15 + 73;
        AFKeystoreWrapper = i16 % 128;
        if (i16 % 2 != 0) {
            return z14;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getCurrencyIso4217Code(AFh1rSDK aFh1rSDK) {
        AFLogger = (AFKeystoreWrapper + 1) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getMediationNetwork(AFh1rSDK aFh1rSDK) {
        AFKeystoreWrapper = (AFLogger + 103) % 128;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getMonetizationNetwork(AFh1rSDK aFh1rSDK) {
        int i14 = AFLogger + 21;
        AFKeystoreWrapper = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final void getRevenue() {
        super.getRevenue();
        ResponseNetwork responseNetwork = ((AFe1dSDK) this).component1;
        if (responseNetwork != null) {
            AFKeystoreWrapper = (AFLogger + 11) % 128;
            if (responseNetwork.isSuccessful()) {
                int i14 = AFLogger + 117;
                AFKeystoreWrapper = i14 % 128;
                if (i14 % 2 != 0) {
                    copy();
                } else {
                    copy();
                    throw null;
                }
            }
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void AFAdRevenueData(AFh1rSDK aFh1rSDK) {
        int i14 = AFKeystoreWrapper + 57;
        AFLogger = i14 % 128;
        if (i14 % 2 != 0) {
            super.AFAdRevenueData(aFh1rSDK);
            Context context = this.hashCode.getMonetizationNetwork;
            throw null;
        }
        super.AFAdRevenueData(aFh1rSDK);
        Context context2 = this.hashCode.getMonetizationNetwork;
        AFa1tSDK aFa1tSDK = (AFa1tSDK) AFa1tSDK.getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis());
        if (context2 == null) {
            throw new IllegalStateException("Context is not provided, can't send register request");
        }
        if (aFa1tSDK.getMediationNetwork()) {
            AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
            throw new IllegalStateException("CustomerUserId not set, register is not sent");
        }
        PackageManager packageManager = context2.getPackageManager();
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            aFh1rSDK.getMediationNetwork("app_version_code", Integer.toString(packageInfo.versionCode));
            aFh1rSDK.getMediationNetwork("app_version_name", packageInfo.versionName);
            aFh1rSDK.getMediationNetwork("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
            aFh1rSDK.getMediationNetwork("installDate", AFa1tSDK.getRevenue(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
            AFKeystoreWrapper = (AFLogger + 37) % 128;
        } catch (Throwable th4) {
            AFLogger.afErrorLog("Exception while collecting application version info.", th4);
        }
        this.AFInAppEventType.AFAdRevenueData(aFh1rSDK.AFAdRevenueData);
        aFh1rSDK.AFAdRevenueData.remove("ivc");
        String revenue = AFa1tSDK.getRevenue();
        if (revenue != null) {
            aFh1rSDK.getMediationNetwork("appUserId", revenue);
        }
        try {
            aFh1rSDK.getMediationNetwork("model", Build.MODEL);
            Object[] objArr = new Object[1];
            m35060a((byte) (124 - TextUtils.lastIndexOf("", '0', 0)), "\u0006\u0003\u0007\u0006㙻", 5 - TextUtils.indexOf("", "", 0), objArr);
            aFh1rSDK.getMediationNetwork(((String) objArr[0]).intern(), Build.BRAND);
        } catch (Throwable th5) {
            AFLogger.afErrorLog("Exception while collecting device brand and model.", th5);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            int i15 = AFKeystoreWrapper + 75;
            AFLogger = i15 % 128;
            if (i15 % 2 != 0) {
                aFh1rSDK.getMediationNetwork(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, InterfaceC20301b.a.f69438p);
                int i16 = 86 / 0;
            } else {
                aFh1rSDK.getMediationNetwork(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, InterfaceC20301b.a.f69438p);
            }
        }
        AFb1mSDK aFb1mSDKM35029k_ = AFb1jSDK.m35029k_(context2.getContentResolver());
        if (aFb1mSDKM35029k_ != null) {
            int i17 = AFLogger + 113;
            AFKeystoreWrapper = i17 % 128;
            if (i17 % 2 == 0) {
                aFh1rSDK.getMediationNetwork("amazon_aid", aFb1mSDKM35029k_.getMonetizationNetwork);
                aFh1rSDK.getMediationNetwork("amazon_aid_limit", String.valueOf(aFb1mSDKM35029k_.getMediationNetwork));
                throw null;
            }
            aFh1rSDK.getMediationNetwork("amazon_aid", aFb1mSDKM35029k_.getMonetizationNetwork);
            aFh1rSDK.getMediationNetwork("amazon_aid_limit", String.valueOf(aFb1mSDKM35029k_.getMediationNetwork));
        }
        aFh1rSDK.getMediationNetwork("devkey", ((AFe1dSDK) this).component3.getMediationNetwork());
        aFh1rSDK.getMediationNetwork("uid", AFb1iSDK.getRevenue(this.copydefault.getMonetizationNetwork));
        aFh1rSDK.getMediationNetwork("af_gcm_token", this.equals);
        aFh1rSDK.getMediationNetwork("launch_counter", Integer.toString(this.copy.AFAdRevenueData("appsFlyerCount", 0)));
        aFh1rSDK.getMediationNetwork("sdk", Integer.toString(Build.VERSION.SDK_INT));
        String strComponent2 = this.copydefault.component2();
        if (strComponent2 != null) {
            AFKeystoreWrapper = (AFLogger + 19) % 128;
            aFh1rSDK.getMediationNetwork(AppsFlyerProperties.CHANNEL, strComponent2);
        }
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        int i14 = AFLogger + 53;
        AFKeystoreWrapper = i14 % 128;
        if (i14 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    public final void getRevenue(AFh1rSDK aFh1rSDK) {
        AFAdRevenueData(new Object[]{this, aFh1rSDK}, 2011239149, -2011239149, System.identityHashCode(this));
    }
}
