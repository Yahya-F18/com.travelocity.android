package pn3;

import bo3.C6798d;
import org.json.JSONException;
import org.json.JSONObject;
import qn3.AbstractC62696f0;
import zn3.InterfaceC88075a;

/* compiled from: RolloutAssignment.java */
/* renamed from: pn3.j */
/* loaded from: classes10.dex */
public abstract class AbstractC60639j {

    /* renamed from: a */
    public static final InterfaceC88075a f241075a = new C6798d().m29337j(C60630a.f241026a).m29336i();

    /* renamed from: a */
    public static AbstractC60639j m189392a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return m189393b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    /* renamed from: b */
    public static AbstractC60639j m189393b(String str, String str2, String str3, String str4, long j14) {
        return new C60631b(str, str2, m189394i(str3), str4, j14);
    }

    /* renamed from: i */
    public static String m189394i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    /* renamed from: c */
    public abstract String mo189318c();

    /* renamed from: d */
    public abstract String mo189319d();

    /* renamed from: e */
    public abstract String mo189320e();

    /* renamed from: f */
    public abstract long mo189321f();

    /* renamed from: g */
    public abstract String mo189322g();

    /* renamed from: h */
    public AbstractC62696f0.e.d.AbstractC90083e m189395h() {
        return AbstractC62696f0.e.d.AbstractC90083e.m195378a().mo195386d(AbstractC62696f0.e.d.AbstractC90083e.b.m195388a().mo195393c(mo189322g()).mo195392b(mo189320e()).mo195391a()).mo195384b(mo189318c()).mo195385c(mo189319d()).mo195387e(mo189321f()).mo195383a();
    }
}
