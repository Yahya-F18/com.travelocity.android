package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Preferences.e */
/* loaded from: classes11.dex */
public class C19594e {

    /* renamed from: a */
    public final C19593d f64930a;

    /* renamed from: b */
    public C19591b f64931b;

    public C19594e(@NonNull Context context) {
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
        this.f64930a = c19593d;
        this.f64931b = new C19591b(c19593d);
    }

    /* renamed from: A */
    public boolean m55394A() {
        boolean z14 = this.f64930a.m55392a().getBoolean("OT_AUTHENTICATED_CONSENT_SERVER_FLAG", false);
        OTLogger.m55341a(3, "authenticatedConsentFlow", "isAuthenticatedConsentEnabled = " + z14);
        return z14;
    }

    /* renamed from: B */
    public boolean m55395B() {
        return this.f64930a.m55392a().getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false);
    }

    /* renamed from: C */
    public boolean m55396C() {
        boolean z14 = this.f64930a.m55392a().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        OTLogger.m55341a(3, "IAB2V2Flow", "Is iab2V2TypeFlag = " + z14);
        return z14;
    }

    /* renamed from: D */
    public boolean m55397D() {
        try {
            JSONObject jSONObjectM55399F = m55399F();
            if (jSONObjectM55399F != null) {
                boolean zM55456w = C19598b.m55456w(jSONObjectM55399F.optString("IabType"));
                OTLogger.m55341a(3, "IAB2V2Flow", "Is Iab2v2type = " + zM55456w);
                return zM55456w;
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "IAB2V2Flow", "Error on getting iab type : " + e14.getMessage());
        }
        OTLogger.m55341a(3, "IAB2V2Flow", "Iab2v2type false.");
        return false;
    }

    /* renamed from: E */
    public boolean m55398E() {
        JSONObject jSONObjectM55409j = m55409j();
        if (C19596a.m55428d(jSONObjectM55409j)) {
            return false;
        }
        return jSONObjectM55409j.optBoolean("IdentifiedReceiptsAllowed");
    }

    /* renamed from: F */
    public JSONObject m55399F() {
        String string = this.f64930a.m55392a().getString("OTT_PC_DATA", null);
        if (C19598b.m55455u(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* renamed from: a */
    public int m55400a(@NonNull String str) {
        String str2;
        JSONObject jSONObject;
        if (m55406g(str)) {
            return 1;
        }
        String string = this.f64930a.m55392a().getString("OTT_CONSENT_STATUS", "");
        if (!C19598b.m55455u(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(string.toLowerCase(locale));
            } catch (JSONException unused) {
                jSONObject = null;
            }
            try {
                if (jSONObject.has(lowerCase)) {
                    return jSONObject.getInt(lowerCase);
                }
                return -1;
            } catch (JSONException unused2) {
                str2 = "error in json parsing for customGroup Value = " + jSONObject;
                OTLogger.m55341a(4, "OTSPUtils", str2);
                return -1;
            }
        }
        str2 = "customGroup Value not set.";
        OTLogger.m55341a(4, "OTSPUtils", str2);
        return -1;
    }

    /* renamed from: b */
    public JSONObject m55401b() {
        try {
            String string = this.f64930a.m55392a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
            if (!C19598b.m55455u(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e14.getMessage());
        }
        return null;
    }

    /* renamed from: c */
    public void m55402c(int i14) {
        this.f64930a.m55392a().edit().putInt("OT_MIGRATION_STATUS", i14).apply();
    }

    /* renamed from: d */
    public boolean m55403d(@NonNull String str, String str2) {
        String str3;
        JSONObject jSONObject;
        if (str2 != null && !C19598b.m55455u(str2)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            try {
                jSONObject = new JSONObject(str2.toLowerCase(locale));
            } catch (JSONException unused) {
                jSONObject = null;
            }
            try {
                return jSONObject.has(lowerCase);
            } catch (JSONException unused2) {
                str3 = "error in json parsing for customGroup Value = " + jSONObject;
                OTLogger.m55341a(4, "OTSPUtils", str3);
                return false;
            }
        }
        str3 = "customGroup Value not set.";
        OTLogger.m55341a(4, "OTSPUtils", str3);
        return false;
    }

    /* renamed from: e */
    public boolean m55404e(@NonNull JSONObject jSONObject) throws JSONException {
        if (!C19596a.m55428d(jSONObject) && jSONObject.has("CookiesCategoryIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("CookiesCategoryIds");
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                if (m55406g(jSONArray.getString(i14).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: f */
    public JSONObject m55405f() {
        String string = this.f64930a.m55392a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning common data, err: " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    /* renamed from: g */
    public boolean m55406g(@NonNull String str) {
        String string = this.f64930a.m55392a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (C19598b.m55455u(string)) {
            return false;
        }
        try {
            Locale locale = Locale.ENGLISH;
            return new JSONObject(string.toLowerCase(locale)).has(str.toLowerCase(locale));
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTSPUtils", "Error in getting always active groups " + e14.getMessage());
            return false;
        }
    }

    /* renamed from: h */
    public void m55407h(@NonNull String str) {
        OTLogger.m55341a(3, "authenticatedConsentFlow", "saveOTSDKAuthenticatedConsentConfiguration = " + str);
        this.f64930a.m55392a().edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", str).apply();
    }

    /* renamed from: i */
    public boolean m55408i() {
        if (this.f64930a.m55392a().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
            return this.f64930a.m55392a().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
        }
        return false;
    }

    /* renamed from: j */
    public JSONObject m55409j() {
        String string = this.f64930a.m55392a().getString("OT_CONSENT_INTEGRATION_DATA", "");
        try {
            if (C19598b.m55455u(string)) {
                return null;
            }
            return new JSONObject(string);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while returning consent integration data, err: " + e14.getMessage());
            return null;
        }
    }

    /* renamed from: k */
    public void m55410k(@NonNull String str) {
        Date dateM55442e = C19598b.m55442e(str, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateM55442e != null) {
            this.f64930a.m55392a().edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", dateM55442e.getTime()).apply();
            OTLogger.m55341a(2, "TCStringDate", "Updating tc string Created date from profile sync value,Date = " + str + " , milliseconds = " + dateM55442e.getTime());
        }
    }

    @NonNull
    /* renamed from: l */
    public JSONObject m55411l() {
        String string = this.f64930a.m55392a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning culture domain data, err: " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    /* renamed from: m */
    public void m55412m(@NonNull String str) {
        Date dateM55442e = C19598b.m55442e(str, "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        if (dateM55442e != null) {
            this.f64930a.m55392a().edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", dateM55442e.getTime()).apply();
            OTLogger.m55341a(2, "TCStringDate", "Updating tc string updated date from profile sync value,Date = " + str + " , milliseconds = " + dateM55442e.getTime());
        }
    }

    @NonNull
    /* renamed from: n */
    public String m55413n() {
        String string = this.f64930a.m55392a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        return string == null ? "" : string;
    }

    /* renamed from: o */
    public void m55414o(@NonNull String str) {
        OTLogger.m55341a(4, "OTSPUtils", "Updating consent given time, timeStamp = " + str);
        this.f64930a.m55392a().edit().putString("OTT_LAST_GIVEN_CONSENT", str).apply();
    }

    /* renamed from: p */
    public JSONObject m55415p() {
        String string = this.f64930a.m55392a().getString("OTT_DOMAIN_DATA", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OneTrust", "error while returning domain data, err: " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    @NonNull
    /* renamed from: q */
    public String m55416q() {
        try {
            JSONObject jSONObjectM55411l = m55411l();
            return jSONObjectM55411l.length() > 0 ? jSONObjectM55411l.toString() : "";
        } catch (Exception e14) {
            OTLogger.m55341a(3, "OneTrust", "empty data as SDK not yet initialized " + e14.getMessage());
            return "";
        }
    }

    @NonNull
    /* renamed from: r */
    public String m55417r() {
        return this.f64930a.m55392a().getString("OT_IAB_PURPOSES_TRANSLATED", "");
    }

    @NonNull
    /* renamed from: s */
    public String m55418s() {
        return this.f64930a.m55392a().getString("OTT_LAST_GIVEN_CONSENT", "0");
    }

    /* renamed from: t */
    public int m55419t() {
        return this.f64930a.m55392a().getInt("OT_MIGRATION_STATUS", 5);
    }

    @NonNull
    /* renamed from: u */
    public JSONObject m55420u() {
        try {
            String string = this.f64930a.m55392a().getString("OT_MOBILE_DATA", "");
            if (!C19598b.m55455u(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting mobile data json, err: " + e14.getMessage());
        }
        return new JSONObject();
    }

    @NonNull
    /* renamed from: v */
    public JSONArray m55421v() {
        JSONArray jSONArray = new JSONArray();
        String string = this.f64930a.m55392a().getString("OTT_PC_DATA", null);
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string).getJSONArray("Groups");
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTSPUtils", "Error on getting pc group array, message = " + e14.getMessage());
            }
        }
        return jSONArray;
    }

    @NonNull
    /* renamed from: w */
    public JSONObject m55422w() {
        try {
            String string = this.f64930a.m55392a().getString("OT_PROFILE_DATA", "");
            if (!C19598b.m55455u(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting profile data json, err: " + e14.getMessage());
        }
        return new JSONObject();
    }

    @NonNull
    /* renamed from: x */
    public String m55423x() {
        String string = this.f64930a.m55392a().getString("OT_TEMPLATE_TYPE", "");
        return C19598b.m55455u(string) ? "" : string;
    }

    /* renamed from: y */
    public JSONObject m55424y() {
        String string = this.f64930a.m55392a().getString("OT_IAB_ACTIVE_VENDORLIST", null);
        if (C19598b.m55455u(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    @NonNull
    /* renamed from: z */
    public JSONObject m55425z() {
        String string = this.f64930a.m55392a().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.m55341a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e14.getMessage());
            }
        }
        return new JSONObject();
    }

    public C19594e(@NonNull C19593d c19593d) {
        this.f64930a = c19593d;
        this.f64931b = new C19591b(c19593d);
    }
}
