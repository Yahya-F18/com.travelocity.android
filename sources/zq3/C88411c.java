package zq3;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import com.expedia.offline.events.ConstantsKt;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19567t;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19659q;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: zq3.c */
/* loaded from: classes11.dex */
public final class C88411c {

    /* renamed from: s */
    public static C88411c f365955s;

    /* renamed from: a */
    public JSONObject f365956a;

    /* renamed from: b */
    public String f365957b;

    /* renamed from: c */
    public JSONObject f365958c;

    /* renamed from: d */
    public JSONObject f365959d;

    /* renamed from: e */
    public boolean f365960e;

    /* renamed from: f */
    public String f365961f;

    /* renamed from: g */
    public String f365962g;

    /* renamed from: h */
    public String f365963h;

    /* renamed from: i */
    public String f365964i;

    /* renamed from: j */
    public boolean f365965j;

    /* renamed from: k */
    public C19666x f365966k;

    /* renamed from: l */
    public String f365967l;

    /* renamed from: m */
    public String f365968m;

    /* renamed from: n */
    public String f365969n;

    /* renamed from: o */
    public boolean f365970o;

    /* renamed from: p */
    public String f365971p = "";

    /* renamed from: q */
    public String f365972q = "";

    /* renamed from: r */
    public String f365973r = "";

    /* renamed from: f */
    public static void m278133f(@NonNull C19648f c19648f, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        String str4;
        if (C19598b.m55455u(c19648f.mo55574a())) {
            c19648f.f65304g = str;
        }
        if (C19598b.m55455u(c19648f.f65299b)) {
            c19648f.f65299b = str2;
        }
        C88410b c88410bM278130b = C88410b.m278130b();
        if (C19598b.m55455u(c19648f.mo55576c())) {
            c19648f.f65300c = str3;
        }
        if (c88410bM278130b.f365952t) {
            c19648f.f65301d = str3;
            str4 = c88410bM278130b.f365940h;
        } else {
            str4 = "";
            c19648f.f65301d = "";
        }
        c19648f.f65308k = str4;
        c19648f.mo55575b((!C19573z.m55339y(c19648f.f65305h, false) || C19598b.m55455u(c19648f.mo55574a())) ? 8 : 0);
        c19648f.f65306i = c88410bM278130b.f365939g;
        c19648f.f65307j = c88410bM278130b.f365940h;
    }

    /* renamed from: j */
    public static boolean m278134j(@NonNull JSONObject jSONObject) {
        if (!C19596a.m55427c(jSONObject.optJSONArray("FirstPartyCookies"))) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("SubGroups");
            if (!C19596a.m55427c(jSONArrayOptJSONArray)) {
                for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                    if (!C19596a.m55427c(jSONArrayOptJSONArray.optJSONObject(i14).optJSONArray("FirstPartyCookies"))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: l */
    public static String m278135l(@NonNull JSONObject jSONObject) {
        return (!jSONObject.has("GroupDescriptionOTT") || C19598b.m55455u(jSONObject.optString("GroupDescriptionOTT")) || jSONObject.isNull("GroupDescriptionOTT")) ? jSONObject.optString("GroupDescription") : jSONObject.optString("GroupDescriptionOTT");
    }

    @NonNull
    /* renamed from: n */
    public static String m278136n(@NonNull JSONObject jSONObject) {
        return new SpannableStringBuilder(Html.fromHtml(jSONObject.optString("DescriptionLegal"), null, new C19638j.a())).toString().replace("\n\n", "\n\n• ").concat("*").replace("\n\n• *", "");
    }

    /* renamed from: o */
    public static synchronized C88411c m278137o() {
        try {
            if (f365955s == null) {
                f365955s = new C88411c();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f365955s;
    }

    /* renamed from: v */
    public static JSONArray m278138v(JSONObject jSONObject) {
        if (jSONObject.optJSONArray("SubGroups") == null || jSONObject.optJSONArray("SubGroups").length() <= 0) {
            return null;
        }
        return jSONObject.optJSONArray("SubGroups");
    }

    /* renamed from: w */
    public static boolean m278139w(@NonNull JSONObject jSONObject) {
        return (jSONObject.has("SubGroups") && jSONObject.optBoolean("ShowSubgroup")) ? false : true;
    }

    /* renamed from: a */
    public int m278140a(int i14) {
        return (!this.f365965j || i14 <= -1) ? 8 : 0;
    }

    @NonNull
    /* renamed from: b */
    public String m278141b() {
        String str = this.f365966k.f65420u.f65264e;
        return str != null ? str : this.f365957b;
    }

    @NonNull
    /* renamed from: c */
    public String m278142c(boolean z14) {
        return z14 ? C88410b.m278130b().f365948p : this.f365963h;
    }

    @NonNull
    /* renamed from: d */
    public final JSONObject m278143d(JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (jSONArray.length() > 0) {
            for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                try {
                    if (jSONArray.getJSONObject(i14).has("SubGroups")) {
                        String strOptString = jSONArray.getJSONObject(i14).optString("CustomGroupId");
                        JSONArray jSONArray2 = new JSONArray();
                        JSONArray jSONArray3 = jSONArray.getJSONObject(i14).getJSONArray("SubGroups");
                        jSONObject2.put(strOptString, jSONArray.getJSONObject(i14).optBoolean("ShowSubgroupToggle"));
                        for (int i15 = 0; i15 < jSONArray3.length(); i15++) {
                            jSONArray2.put(jSONArray3.getJSONObject(i15).optString("CustomGroupId"));
                            jSONObject.put(strOptString, jSONArray2);
                        }
                    }
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "OneTrust", "Error in getting subgroups for a category on TV, err: " + e14.getMessage());
                }
            }
        }
        this.f365959d = jSONObject2;
        return jSONObject;
    }

    /* renamed from: e */
    public final void m278144e(@NonNull Context context) {
        C19666x c19666x = this.f365966k;
        C19643c c19643c = c19666x.f65413n;
        C19643c c19643c2 = c19666x.f65412m;
        C19643c c19643c3 = c19666x.f65415p;
        C19643c c19643c4 = c19666x.f65414o;
        C19643c c19643c5 = c19666x.f65417r;
        boolean z14 = Boolean.parseBoolean(c19666x.f65396I);
        boolean z15 = Boolean.parseBoolean(this.f365966k.f65398K);
        boolean z16 = Boolean.parseBoolean(this.f365966k.f65397J);
        int i14 = 8;
        int i15 = z14 ? 0 : 8;
        int i16 = z15 ? 0 : 8;
        if (z16 && !C19598b.m55455u(this.f365966k.f65417r.f65264e)) {
            i14 = 0;
        }
        c19643c.f65265f = i15;
        c19643c2.f65265f = i15;
        c19643c3.f65265f = i16;
        c19643c4.f65265f = i16;
        c19643c5.f65265f = i14;
        String string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OTT_LAST_GIVEN_CONSENT", "0");
        if (0 == (C19598b.m55455u(string) ? 0L : Long.parseLong(string))) {
            c19643c3.f65264e = this.f365966k.f65416q.f65264e;
        }
    }

    /* renamed from: g */
    public final void m278145g(C88410b c88410b) {
        C19659q c19659q = this.f365966k.f65389B;
        String str = c88410b.f365941i;
        c19659q.f65333a = str;
        if (C19598b.m55455u(str)) {
            c19659q.f65333a = this.f365966k.f65400a;
        }
        String str2 = c88410b.f365942j;
        c19659q.f65334b = str2;
        if (C19598b.m55455u(str2)) {
            c19659q.f65333a = this.f365966k.f65419t.f65262c;
        }
        c19659q.f65335c = c88410b.f365943k;
        c19659q.f65336d = c88410b.f365944l;
        c19659q.f65337e = c88410b.f365945m;
        c19659q.f65338f = c88410b.f365946n;
    }

    /* renamed from: h */
    public boolean m278146h(@NonNull String str) {
        JSONObject jSONObject = this.f365959d;
        if (jSONObject == null || C19598b.m55455u(str)) {
            return true;
        }
        return jSONObject.optBoolean(str);
    }

    /* renamed from: i */
    public boolean m278147i(@NonNull String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        JSONObject jSONObject = this.f365958c;
        if (!jSONObject.names().toString().contains(str)) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
            if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONArrayOptJSONArray.getString(i14)) == 0) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    /* renamed from: k */
    public String m278148k() {
        String str = this.f365966k.f65400a;
        return str != null ? str : "#FFFFFF";
    }

    /* renamed from: m */
    public JSONObject m278149m(@NonNull Context context) {
        JSONObject jSONObject = this.f365956a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OTT_PC_DATA", null);
        if (C19598b.m55455u(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* renamed from: p */
    public void m278150p(@NonNull Context context) {
        try {
            JSONObject jSONObjectM278149m = m278149m(context);
            this.f365956a = jSONObjectM278149m;
            if (jSONObjectM278149m == null) {
                return;
            }
            String strOptString = jSONObjectM278149m.optString("PcBackgroundColor");
            String strOptString2 = this.f365956a.optString("PcTextColor");
            String strOptString3 = this.f365956a.optString("PcButtonColor");
            String strOptString4 = this.f365956a.optString("MainText");
            String strOptString5 = this.f365956a.optString("MainInfoText");
            String strOptString6 = this.f365956a.optString("ConfirmText");
            String strOptString7 = this.f365956a.optString("PCenterRejectAllButtonText");
            String strOptString8 = this.f365956a.optString("PreferenceCenterConfirmText");
            String strOptString9 = this.f365956a.optString("PcButtonTextColor");
            this.f365957b = this.f365956a.optString("AlwaysActiveText").isEmpty() ? "Always On" : this.f365956a.optString("AlwaysActiveText");
            String strOptString10 = this.f365956a.optString("OptanonLogo");
            this.f365958c = m278143d(C19573z.m55323i(this.f365956a));
            this.f365960e = this.f365956a.optBoolean("IsIabEnabled");
            this.f365961f = this.f365956a.optString("IabType");
            this.f365962g = this.f365956a.optString("PCVendorsCountText");
            this.f365963h = this.f365956a.optString("BConsentText");
            this.f365964i = this.f365956a.optString("BLegitInterestText");
            if (this.f365956a.has("LegIntSettings") && !C19598b.m55455u("LegIntSettings")) {
                this.f365965j = this.f365956a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            String strOptString11 = this.f365956a.optString("VendorListText");
            C88410b c88410bM278130b = C88410b.m278130b();
            C19666x c19666xM55676g = new C19660r(context).m55676g(22);
            this.f365966k = c19666xM55676g;
            if (c19666xM55676g != null) {
                if (C19598b.m55455u(c19666xM55676g.f65410k.f65264e)) {
                    this.f365966k.f65410k.f65264e = strOptString4;
                }
                if (C19598b.m55455u(this.f365966k.f65411l.f65264e)) {
                    this.f365966k.f65411l.f65264e = strOptString5;
                }
                m278133f(this.f365966k.f65422w, strOptString6, strOptString3, strOptString9);
                m278133f(this.f365966k.f65423x, strOptString7, strOptString3, strOptString9);
                m278133f(this.f365966k.f65424y, strOptString8, strOptString3, strOptString9);
                this.f365966k.f65424y.mo55575b(0);
                if (C19598b.m55455u(this.f365966k.f65388A.m55664a())) {
                    this.f365966k.f65388A.f65331b = strOptString10;
                }
                if (C19598b.m55455u(this.f365966k.f65400a)) {
                    this.f365966k.f65400a = strOptString;
                }
                m278145g(c88410bM278130b);
                C19643c c19643c = this.f365966k.f65411l;
                if (C19598b.m55455u(c19643c.f65262c)) {
                    c19643c.f65262c = strOptString2;
                }
                if (C19598b.m55455u(this.f365966k.f65392E.f65325a.f65264e)) {
                    this.f365966k.f65392E.f65325a.f65264e = strOptString11;
                }
                this.f365966k.f65393F.f65325a.f65264e = this.f365956a.optString("ThirdPartyCookieListText");
                m278144e(context);
            }
            C19567t c19567t = new C19567t(context);
            this.f365968m = c19567t.m55260a(context);
            this.f365967l = c19567t.m55261b(this.f365956a);
            this.f365969n = this.f365956a.optString("PCenterVendorListDescText", "");
            this.f365970o = this.f365956a.optBoolean("ShowCookieList");
            this.f365971p = this.f365956a.optString("IabLegalTextUrl");
            this.f365972q = this.f365956a.optString("PCVendorFullLegalText");
            this.f365973r = this.f365956a.optString("PCIllusText");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while parsing preference center data, error: " + e14.getMessage());
        }
    }

    /* renamed from: q */
    public int m278151q(@NonNull JSONObject jSONObject) {
        String strM278136n = m278136n(jSONObject);
        return (C19598b.m55455u(strM278136n) || !this.f365960e || "*".equals(strM278136n)) ? 8 : 0;
    }

    @NonNull
    /* renamed from: r */
    public String m278152r() {
        String str = this.f365966k.f65411l.f65262c;
        return str != null ? str : "#696969";
    }

    /* renamed from: s */
    public int m278153s(@NonNull JSONObject jSONObject) {
        return (jSONObject.optBoolean("ShowSDKListLink") && this.f365970o && m278134j(jSONObject)) ? 0 : 8;
    }

    /* renamed from: t */
    public boolean m278154t() {
        return this.f365960e || C88410b.m278130b().f365947o;
    }

    /* renamed from: u */
    public int m278155u(@NonNull JSONObject jSONObject) {
        return (jSONObject.optString(ConstantsKt.STATUS).contains("always") || !m278146h(jSONObject.optString("Parent"))) ? 8 : 0;
    }
}
