package io.branch.referral;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PrefHelper.java */
/* renamed from: io.branch.referral.b0 */
/* loaded from: classes11.dex */
public class C35121b0 {

    /* renamed from: g */
    public static C35121b0 f133667g = null;

    /* renamed from: h */
    public static String f133668h = null;

    /* renamed from: i */
    public static String f133669i = null;

    /* renamed from: j */
    public static boolean f133670j = false;

    /* renamed from: k */
    public static String f133671k;

    /* renamed from: a */
    public final SharedPreferences f133672a;

    /* renamed from: b */
    public SharedPreferences.Editor f133673b;

    /* renamed from: c */
    public final JSONObject f133674c = new JSONObject();

    /* renamed from: d */
    public final JSONObject f133675d = new JSONObject();

    /* renamed from: e */
    public final JSONObject f133676e = new JSONObject();

    /* renamed from: f */
    public final C35136j f133677f = new C35136j();

    public C35121b0(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("branch_referral_shared_pref", 0);
        this.f133672a = sharedPreferences;
        this.f133673b = sharedPreferences.edit();
    }

    /* renamed from: b0 */
    public static boolean m104784b0(String str) {
        if (str != null) {
            return str.startsWith(C35153s.m105221d() ? "key_test_" : "key_");
        }
        return false;
    }

    /* renamed from: d0 */
    public static void m104785d0(JSONObject jSONObject, C35136j c35136j) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, ConcurrentHashMap<String, String>> entry : c35136j.m105115a().entrySet()) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : entry.getValue().entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put(entry.getKey(), jSONObject3);
        }
        jSONObject.put(EnumC35159v.PartnerData.m105251b(), jSONObject2);
    }

    /* renamed from: f0 */
    public static void m104786f0(String str) {
        f133668h = str;
    }

    /* renamed from: o */
    public static String m104787o() {
        return !TextUtils.isEmpty(f133669i) ? f133669i : "https://cdn.branch.io/";
    }

    /* renamed from: z */
    public static C35121b0 m104788z(Context context) {
        if (f133667g == null) {
            f133667g = new C35121b0(context);
        }
        return f133667g;
    }

    /* renamed from: A */
    public int m104789A(String str, int i14) {
        return this.f133672a.getInt(str, i14);
    }

    /* renamed from: A0 */
    public void m104790A0(String str) {
        m104810K0("bnc_link_click_identifier", str);
    }

    /* renamed from: B */
    public boolean m104791B() {
        return m104848m("bnc_is_meta_clickthrough");
    }

    /* renamed from: B0 */
    public void m104792B0(String str, long j14) {
        this.f133673b.putLong(str, j14).apply();
    }

    /* renamed from: C */
    public String m104793C() {
        return m104820T("bnc_link_click_id");
    }

    /* renamed from: C0 */
    public void m104794C0(String str) {
        m104810K0("bnc_push_identifier", str);
    }

    /* renamed from: D */
    public String m104795D() {
        return m104820T("bnc_link_click_identifier");
    }

    /* renamed from: D0 */
    public void m104796D0(String str) {
        m104810K0("bnc_randomized_bundle_token", str);
    }

    /* renamed from: E */
    public long m104797E(String str) {
        return m104799F(str, 0L);
    }

    /* renamed from: E0 */
    public void m104798E0(String str) {
        m104810K0("bnc_randomized_device_token", str);
    }

    /* renamed from: F */
    public long m104799F(String str, long j14) {
        return this.f133672a.getLong(str, j14);
    }

    /* renamed from: F0 */
    public void m104800F0(String str) {
        m104810K0("bnc_randomly_generated_uuid", str);
    }

    /* renamed from: G */
    public int m104801G() {
        return m104789A("bnc_no_connection_retry_max", 3);
    }

    /* renamed from: G0 */
    public void m104802G0(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            m104810K0("bnc_referringUrlQueryParameters", "bnc_no_value");
        } else {
            m104810K0("bnc_referringUrlQueryParameters", jSONObject.toString());
        }
    }

    /* renamed from: H */
    public String m104803H() {
        return m104820T("bnc_push_identifier");
    }

    /* renamed from: H0 */
    public void m104804H0(@NonNull String str, @NonNull String str2) throws JSONException {
        if (str == null) {
            return;
        }
        if (this.f133674c.has(str) && str2 == null) {
            this.f133674c.remove(str);
        }
        try {
            this.f133674c.put(str, str2);
        } catch (JSONException unused) {
        }
    }

    /* renamed from: I */
    public String m104805I() {
        String strM104820T = m104820T("bnc_randomized_bundle_token");
        return (TextUtils.isEmpty(strM104820T) || strM104820T.equals("bnc_no_value")) ? m104820T("bnc_identity_id") : strM104820T;
    }

    /* renamed from: I0 */
    public void m104806I0(String str) {
        m104810K0("bnc_session_id", str);
    }

    /* renamed from: J */
    public String m104807J() {
        String strM104820T = m104820T("bnc_randomized_device_token");
        return (TextUtils.isEmpty(strM104820T) || strM104820T.equals("bnc_no_value")) ? m104820T("bnc_device_fingerprint_id") : strM104820T;
    }

    /* renamed from: J0 */
    public void m104808J0(String str) {
        m104810K0("bnc_session_params", str);
    }

    /* renamed from: K */
    public String m104809K() {
        return m104820T("bnc_randomly_generated_uuid");
    }

    /* renamed from: K0 */
    public void m104810K0(String str, String str2) {
        this.f133673b.putString(str, str2).apply();
    }

    /* renamed from: L */
    public String m104811L() {
        String strM104820T = m104820T("bnc_gclid_json_object");
        if (strM104820T.equals("bnc_no_value")) {
            return "bnc_no_value";
        }
        try {
            JSONObject jSONObject = new JSONObject(strM104820T);
            if (((Long) jSONObject.get("bnc_gclid_expiration_date")).longValue() - System.currentTimeMillis() > 0) {
                return jSONObject.getString("bnc_gclid_value");
            }
            m104834e0("bnc_gclid_json_object");
            return null;
        } catch (JSONException e14) {
            m104834e0("bnc_gclid_json_object");
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: L0 */
    public void m104812L0(String str) {
        m104810K0("bnc_user_url", str);
    }

    /* renamed from: M */
    public long m104813M() {
        return m104799F("bnc_gclid_expiration_window", 2592000000L);
    }

    /* renamed from: N */
    public JSONObject m104814N() {
        String strM104820T = m104820T("bnc_referringUrlQueryParameters");
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(strM104820T) && !"bnc_no_value".equals(strM104820T)) {
            try {
                return new JSONObject(strM104820T);
            } catch (JSONException e14) {
                C35134i.m105077m("Unable to get URL query parameters as string: " + e14);
            }
        }
        return jSONObject;
    }

    /* renamed from: O */
    public JSONObject m104815O() {
        return this.f133674c;
    }

    /* renamed from: P */
    public int m104816P() {
        return m104789A("bnc_retry_count", 3);
    }

    /* renamed from: Q */
    public int m104817Q() {
        return m104789A("bnc_retry_interval", 1000);
    }

    /* renamed from: R */
    public String m104818R() {
        return m104820T("bnc_session_id");
    }

    /* renamed from: S */
    public String m104819S() {
        return m104820T("bnc_session_params");
    }

    /* renamed from: T */
    public String m104820T(String str) {
        return this.f133672a.getString(str, "bnc_no_value");
    }

    /* renamed from: U */
    public int m104821U() {
        return m104789A("bnc_timeout", 5500) + m104789A("bnc_connect_timeout", Constants.LX_LAST_PAGE_INDEX);
    }

    /* renamed from: V */
    public int m104822V() {
        return m104789A("bnc_timeout", 5500);
    }

    /* renamed from: W */
    public String m104823W() {
        return m104820T("bnc_user_url");
    }

    /* renamed from: X */
    public boolean m104824X(String str) {
        return this.f133672a.contains(str);
    }

    /* renamed from: Y */
    public boolean m104825Y() {
        return m104848m("bnc_limit_facebook_tracking");
    }

    /* renamed from: Z */
    public boolean m104826Z() {
        return m104824X("bnc_dma_eea");
    }

    /* renamed from: a */
    public void m104827a(String str, String str2) throws JSONException {
        if (str == null) {
            return;
        }
        try {
            this.f133675d.putOpt(str, str2);
        } catch (JSONException e14) {
            C35134i.m105067a(e14.getMessage());
        }
    }

    /* renamed from: a0 */
    public boolean m104828a0() {
        return m104848m("bnc_is_full_app_conversion");
    }

    /* renamed from: b */
    public void m104829b() {
        m104834e0("bnc_gclid_json_object");
    }

    /* renamed from: c */
    public final void m104830c() {
        String strM104793C = m104793C();
        String strM104795D = m104795D();
        String strM104840i = m104840i();
        String strM104803H = m104803H();
        this.f133673b.clear();
        m104873z0(strM104793C);
        m104790A0(strM104795D);
        m104845k0(strM104840i);
        m104794C0(strM104803H);
        this.f133673b.apply();
    }

    /* renamed from: c0 */
    public void m104831c0(JSONObject jSONObject) throws JSONException {
        m104785d0(jSONObject, this.f133677f);
    }

    /* renamed from: d */
    public String m104832d() {
        return URLUtil.isHttpsUrl(f133668h) ? f133668h : f133670j ? "https://api3-eu.branch.io/" : "https://api2.branch.io/";
    }

    /* renamed from: e */
    public boolean m104833e() {
        return m104848m("bnc_ad_network_callouts_disabled");
    }

    /* renamed from: e0 */
    public void m104834e0(String str) {
        this.f133673b.remove(str).apply();
    }

    /* renamed from: f */
    public boolean m104835f() {
        return m104848m("bnc_dma_ad_personalization");
    }

    /* renamed from: g */
    public boolean m104836g() {
        return m104848m("bnc_dma_ad_user_data");
    }

    /* renamed from: g0 */
    public void m104837g0(boolean z14) {
        m104852o0("bnc_ad_network_callouts_disabled", Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public String m104838h() {
        return m104820T("bnc_anon_id");
    }

    /* renamed from: h0 */
    public void m104839h0(boolean z14) {
        m104852o0("bnc_dma_ad_personalization", Boolean.valueOf(z14));
    }

    /* renamed from: i */
    public String m104840i() {
        return m104820T("bnc_app_link");
    }

    /* renamed from: i0 */
    public void m104841i0(boolean z14) {
        m104852o0("bnc_dma_ad_user_data", Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public String m104842j() {
        return m104820T("bnc_google_play_install_referrer_extras");
    }

    /* renamed from: j0 */
    public void m104843j0(String str) {
        m104810K0("bnc_anon_id", str);
    }

    /* renamed from: k */
    public String m104844k() {
        return m104820T("bnc_app_store_source");
    }

    /* renamed from: k0 */
    public void m104845k0(String str) {
        m104810K0("bnc_app_link", str);
    }

    /* renamed from: l */
    public String m104846l() {
        return m104820T("bnc_app_version");
    }

    /* renamed from: l0 */
    public void m104847l0(String str) {
        m104810K0("bnc_google_play_install_referrer_extras", str);
    }

    /* renamed from: m */
    public boolean m104848m(String str) {
        return this.f133672a.getBoolean(str, false);
    }

    /* renamed from: m0 */
    public void m104849m0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m104810K0("bnc_app_store_source", str);
    }

    /* renamed from: n */
    public String m104850n() {
        return m104820T("bnc_branch_key");
    }

    /* renamed from: n0 */
    public void m104851n0(String str) {
        m104810K0("bnc_app_version", str);
    }

    /* renamed from: o0 */
    public void m104852o0(String str, Boolean bool) {
        this.f133673b.putBoolean(str, bool.booleanValue()).apply();
    }

    /* renamed from: p */
    public int m104853p() {
        return m104789A("bnc_connect_timeout", Constants.LX_LAST_PAGE_INDEX);
    }

    /* renamed from: p0 */
    public boolean m104854p0(String str) {
        if (m104820T("bnc_branch_key").equals(str)) {
            return false;
        }
        m104830c();
        m104810K0("bnc_branch_key", str);
        if (C35122c.m104877S() == null) {
            return true;
        }
        C35122c.m104877S().f133703i.clear();
        C35122c.m104877S().f133702h.m105089e();
        return true;
    }

    /* renamed from: q */
    public boolean m104855q() {
        return m104848m("bnc_dma_eea");
    }

    /* renamed from: q0 */
    public void m104856q0(boolean z14) {
        m104852o0("bnc_dma_eea", Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public String m104857r() {
        return m104820T("bnc_external_intent_extra");
    }

    /* renamed from: r0 */
    public void m104858r0(String str) {
        m104810K0("bnc_external_intent_extra", str);
    }

    /* renamed from: s */
    public String m104859s() {
        return m104820T("bnc_external_intent_uri");
    }

    /* renamed from: s0 */
    public void m104860s0(String str) {
        m104810K0("bnc_external_intent_uri", str);
    }

    /* renamed from: t */
    public String m104861t() {
        return m104820T("bnc_google_search_install_identifier");
    }

    /* renamed from: t0 */
    public void m104862t0(String str) {
        m104810K0("bnc_google_search_install_identifier", str);
    }

    /* renamed from: u */
    public String m104863u() {
        return m104820T("bnc_identity");
    }

    /* renamed from: u0 */
    public void m104864u0(String str) {
        m104810K0("bnc_initial_referrer", str);
    }

    /* renamed from: v */
    public String m104865v() {
        return m104820T("bnc_initial_referrer");
    }

    /* renamed from: v0 */
    public void m104866v0(String str) {
        m104810K0("bnc_install_params", str);
    }

    /* renamed from: w */
    public String m104867w(String str) {
        if (str == null) {
            return null;
        }
        try {
            return this.f133675d.get(str).toString();
        } catch (JSONException e14) {
            C35134i.m105067a(e14.getMessage());
            return null;
        }
    }

    /* renamed from: w0 */
    public void m104868w0(String str) {
        m104810K0("bnc_install_referrer", str);
    }

    /* renamed from: x */
    public JSONObject m104869x() {
        return this.f133675d;
    }

    /* renamed from: x0 */
    public void m104870x0(boolean z14) {
        m104852o0("bnc_is_full_app_conversion", Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public String m104871y() {
        return m104820T("bnc_install_params");
    }

    /* renamed from: y0 */
    public void m104872y0(boolean z14) {
        m104852o0("bnc_is_meta_clickthrough", Boolean.valueOf(z14));
    }

    /* renamed from: z0 */
    public void m104873z0(String str) {
        m104810K0("bnc_link_click_id", str);
    }
}
