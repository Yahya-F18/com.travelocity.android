package com.quantummetric.instrument.internal;

import android.os.Build;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.SessionCookieOnChangeListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.cm */
/* loaded from: classes11.dex */
public final class C19973cm extends JSONObject {

    /* renamed from: a */
    public static boolean f67145a = false;

    /* renamed from: b */
    public static boolean f67146b = true;

    /* renamed from: c */
    public static boolean f67147c;

    /* renamed from: d */
    public static boolean f67148d;

    /* renamed from: e */
    public static boolean f67149e;

    /* renamed from: f */
    public static boolean f67150f;

    /* renamed from: g */
    public static boolean f67151g;

    /* renamed from: h */
    public static boolean f67152h;

    /* renamed from: i */
    public static List<String> f67153i = new ArrayList();

    /* renamed from: j */
    public static List<String> f67154j = new ArrayList();

    /* renamed from: k */
    private boolean f67155k;

    /* renamed from: l */
    private final C19959c f67156l;

    /* renamed from: m */
    private final C19985cy f67157m;

    /* renamed from: n */
    private final C20005dq f67158n;

    /* renamed from: o */
    private List<String> f67159o;

    public C19973cm(String str, C19959c c19959c, C20005dq c20005dq, C19985cy c19985cy) throws JSONException {
        super(str);
        this.f67159o = new ArrayList();
        this.f67156l = c19959c;
        this.f67157m = c19985cy;
        this.f67158n = c20005dq;
        try {
            C19995dg.m56894a(this);
            try {
                JSONObject jSONObjectOptJSONObject = optJSONObject("network");
                if (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("intercept_socket", false) : false) {
                    C19982cv.m56727a();
                }
            } catch (Exception unused) {
            }
            try {
                this.f67157m.m56809C().m56708a(optJSONObject("offline"));
            } catch (Exception unused2) {
            }
            try {
                JSONObject jSONObject = getJSONObject("network_logging");
                if (this.f67157m.m56816b()) {
                    this.f67157m.m56822h().m57101a(jSONObject);
                }
            } catch (Exception unused3) {
            }
            this.f67157m.m56819e().m57152h().m57047b();
            this.f67157m.m56840z().m56189a(optJSONArray("view_snapshotting"));
            try {
                if (this.f67157m.m56816b()) {
                    C19994df.f67408p = this.f67157m.m56819e().m57149e() && optBoolean("show_matched_conditions");
                }
                try {
                    JSONArray jSONArrayOptJSONArray = getJSONObject("encryption").optJSONArray("text_encrypting");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                            String strOptString = ((JSONObject) jSONArrayOptJSONArray.get(i14)).optString("r_id");
                            if (!C20020ed.m57232b(strOptString)) {
                                this.f67158n.m57069b(new JSONObject().put("r_id", strOptString).put("enc", true));
                            }
                        }
                    }
                } catch (JSONException unused4) {
                }
                JSONObject jSONObjectOptJSONObject2 = optJSONObject("view_masking");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("text_masking")) {
                    this.f67158n.m57063a(jSONObjectOptJSONObject2.optBoolean("mask_passwords", true));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("text_masking");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i15 = 0; i15 < jSONArrayOptJSONArray2.length(); i15++) {
                            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray2.get(i15);
                            if (jSONObject2 != null && m56653a(jSONObject2, true)) {
                                this.f67158n.m57069b(jSONObject2);
                            }
                        }
                    }
                }
                if (jSONObjectOptJSONObject2 != null) {
                    if (C19994df.f67395c) {
                        C19994df.f67395c = jSONObjectOptJSONObject2.optBoolean("monitor", true);
                    }
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("image_masking");
                    if (jSONArrayOptJSONArray3 != null) {
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray3.length(); i16++) {
                            this.f67158n.m57062a((JSONObject) jSONArrayOptJSONArray3.get(i16));
                        }
                    }
                    JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("view_blacklist");
                    if (jSONArrayOptJSONArray4 != null) {
                        for (int i17 = 0; i17 < jSONArrayOptJSONArray4.length(); i17++) {
                            JSONObject jSONObject3 = (JSONObject) jSONArrayOptJSONArray4.get(i17);
                            if (jSONObject3 != null) {
                                this.f67158n.m57060a(jSONObject3.optString("id"), jSONObject3.optString("class"));
                            }
                        }
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("cont_desc");
                    if (jSONObjectOptJSONObject3 != null) {
                        this.f67158n.m57061a(m56649a(jSONObjectOptJSONObject3, "hide_list"));
                    }
                }
            } catch (Exception unused5) {
            }
            f67147c = optBoolean("input_masking_everything", false);
            f67148d = optBoolean("input_enc_everything", true);
            f67149e = optBoolean("block_everything", false);
            f67150f = optBoolean("allow_all_images", false);
            f67151g = false;
            this.f67157m.m56819e().m57152h().m57045a();
            C19984cx.m56742a(optInt("png_size_limit_kb", 100));
            C19984cx.m56760b(optInt("mobile_images_sampling", 100));
            try {
                C19984cx.m56770d().m56796a(optJSONObject("img"));
            } catch (Exception unused6) {
            }
            C19984cx.m56748a(optBoolean("mobile_images_upload_cellular", true));
            try {
                JSONArray jSONArrayOptJSONArray5 = optJSONArray(Key.EVENTS);
                if (jSONArrayOptJSONArray5 != null) {
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray5.length(); i18++) {
                        try {
                            this.f67157m.m56831q().m56923a((JSONObject) jSONArrayOptJSONArray5.get(i18));
                        } catch (Exception unused7) {
                        }
                    }
                }
                this.f67157m.m56831q().m56924a(optBoolean("allow_remote_config_event_def_affect_frequency", false));
            } catch (Exception unused8) {
            }
            try {
                JSONObject jSONObjectOptJSONObject4 = optJSONObject("debug");
                if (jSONObjectOptJSONObject4 != null) {
                    C19994df.f67396d = jSONObjectOptJSONObject4.optBoolean("print_xmlId", false);
                    C19994df.f67402j = jSONObjectOptJSONObject4.optBoolean("cont_desc", false);
                    C19994df.f67403k = jSONObjectOptJSONObject4.optBoolean("capture_test_id", true);
                    C19994df.f67404l = jSONObjectOptJSONObject4.optBoolean("capture_qm_rn_props", true);
                    C19994df.f67409q = jSONObjectOptJSONObject4.optBoolean("block_numeric_id", false);
                }
            } catch (Exception unused9) {
            }
            try {
                JSONObject jSONObjectOptJSONObject5 = optJSONObject("webview");
                if (jSONObjectOptJSONObject5 != null) {
                    C20044t.m57434a(jSONObjectOptJSONObject5);
                }
                this.f67157m.m56819e().m57153i().m57493a();
            } catch (Exception unused10) {
            }
            try {
                JSONArray jSONArrayOptJSONArray6 = optJSONArray("bind");
                if (jSONArrayOptJSONArray6 != null) {
                    for (int i19 = 0; i19 < jSONArrayOptJSONArray6.length(); i19++) {
                        JSONObject jSONObject4 = jSONArrayOptJSONArray6.getJSONObject(i19);
                        this.f67157m.m56835u().m57266a(jSONObject4.optString("s_id"), jSONObject4.optString("s_class"), jSONObject4.optString("s_type"), jSONObject4.optString("b_id"), jSONObject4.optString("b_class"), jSONObject4.optString("b_type"), jSONObject4.optInt(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, -1));
                    }
                }
            } catch (Exception unused11) {
            }
            C20029j.m57341d();
            boolean zOptBoolean = optBoolean("reactNativeApp", C20029j.f67879b);
            C19994df.f67400h = zOptBoolean;
            if (zOptBoolean) {
                try {
                    JSONObject jSONObjectOptJSONObject6 = optJSONObject("react_native_config");
                    jSONObjectOptJSONObject6 = jSONObjectOptJSONObject6 == null ? new JSONObject() : jSONObjectOptJSONObject6;
                    final Class<?> cls = Class.forName("com.quantummetric.reactnative.QuantumMetricLibraryModule");
                    JSONObject jSONObjectOptJSONObject7 = optJSONObject("advanced_react");
                    if (jSONObjectOptJSONObject7 != null) {
                        C19994df.f67401i = jSONObjectOptJSONObject7.optBoolean("smart_page_detection");
                    }
                    C19905aa.m56165a("sendStartConfigToJS", cls, null, jSONObjectOptJSONObject6);
                    QuantumMetric.addSessionCookieOnChangeListener(new SessionCookieOnChangeListener() { // from class: com.quantummetric.instrument.internal.cm.1
                        @Override // com.quantummetric.instrument.SessionCookieOnChangeListener
                        public final void onChange(String str2, String str3) throws SecurityException {
                            C19905aa.m56165a("onCookieChangeListener", cls, null, str2, str3);
                        }
                    });
                } catch (Throwable unused12) {
                }
            }
            try {
                JSONArray jSONArrayOptJSONArray7 = optJSONArray(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                if (jSONArrayOptJSONArray7 != null) {
                    for (int i24 = 0; i24 < jSONArrayOptJSONArray7.length(); i24++) {
                        JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray7.optJSONObject(i24);
                        if (jSONObjectOptJSONObject8 != null) {
                            this.f67157m.m56807A().m57491a(jSONObjectOptJSONObject8.optString("id"), jSONObjectOptJSONObject8.optString(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX), jSONObjectOptJSONObject8.optJSONArray("type"));
                        }
                    }
                }
            } catch (Exception unused13) {
            }
            try {
                JSONObject jSONObjectOptJSONObject9 = optJSONObject(Constants.HOTEL_FILTER_ACCESSIBILITY);
                if (jSONObjectOptJSONObject9 != null) {
                    C19903a.m56157a(jSONObjectOptJSONObject9.optBoolean("enabled"));
                }
            } catch (Exception unused14) {
            }
            JSONObject jSONObjectOptJSONObject10 = optJSONObject("alert");
            if (jSONObjectOptJSONObject10 != null) {
                this.f67159o = m56649a(jSONObjectOptJSONObject10, "blacklist");
            }
            C19925au.m56353a(this.f67159o);
            this.f67157m.m56808B().m56678a(optJSONObject("hot_reload"));
            C19994df.f67387a = optString("queryParamForSessionId", C19994df.f67387a);
            C19994df.f67394b = optString("queryParamForUserId", C19994df.f67394b);
            this.f67157m.m56830p().m57396a(optJSONObject("custom_pages"));
            C19994df.f67414v = C19973cm.class.getName().contains(".dev");
            JSONObject jSONObjectOptJSONObject11 = optJSONObject("progress");
            if (jSONObjectOptJSONObject11 != null) {
                C19938bf.m56487a(jSONObjectOptJSONObject11);
            }
            try {
                JSONObject jSONObjectOptJSONObject12 = optJSONObject("css");
                if (jSONObjectOptJSONObject12 != null) {
                    String strOptString2 = jSONObjectOptJSONObject12.optString("extra_style");
                    if (!C20020ed.m57232b(strOptString2)) {
                        C20027i.m57319a(strOptString2);
                    }
                }
            } catch (Exception unused15) {
            }
            if (has("elementVeinAttributes")) {
                C20027i.m57320a(m56649a((JSONObject) this, "elementVeinAttributes"));
            }
            WindowCallbackC19917am.m56306b(optBoolean("enable_gesture_sampling", false));
            C20020ed.m57202a(optInt("qm_logger_level", 2));
        } catch (Throwable unused16) {
        }
    }

    /* renamed from: a */
    public final double m56654a(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = optJSONObject("exchange_rates");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optDouble(str, -1.0d);
            }
        } catch (Exception unused) {
        }
        return -1.0d;
    }

    /* renamed from: b */
    public final String m56656b() {
        try {
            JSONObject jSONObjectOptJSONObject = optJSONObject("server_config");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optString("reportURL", null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: c */
    public final String m56657c() {
        try {
            JSONObject jSONObjectOptJSONObject = optJSONObject("server_config");
            if (jSONObjectOptJSONObject != null) {
                return jSONObjectOptJSONObject.optString("syncURL", null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: d */
    public final String m56658d() throws JSONException {
        String strM57150f = this.f67157m.m56816b() ? this.f67157m.m56819e().m57150f() : "";
        try {
            JSONObject jSONObject = getJSONObject("encryption");
            if (C20020ed.m57232b(strM57150f)) {
                strM57150f = jSONObject.optString("public_key", "");
            }
            f67152h = jSONObject.optBoolean("sixteen_bit_encoding", true);
            this.f67155k = jSONObject.optBoolean("encrypt_api_data", true);
        } catch (Exception unused) {
        }
        return strM57150f;
    }

    /* renamed from: e */
    public final boolean m56659e() {
        return this.f67155k;
    }

    /* renamed from: f */
    public final void m56660f() {
        try {
            this.f67157m.m56828n().m57370a(optJSONObject("exc"));
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public final int m56661g() {
        int iOptInt;
        try {
            iOptInt = optJSONObject("start").optInt("delay");
        } catch (Exception unused) {
            iOptInt = 0;
        }
        return Math.max(iOptInt, 0);
    }

    /* renamed from: h */
    public final List<String> m56662h() {
        return this.f67159o;
    }

    /* renamed from: a */
    public static List<String> m56649a(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
                if (jSONArrayOptJSONArray != null) {
                    for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i14);
                        if (!C20020ed.m57232b(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Set<Integer> m56650a(@NonNull JSONObject jSONObject, @NonNull String str) throws JSONException {
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                int iOptInt = jSONArray.optInt(i14, Integer.MIN_VALUE);
                if (iOptInt != Integer.MIN_VALUE) {
                    hashSet.add(Integer.valueOf(iOptInt));
                }
            }
        } catch (Exception unused) {
        }
        return hashSet;
    }

    /* renamed from: a */
    public final boolean m56655a() {
        try {
            JSONObject jSONObjectOptJSONObject = optJSONObject("debug");
            boolean zOptBoolean = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("run_beta", true) : true;
            JSONArray jSONArrayOptJSONArray = optJSONArray("sampling");
            if (jSONArrayOptJSONArray != null) {
                for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                    if (m56653a((JSONObject) jSONArrayOptJSONArray.get(i14), zOptBoolean)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* renamed from: a */
    private boolean m56651a(String str, boolean z14, String str2) {
        String strMo56569b = this.f67156l.mo56569b();
        String strMo56568a = this.f67156l.mo56568a();
        return !str.contains(TypeaheadConstants.DOT_VALUE) ? str2.equals("min") ? C20020ed.m57215a(strMo56569b, str, z14) : C20020ed.m57215a(str, strMo56569b, z14) : str2.equals("min") ? C20020ed.m57215a(strMo56568a, str, z14) : C20020ed.m57215a(str, strMo56568a, z14);
    }

    /* renamed from: a */
    private static boolean m56652a(JSONObject jSONObject, String str, String str2, boolean z14) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null && !C20020ed.m57232b(str2)) {
            String strOptString = jSONObjectOptJSONObject.optString("min");
            String strOptString2 = jSONObjectOptJSONObject.optString("max");
            zM57215a = C20020ed.m57232b(strOptString) ? true : C20020ed.m57215a(str2, strOptString, z14);
            if (zM57215a && !C20020ed.m57232b(strOptString2)) {
                return C20020ed.m57215a(strOptString2, str2, z14);
            }
        }
        return zM57215a;
    }

    /* renamed from: a */
    private boolean m56653a(JSONObject jSONObject, boolean z14) {
        if (jSONObject == null) {
            return true;
        }
        boolean zM56652a = m56652a(jSONObject, "android_version", Build.VERSION.RELEASE, z14);
        if (zM56652a && jSONObject.has("percentage")) {
            double dOptDouble = jSONObject.optDouble("percentage");
            zM56652a = Double.isNaN(dOptDouble) || ((double) C20020ed.m57242d()) <= dOptDouble;
        }
        boolean zM56651a = zM56652a && m56652a(jSONObject, "app_version_name", this.f67156l.mo56575h(), z14) && m56652a(jSONObject, "flutter_version", this.f67156l.mo56574g(), z14);
        if (zM56651a && jSONObject.has("quantum_version")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("quantum_version");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("min") && !(zM56651a = m56651a(jSONObjectOptJSONObject.optString("min"), z14, "min"))) {
                return false;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("max") && !(zM56651a = m56651a(jSONObjectOptJSONObject.optString("max"), z14, "max"))) {
                return false;
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_name");
        if (zM56651a && jSONObjectOptJSONObject2 != null) {
            String strOptString = jSONObjectOptJSONObject2.optString("blacklist_package");
            String strOptString2 = jSONObjectOptJSONObject2.optString("blacklist_domain");
            if (!C20020ed.m57232b(strOptString) && strOptString.equals(this.f67156l.mo56577j())) {
                return false;
            }
            if (!C20020ed.m57232b(strOptString2) && strOptString2.equals(this.f67156l.m56881m())) {
                return false;
            }
            String strOptString3 = jSONObjectOptJSONObject2.optString("whitelist_package");
            if (!C20020ed.m57232b(strOptString3) && !strOptString3.equals(this.f67156l.mo56577j())) {
                return false;
            }
            String strOptString4 = jSONObjectOptJSONObject2.optString("whitelist_domain");
            if (!C20020ed.m57232b(strOptString4) && !strOptString4.equals(this.f67156l.m56881m())) {
                return false;
            }
        }
        return zM56651a;
    }
}
