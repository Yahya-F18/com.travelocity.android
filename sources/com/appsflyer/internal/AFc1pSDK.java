package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public final class AFc1pSDK {
    private static String AFAdRevenueData = "348";
    private final Executor component3;
    public final AFc1kSDK getCurrencyIso4217Code;
    public final AFc1qSDK getMonetizationNetwork;
    public final AFc1iSDK getRevenue;
    private Bundle component1 = null;
    public String getMediationNetwork = "";

    public AFc1pSDK(AFc1iSDK aFc1iSDK, AFc1qSDK aFc1qSDK, AFc1kSDK aFc1kSDK, Executor executor) {
        this.getRevenue = aFc1iSDK;
        this.getMonetizationNetwork = aFc1qSDK;
        this.getCurrencyIso4217Code = aFc1kSDK;
        this.component3 = executor;
    }

    public static boolean AFAdRevenueData(Context context) {
        try {
        } catch (PackageManager.NameNotFoundException e14) {
            AFLogger.INSTANCE.m35064e(AFg1cSDK.PUBLIC_API, "Could not check if app is pre installed", e14);
        }
        return (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 1) != 0;
    }

    public static String component1() {
        StringBuilder sb4 = new StringBuilder("version: 6.17.0 (build ");
        sb4.append(AFAdRevenueData);
        sb4.append(")");
        return sb4.toString();
    }

    public static String getCurrencyIso4217Code() {
        return AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.APP_USER_ID);
    }

    public static String getMediationNetwork() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @NonNull
    public static String getMonetizationNetwork() {
        return "6.17.0";
    }

    @NonNull
    public static String getRevenue() {
        return UUID.randomUUID().toString();
    }

    public final String component2() {
        String string = AppsFlyerProperties.getInstance().getString(AppsFlyerProperties.CHANNEL);
        if (string == null) {
            string = getCurrencyIso4217Code("CHANNEL");
        }
        if (string == null || !string.equals("")) {
            return string;
        }
        return null;
    }

    public final boolean component4() {
        return !this.getCurrencyIso4217Code.getMonetizationNetwork();
    }

    public final String getCurrencyIso4217Code(String str) {
        Object obj;
        try {
            if (this.component1 == null) {
                this.component1 = ((PackageItemInfo) this.getRevenue.getMonetizationNetwork.getPackageManager().getApplicationInfo(this.getRevenue.getMonetizationNetwork.getPackageName(), 128)).metaData;
            }
            Bundle bundle = this.component1;
            if (bundle == null || (obj = bundle.get(str)) == null) {
                return null;
            }
            return obj.toString();
        } catch (Throwable th4) {
            StringBuilder sb4 = new StringBuilder("Could not load manifest metadata!");
            sb4.append(th4.getMessage());
            AFLogger.afErrorLog(sb4.toString(), th4);
            return null;
        }
    }

    public final boolean getMonetizationNetwork(String str, boolean z14) {
        String currencyIso4217Code = getCurrencyIso4217Code(str);
        return currencyIso4217Code != null ? Boolean.parseBoolean(currencyIso4217Code) : z14;
    }

    @SuppressLint({"DiscouragedApi"})
    public final String getRevenue(String str) {
        try {
            int identifier = this.getRevenue.getMonetizationNetwork.getResources().getIdentifier(str, "string", this.getRevenue.getMonetizationNetwork.getPackageName());
            if (identifier != 0) {
                return this.getRevenue.getMonetizationNetwork.getString(identifier);
            }
            return null;
        } catch (Resources.NotFoundException e14) {
            StringBuilder sb4 = new StringBuilder("Could not load string resource!");
            sb4.append(e14.getMessage());
            AFLogger.afErrorLog(sb4.toString(), e14);
            return null;
        }
    }

    public final String AFAdRevenueData() {
        AdvertisingIdData advertisingIdData = this.getCurrencyIso4217Code.component3;
        AFb1mSDK aFb1mSDK = advertisingIdData != null ? new AFb1mSDK(advertisingIdData.advertisingId, advertisingIdData.isLimited) : null;
        if (aFb1mSDK != null) {
            return aFb1mSDK.getMonetizationNetwork;
        }
        return null;
    }

    public final String getCurrencyIso4217Code(Context context) {
        try {
            return new AFb1kSDK(context, this.component3).getRevenue();
        } catch (Throwable th4) {
            AFLogger.INSTANCE.m35067e(AFg1cSDK.PUBLIC_API, "Exception while collecting facebook's attribution ID. ", th4, true, false, false);
            return null;
        }
    }
}
