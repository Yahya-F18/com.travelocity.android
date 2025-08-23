package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.d0 */
/* loaded from: classes11.dex */
public class C19550d0 {

    /* renamed from: a */
    public Context f64795a;

    /* renamed from: b */
    public C19593d f64796b;

    /* renamed from: c */
    public C19552e0 f64797c;

    public C19550d0(@NonNull Context context) {
        this.f64795a = context;
        this.f64796b = new C19593d(context, "OTT_DEFAULT_USER");
        this.f64797c = new C19552e0(context);
    }

    /* renamed from: b */
    public static void m55119b(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject3, @NonNull JSONObject jSONObject4) throws JSONException {
        if ((!(jSONObject.optString("userConsentStatus").equals("ACTIVE") && jSONObject.optString("transactionType").equals("OPT_OUT")) && jSONObject.optString("userConsentStatus").equals("ACTIVE") && jSONObject.optString("transactionType").equals("ACTIVE")) ? !jSONObject4.optString("userConsentStatus").equals(jSONObject4.optString("transactionType")) : false) {
            jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
            jSONObject3.put("OptionId", jSONObject4.optString("id"));
            jSONObject3.put("TransactionType", jSONObject4.optString("userConsentStatus").equals("OPT_IN") ? "OPT_IN" : "OPT_OUT");
            jSONArray.put(jSONObject3);
            return;
        }
        if (!jSONObject.optString("userConsentStatus").equals("ACTIVE") || jSONObject2.getString("TransactionType").equals("CHANGE_PREFERENCES")) {
            return;
        }
        jSONObject2.put("TransactionType", "CONFIRMED");
        if (jSONObject4.getString("userConsentStatus").equals("OPT_IN")) {
            jSONArray2.put(jSONObject4.optString("id"));
        }
    }

    /* renamed from: a */
    public JSONArray m55120a() {
        String string = this.f64796b.m55392a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        String string2 = this.f64796b.m55392a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        String string3 = this.f64796b.m55392a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            m55123e(new JSONObject(string), new JSONObject(string2), new JSONObject(string3), jSONArray);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "UCPConsentLoggingData", "Error in fetching saved ucp data :" + e14.getMessage());
        }
        OTLogger.m55341a(3, "UCPConsentLoggingData", "UCP consent payload :" + jSONArray);
        return jSONArray;
    }

    /* renamed from: c */
    public void m55121c(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str, @NonNull String str2, @NonNull String str3) throws JSONException {
        if (jSONObject3.optString("userConsentStatus").equals(jSONObject3.optString("transactionType"))) {
            return;
        }
        jSONObject2.put("TopicId", str);
        jSONObject2.put("TransactionType", str2);
        jSONObject.put("TransactionType", str3);
    }

    /* renamed from: d */
    public void m55122d(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str, @NonNull JSONArray jSONArray) throws JSONException {
        C19550d0 c19550d0;
        JSONObject jSONObject4;
        String str2;
        String str3;
        int i14 = 0;
        while (i14 < jSONObject.length()) {
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(jSONObject.getJSONObject(jSONObject.names().get(i14).toString()).optString("purposeTopicId"));
            String strOptString = jSONObjectOptJSONObject.optString("id");
            if (jSONObjectOptJSONObject.optString("purposeId").equals(str)) {
                if ((jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("OPT_OUT") && jSONObjectOptJSONObject.optString("transactionType").equals("OPT_IN")) || (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("OPT_OUT") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_IN"))) {
                    jSONObject5.put("TopicId", strOptString);
                    jSONObject2.put("TransactionType", "CONFIRMED");
                    c19550d0 = this;
                    jSONObject4 = jSONObject2;
                } else {
                    if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("ACTIVE") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_IN")) {
                        str2 = "OPT_IN";
                        str3 = "CHANGE_PREFERENCES";
                        c19550d0 = this;
                        jSONObject4 = jSONObject2;
                    } else {
                        c19550d0 = this;
                        JSONObject jSONObject6 = jSONObject2;
                        if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("ACTIVE") && jSONObjectOptJSONObject.optString("userConsentStatus").equals("OPT_OUT")) {
                            str2 = "OPT_OUT";
                            str3 = "CHANGE_PREFERENCES";
                            jSONObject4 = jSONObject6;
                        } else {
                            jSONObject4 = jSONObject6;
                        }
                    }
                    c19550d0.m55121c(jSONObject4, jSONObject5, jSONObjectOptJSONObject, strOptString, str2, str3);
                }
                if (!jSONObject5.toString().equals("{}")) {
                    jSONArray.put(jSONObject5);
                }
            } else {
                c19550d0 = this;
                jSONObject4 = jSONObject2;
            }
            i14++;
            this = c19550d0;
            jSONObject2 = jSONObject4;
        }
        jSONObject2.put("Preferences", jSONArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014e A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55123e(@androidx.annotation.NonNull org.json.JSONObject r21, @androidx.annotation.NonNull org.json.JSONObject r22, @androidx.annotation.NonNull org.json.JSONObject r23, @androidx.annotation.NonNull org.json.JSONArray r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19550d0.m55123e(org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, org.json.JSONArray):void");
    }

    /* renamed from: f */
    public final boolean m55124f(@NonNull String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        boolean zM55125g;
        int i14 = jSONObject.getInt("status");
        int iM55182u = this.f64797c.m55182u(str);
        if (i14 != iM55182u) {
            jSONObject.put("status", iM55182u);
            zM55125g = true;
        } else {
            zM55125g = false;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("topics");
        if (!C19596a.m55428d(jSONObject3)) {
            JSONArray jSONArrayNames = jSONObject3.names();
            for (int i15 = 0; i15 < jSONObject3.length(); i15++) {
                String string = jSONArrayNames.getString(i15);
                int i16 = jSONObject3.getInt(string);
                int iM55163a = this.f64797c.m55163a(string, str);
                if (i16 != iM55163a) {
                    jSONObject3.put(string, iM55163a);
                    zM55125g = true;
                }
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("custom_preferences");
        if (!C19596a.m55428d(jSONObject4)) {
            for (int i17 = 0; i17 < jSONObject4.length(); i17++) {
                String string2 = jSONObject4.names().getString(i17);
                zM55125g = m55125g(str, zM55125g, string2, jSONObject4.getJSONObject(string2));
            }
        }
        if (zM55125g) {
            jSONObject2.put(str, jSONObject);
        }
        return zM55125g;
    }

    /* renamed from: g */
    public final boolean m55125g(@NonNull String str, boolean z14, @NonNull String str2, @NonNull JSONObject jSONObject) throws JSONException {
        for (int i14 = 0; i14 < jSONObject.length(); i14++) {
            String string = jSONObject.names().getString(i14);
            int i15 = jSONObject.getInt(string);
            int iM55164b = this.f64797c.m55164b(string, str, str2);
            if (i15 != iM55164b) {
                jSONObject.put(string, iM55164b);
                z14 = true;
            }
        }
        return z14;
    }
}
