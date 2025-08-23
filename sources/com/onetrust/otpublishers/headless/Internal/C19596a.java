package com.onetrust.otpublishers.headless.Internal;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.a */
/* loaded from: classes11.dex */
public class C19596a {
    /* renamed from: a */
    public static JSONObject m55426a(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getJSONObject(str);
            }
            return null;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "JSONUtils", "getObject failed: " + e14);
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m55427c(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    /* renamed from: d */
    public static boolean m55428d(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    /* renamed from: b */
    public void m55429b(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.optString(str));
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "JSONUtils", "Error in parsing data. key = " + str + "Error message : " + e14.getMessage());
            }
        }
    }
}
