package com.appsflyer.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class AFf1bSDK implements AFf1cSDK {

    @NotNull
    private final AppsFlyerProperties AFAdRevenueData;

    @NotNull
    private final Context getMonetizationNetwork;

    public AFf1bSDK(@NotNull Context context, @NotNull AppsFlyerProperties appsFlyerProperties) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(appsFlyerProperties, "");
        this.getMonetizationNetwork = context;
        this.AFAdRevenueData = appsFlyerProperties;
    }

    @Override // com.appsflyer.internal.AFf1cSDK
    public final AFg1zSDK getMediationNetwork() {
        String string;
        if (!Boolean.parseBoolean(this.AFAdRevenueData.getString(AppsFlyerProperties.ENABLE_TCF_DATA_COLLECTION))) {
            return null;
        }
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.getMonetizationNetwork);
            int i14 = defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1);
            int i15 = defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1);
            int i16 = defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1);
            int i17 = defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1);
            String str = "";
            if (i14 == 1 && (string = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "")) != null) {
                Intrinsics.checkNotNullExpressionValue(string, "");
                str = string;
            }
            return new AFg1zSDK(i16, i14, i15, i17, str);
        } catch (Exception e14) {
            AFg1gSDK.e$default(AFLogger.INSTANCE, AFg1cSDK.DMA, "TCF data collection exception", e14, false, false, false, false, Constants.SWIPE_MIN_DISTANCE, null);
            return null;
        }
    }
}
