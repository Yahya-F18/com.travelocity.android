package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.c */
/* loaded from: classes11.dex */
public class C19547c {

    /* renamed from: a */
    public Context f64787a;

    public C19547c(@NonNull Context context) {
        this.f64787a = context;
    }

    /* renamed from: d */
    public static void m55098d(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject2) throws JSONException {
        if (str.equals(jSONObject2.optString("CustomGroupId", "")) && "COOKIE".equals(jSONObject2.getString("Type")) && !jSONObject2.getBoolean("IsIabPurpose")) {
            jSONObject.put(str, obj);
        }
    }

    @NonNull
    /* renamed from: a */
    public String m55099a(@NonNull String str, @NonNull JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        OTLogger.m55341a(3, "WebviewConsentHelper", "OTSDK consented group and status = " + str);
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i14);
                    if (jSONObject3.has("SubGroups")) {
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("SubGroups");
                        m55098d(jSONObject2, next, obj, jSONObject3);
                        for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                            m55098d(jSONObject2, next, obj, jSONArray2.getJSONObject(i15));
                        }
                    } else {
                        m55098d(jSONObject2, next, obj, jSONObject3);
                    }
                }
                m55101c(jSONObject2);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "WebviewConsentHelper", "Error on parsing. Error msg = " + e14.getMessage());
            }
        }
        return jSONObject2.toString();
    }

    @NonNull
    /* renamed from: b */
    public final String m55100b(boolean z14) throws JSONException {
        boolean z15;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        String str;
        boolean z16;
        SharedPreferencesC19595f sharedPreferencesC19595f2;
        SharedPreferencesC19595f sharedPreferencesC19595f3;
        boolean z17;
        String str2 = "WebviewConsentHelper";
        JSONObject jSONObject = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64787a);
        try {
            JSONObject preferenceCenterData = new OTPublishersHeadlessSDK(this.f64787a).getPreferenceCenterData();
            if (preferenceCenterData == null) {
                OTLogger.m55341a(5, "WebviewConsentHelper", "Consent for WebView: No app data found, returning empty JSON.");
            } else {
                JSONArray jSONArray = preferenceCenterData.getJSONArray("Groups");
                Context context = this.f64787a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                Boolean bool = Boolean.FALSE;
                if (C19573z.m55339y(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z15 = true;
                } else {
                    z15 = false;
                    sharedPreferencesC19595f = null;
                }
                if (z15) {
                    sharedPreferences = sharedPreferencesC19595f;
                }
                jSONObject.put("groups", m55099a(sharedPreferences.getString("OTT_CONSENT_STATUS", ""), jSONArray).replace("{", "").replace("}", "").replace("\"", ""));
                jSONObject.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                try {
                    if (z14) {
                        Context context2 = this.f64787a;
                        SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        str = "WebviewConsentHelper";
                        if (C19573z.m55339y(new C19593d(context2, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                            sharedPreferencesC19595f2 = new SharedPreferencesC19595f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z16 = true;
                        } else {
                            z16 = false;
                            sharedPreferencesC19595f2 = null;
                        }
                        if (z16) {
                            sharedPreferences3 = sharedPreferencesC19595f2;
                        }
                        long jLongValue = Long.valueOf(sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0")).longValue();
                        TimeZone timeZone = TimeZone.getTimeZone("GMT");
                        SimpleDateFormat simpleDateFormatM55438D = C19598b.m55438D("EEE, dd MMM yyyy HH:mm:ss z");
                        simpleDateFormatM55438D.setTimeZone(timeZone);
                        Date date = new Date();
                        date.setTime(jLongValue);
                        jSONObject.put("consentedDate", simpleDateFormatM55438D.format(date));
                        jSONObject.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                        SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(this.f64787a);
                        String string = defaultSharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                        if (C19598b.m55455u(string)) {
                            string = defaultSharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                        }
                        if (C19598b.m55455u(string)) {
                            string = "";
                        }
                        jSONObject.put("tcString", string);
                        Context context3 = this.f64787a;
                        SharedPreferences sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        if (C19573z.m55339y(new C19593d(context3, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                            sharedPreferencesC19595f3 = new SharedPreferencesC19595f(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z17 = true;
                        } else {
                            sharedPreferencesC19595f3 = null;
                            z17 = false;
                        }
                        new C19846b(context3);
                        if (z17) {
                            sharedPreferences4 = sharedPreferencesC19595f3;
                        }
                        jSONObject.put("gppString", sharedPreferences4.getBoolean("OT_GPP_IS_ENABLED", false) ? defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "") : "");
                    } else {
                        str = "WebviewConsentHelper";
                        jSONObject.put("consentedDate", "");
                        jSONObject.put("addtlString", "");
                        jSONObject.put("gppString", "");
                        jSONObject.put("tcString", "");
                    }
                    str2 = str;
                } catch (JSONException e14) {
                    e = e14;
                    str2 = "WebviewConsentHelper";
                    OTLogger.m55341a(6, str2, "Error on constructing webviewConsentObject. Error msg = " + e.getMessage());
                    String str3 = "var OTExternalConsent = " + jSONObject.toString();
                    OTLogger.m55341a(3, str2, "ConsentForWebView :" + str3);
                    return str3;
                }
            }
        } catch (JSONException e15) {
            e = e15;
        }
        String str32 = "var OTExternalConsent = " + jSONObject.toString();
        OTLogger.m55341a(3, str2, "ConsentForWebView :" + str32);
        return str32;
    }

    /* renamed from: c */
    public void m55101c(@NonNull JSONObject jSONObject) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z14;
        Context context = this.f64787a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z14 = true;
        } else {
            sharedPreferencesC19595f = null;
            z14 = false;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        JSONArray jSONArrayNames = new JSONObject(string).names();
        if (C19596a.m55427c(jSONArrayNames)) {
            return;
        }
        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
            String string2 = jSONArrayNames.getString(i14);
            if (!string2.startsWith("ISPV2") && !string2.startsWith("ISP2V2") && !string2.startsWith("IFEV2") && !string2.startsWith("IFE2V2")) {
                jSONObject.put(string2, 1);
            }
        }
    }
}
