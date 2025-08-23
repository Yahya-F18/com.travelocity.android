package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.C19577d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.gpp.C19846b;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.n */
/* loaded from: classes11.dex */
public class C19561n {

    /* renamed from: a */
    public Context f64824a;

    /* renamed from: b */
    public JSONObject f64825b = new JSONObject();

    /* renamed from: c */
    public JSONObject f64826c = new JSONObject();

    /* renamed from: d */
    public SharedPreferences f64827d;

    /* renamed from: e */
    public C19594e f64828e;

    /* renamed from: f */
    public String f64829f;

    /* renamed from: g */
    public C19546b0 f64830g;

    public C19561n(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        this.f64824a = context;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        this.f64827d = z14 ? sharedPreferencesC19595f : sharedPreferences;
        this.f64828e = new C19594e(context);
        this.f64830g = new C19546b0(context);
    }

    @NonNull
    /* renamed from: a */
    public final String m55226a() throws JSONException {
        String string = this.f64828e.f64930a.m55392a().getString("OTT_PARENT_CHILD_GROUPS", "");
        String string2 = this.f64827d.getString("OTT_CONSENT_STATUS", "");
        String string3 = this.f64828e.f64930a.m55392a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (!C19598b.m55455u(string3)) {
            JSONObject jSONObject3 = new JSONObject(string3);
            if (jSONObject3.has("purposes")) {
                jSONObject = jSONObject3.getJSONObject("purposes");
            }
            if (jSONObject3.has("special_feature_opt_ins")) {
                jSONObject2 = jSONObject3.getJSONObject("special_feature_opt_ins");
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        if (!C19598b.m55455u(string)) {
            jSONObject4 = new JSONObject(string);
        }
        JSONObject jSONObject5 = new JSONObject();
        Iterator<String> itKeys = jSONObject4.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject4.getJSONArray(next);
            JSONArray jSONArray2 = new JSONArray();
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                String string4 = jSONArray.getString(i14);
                if (this.f64828e.m55403d(string4, string2) && m55239n(jSONObject, jSONObject2, string4)) {
                    jSONArray2.put(string4);
                }
            }
            jSONObject5.put(next, jSONArray2);
        }
        return jSONObject5.toString();
    }

    /* renamed from: b */
    public String m55227b(@NonNull String str) {
        JSONObject jSONObject = new JSONObject(this.f64828e.f64930a.m55392a().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    /* renamed from: c */
    public void m55228c(@NonNull C19568u c19568u, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) throws JSONException {
        for (int i14 = 0; i14 < jSONObject2.length(); i14++) {
            String string = jSONObject2.names().getString(i14);
            if (c19568u.m55291z(string)) {
                jSONObject.getJSONObject(c19568u.m55288u(string)).put(C19568u.m55270s(string), jSONObject2.getInt(string));
            }
        }
        OTLogger.m55341a(3, "CustomGroupDetails", "IAB purposes updated : " + jSONObject);
    }

    /* renamed from: d */
    public void m55229d(@NonNull String str, @NonNull String str2, boolean z14, @NonNull OTVendorUtils oTVendorUtils, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z15;
        Context context = this.f64824a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            sharedPreferencesC19595f = null;
            z15 = false;
        }
        if ((z15 ? sharedPreferencesC19595f : sharedPreferences).getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
            if (z15) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                if (C19598b.m55455u(this.f64829f)) {
                    try {
                        this.f64829f = m55226a();
                    } catch (JSONException unused) {
                        OTLogger.m55341a(6, "CustomGroupDetails", "Error on creating valid consent able parent child map.");
                    }
                }
                oTVendorUtils.updateVendorConsentStatusBasedOnCategoryStatus(str, str2, this.f64829f, z14, oTPublishersHeadlessSDK);
                return;
            }
        }
        OTLogger.m55341a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m55230e(@androidx.annotation.NonNull java.lang.String r18, org.json.JSONObject r19, boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19561n.m55230e(java.lang.String, org.json.JSONObject, boolean):void");
    }

    /* renamed from: f */
    public final void m55231f(boolean z14) {
        Context context = this.f64824a;
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
        new C19846b(context);
        PreferenceManager.getDefaultSharedPreferences(this.f64824a).edit().putInt(c19593d.m55392a().getBoolean("OT_GPP_IS_ENABLED", false) ? OTGppKeys.IAB_GPP_GDPRAPPLIES : OTIABTCFKeys.IABTCF_GDPRAPPLIES, z14 ? 1 : 0).apply();
        OTLogger.m55341a(4, "CustomGroupDetails", "Setting gdprApplies value to 0.");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03b6 A[Catch: JSONException -> 0x03e2, TryCatch #1 {JSONException -> 0x03e2, blocks: (B:112:0x03a4, B:130:0x03e7, B:115:0x03b6, B:117:0x03bc, B:119:0x03c2, B:122:0x03cd, B:124:0x03d3, B:126:0x03dd, B:129:0x03e4), top: B:179:0x03a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04e2 A[Catch: JSONException -> 0x04f1, TryCatch #0 {JSONException -> 0x04f1, blocks: (B:140:0x04d5, B:142:0x04e2, B:144:0x04e8, B:148:0x04f4, B:150:0x04fa), top: B:177:0x04d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x053a A[Catch: Exception -> 0x0538, TRY_LEAVE, TryCatch #6 {Exception -> 0x0538, blocks: (B:156:0x0523, B:159:0x0534, B:162:0x053a, B:164:0x0544), top: B:190:0x0523 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x027d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55232g(boolean r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 1492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19561n.m55232g(boolean, boolean):void");
    }

    /* renamed from: h */
    public final void m55233h(boolean z14, boolean z15, @NonNull JSONObject jSONObject, boolean z16) throws JSONException {
        String str;
        boolean z17;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        boolean z18;
        SharedPreferencesC19595f sharedPreferencesC19595f2;
        boolean z19;
        SharedPreferencesC19595f sharedPreferencesC19595f3;
        String str2;
        if (jSONObject.length() > 0) {
            JSONArray jSONArrayNames = jSONObject.getJSONObject("purposes").names();
            JSONArray jSONArrayNames2 = jSONObject.getJSONObject("special_feature_opt_ins").names();
            JSONArray jSONArrayNames3 = jSONObject.getJSONObject("stacks").names();
            String str3 = "purposeLegitimateInterests";
            JSONArray jSONArrayNames4 = jSONObject.getJSONObject("purposeLegitimateInterests").names();
            Context context = this.f64824a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            if (C19573z.m55339y(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                sharedPreferencesC19595f2 = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z18 = true;
            } else {
                z18 = false;
                sharedPreferencesC19595f2 = null;
            }
            if (z18) {
                sharedPreferences = sharedPreferencesC19595f2;
            }
            String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
            OTLogger.m55341a(3, "IABHelper", C19598b.m55455u(string) ? "Vendor List is empty" : "Saved IAB Active Vendor List : " + string);
            JSONObject jSONObject2 = C19598b.m55455u(string) ? new JSONObject() : new JSONObject(string);
            if (z15) {
                str = "OTT_DEFAULT_USER";
            } else {
                Context context2 = this.f64824a;
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                str = "OTT_DEFAULT_USER";
                if (C19573z.m55339y(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    sharedPreferencesC19595f3 = new SharedPreferencesC19595f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z19 = true;
                } else {
                    z19 = false;
                    sharedPreferencesC19595f3 = null;
                }
                if (z19) {
                    sharedPreferences3 = sharedPreferencesC19595f3;
                }
                if (sharedPreferences3.getBoolean("IS_IAB2_TEMPLATE", false)) {
                    if (jSONArrayNames != null && jSONArrayNames.length() > 0) {
                        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
                            jSONObject.getJSONObject("purposes").put(jSONArrayNames.getString(i14), z14 ? 1 : 0);
                        }
                    }
                    if (jSONArrayNames2 != null && jSONArrayNames2.length() > 0) {
                        for (int i15 = 0; i15 < jSONArrayNames2.length(); i15++) {
                            jSONObject.getJSONObject("special_feature_opt_ins").put(jSONArrayNames2.getString(i15), z14 ? 1 : 0);
                        }
                    }
                    if (jSONArrayNames3 != null && jSONArrayNames3.length() > 0) {
                        for (int i16 = 0; i16 < jSONArrayNames3.length(); i16++) {
                            jSONObject.getJSONObject("stacks").put(jSONArrayNames3.getString(i16), z14 ? 1 : 0);
                        }
                    }
                    OTLogger.m55341a(3, "RejectAllFlow", "Is interaction type reject all = " + (!z14) + " , reject all type isRejectObjectToLI = " + z16);
                    if (z14 || z16) {
                        if (jSONArrayNames4 != null && jSONArrayNames4.length() > 0) {
                            int i17 = 0;
                            while (i17 < jSONArrayNames4.length()) {
                                JSONArray jSONArray = jSONArrayNames4;
                                if ("1".equals(jSONArray.getString(i17))) {
                                    str2 = str3;
                                } else {
                                    str2 = str3;
                                    jSONObject.getJSONObject(str2).put(jSONArray.getString(i17), z14 ? 1 : 0);
                                }
                                i17++;
                                jSONArrayNames4 = jSONArray;
                                str3 = str2;
                            }
                        }
                        for (int i18 = 0; i18 < jSONObject2.length(); i18++) {
                            JSONArray jSONArrayNames5 = jSONObject2.names();
                            if (jSONArrayNames5 != null) {
                                if (jSONObject2.getJSONObject(jSONArrayNames5.get(i18).toString()).getInt(OTVendorUtils.CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(jSONArrayNames5.get(i18).toString()).put(OTVendorUtils.CONSENT_TYPE, z14 ? 1 : 0);
                                }
                                if (jSONObject2.getJSONObject(jSONArrayNames5.get(i18).toString()).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(jSONArrayNames5.get(i18).toString()).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, z14 ? 1 : 0);
                                }
                            }
                        }
                    }
                }
            }
            z17 = true;
            m55230e(jSONObject.toString(), jSONObject2, true);
        } else {
            str = "OTT_DEFAULT_USER";
            z17 = true;
        }
        Context context3 = this.f64824a;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("com.onetrust.otpublishers.headless.preference");
        String str4 = str;
        sb4.append(str4);
        SharedPreferences sharedPreferences4 = context3.getSharedPreferences(sb4.toString(), 0);
        if (C19573z.m55339y(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str4, 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            z17 = false;
            sharedPreferencesC19595f = null;
        }
        if (z17) {
            sharedPreferences4 = sharedPreferencesC19595f;
        }
        if (sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
            return;
        }
        m55231f(false);
    }

    /* renamed from: i */
    public final void m55234i(boolean z14, boolean z15, boolean z16) {
        if (!this.f64828e.m55395B() || z15) {
            return;
        }
        if (z14 || z16) {
            SharedPreferences sharedPreferences = this.f64827d;
            JSONObject jSONObjectM55401b = this.f64828e.m55401b();
            if (jSONObjectM55401b != null) {
                try {
                    C19567t.m55259g(new JSONObject(), jSONObjectM55401b, z14 ? "1" : "0");
                    sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", jSONObjectM55401b.toString()).apply();
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "GoogleVendorHelper", "Error in updating google vendor status. Error message : " + e14.getMessage());
                }
            }
        }
    }

    /* renamed from: j */
    public final void m55235j(boolean z14, boolean z15, boolean z16, String str) {
        if (!z16 || C19598b.m55455u(str) || str == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        boolean z17 = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.getInt(next) == 1) {
                z17 = true;
            } else if (jSONObject.getInt(next) == 0) {
                z17 = false;
            }
            if (z15) {
                this.f64830g.m55097i(next, z17);
            } else {
                this.f64830g.m55097i(next, z14);
            }
        }
        this.f64830g.m55096h(str);
    }

    /* renamed from: k */
    public final boolean m55236k(@NonNull C19577d c19577d) {
        try {
            return c19577d.m55352c(this.f64828e.m55411l());
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "error while getting old consent " + e14.getMessage());
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m55237l(java.lang.String r12, @androidx.annotation.NonNull org.json.JSONObject r13, @androidx.annotation.NonNull org.json.JSONObject r14) throws org.json.JSONException {
        /*
            r11 = this;
            com.onetrust.otpublishers.headless.Internal.Helper.j r0 = new com.onetrust.otpublishers.headless.Internal.Helper.j
            android.content.Context r1 = r11.f64824a
            r0.<init>(r1)
            java.lang.String r1 = r0.m55206a()
            boolean r2 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r12)
            if (r2 == 0) goto L17
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            goto L1d
        L17:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r12)
            r12 = r2
        L1d:
            java.util.Iterator r2 = r13.keys()
            r3 = 0
            r4 = r3
        L23:
            boolean r5 = r2.hasNext()
            java.lang.String r6 = "FIRST_TIME_CONSENT_LOG"
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            int r7 = r13.getInt(r5)
            boolean r8 = r12.has(r5)
            r9 = 1
            if (r8 == 0) goto L4a
            int r8 = r12.getInt(r5)
            android.content.SharedPreferences r10 = r11.f64827d
            boolean r6 = r10.getBoolean(r6, r9)
            if (r6 != 0) goto L4a
            if (r8 == r7) goto L51
        L4a:
            r12.put(r5, r7)
            r14.put(r5, r7)
            r4 = r9
        L51:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L23
            if (r7 != r9) goto L5a
            goto L5b
        L5a:
            r9 = r3
        L5b:
            r0.m55209e(r9, r3)
            goto L23
        L5f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "consent values saved as  "
            r13.append(r14)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            r14 = 4
            java.lang.String r0 = "CustomGroupDetails"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r14, r0, r13)
            android.content.SharedPreferences r13 = r11.f64827d
            android.content.SharedPreferences$Editor r13 = r13.edit()
            android.content.SharedPreferences$Editor r13 = r13.putBoolean(r6, r3)
            r13.apply()
            android.content.SharedPreferences r11 = r11.f64827d
            android.content.SharedPreferences$Editor r11 = r11.edit()
            java.lang.String r12 = r12.toString()
            java.lang.String r13 = "OTT_CONSENT_STATUS"
            android.content.SharedPreferences$Editor r11 = r11.putString(r13, r12)
            r11.apply()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19561n.m55237l(java.lang.String, org.json.JSONObject, org.json.JSONObject):boolean");
    }

    /* renamed from: m */
    public final boolean m55238m(@NonNull String str, boolean z14) {
        try {
            if (this.f64828e.m55406g(str)) {
                OTLogger.m55341a(4, "CustomGroupDetails", "Consent not updated for Always Active group : " + str);
                return false;
            }
            this.f64825b.put(str, z14 ? 1 : 0);
            OTLogger.m55341a(3, "CustomGroupDetails", "Consent updated for group : " + str + " with value : " + z14);
            return true;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "error in updating consent status. err = " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: n */
    public boolean m55239n(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        if ((str.startsWith("IAB") || str.startsWith("ISF")) && !jSONObject.has(C19568u.m55270s(str))) {
            return str.startsWith("ISF") && jSONObject2.has(C19568u.m55270s(str));
        }
        return true;
    }

    /* renamed from: o */
    public final boolean m55240o(boolean z14, boolean z15, boolean z16, JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("purposes")) {
            jSONObject2 = jSONObject.getJSONObject("purposes");
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has("special_feature_opt_ins")) {
            jSONObject3 = jSONObject.getJSONObject("special_feature_opt_ins");
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            OTLogger.m55341a(6, "CustomGroupDetails", "No categories found to update");
            return z16;
        }
        int i14 = 0;
        while (true) {
            boolean z17 = true;
            if (i14 >= jSONArray.length()) {
                return true;
            }
            String string = jSONArray.getString(i14);
            if (m55239n(jSONObject2, jSONObject3, string)) {
                if (!z15) {
                    z17 = z14;
                } else if (this.f64828e.m55400a(string) != 1) {
                    z17 = false;
                }
                m55244s(string, z17);
            }
            i14++;
        }
    }

    /* renamed from: p */
    public int m55241p(@NonNull String str) {
        try {
            return this.f64825b.has(str) ? this.f64825b.getInt(str) : this.f64828e.m55400a(str);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e14.getMessage());
            return -1;
        }
    }

    /* renamed from: q */
    public void m55242q() {
        if (this.f64827d.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
            this.f64827d.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
        }
    }

    /* renamed from: r */
    public void m55243r(boolean z14, boolean z15) {
        String string = this.f64827d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        this.f64827d.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string2 = this.f64827d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!this.f64827d.contains("OT_GROUP_ID_OBJECT")) {
            C19573z.m55335u(this.f64828e.m55421v(), this.f64827d);
        }
        String string3 = this.f64827d.getString("OT_GROUP_ID_OBJECT", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!C19598b.m55455u(string3)) {
                jSONObject = new JSONObject(string3);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (!C19598b.m55455u(string)) {
                jSONObject2 = new JSONObject(string);
            }
            JSONObject jSONObject3 = jSONObject2;
            boolean zM55240o = m55240o(z14, z15, false, jSONObject.names(), jSONObject3);
            boolean z16 = !"LIActiveIfLegalBasis".equalsIgnoreCase(new C19593d(this.f64824a, "OTT_DEFAULT_USER").m55392a().getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI"));
            m55234i(z14, z15, z16);
            C19562o.m55247c(z14, z15, this.f64828e);
            m55233h(z14, z15, jSONObject3, z16);
            m55235j(z14, z15, zM55240o, string2);
            m55232g(z15, true);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "error while fetching all categories" + e14.getMessage());
        }
    }

    /* renamed from: s */
    public boolean m55244s(@NonNull String str, boolean z14) {
        boolean z15;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        String str2;
        Context context = this.f64824a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        JSONObject jSONObject = null;
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z15 = true;
        } else {
            z15 = false;
            sharedPreferencesC19595f = null;
        }
        if (z15) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OTT_CONSENT_STATUS", "");
        if (string != null && !C19598b.m55455u(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                JSONObject jSONObject2 = new JSONObject(string.toLowerCase(locale));
                try {
                    if (jSONObject2.has(lowerCase)) {
                        return m55238m(str, z14);
                    }
                } catch (JSONException unused) {
                    jSONObject = jSONObject2;
                    str2 = "error in json parsing for customGroup Value = " + jSONObject;
                    OTLogger.m55341a(4, "OTSPUtils", str2);
                    OTLogger.m55341a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
                    return false;
                }
            } catch (JSONException unused2) {
            }
            OTLogger.m55341a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
            return false;
        }
        str2 = "customGroup Value not set.";
        OTLogger.m55341a(4, "OTSPUtils", str2);
        OTLogger.m55341a(4, "CustomGroupDetails", "Group ID doesn't exist/not allowed to update status for " + str + " groupId.");
        return false;
    }

    /* renamed from: t */
    public int m55245t(@NonNull String str) {
        try {
            if (this.f64826c.has(str)) {
                return this.f64826c.getInt(str);
            }
            return new C19568u(this.f64824a).m55273a(C19568u.m55270s(str), "purposeLegitimateInterests", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, new C19593d(this.f64824a, "OTT_DEFAULT_USER"), false);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Legit Interest " + e14.getMessage());
            return -1;
        }
    }
}
