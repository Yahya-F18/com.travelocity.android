package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.j */
/* loaded from: classes11.dex */
public class C19557j {

    /* renamed from: a */
    public Context f64817a;

    /* renamed from: b */
    public C19593d f64818b;

    /* renamed from: c */
    public SharedPreferences f64819c;

    public C19557j(@NonNull Context context) {
        this.f64817a = context;
        this.f64819c = PreferenceManager.getDefaultSharedPreferences(context);
        this.f64818b = new C19593d(context, "OTT_DEFAULT_USER");
    }

    /* renamed from: d */
    public static boolean m55205d(@NonNull OTGeolocationModel oTGeolocationModel, @NonNull String str, boolean z14) {
        String str2 = oTGeolocationModel.country;
        String str3 = oTGeolocationModel.state;
        OTLogger.m55341a(3, "IABCCPA_Consent", "bannerLoaded country = " + str2 + " state = " + str3);
        if (!C19598b.m55455u(str2)) {
            OTLogger.m55341a(4, "IABCCPA_Consent", "Initialized location for CCPA = " + str);
            if (OTCCPAGeolocationConstants.f65052CA.equalsIgnoreCase(str) && (!"US".equalsIgnoreCase(str2) || !"CA".equalsIgnoreCase(str3))) {
                return false;
            }
            if (OTCCPAGeolocationConstants.f65053US.equalsIgnoreCase(str) && !"US".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return z14;
    }

    @NonNull
    /* renamed from: a */
    public String m55206a() {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f64817a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        return sharedPreferences.getString("OT_CCPA_CATEGORY_ID", "");
    }

    /* renamed from: b */
    public final void m55207b(@NonNull String str) {
        if (str.equals("1---")) {
            m55210f();
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64817a);
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, str).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(str.charAt(1))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(str.charAt(2))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(str.charAt(3))).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.onetrust.otpublishers.headless.Internal.Preferences.f] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.content.SharedPreferences] */
    /* renamed from: c */
    public void m55208c(@NonNull JSONObject jSONObject) {
        String str;
        boolean z14;
        String strOptString = jSONObject.optString("parentCCPACategory", "");
        String strOptString2 = jSONObject.optString("ccpaGeo", "");
        boolean zOptBoolean = jSONObject.optBoolean("ccpaLspa", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("ccpaExpNotice", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("computeCCPA", false);
        this.f64818b.m55392a().edit().putBoolean("OT_COMPUTE_CCPA_REGION", zOptBoolean3).apply();
        OTGeolocationModel oTGeolocationModel = null;
        if (!zOptBoolean3) {
            m55211g();
            String string = this.f64818b.m55392a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
            if (C19598b.m55455u(strOptString)) {
                str = "Compute CCPA disabled for this template from OneTrust UI";
            } else {
                new C19593d(this.f64817a, "OTT_DEFAULT_USER");
                if (!C19598b.m55455u(string)) {
                    oTGeolocationModel = new OTGeolocationModel();
                    try {
                        JSONObject jSONObject2 = new JSONObject(string);
                        oTGeolocationModel.country = jSONObject2.optString("country");
                        oTGeolocationModel.state = jSONObject2.optString("state");
                    } catch (JSONException e14) {
                        OTLogger.m55341a(6, "GLDataHandler", "error in formatting ott data with err = " + e14.getMessage());
                    }
                }
                if (!OTCCPAGeolocationConstants.ALL.equalsIgnoreCase(strOptString2) && (C19598b.m55455u(strOptString2) || oTGeolocationModel == null || !oTGeolocationModel.compareLocation(strOptString2))) {
                    str = "CCPA string not updated for location " + strOptString2 + " as user's location " + string + " is out of ccpa configured region";
                }
            }
            OTLogger.m55341a(5, "OneTrust", str);
        } else if (!C19598b.m55455u(strOptString)) {
            if (C19598b.m55452r(strOptString, this.f64818b.m55392a().getString("OT_UI_VALID_GROUP_IDS", ""))) {
                Context context = this.f64817a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    oTGeolocationModel = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z14 = true;
                } else {
                    z14 = false;
                }
                new C19846b(context);
                ?? r74 = sharedPreferences;
                if (z14) {
                    r74 = oTGeolocationModel;
                }
                String str2 = r74.getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_USP1_STRING : OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING;
                if (!this.f64819c.contains(str2)) {
                    this.f64819c.edit().putString(str2, "1---").apply();
                    OTLogger.m55341a(4, "IABCCPA_Consent", "CCPA initialized? = " + this.f64819c.contains(str2));
                }
                SharedPreferences.Editor editorEdit = this.f64818b.m55392a().edit();
                editorEdit.putString("OT_CCPA_CATEGORY_ID", strOptString);
                editorEdit.putString("OTT_CCPA_GEOLOCATIONS", strOptString2);
                editorEdit.putBoolean("OTT_EXPLICIT_NOTICE", zOptBoolean2);
                editorEdit.putBoolean("OTT_AGREEMENT_TERMS_APPLIES", zOptBoolean);
                editorEdit.apply();
                m55209e(new C19594e(this.f64817a).m55400a(strOptString) == 1, false);
            } else {
                OTLogger.m55341a(5, "OneTrust", "Invalid CCPA configuration. Please assign SDKs to the CCPA category or its subgroups.");
            }
        }
        if (C19598b.m55455u(m55206a())) {
            return;
        }
        new JSONArray();
        String strM55206a = m55206a();
        try {
            JSONObject jSONObject3 = new JSONObject(this.f64818b.m55392a().getString("OTT_PARENT_GROUPS", ""));
            if (jSONObject3.has(strM55206a)) {
                this.f64818b.m55392a().edit().putString("OTT_CCPA_CUSTOM_GROUP_IDS", jSONObject3.getJSONArray(strM55206a).toString()).apply();
            }
        } catch (JSONException e15) {
            OTLogger.m55341a(6, "IABCCPA_Consent", "Error when CCPA subgroups are fetched, err : " + e15.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0339 A[Catch: JSONException -> 0x02e4, TryCatch #0 {JSONException -> 0x02e4, blocks: (B:89:0x028d, B:90:0x0298, B:92:0x029e, B:94:0x02d9, B:98:0x02e9, B:101:0x02f4, B:103:0x02fc, B:105:0x0302, B:118:0x0339, B:121:0x0358, B:120:0x034d, B:112:0x031d, B:115:0x0333, B:122:0x035c), top: B:146:0x028d }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x034d A[Catch: JSONException -> 0x02e4, TryCatch #0 {JSONException -> 0x02e4, blocks: (B:89:0x028d, B:90:0x0298, B:92:0x029e, B:94:0x02d9, B:98:0x02e9, B:101:0x02f4, B:103:0x02fc, B:105:0x0302, B:118:0x0339, B:121:0x0358, B:120:0x034d, B:112:0x031d, B:115:0x0333, B:122:0x035c), top: B:146:0x028d }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a2  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m55209e(boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19557j.m55209e(boolean, boolean):boolean");
    }

    /* renamed from: f */
    public void m55210f() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f64817a);
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    /* renamed from: g */
    public void m55211g() {
        Context context = this.f64817a;
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
        new C19846b(context);
        if (c19593d.m55392a().getBoolean("OT_GPP_IS_ENABLED", false)) {
            m55210f();
        } else {
            this.f64819c.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }
}
