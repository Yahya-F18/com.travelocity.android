package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expedia.offline.events.ConstantsKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.k */
/* loaded from: classes11.dex */
public class C19558k {
    /* renamed from: a */
    public static int m55212a(@NonNull JSONObject jSONObject, int i14, @NonNull JSONObject jSONObject2, boolean z14, C19568u c19568u, C19593d c19593d) throws JSONException {
        JSONArray jSONArray = jSONObject2.getJSONArray("SubGroups");
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < jSONArray.length(); i17++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i17);
            if (jSONObject3.optString(ConstantsKt.STATUS, "").startsWith("always")) {
                i16++;
                i15++;
            } else {
                String strOptString = jSONObject3.optString("CustomGroupId", "-1");
                int i18 = (!z14 || c19568u == null || c19593d == null) ? jSONObject.has(strOptString) ? jSONObject.getInt(strOptString) : -1 : c19568u.m55273a(C19568u.m55270s(strOptString), "purposeLegitimateInterests", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, c19593d, false);
                if (i18 == 0) {
                    return 0;
                }
                if (i18 < 0) {
                    i16++;
                }
            }
        }
        if (i15 > 0) {
            if (i15 != jSONArray.length()) {
                return 1;
            }
        } else if (i16 != jSONArray.length()) {
            return 1;
        }
        return i14;
    }

    /* renamed from: e */
    public static void m55213e(@NonNull JSONObject jSONObject, @NonNull String str, int i14, int i15, @NonNull Context context) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        if (i15 < 0 || i15 == i14) {
            return;
        }
        jSONObject.put(str, i14);
        OTLogger.m55341a(3, "OneTrust", "setting consent status of " + str + " to " + i14 + "as per status configured for its subgroups");
        OTLogger.m55341a(3, "OTT_CONSENT_STATUS", "Updating SDK status of the parent category.");
        C19546b0 c19546b0 = new C19546b0(context);
        boolean z14 = true;
        if (c19546b0.m55095g(str, i14 == 1)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z14 = false;
                sharedPreferencesC19595f = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            c19546b0.m55096h(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
        }
    }

    /* renamed from: f */
    public static boolean m55214f(JSONObject jSONObject, boolean z14) {
        return jSONObject != null ? jSONObject.getBoolean("PAllowLI") : z14;
    }

    /* renamed from: b */
    public void m55215b(@NonNull String str, boolean z14, JSONObject jSONObject, @NonNull C19593d c19593d, @NonNull Context context) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject(c19593d.m55392a().getString("OTT_CONSENT_STATUS", "{}"));
            JSONArray jSONArray = new JSONObject(str).getJSONArray("Groups");
            boolean zM55214f = m55214f(jSONObject, false);
            if (jSONArray != null && jSONArray.length() > 0) {
                m55217d(jSONArray, jSONObject2, context);
                if (z14 && zM55214f) {
                    m55216c(jSONArray, new C19568u(context), c19593d);
                }
            }
            c19593d.m55392a().edit().putString("OTT_CONSENT_STATUS", jSONObject2.toString()).apply();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while setting default status of parent category,err: " + e14.toString());
        }
    }

    /* renamed from: c */
    public void m55216c(@NonNull JSONArray jSONArray, @NonNull C19568u c19568u, @NonNull C19593d c19593d) throws JSONException {
        try {
            String string = c19593d.m55392a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject = new JSONObject();
            if (!C19598b.m55455u(string)) {
                jSONObject = new JSONObject(string);
            }
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                if (jSONObject2.has("SubGroups")) {
                    String strOptString = jSONObject2.optString("CustomGroupId", "-1");
                    int iM55273a = c19568u.m55273a(C19568u.m55270s(strOptString), "purposeLegitimateInterests", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, c19593d, false);
                    int iM55212a = m55212a(new JSONObject(), iM55273a, jSONObject2, true, c19568u, c19593d);
                    if (jSONObject.has("purposeLegitimateInterests")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("purposeLegitimateInterests");
                        if (iM55273a >= 0 && iM55273a != iM55212a) {
                            jSONObject3.put(C19568u.m55270s(strOptString), iM55212a);
                            jSONObject.put("purposeLegitimateInterests", jSONObject3);
                            OTLogger.m55341a(3, "OneTrust", "setting LI status of " + strOptString + " to " + iM55212a + "as per status configured for its subgroups");
                        }
                    }
                }
            }
            c19593d.m55392a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while setting default LI status of parent category,err: " + e14.toString());
        }
    }

    /* renamed from: d */
    public void m55217d(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, @NonNull Context context) throws JSONException {
        JSONObject jSONObject2;
        int i14 = 0;
        while (i14 < jSONArray.length()) {
            try {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i14);
                if (jSONObject3.has("SubGroups") && jSONObject3.has("CustomGroupId") && !jSONObject3.getString(ConstantsKt.STATUS).contains("always")) {
                    String string = jSONObject3.getString("CustomGroupId");
                    int i15 = jSONObject.getInt(string);
                    jSONObject2 = jSONObject;
                    m55213e(jSONObject2, string, m55212a(jSONObject2, i15, jSONObject3, false, null, null), i15, context);
                } else {
                    jSONObject2 = jSONObject;
                }
                i14++;
                jSONObject = jSONObject2;
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while setting default consent status of parent category,err: " + e14.toString());
                return;
            }
        }
    }
}
