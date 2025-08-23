package zq3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: zq3.d */
/* loaded from: classes11.dex */
public final class C88412d {

    /* renamed from: h */
    public static C88412d f365974h;

    /* renamed from: a */
    public JSONObject f365975a;

    /* renamed from: b */
    public String f365976b;

    /* renamed from: c */
    public String f365977c;

    /* renamed from: d */
    public String f365978d;

    /* renamed from: e */
    public String f365979e = "";

    /* renamed from: f */
    public C19646d0 f365980f;

    /* renamed from: g */
    public C19648f f365981g;

    /* renamed from: c */
    public static void m278156c(@NonNull JSONArray jSONArray, JSONArray jSONArray2, int i14, JSONObject jSONObject) throws JSONException {
        if (!jSONArray.getJSONObject(i14).has("ShowSDKListLink") || jSONArray.getJSONObject(i14).getBoolean("ShowSDKListLink")) {
            if (jSONArray.getJSONObject(i14).getString("Type").equals("COOKIE") && jSONArray.getJSONObject(i14).getJSONArray("FirstPartyCookies").length() > 0) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                String strOptString = jSONObject2.optString("GroupNameMobile");
                if (C19598b.m55455u(strOptString)) {
                    strOptString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", strOptString);
                jSONObject.put("CustomGroupId", jSONArray.getJSONObject(i14).optString("CustomGroupId", ""));
                jSONArray2.put(jSONObject);
            }
            if (jSONArray.getJSONObject(i14).has("SubGroups")) {
                JSONArray jSONArray3 = jSONArray.getJSONObject(i14).getJSONArray("SubGroups");
                for (int i15 = 0; i15 < jSONArray3.length(); i15++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i15).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i15).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i15);
                        String strOptString2 = jSONObject4.optString("GroupNameMobile");
                        if (C19598b.m55455u(strOptString2)) {
                            strOptString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", strOptString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i15).optString("CustomGroupId", ""));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public static synchronized C88412d m278157d() {
        try {
            if (f365974h == null) {
                f365974h = new C88412d();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f365974h;
    }

    @NonNull
    /* renamed from: a */
    public JSONArray m278158a() {
        JSONArray jSONArrayM55323i = C19573z.m55323i(this.f365975a);
        JSONArray jSONArray = new JSONArray();
        for (int i14 = 0; i14 < jSONArrayM55323i.length(); i14++) {
            try {
                m278156c(jSONArrayM55323i, jSONArray, i14, new JSONObject());
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "TVDataUtils", "Error on parsing Categories list. Error msg = " + e14.getMessage());
                return jSONArray;
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    public JSONObject m278159b(@NonNull Context context) {
        JSONObject jSONObject = this.f365975a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OTT_PC_DATA", null);
        if (C19598b.m55455u(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* renamed from: e */
    public void m278160e(@NonNull Context context) {
        try {
            JSONObject jSONObjectM278159b = m278159b(context);
            this.f365975a = jSONObjectM278159b;
            if (jSONObjectM278159b == null) {
                return;
            }
            this.f365976b = jSONObjectM278159b.optString("PcTextColor");
            if (this.f365975a.has("LegIntSettings") && !C19598b.m55455u("LegIntSettings")) {
                this.f365975a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString = this.f365975a.optString("PCenterVendorsListText");
            this.f365977c = this.f365975a.optString("PCenterApplyFiltersText");
            this.f365978d = this.f365975a.optString("PCenterClearFiltersText");
            this.f365979e = this.f365975a.optString("ThirdPartyCookieListText");
            C19646d0 c19646d0M55679k = new C19660r(context).m55679k(22);
            this.f365980f = c19646d0M55679k;
            if (c19646d0M55679k != null) {
                if (C19598b.m55455u(c19646d0M55679k.f65295r.f65426a.f65264e)) {
                    this.f365980f.f65295r.f65426a.f65264e = strOptString;
                }
                this.f365981g = new C19648f();
                if (C88410b.m278130b().f365950r) {
                    this.f365981g.mo55575b(0);
                } else {
                    this.f365981g.mo55575b(8);
                }
                if (C19598b.m55455u(this.f365980f.f65283f)) {
                    this.f365980f.f65283f = this.f365975a.optString("PcButtonColor");
                }
                C19648f c19648f = this.f365981g;
                C19646d0 c19646d0 = this.f365980f;
                c19648f.f65300c = c19646d0.f65283f;
                if (C19598b.m55455u(c19646d0.f65284g)) {
                    this.f365980f.f65284g = this.f365975a.optString("PcTextColor");
                }
                C19648f c19648f2 = this.f365981g;
                c19648f2.f65299b = this.f365980f.f65284g;
                c19648f2.f65306i = C88410b.m278130b().f365939g;
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while parsing PC data for VL rendering, error: " + e14.getMessage());
        }
    }

    @NonNull
    /* renamed from: f */
    public JSONArray m278161f() {
        return C19573z.m55323i(this.f365975a);
    }

    @NonNull
    /* renamed from: g */
    public String m278162g() {
        String str;
        C19646d0 c19646d0 = this.f365980f;
        return (c19646d0 == null || (str = c19646d0.f65295r.f65426a.f65264e) == null) ? "" : str;
    }
}
