package com.onetrust.otpublishers.headless.Internal.Helper;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.a */
/* loaded from: classes11.dex */
public class C19543a {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0013 A[PHI: r1
  0x0013: PHI (r1v8 java.lang.String) = (r1v2 java.lang.String), (r1v10 java.lang.String) binds: [B:8:0x001e, B:5:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m55081c(@androidx.annotation.NonNull android.content.Context r1, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Internal.Preferences.C19593d r2, @androidx.annotation.NonNull org.json.JSONObject r3) {
        /*
            com.onetrust.otpublishers.headless.Internal.Preferences.e r0 = new com.onetrust.otpublishers.headless.Internal.Preferences.e
            r0.<init>(r1)
            boolean r1 = r0.m55397D()
            if (r1 == 0) goto L18
            java.lang.String r1 = "Iab2V2Data"
            boolean r0 = r3.has(r1)
            if (r0 == 0) goto L21
        L13:
            org.json.JSONObject r1 = r3.optJSONObject(r1)
            goto L22
        L18:
            java.lang.String r1 = "IabV2Data"
            boolean r0 = r3.has(r1)
            if (r0 == 0) goto L21
            goto L13
        L21:
            r1 = 0
        L22:
            if (r1 == 0) goto L45
            java.lang.String r3 = "vendorListVersion"
            boolean r0 = r1.has(r3)
            if (r0 == 0) goto L45
            java.lang.String r1 = r1.optString(r3)
            int r1 = java.lang.Integer.parseInt(r1)
            android.content.SharedPreferences r2 = r2.m55392a()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = "OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION"
            android.content.SharedPreferences$Editor r1 = r2.putInt(r3, r1)
            r1.apply()
        L45:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19543a.m55081c(android.content.Context, com.onetrust.otpublishers.headless.Internal.Preferences.d, org.json.JSONObject):void");
    }

    /* renamed from: f */
    public static void m55082f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) throws JSONException {
        String str2;
        OTLogger.m55341a(2, "VendorUtils", "getting details of " + str + "from GVL");
        JSONArray jSONArray = new JSONArray();
        if (str.equals("legIntPurposes") || str.equals("flexiblePurposes")) {
            OTLogger.m55341a(2, "VendorUtils", "contains legIntPurposes/flexiblePurposes details");
            str2 = "purposes";
        } else {
            str2 = str;
        }
        for (int i14 = 0; i14 < jSONObject2.getJSONArray(str).length(); i14++) {
            jSONArray.put(jSONObject.getJSONObject(str2).get(jSONObject2.getJSONArray(str).get(i14).toString()));
        }
        jSONObject2.put(str, jSONArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject m55083a(@androidx.annotation.NonNull android.content.Context r20, int r21, @androidx.annotation.NonNull org.json.JSONObject r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19543a.m55083a(android.content.Context, int, org.json.JSONObject):org.json.JSONObject");
    }

    @NonNull
    /* renamed from: b */
    public JSONObject m55084b(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", str);
        jSONObject2.put("name", str2);
        jSONObject.put(str, jSONObject2);
        return jSONObject;
    }

    /* renamed from: d */
    public void m55085d(@NonNull C19594e c19594e, @NonNull JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            JSONObject jSONObject6 = jSONArray.getJSONObject(i14);
            if (jSONObject6.getBoolean("IsIabPurpose")) {
                String strM55270s = C19568u.m55270s(jSONObject6.optString("CustomGroupId", "-1"));
                String string = jSONObject6.getString("Type");
                String string2 = jSONObject6.getString("GroupName");
                if (string.equals("IAB2_PURPOSE") || string.equals("IAB2V2_PURPOSE")) {
                    jSONObject4 = m55084b(jSONObject4, strM55270s, string2);
                }
                if (string.equals("IAB2_FEATURE") || string.equals("IAB2V2_FEATURE")) {
                    jSONObject2 = m55084b(jSONObject2, strM55270s, string2);
                }
                if (string.equals("IAB2_SPL_PURPOSE") || string.equals("IAB2V2_SPL_PURPOSE")) {
                    jSONObject5 = m55084b(jSONObject5, strM55270s, string2);
                }
                if (string.equals("IAB2_SPL_FEATURE") || string.equals("IAB2V2_SPL_FEATURE")) {
                    jSONObject3 = m55084b(jSONObject3, strM55270s, string2);
                }
            }
        }
        jSONObject.put("features", jSONObject2);
        jSONObject.put("purposes", jSONObject4);
        jSONObject.put("specialFeatures", jSONObject3);
        jSONObject.put("specialPurposes", jSONObject5);
        c19594e.f64930a.m55392a().edit().putString("OT_IAB_PURPOSES_TRANSLATED", jSONObject.toString()).apply();
    }

    /* renamed from: e */
    public void m55086e(JSONObject jSONObject, @NonNull C19594e c19594e) throws JSONException {
        if (jSONObject.length() == 0) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("Groups");
            if (C19596a.m55427c(jSONArray)) {
                return;
            }
            m55085d(c19594e, jSONArray);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "VendorUtils", "error while constructing IAB purposes object, err:" + e14.toString());
        }
    }

    /* renamed from: g */
    public boolean m55087g(@NonNull JSONObject jSONObject) {
        if (jSONObject.isNull("LegIntSettings") || !jSONObject.getJSONObject("LegIntSettings").has("PAllowLI")) {
            return true;
        }
        return jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
    }
}
