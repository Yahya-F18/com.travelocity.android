package com.appsflyer.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1lSDK.RunnableC87065;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;

/* loaded from: classes12.dex */
public final class AFe1bSDK extends AFe1sSDK<Boolean> {
    private static volatile boolean component3 = false;
    private final AFc1dSDK areAllFieldsValid;
    private Boolean component1;
    private final AFc1vSDK component2;
    private final AFe1lSDK component4;

    public AFe1bSDK(@NonNull AFc1dSDK aFc1dSDK) {
        super(AFe1mSDK.LOAD_CACHE, new AFe1mSDK[0], "LoadCachedRequests");
        this.component2 = aFc1dSDK.AFInAppEventParameterName();
        this.component4 = aFc1dSDK.copydefault();
        this.areAllFieldsValid = aFc1dSDK;
    }

    public static boolean component3() {
        return component3;
    }

    private static String getRevenue(AFc1rSDK aFc1rSDK) throws NumberFormatException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j14 = Long.parseLong(aFc1rSDK.getMediationNetwork, 10);
        String str = aFc1rSDK.getRevenue;
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("isCachedRequest", InterfaceC20301b.a.f69438p).appendQueryParameter("timeincache", String.valueOf((jCurrentTimeMillis - j14) / 1000)).toString();
        } catch (Exception e14) {
            AFLogger.afErrorLogForExcManagerOnly("Couldn't parse the uri", e14);
            return str;
        }
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1rSDK getCurrencyIso4217Code() throws Exception {
        for (AFc1rSDK aFc1rSDK : this.component2.getRevenue()) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.CACHE;
            StringBuilder sb4 = new StringBuilder("resending request: ");
            sb4.append(aFc1rSDK.getRevenue);
            aFLogger.m35068i(aFg1cSDK, sb4.toString());
            try {
                AFh1mSDK aFh1mSDK = new AFh1mSDK(getRevenue(aFc1rSDK), aFc1rSDK.getMediationNetwork(), aFc1rSDK.getMediationNetwork, aFc1rSDK.getMonetizationNetwork);
                AFe1lSDK aFe1lSDK = this.component4;
                aFe1lSDK.getRevenue.execute(aFe1lSDK.new RunnableC87065(new AFf1vSDK(aFh1mSDK, this.areAllFieldsValid)));
            } catch (Exception e14) {
                AFLogger.INSTANCE.m35064e(AFg1cSDK.QUEUE, "Failed to resend cached request", e14);
            }
        }
        this.component1 = Boolean.TRUE;
        component3 = true;
        return AFe1rSDK.SUCCESS;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getMediationNetwork() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 30000L;
    }
}
