package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AFh1ySDK {
    public static void getCurrencyIso4217Code(String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("appsflyerKey")) {
                    jSONObject.put("appsflyerKey", getMediationNetwork(jSONObject.getString("appsflyerKey")));
                }
                if (jSONObject.has("tcstring")) {
                    jSONObject.put("tcstring", "tcstring");
                }
                if (jSONObject.has("referrer")) {
                    jSONObject.put("referrer", "referrer");
                }
                if (jSONObject.has("pia_token")) {
                    jSONObject.put("pia_token", "pia_token");
                }
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1cSDK aFg1cSDK = AFg1cSDK.OTHER;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str);
                sb4.append(jSONObject);
                aFLogger.m35068i(aFg1cSDK, sb4.toString());
            } catch (JSONException e14) {
                AFLogger.INSTANCE.m35064e(AFg1cSDK.OTHER, "Not able to log the payload", e14);
            }
        }
    }

    private static String getMediationNetwork(String str) {
        StringBuilder sb4 = new StringBuilder();
        for (int i14 = 0; i14 < str.length(); i14++) {
            if (i14 == 0 || i14 == str.length() - 1) {
                sb4.append(str.charAt(i14));
            } else {
                sb4.append("*");
            }
        }
        return sb4.toString();
    }
}
