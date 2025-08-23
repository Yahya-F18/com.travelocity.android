package io.branch.referral;

import android.content.Context;
import io.branch.referral.C35122c;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Collection;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestCreateUrl.java */
/* renamed from: io.branch.referral.e0 */
/* loaded from: classes11.dex */
public class C35127e0 extends AbstractC35125d0 {

    /* renamed from: j */
    public C35132h f133757j;

    /* renamed from: k */
    public boolean f133758k;

    /* renamed from: l */
    public C35122c.d f133759l;

    /* renamed from: m */
    public boolean f133760m;

    public C35127e0(Context context, String str, int i14, int i15, Collection<String> collection, String str2, String str3, String str4, String str5, JSONObject jSONObject, C35122c.d dVar, boolean z14, boolean z15) throws JSONException {
        super(context, EnumC35162y.GetURL);
        this.f133759l = dVar;
        this.f133758k = z14;
        this.f133760m = z15;
        this.f133757j = new C35132h();
        try {
            if (!this.f133740c.m104793C().equals("bnc_no_value")) {
                this.f133757j.put(EnumC35159v.LinkClickID.m105251b(), this.f133740c.m104793C());
            }
            this.f133757j.m105066s(i14);
            this.f133757j.m105060m(i15);
            this.f133757j.m105065r(collection);
            this.f133757j.m105057j(str);
            this.f133757j.m105059l(str2);
            this.f133757j.m105061n(str3);
            this.f133757j.m105064q(str4);
            this.f133757j.m105058k(str5);
            this.f133757j.m105062o(jSONObject);
            this.f133757j.m105063p();
            mo104985E(this.f133757j);
            this.f133757j.remove("anon_id");
            this.f133757j.remove("is_hardware_id_real");
            this.f133757j.remove("hardware_id");
        } catch (JSONException e14) {
            C35134i.m105077m("Caught JSONException " + e14.getMessage());
            this.f133744g = true;
        }
    }

    /* renamed from: Q */
    public final String m105022Q(String str) throws UnsupportedEncodingException {
        try {
            if (C35122c.m104877S().m104935l0() && !str.contains("https://bnc.lt/a/")) {
                str = str.replace(new URL(str).getQuery(), "");
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            sb4.append(str.contains("?") ? "" : "?");
            String string = sb4.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string);
            sb5.append(string.endsWith("?") ? "" : "&");
            String string2 = sb5.toString();
            Collection<String> collectionM105055h = this.f133757j.m105055h();
            if (collectionM105055h != null) {
                for (String str2 : collectionM105055h) {
                    if (str2 != null && str2.length() > 0) {
                        string2 = string2 + EnumC35160w.Tags + "=" + URLEncoder.encode(str2, "UTF8") + "&";
                    }
                }
            }
            String strM105048a = this.f133757j.m105048a();
            if (strM105048a != null && strM105048a.length() > 0) {
                string2 = string2 + EnumC35160w.Alias + "=" + URLEncoder.encode(strM105048a, "UTF8") + "&";
            }
            String strM105050c = this.f133757j.m105050c();
            if (strM105050c != null && strM105050c.length() > 0) {
                string2 = string2 + EnumC35160w.Channel + "=" + URLEncoder.encode(strM105050c, "UTF8") + "&";
            }
            String strM105052e = this.f133757j.m105052e();
            if (strM105052e != null && strM105052e.length() > 0) {
                string2 = string2 + EnumC35160w.Feature + "=" + URLEncoder.encode(strM105052e, "UTF8") + "&";
            }
            String strM105054g = this.f133757j.m105054g();
            if (strM105054g != null && strM105054g.length() > 0) {
                string2 = string2 + EnumC35160w.Stage + "=" + URLEncoder.encode(strM105054g, "UTF8") + "&";
            }
            String strM105049b = this.f133757j.m105049b();
            if (strM105049b != null && strM105049b.length() > 0) {
                string2 = string2 + EnumC35160w.Campaign + "=" + URLEncoder.encode(strM105049b, "UTF8") + "&";
            }
            str = ((string2 + EnumC35160w.Type + "=" + this.f133757j.m105056i() + "&") + EnumC35160w.Duration + "=" + this.f133757j.m105051d()) + "&source=" + EnumC35159v.URLSource.m105251b();
            JSONObject jSONObjectM105053f = this.f133757j.m105053f();
            if (jSONObjectM105053f == null || jSONObjectM105053f.length() <= 0) {
                return str;
            }
            return str + "&data=" + URLEncoder.encode(C35120b.m104781e(jSONObjectM105053f.toString().getBytes(), 2), "UTF8");
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception " + C35134i.m105075j(e14));
            this.f133759l.mo41029a(null, new C35128f("Trouble creating a URL.", -116));
            return str;
        }
    }

    /* renamed from: R */
    public C35132h m105023R() {
        return this.f133757j;
    }

    /* renamed from: S */
    public String m105024S() {
        if (!this.f133740c.m104823W().equals("bnc_no_value")) {
            return m105022Q(this.f133740c.m104823W());
        }
        return m105022Q("https://bnc.lt/a/" + this.f133740c.m104850n());
    }

    /* renamed from: T */
    public void m105025T() {
        C35122c.d dVar = this.f133759l;
        if (dVar != null) {
            dVar.mo41029a(null, new C35128f("Trouble creating a URL.", -105));
        }
    }

    /* renamed from: U */
    public boolean m105026U(Context context) {
        if (super.m105002f(context)) {
            return false;
        }
        C35122c.d dVar = this.f133759l;
        if (dVar == null) {
            return true;
        }
        dVar.mo41029a(null, new C35128f("Trouble creating a URL.", -102));
        return true;
    }

    /* renamed from: V */
    public boolean m105027V() {
        return this.f133758k;
    }

    /* renamed from: W */
    public boolean m105028W() {
        return this.f133760m;
    }

    /* renamed from: X */
    public void m105029X(String str) {
        C35122c.d dVar = this.f133759l;
        if (dVar != null) {
            dVar.mo41029a(str, null);
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: c */
    public void mo104999c() {
        this.f133759l = null;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: o */
    public void mo67667o(int i14, String str) {
        if (this.f133759l != null) {
            String strM105024S = this.f133760m ? m105024S() : null;
            this.f133759l.mo41029a(strM105024S, new C35128f("Trouble creating a URL. " + str, i14));
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: q */
    public boolean mo105010q() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: s */
    public boolean mo105012s() {
        return false;
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: w */
    public void mo67668w(C35141l0 c35141l0, C35122c c35122c) throws JSONException {
        try {
            String string = c35141l0.m105124c().getString("url");
            C35122c.d dVar = this.f133759l;
            if (dVar != null) {
                dVar.mo41029a(string, null);
            }
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception " + C35134i.m105075j(e14));
        }
    }

    @Override // io.branch.referral.AbstractC35125d0
    /* renamed from: y */
    public boolean mo105017y() {
        return true;
    }

    public C35127e0(EnumC35162y enumC35162y, JSONObject jSONObject, Context context) {
        super(enumC35162y, jSONObject, context);
        this.f133758k = true;
        this.f133760m = true;
    }
}
