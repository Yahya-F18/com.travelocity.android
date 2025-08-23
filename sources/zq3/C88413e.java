package zq3;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: zq3.e */
/* loaded from: classes11.dex */
public final class C88413e {

    /* renamed from: E */
    public static C88413e f365982E;

    /* renamed from: D */
    public String f365986D;

    /* renamed from: a */
    public JSONObject f365987a;

    /* renamed from: b */
    public JSONObject f365988b;

    /* renamed from: c */
    public String f365989c = "";

    /* renamed from: d */
    public String f365990d = "";

    /* renamed from: e */
    public String f365991e = "";

    /* renamed from: f */
    public String f365992f = "";

    /* renamed from: g */
    public String f365993g = "";

    /* renamed from: h */
    public String f365994h = "";

    /* renamed from: i */
    public String f365995i = "";

    /* renamed from: j */
    public String f365996j = "";

    /* renamed from: k */
    public String f365997k = "";

    /* renamed from: l */
    public String f365998l = "";

    /* renamed from: m */
    public String f365999m = "";

    /* renamed from: n */
    public String f366000n = "";

    /* renamed from: o */
    public String f366001o = "";

    /* renamed from: p */
    public String f366002p = "";

    /* renamed from: q */
    public String f366003q = "";

    /* renamed from: r */
    public String f366004r = "";

    /* renamed from: s */
    public String f366005s = "";

    /* renamed from: t */
    public String f366006t = "";

    /* renamed from: u */
    public String f366007u = "";

    /* renamed from: v */
    public String f366008v = "";

    /* renamed from: w */
    public String f366009w = "";

    /* renamed from: x */
    public String f366010x = "";

    /* renamed from: y */
    public String f366011y = "";

    /* renamed from: z */
    public String f366012z = "";

    /* renamed from: A */
    public String f365983A = "";

    /* renamed from: B */
    public String f365984B = "";

    /* renamed from: C */
    public String f365985C = OTVendorListMode.IAB;

    @NonNull
    /* renamed from: a */
    public static String m278163a(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, boolean z14) throws JSONException {
        String strOptString;
        String strOptString2 = jSONObject.optString("SDKLanguageCode");
        if (!jSONObject2.has("urls")) {
            return "";
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("urls");
            String str = null;
            if (jSONArrayOptJSONArray != null) {
                int i14 = 0;
                while (true) {
                    if (i14 >= jSONArrayOptJSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i14);
                    if (strOptString2.equalsIgnoreCase(jSONObject3.optString("langId"))) {
                        strOptString = jSONObject3.optString(z14 ? "legIntClaim" : "privacy");
                    } else {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        str = strOptString;
                        break;
                    }
                    i14++;
                }
            }
            return str != null ? str : "";
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "IAB2V2Flow", "Error on getting iab2v2 vendor policy url, error = " + e14.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static synchronized C88413e m278164b() {
        try {
            if (f365982E == null) {
                f365982E = new C88413e();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f365982E;
    }

    /* renamed from: c */
    public void m278165c(@NonNull JSONObject jSONObject, @NonNull String str) {
        String strOptString;
        this.f365988b = jSONObject;
        this.f365985C = str;
        if (this.f365987a == null || jSONObject == null) {
            return;
        }
        this.f365989c = jSONObject.optString("name");
        this.f365994h = this.f365987a.optString("PCenterVendorListLifespan") + " : ";
        this.f365996j = this.f365987a.optString("PCenterVendorListDisclosure");
        this.f365997k = this.f365987a.optString("BConsentPurposesText");
        this.f365998l = this.f365987a.optString("BLegitimateInterestPurposesText");
        this.f366001o = this.f365987a.optString("BSpecialFeaturesText");
        this.f366000n = this.f365987a.optString("BSpecialPurposesText");
        this.f365999m = this.f365987a.optString("BFeaturesText");
        this.f365986D = this.f365987a.optString("IabType");
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f365985C)) {
            String str2 = this.f365986D;
            JSONObject jSONObject2 = this.f365987a;
            JSONObject jSONObject3 = this.f365988b;
            strOptString = C19598b.m55456w(str2) ? m278163a(jSONObject2, jSONObject3, false) : jSONObject3.optString("policyUrl");
        } else {
            strOptString = this.f365988b.optString("policyUrl");
        }
        this.f365990d = strOptString;
        this.f365991e = C19598b.m55456w(this.f365986D) ? m278163a(this.f365987a, this.f365988b, true) : "";
        this.f365992f = this.f365987a.optString("PCenterViewPrivacyPolicyText");
        this.f365993g = this.f365987a.optString("PCIABVendorLegIntClaimText");
        this.f365995i = new C19638j().m55606d(this.f365988b.optLong("cookieMaxAgeSeconds"), this.f365987a);
        this.f366002p = this.f365987a.optString("PCenterVendorListNonCookieUsage");
        this.f366011y = this.f365987a.optString("PCVListDataDeclarationText");
        this.f366012z = this.f365987a.optString("PCVListDataRetentionText");
        this.f365983A = this.f365987a.optString("PCVListStdRetentionText");
        this.f365984B = this.f365987a.optString("PCenterVendorListLifespanDays");
        this.f366003q = this.f365988b.optString("deviceStorageDisclosureUrl");
        this.f366004r = this.f365987a.optString("PCenterVendorListStorageIdentifier") + " : ";
        this.f366005s = this.f365987a.optString("PCenterVendorListStorageType") + " : ";
        this.f366006t = this.f365987a.optString("PCenterVendorListLifespan") + " : ";
        this.f366007u = this.f365987a.optString("PCenterVendorListStorageDomain") + " : ";
        this.f366008v = this.f365987a.optString("PCenterVendorListStoragePurposes") + " : ";
        this.f366009w = this.f365987a.optString("PCVLSDomainsUsed");
        this.f366010x = this.f365987a.optString("PCVLSUse") + " : ";
    }
}
