package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.v */
/* loaded from: classes11.dex */
public class C19569v {

    /* renamed from: a */
    public final SharedPreferences f64845a;

    /* renamed from: b */
    public final Context f64846b;

    /* renamed from: c */
    public final C19594e f64847c;

    /* renamed from: d */
    public final C19593d f64848d;

    public C19569v(@NonNull Context context) {
        this.f64846b = context;
        this.f64847c = new C19594e(context);
        this.f64848d = new C19593d(context, "OTT_DEFAULT_USER");
        this.f64845a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* renamed from: a */
    public static int m55292a(String str, int i14, int i15) {
        if (str == null || C19598b.m55455u(str) || i14 <= 0 || i14 > i15) {
            return 0;
        }
        return Integer.parseInt(String.valueOf(str.charAt(i14 - 1)));
    }

    /* renamed from: e */
    public static void m55293e(String str, JSONObject jSONObject, int i14, int i15, int i16) throws JSONException {
        while (i14 <= i16) {
            jSONObject.put(String.valueOf(i14), m55292a(str, i14, i15));
            i14++;
        }
    }

    /* renamed from: f */
    public static void m55294f(@NonNull JSONObject jSONObject, @NonNull SharedPreferences.Editor editor, @NonNull String str, @NonNull String str2) {
        if (jSONObject.has(str)) {
            editor.putString(str2, jSONObject.getString(str));
        }
    }

    /* renamed from: h */
    public static boolean m55295h(String str, int i14, @NonNull JSONObject jSONObject, int i15, @NonNull String str2) throws JSONException {
        int iM55292a;
        int iOptInt = jSONObject.optInt(str2, -1);
        if (iOptInt < 0 || (iM55292a = m55292a(str, i15, i14)) == iOptInt) {
            return false;
        }
        jSONObject.put(str2, iM55292a);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x000d, B:5:0x001d, B:12:0x0044, B:14:0x004a, B:11:0x003f, B:10:0x0026), top: B:26:0x000d, inners: #0 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55296b() {
        /*
            r5 = this;
            java.lang.String r0 = "OneTrust"
            java.lang.String r1 = ""
            android.content.Context r2 = r5.f64846b
            com.onetrust.otpublishers.headless.Internal.Preferences.d r3 = new com.onetrust.otpublishers.headless.Internal.Preferences.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            android.content.SharedPreferences r2 = r3.m55392a()     // Catch: java.lang.Exception -> L23
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r2 = r2.getString(r3, r1)     // Catch: java.lang.Exception -> L23
            boolean r3 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)     // Catch: java.lang.Exception -> L23
            if (r3 != 0) goto L3f
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L23 org.json.JSONException -> L25
            r3.<init>(r2)     // Catch: java.lang.Exception -> L23 org.json.JSONException -> L25
            goto L44
        L23:
            r2 = move-exception
            goto L4f
        L25:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L23
            r3.<init>()     // Catch: java.lang.Exception -> L23
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch: java.lang.Exception -> L23
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Exception -> L23
            r3.append(r2)     // Catch: java.lang.Exception -> L23
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L23
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r0, r2)     // Catch: java.lang.Exception -> L23
        L3f:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L23
            r3.<init>()     // Catch: java.lang.Exception -> L23
        L44:
            int r2 = r3.length()     // Catch: java.lang.Exception -> L23
            if (r2 <= 0) goto L68
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L23
            goto L68
        L4f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.m55341a(r3, r0, r2)
        L68:
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r0 == 0) goto L6f
            goto L97
        L6f:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r1)
            com.onetrust.otpublishers.headless.Internal.Models.d r1 = new com.onetrust.otpublishers.headless.Internal.Models.d
            android.content.Context r2 = r5.f64846b
            r1.<init>(r2)
            boolean r1 = r1.m55352c(r0)
            if (r1 == 0) goto L97
            com.onetrust.otpublishers.headless.Internal.Helper.e r1 = new com.onetrust.otpublishers.headless.Internal.Helper.e
            android.content.Context r5 = r5.f64846b
            r1.<init>(r5)
            java.lang.String r5 = "Groups"
            org.json.JSONArray r5 = r0.getJSONArray(r5)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r2 = 0
            r1.m55151j(r5, r2, r0)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19569v.m55296b():void");
    }

    /* renamed from: c */
    public void m55297c(String str, String str2) {
        int length = !C19598b.m55455u(str) ? str.length() : -1;
        int length2 = C19598b.m55455u(str2) ? -1 : str2.length();
        JSONObject jSONObjectM55424y = this.f64847c.m55424y();
        if (jSONObjectM55424y == null) {
            OTLogger.m55341a(4, "IABTCStringParser", "Empty vendor array, not updating the vendor status. Vendor status will be updated once vendor details fetched.");
            return;
        }
        Iterator<String> itKeys = jSONObjectM55424y.keys();
        boolean z14 = false;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject = jSONObjectM55424y.getJSONObject(next);
            int i14 = jSONObject.getInt("id");
            boolean zM55295h = m55295h(str, length, jSONObject, i14, OTVendorUtils.CONSENT_TYPE);
            boolean zM55295h2 = m55295h(str2, length2, jSONObject, i14, OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (zM55295h || zM55295h2) {
                jSONObjectM55424y.put(next, jSONObject);
                z14 = true;
            }
        }
        if (z14) {
            this.f64848d.m55392a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObjectM55424y.toString()).apply();
        }
    }

    /* renamed from: d */
    public void m55298d(String str, String str2, String str3) throws JSONException {
        int length = -1;
        int length2 = (str == null || C19598b.m55455u(str)) ? -1 : str.length();
        int length3 = (str2 == null || C19598b.m55455u(str2)) ? -1 : str2.length();
        if (str3 != null && !C19598b.m55455u(str3)) {
            length = str3.length();
        }
        String string = this.f64847c.f64930a.m55392a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        m55293e(str, jSONObject2, 1, length2, 11);
        m55293e(str2, jSONObject3, 2, length3, 11);
        m55293e(str3, jSONObject4, 1, length, 2);
        jSONObject.put("purposes", jSONObject2);
        jSONObject.put("purposeLegitimateInterests", jSONObject3);
        jSONObject.put("special_feature_opt_ins", jSONObject4);
        this.f64848d.m55392a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
    }

    /* renamed from: g */
    public boolean m55299g(@NonNull String str) {
        if (C19555h.m55195g(str) && this.f64847c.f64930a.m55392a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
            return C19598b.m55448m(this.f64847c.f64930a.m55392a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null), false);
        }
        return false;
    }

    @NonNull
    /* renamed from: i */
    public final JSONObject m55300i() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM55422w = this.f64847c.m55422w();
        if (jSONObjectM55422w.has("fetch")) {
            JSONObject jSONObject2 = jSONObjectM55422w.getJSONObject("fetch");
            if (jSONObject2.has("syncGroups")) {
                return jSONObject2.getJSONObject("syncGroups");
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e4  */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55301j() {
        /*
            Method dump skipped, instructions count: 1823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19569v.m55301j():void");
    }
}
