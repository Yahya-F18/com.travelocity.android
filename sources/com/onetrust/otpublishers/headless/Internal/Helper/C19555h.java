package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.activeandroid.annotation.Table;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.h */
/* loaded from: classes11.dex */
public class C19555h {
    /* renamed from: b */
    public static JSONArray m55192b(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray) {
        return jSONObject.has("consentPayload") ? jSONObject.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray;
    }

    /* renamed from: e */
    public static void m55193e(@NonNull String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArrayM55192b = m55192b(jSONObject, jSONArray);
            JSONArray jSONArrayM55192b2 = m55192b(jSONObject2, jSONArray2);
            for (int i14 = 0; i14 < jSONArrayM55192b.length(); i14++) {
                Locale locale = Locale.ENGLISH;
                if (str.toLowerCase(locale).equals(jSONArrayM55192b.getJSONObject(i14).getString(Table.DEFAULT_ID_NAME).toLowerCase(locale))) {
                    jSONArrayM55192b.remove(i14);
                }
                if (str.toLowerCase(locale).equals(jSONArrayM55192b2.getJSONObject(i14).getString(Table.DEFAULT_ID_NAME).toLowerCase(locale))) {
                    jSONArrayM55192b2.remove(i14);
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "exception while removing no toggle purposes from saved Consent data" + e14.toString());
        }
    }

    /* renamed from: f */
    public static void m55194f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull JSONArray jSONArray) throws JSONException {
        if (jSONObject2.has(str)) {
            String string = jSONObject2.getString(str);
            jSONObject2.remove(str);
            if (jSONObject.has(string)) {
                jSONObject.remove(string);
            }
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                if (string.equals(jSONArray.getString(i14))) {
                    jSONArray.remove(i14);
                }
            }
        }
    }

    /* renamed from: g */
    public static boolean m55195g(@NonNull String str) {
        return "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
    }

    /* renamed from: i */
    public static boolean m55196i(JSONObject jSONObject, String str) throws JSONException {
        if (!C19598b.m55455u(str)) {
            try {
                JSONArray jSONArrayNames = new JSONObject(str).names();
                if (jSONArrayNames == null) {
                    return true;
                }
                for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                    jSONObject.put(jSONArrayNames.getString(i14).toLowerCase(), -1);
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "AppDataUtils", "checkAndUpdateConsentMap: " + e14);
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m55197j(@NonNull JSONObject jSONObject, boolean z14) {
        if (jSONObject.optBoolean("IsIabPurpose") && jSONObject.optString(ConstantsKt.STATUS, "").contains("always")) {
            return true;
        }
        return !z14 ? jSONObject.optBoolean("HasConsentOptOut") : jSONObject.optBoolean("HasConsentOptOut") || jSONObject.optBoolean("HasLegIntOptOut");
    }

    @NonNull
    /* renamed from: a */
    public String m55198a(@NonNull C19593d c19593d) {
        String string = c19593d.m55392a().getString("OT_TEMPLATE_TYPE", "");
        return C19598b.m55455u(string) ? "" : string;
    }

    /* renamed from: c */
    public void m55199c(SharedPreferences sharedPreferences, boolean z14, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, boolean z15) throws JSONException {
        if (!z14 || !z15 || C19596a.m55427c(jSONArray)) {
            OTLogger.m55341a(3, "OneTrust", "No changes in purpose toggle configurations found");
            return;
        }
        String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "{}");
        String string2 = sharedPreferences.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "{}");
        String string3 = sharedPreferences.getString("OTT_CONSENTABLE_PARENT_GROUPS", "{}");
        String string4 = sharedPreferences.getString("OTT_CONSENT_LOG_DATA", "{}");
        String string5 = sharedPreferences.getString("OT_CL_DEFAULT_PAYLOAD", "{}");
        try {
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObject2 = new JSONObject(string2);
            JSONArray jSONArray3 = new JSONArray(string3);
            JSONObject jSONObject3 = new JSONObject(string4);
            JSONObject jSONObject4 = new JSONObject(string5);
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                String string6 = jSONArray.getString(i14);
                m55194f(jSONObject, jSONObject2, string6, jSONArray3);
                m55193e(string6, jSONObject3, jSONObject4);
            }
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                String string7 = jSONArray.getString(i15);
                m55194f(jSONObject, jSONObject2, string7, jSONArray3);
                m55200d(string7, jSONObject3);
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("OTT_CONSENT_STATUS", jSONObject.toString());
            editorEdit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject2.toString());
            editorEdit.putString("OTT_PARENT_GROUPS", jSONArray3.toString());
            editorEdit.putString("OTT_CONSENT_LOG_DATA", jSONObject3.toString());
            editorEdit.putString("OT_CL_DEFAULT_PAYLOAD", jSONObject4.toString());
            editorEdit.apply();
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "exception while removing no toggle purposes from saved Data " + e14.toString());
        }
    }

    /* renamed from: d */
    public void m55200d(@NonNull String str, @NonNull JSONObject jSONObject) throws JSONException {
        try {
            JSONArray jSONArrayM55192b = m55192b(jSONObject, new JSONArray());
            for (int i14 = 0; i14 < jSONArrayM55192b.length(); i14++) {
                if (str.equalsIgnoreCase(jSONArrayM55192b.getJSONObject(i14).getString(Table.DEFAULT_ID_NAME))) {
                    jSONArrayM55192b.getJSONObject(i14).put("TransactionType", "OPT_OUT");
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "exception while changing no  LI toggle purposes from saved Consent data" + e14.toString());
        }
    }

    /* renamed from: h */
    public boolean m55201h(@NonNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString("IabType");
        return "IAB2".equalsIgnoreCase(strOptString) || "IAB2V2".equalsIgnoreCase(strOptString);
    }

    /* renamed from: k */
    public boolean m55202k(@NonNull C19593d c19593d) {
        String strM55198a = m55198a(c19593d);
        return "IAB2".equalsIgnoreCase(strM55198a) || "IAB2V2".equalsIgnoreCase(strM55198a);
    }
}
