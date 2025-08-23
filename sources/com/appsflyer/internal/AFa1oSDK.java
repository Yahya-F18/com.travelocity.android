package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.AFe1lSDK.RunnableC87065;
import com.appsflyer.internal.AFf1ySDK;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AFa1oSDK {
    public Intent AFAdRevenueData;
    public final AFc1dSDK areAllFieldsValid;
    public long component3;
    public String[] component4;
    public String getCurrencyIso4217Code;
    public DeepLinkListener getMonetizationNetwork;
    public Map<String, String> getRevenue;

    @NonNull
    public List<List<String>> getMediationNetwork = new ArrayList();

    @NonNull
    public final List<String> component2 = new ArrayList();

    public AFa1oSDK(@NonNull AFc1dSDK aFc1dSDK) {
        this.areAllFieldsValid = aFc1dSDK;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[LOOP:0: B:21:0x0047->B:66:?, LOOP_END, SYNTHETIC] */
    /* renamed from: g_ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m35011g_(android.content.Intent r10, com.appsflyer.internal.AFa1jSDK r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1oSDK.m35011g_(android.content.Intent, com.appsflyer.internal.AFa1jSDK):boolean");
    }

    private static void getCurrencyIso4217Code(String str) {
        AppsFlyerConversionListener appsFlyerConversionListener = ((AFa1tSDK) AFa1tSDK.getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).getCurrencyIso4217Code;
        if (appsFlyerConversionListener != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                appsFlyerConversionListener.onAttributionFailure(str);
            } catch (Throwable th4) {
                AFLogger.afErrorLog(th4.getLocalizedMessage(), th4);
            }
        }
    }

    /* renamed from: h_ */
    private Uri m35012h_(Object obj, Iterator<String> it) throws JSONException {
        while (obj != JSONObject.NULL) {
            if (!it.hasNext()) {
                Uri uri = Uri.parse(obj.toString());
                if (uri == null || uri.getScheme() == null || uri.getHost() == null) {
                    return null;
                }
                return uri;
            }
            try {
                obj = new JSONObject(obj.toString()).get(it.next());
            } catch (JSONException e14) {
                AFLogger.afErrorLogForExcManagerOnly("recursiveSearch error", e14);
                return null;
            }
        }
        return null;
    }

    public final void AFAdRevenueData(String str, DeepLinkResult.Error error) {
        if (this.getMonetizationNetwork == null) {
            getCurrencyIso4217Code(str);
        } else {
            AFLogger.INSTANCE.m35063d(AFg1cSDK.DDL, "Error occurred: ".concat(String.valueOf(str)));
            getRevenue(new DeepLinkResult(null, error));
        }
    }

    /* renamed from: e_ */
    public final void m35013e_(AFa1jSDK aFa1jSDK, Intent intent, Context context) {
        AFc1eSDK aFc1eSDK = (AFc1eSDK) this.areAllFieldsValid;
        if (context != null) {
            aFc1eSDK.AFAdRevenueData.getMonetizationNetwork = context.getApplicationContext();
        }
        if (!m35011g_(intent, aFa1jSDK) && this.getMonetizationNetwork != null && this.areAllFieldsValid.getRevenue().getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) == 0 && !this.areAllFieldsValid.component2().getMediationNetwork("ddl_sent", false)) {
            AFa1pSDK aFa1pSDK = new AFa1pSDK();
            AFe1lSDK aFe1lSDKCopydefault = this.areAllFieldsValid.copydefault();
            aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new RunnableC87065(new AFf1xSDK(aFa1pSDK, this.areAllFieldsValid)));
        }
        this.areAllFieldsValid.component2().getCurrencyIso4217Code("ddl_sent", true);
    }

    /* renamed from: f_ */
    public final void m35014f_(AFa1jSDK aFa1jSDK, Uri uri) {
        AFe1aSDK aFe1aSDK = new AFe1aSDK(this, aFa1jSDK, uri, this.component2);
        AFe1lSDK aFe1lSDKCopydefault = this.areAllFieldsValid.copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new RunnableC87065(aFe1aSDK));
        this.AFAdRevenueData = null;
    }

    public final void getMediationNetwork(Map<String, String> map) {
        if (this.getMonetizationNetwork != null) {
            try {
                try {
                    DeepLink revenue = DeepLink.getRevenue(map);
                    revenue.getCurrencyIso4217Code.put("is_deferred", false);
                    getRevenue(new DeepLinkResult(revenue, null));
                    return;
                } catch (Throwable th4) {
                    getRevenue(new DeepLinkResult(null, null));
                    throw th4;
                }
            } catch (JSONException e14) {
                AFLogger.INSTANCE.m35065e(AFg1cSDK.DDL, "Error occurred", e14, true);
                getRevenue(new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED));
                return;
            }
        }
        AppsFlyerConversionListener appsFlyerConversionListener = ((AFa1tSDK) AFa1tSDK.getMonetizationNetwork(new Object[0], -631580017, 631580017, (int) System.currentTimeMillis())).getCurrencyIso4217Code;
        if (appsFlyerConversionListener != null) {
            try {
                StringBuilder sb4 = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb4.append(map.toString());
                AFLogger.afDebugLog(sb4.toString());
                appsFlyerConversionListener.onAppOpenAttribution(map);
            } catch (Throwable th5) {
                AFLogger.afErrorLog(th5.getLocalizedMessage(), th5);
            }
        }
    }

    public final void getRevenue(DeepLinkResult deepLinkResult) {
        if (this.getMonetizationNetwork == null) {
            AFLogger.INSTANCE.m35063d(AFg1cSDK.DDL, "skipping, no callback registered");
            return;
        }
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1cSDK aFg1cSDK = AFg1cSDK.DDL;
        StringBuilder sb4 = new StringBuilder("Calling onDeepLinking with:\n");
        sb4.append(deepLinkResult.toString());
        aFLogger.m35063d(aFg1cSDK, sb4.toString());
        try {
            this.getMonetizationNetwork.onDeepLinking(deepLinkResult);
        } catch (Throwable th4) {
            AFLogger.afErrorLog(th4.getLocalizedMessage(), th4);
        }
    }

    /* renamed from: i_ */
    public final void m35015i_(AFa1jSDK aFa1jSDK, Uri uri, Uri uri2) {
        if (!aFa1jSDK.getCurrencyIso4217Code("af_deeplink")) {
            String string = uri.toString();
            if (string == null) {
                string = null;
            } else if (string.matches("fb\\d*?://authorize.*") && string.contains("access_token")) {
                int iIndexOf = string.indexOf(63);
                String strSubstring = iIndexOf == -1 ? "" : string.substring(iIndexOf);
                if (strSubstring.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    if (strSubstring.contains("&")) {
                        arrayList = new ArrayList(Arrays.asList(strSubstring.split("&")));
                    } else {
                        arrayList.add(strSubstring);
                    }
                    StringBuilder sb4 = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (str.contains("access_token")) {
                            it.remove();
                        } else {
                            if (sb4.length() != 0) {
                                sb4.append("&");
                            } else if (!str.startsWith("?")) {
                                sb4.append("?");
                            }
                            sb4.append(str);
                        }
                    }
                    string = string.replace(strSubstring, sb4.toString());
                }
            }
            String str2 = this.getCurrencyIso4217Code;
            if (str2 != null && this.getRevenue != null && string.contains(str2)) {
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                Uri.Builder builderBuildUpon2 = Uri.EMPTY.buildUpon();
                for (Map.Entry<String, String> entry : this.getRevenue.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    builderBuildUpon2.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                string = builderBuildUpon.build().toString();
                String encodedQuery = builderBuildUpon2.build().getEncodedQuery();
                Intrinsics.checkNotNullParameter("appended_query_params", "");
                aFa1jSDK.getMonetizationNetwork.put("appended_query_params", encodedQuery);
                AFa1gSDK aFa1gSDK = aFa1jSDK.getMediationNetwork;
                if (aFa1gSDK != null) {
                    aFa1gSDK.getMediationNetwork(aFa1jSDK.getMonetizationNetwork);
                }
            }
            Intrinsics.checkNotNullParameter("af_deeplink", "");
            aFa1jSDK.getMonetizationNetwork.put("af_deeplink", string);
            AFa1gSDK aFa1gSDK2 = aFa1jSDK.getMediationNetwork;
            if (aFa1gSDK2 != null) {
                aFa1gSDK2.getMediationNetwork(aFa1jSDK.getMonetizationNetwork);
            }
        }
        final HashMap map = new HashMap();
        map.put("link", uri.toString());
        if (uri2 != null) {
            map.put("original_link", uri2.toString());
        }
        AFj1iSDK.m35085M_(this.areAllFieldsValid.AFInAppEventType().getMonetizationNetwork, map, uri);
        AFf1ySDK aFf1ySDK = new AFf1ySDK(this.areAllFieldsValid, UUID.randomUUID(), uri);
        if (aFf1ySDK.copy()) {
            Boolean bool = Boolean.TRUE;
            Intrinsics.checkNotNullParameter("isBrandedDomain", "");
            aFa1jSDK.getMonetizationNetwork.put("isBrandedDomain", bool);
            AFa1gSDK aFa1gSDK3 = aFa1jSDK.getMediationNetwork;
            if (aFa1gSDK3 != null) {
                aFa1gSDK3.getMediationNetwork(aFa1jSDK.getMonetizationNetwork);
            }
        }
        if (!aFf1ySDK.equals()) {
            this.areAllFieldsValid.mo35034d().getMediationNetwork(map);
            return;
        }
        aFf1ySDK.component2 = new AFf1ySDK.AFa1ySDK() { // from class: com.appsflyer.internal.AFa1oSDK.5
            @Override // com.appsflyer.internal.AFf1ySDK.AFa1ySDK
            public final void getRevenue(String str3) {
                AFa1oSDK.this.AFAdRevenueData(str3, DeepLinkResult.Error.NETWORK);
            }

            @Override // com.appsflyer.internal.AFf1ySDK.AFa1ySDK
            public final void getRevenue(Map<String, String> map2) {
                for (String str3 : map2.keySet()) {
                    map.put(str3, map2.get(str3));
                }
                AFa1oSDK.this.getMediationNetwork(map);
            }
        };
        AFe1lSDK aFe1lSDKCopydefault = this.areAllFieldsValid.copydefault();
        aFe1lSDKCopydefault.getRevenue.execute(aFe1lSDKCopydefault.new RunnableC87065(aFf1ySDK));
    }
}
