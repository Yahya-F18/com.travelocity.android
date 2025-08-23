package zq3;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.Html;
import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesEditorC19592c;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19633e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19650h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19657o;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19658p;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19663u;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: zq3.a */
/* loaded from: classes11.dex */
public final class C88409a {

    /* renamed from: h */
    public static C88409a f365924h;

    /* renamed from: a */
    public JSONObject f365925a;

    /* renamed from: c */
    public boolean f365927c;

    /* renamed from: e */
    public C19633e f365929e;

    /* renamed from: f */
    public C19663u f365930f;

    /* renamed from: b */
    public String f365926b = "";

    /* renamed from: d */
    public String f365928d = "";

    /* renamed from: g */
    public C19648f f365931g = new C19648f();

    /* renamed from: d */
    public static void m278121d(@NonNull C19648f c19648f, @NonNull String str, @NonNull String str2, @NonNull String str3) {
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
        m278122e(c19648f, str3, c88410bM278130b);
        c19648f.mo55575b((!C19573z.m55339y(c19648f.f65305h, false) || C19598b.m55455u(c19648f.mo55574a())) ? 8 : 0);
        c19648f.f65306i = c88410bM278130b.f365937e;
        c19648f.f65307j = c88410bM278130b.f365938f;
    }

    /* renamed from: e */
    public static void m278122e(@NonNull C19648f c19648f, @NonNull String str, C88410b c88410b) {
        String str2;
        if (c88410b.f365951s) {
            c19648f.f65301d = str;
            str2 = c88410b.f365938f;
        } else {
            str2 = "";
            c19648f.f65301d = "";
        }
        c19648f.f65308k = str2;
    }

    /* renamed from: h */
    public static synchronized C88409a m278123h() {
        try {
            if (f365924h == null) {
                f365924h = new C88409a();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f365924h;
    }

    @NonNull
    /* renamed from: a */
    public String m278124a() {
        String str = this.f365930f.f65355a;
        return str != null ? str : "#FFFFFF";
    }

    /* renamed from: b */
    public void m278125b(@NonNull Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strReplace;
        boolean z14;
        SharedPreferencesC19595f sharedPreferencesC19595f;
        try {
            JSONObject jSONObject = this.f365925a;
            String str6 = "";
            if (jSONObject == null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                Boolean bool = Boolean.FALSE;
                if (C19573z.m55339y(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z14 = true;
                } else {
                    z14 = false;
                    sharedPreferencesC19595f = null;
                }
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new SharedPreferencesC19595f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new SharedPreferencesEditorC19592c(sharedPreferences4, context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new C19602d(context).m55492p(sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "")), 0));
                }
                if (z14) {
                    sharedPreferences = sharedPreferencesC19595f;
                }
                String string = sharedPreferences.getString("OTT_BANNER_DATA", null);
                jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : null;
            }
            this.f365925a = jSONObject;
            String strOptString = jSONObject.optString("BackgroundColor");
            this.f365926b = this.f365925a.optString("TextColor");
            String strOptString2 = this.f365925a.optString("BannerTitle");
            String strOptString3 = this.f365925a.optString("AlertNoticeText");
            String strOptString4 = this.f365925a.optString("AlertAllowCookiesText");
            String strOptString5 = this.f365925a.optString("BannerRejectAllButtonText");
            String strOptString6 = this.f365925a.optString("AlertMoreInfoText");
            String strOptString7 = this.f365925a.optString("ButtonColor");
            String strOptString8 = this.f365925a.optString("ButtonColor");
            String strOptString9 = this.f365925a.optString("BannerMPButtonColor");
            String strOptString10 = this.f365925a.optString("ButtonTextColor");
            String strOptString11 = this.f365925a.optString("BannerMPButtonTextColor");
            this.f365927c = this.f365925a.optBoolean("IsIabEnabled");
            String strOptString12 = this.f365925a.optString("BannerDPDTitle");
            String strOptString13 = this.f365925a.optString("BannerDPDDescription");
            if (strOptString13.isEmpty()) {
                str3 = strOptString;
                str2 = strOptString2;
                str = strOptString3;
                str4 = strOptString6;
                str5 = strOptString9;
            } else {
                str = strOptString3;
                str2 = strOptString2;
                str3 = strOptString;
                if (Pattern.compile(".*\\<[^>]+>.*", 32).matcher(strOptString13).matches()) {
                    str4 = strOptString6;
                    str5 = strOptString9;
                    String strReplace2 = strOptString13.replace("\\/", AgentHeaderCreator.AGENT_DIVIDER);
                    if (strReplace2.startsWith("[") || strReplace2.endsWith("]")) {
                        strReplace2 = strReplace2.replace("[", "").replace("]", "").replace("\"", "").replace("\\", "");
                    }
                    strReplace = new SpannableStringBuilder(Html.fromHtml(strReplace2, null, new C19638j.a())).toString();
                } else {
                    str4 = strOptString6;
                    str5 = strOptString9;
                    strReplace = strOptString13.replace("[", "").replace("]", "").replace("\"", "").replace("\\", "");
                }
                str6 = strReplace;
            }
            String strOptString14 = this.f365925a.optString("OptanonLogo");
            String strOptString15 = this.f365925a.optString("BannerAdditionalDescription");
            this.f365928d = this.f365925a.optString("BannerAdditionalDescPlacement");
            C19663u c19663uM55678j = new C19660r(context).m55678j();
            this.f365930f = c19663uM55678j;
            if (c19663uM55678j != null) {
                m278127f(c19663uM55678j.f65362h);
                m278121d(this.f365930f.f65363i, strOptString4, strOptString7, strOptString10);
                m278121d(this.f365930f.f65364j, strOptString5, strOptString8, strOptString10);
                m278121d(this.f365930f.f65365k, str4, str5, strOptString11);
                C88410b c88410bM278130b = C88410b.m278130b();
                C19648f c19648f = c88410bM278130b.f365954v;
                String strMo55576c = c19648f.mo55576c();
                C19648f c19648f2 = this.f365930f.f65365k;
                if (!C19598b.m55455u(strMo55576c)) {
                    c19648f2.f65300c = strMo55576c;
                    if (c88410bM278130b.f365951s) {
                        c19648f2.f65301d = strMo55576c;
                    }
                }
                String str7 = c19648f.f65299b;
                if (!C19598b.m55455u(str7)) {
                    c19648f2.f65299b = str7;
                }
                m278128g(this.f365925a);
                if (C19598b.m55455u(this.f365930f.f65355a)) {
                    this.f365930f.f65355a = str3;
                }
                m278126c(this.f365930f.f65357c, str2);
                m278126c(this.f365930f.f65359e, str);
                C19643c c19643c = this.f365930f.f65358d;
                m278126c(c19643c, strOptString12);
                String str8 = c19643c.f65264e;
                c19643c.f65265f = (str8 == null || C19598b.m55455u(str8) || !this.f365927c) ? 8 : 0;
                C19643c c19643c2 = this.f365930f.f65360f;
                m278126c(c19643c2, str6);
                String str9 = c19643c2.f65264e;
                c19643c2.f65265f = (str9 == null || C19598b.m55455u(str9) || !this.f365927c) ? 8 : 0;
                m278126c(this.f365930f.f65361g, strOptString15);
                C19658p c19658p = this.f365930f.f65368n;
                if (C19598b.m55455u(c19658p.m55664a())) {
                    c19658p.f65331b = strOptString14;
                }
                C19657o c19657o = this.f365930f.f65366l;
                if (C19598b.m55455u(c19657o.f65325a.f65264e)) {
                    c19657o.f65325a.f65264e = this.f365925a.optString("BannerLinkText");
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error while parsing Banner data, error: " + e14.getMessage());
        }
    }

    /* renamed from: c */
    public final void m278126c(@NonNull C19643c c19643c, @NonNull String str) {
        if (C19598b.m55455u(c19643c.f65262c)) {
            c19643c.f65262c = this.f365926b;
        }
        if (C19598b.m55455u(c19643c.f65264e)) {
            c19643c.f65264e = str;
        }
        c19643c.f65265f = C19598b.m55455u(c19643c.f65264e) ? 8 : 0;
    }

    /* renamed from: f */
    public final void m278127f(@NonNull C19650h c19650h) {
        C19633e c19633e;
        this.f365929e = new C19633e();
        int i14 = 0;
        if (!C19573z.m55339y(c19650h.f65314d, false)) {
            C19633e c19633e2 = this.f365929e;
            c19633e2.f65224m = 8;
            c19633e2.f65228q = 8;
            return;
        }
        if (!C19573z.m55339y(c19650h.f65313c, false) || C19598b.m55455u(c19650h.f65316f.mo55574a())) {
            C19648f c19648f = new C19648f();
            c19648f.f65306i = C88410b.m278130b().f365937e;
            c19648f.f65307j = C88410b.m278130b().f365938f;
            c19633e = this.f365929e;
            c19633e.f65227p = c19648f;
            c19633e.f65224m = 0;
            i14 = 8;
        } else {
            this.f365929e.f65304g = c19650h.f65316f.mo55574a();
            String strOptString = c19650h.f65311a;
            JSONObject jSONObject = this.f365925a;
            if (strOptString == null || C19598b.m55455u(strOptString)) {
                strOptString = jSONObject != null ? jSONObject.optString("BannerLinksTextColor") : "#E8E8E8";
            }
            if (!C19598b.m55455u(strOptString)) {
                this.f365929e.f65300c = strOptString;
            }
            C19648f c19648f2 = c19650h.f65316f;
            c19648f2.f65306i = C88410b.m278130b().f365937e;
            c19648f2.f65307j = C88410b.m278130b().f365938f;
            c19648f2.f65300c = strOptString;
            c19633e = this.f365929e;
            c19633e.f65227p = c19648f2;
            c19633e.f65224m = 8;
        }
        c19633e.f65228q = i14;
    }

    /* renamed from: g */
    public final void m278128g(@NonNull JSONObject jSONObject) {
        String strOptString = jSONObject.optString("BannerIABPartnersLink");
        C19657o c19657o = this.f365930f.f65367m;
        C19643c c19643c = c19657o.f65325a;
        C19648f c19648f = new C19648f();
        if (C19598b.m55455u(c19643c.f65264e)) {
            c19643c.f65264e = strOptString;
        }
        c19648f.f65304g = c19643c.f65264e;
        int i14 = (C19573z.m55339y(c19657o.f65328d, false) && this.f365927c) ? 0 : 8;
        c19657o.f65327c = i14;
        c19648f.f65309l = i14;
        C88410b c88410bM278130b = C88410b.m278130b();
        C19648f c19648f2 = c88410bM278130b.f365953u;
        String strMo55576c = c19648f2.mo55576c();
        if (C19598b.m55455u(strMo55576c)) {
            strMo55576c = c19643c.f65262c;
            if (C19598b.m55455u(strMo55576c)) {
                strMo55576c = jSONObject.optString("BannerLinksTextColor");
            }
        }
        c19648f.f65300c = strMo55576c;
        String str = c19648f2.f65299b;
        C19648f c19648f3 = this.f365930f.f65365k;
        if (C19598b.m55455u(str)) {
            str = c19648f3.f65299b;
        }
        if (!C19598b.m55455u(str)) {
            c19648f.f65299b = str;
        }
        String str2 = c19648f3.f65306i;
        if (str2 != null) {
            c19648f.f65306i = str2;
        }
        String str3 = c19648f3.f65307j;
        if (str3 != null) {
            c19648f.f65307j = str3;
        }
        m278122e(c19648f, strMo55576c, c88410bM278130b);
        this.f365931g = c19648f;
    }
}
