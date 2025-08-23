package io.branch.referral;

import android.annotation.SuppressLint;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BranchLinkData.java */
/* renamed from: io.branch.referral.h */
/* loaded from: classes11.dex */
public class C35132h extends JSONObject {

    /* renamed from: a */
    public Collection<String> f133779a;

    /* renamed from: b */
    public String f133780b;

    /* renamed from: c */
    public int f133781c;

    /* renamed from: d */
    public String f133782d;

    /* renamed from: e */
    public String f133783e;

    /* renamed from: f */
    public String f133784f;

    /* renamed from: g */
    public String f133785g;

    /* renamed from: h */
    public JSONObject f133786h;

    /* renamed from: i */
    public int f133787i;

    /* renamed from: a */
    public String m105048a() {
        return this.f133780b;
    }

    /* renamed from: b */
    public String m105049b() {
        return this.f133785g;
    }

    /* renamed from: c */
    public String m105050c() {
        return this.f133782d;
    }

    /* renamed from: d */
    public int m105051d() {
        return this.f133787i;
    }

    /* renamed from: e */
    public String m105052e() {
        return this.f133783e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C35132h c35132h = (C35132h) obj;
        String str = this.f133780b;
        if (str == null) {
            if (c35132h.f133780b != null) {
                return false;
            }
        } else if (!str.equals(c35132h.f133780b)) {
            return false;
        }
        String str2 = this.f133782d;
        if (str2 == null) {
            if (c35132h.f133782d != null) {
                return false;
            }
        } else if (!str2.equals(c35132h.f133782d)) {
            return false;
        }
        String str3 = this.f133783e;
        if (str3 == null) {
            if (c35132h.f133783e != null) {
                return false;
            }
        } else if (!str3.equals(c35132h.f133783e)) {
            return false;
        }
        String str4 = this.f133784f;
        if (str4 == null) {
            if (c35132h.f133784f != null) {
                return false;
            }
        } else if (!str4.equals(c35132h.f133784f)) {
            return false;
        }
        String str5 = this.f133785g;
        if (str5 == null) {
            if (c35132h.f133785g != null) {
                return false;
            }
        } else if (!str5.equals(c35132h.f133785g)) {
            return false;
        }
        if (this.f133781c != c35132h.f133781c || this.f133787i != c35132h.f133787i) {
            return false;
        }
        Collection<String> collection = this.f133779a;
        if (collection != null) {
            String string = collection.toString();
            Collection<String> collection2 = c35132h.f133779a;
            if (!string.equals(collection2 != null ? collection2.toString() : null)) {
                return false;
            }
        } else if (c35132h.f133779a != null) {
            return false;
        }
        JSONObject jSONObject = this.f133786h;
        if (jSONObject != null) {
            String string2 = jSONObject.toString();
            JSONObject jSONObject2 = c35132h.f133786h;
            if (!string2.equals(jSONObject2 != null ? jSONObject2.toString() : null)) {
                return false;
            }
        } else if (c35132h.f133786h != null) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public JSONObject m105053f() {
        return this.f133786h;
    }

    /* renamed from: g */
    public String m105054g() {
        return this.f133784f;
    }

    /* renamed from: h */
    public Collection<String> m105055h() {
        return this.f133779a;
    }

    @SuppressLint({"DefaultLocale"})
    public int hashCode() {
        int i14 = (this.f133781c + 19) * 19;
        String str = this.f133780b;
        int iHashCode = (i14 + (str == null ? 0 : str.toLowerCase().hashCode())) * 19;
        String str2 = this.f133782d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.toLowerCase().hashCode())) * 19;
        String str3 = this.f133783e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.toLowerCase().hashCode())) * 19;
        String str4 = this.f133784f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.toLowerCase().hashCode())) * 19;
        String str5 = this.f133785g;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.toLowerCase().hashCode())) * 19;
        JSONObject jSONObject = this.f133786h;
        int iHashCode6 = ((iHashCode5 + (jSONObject != null ? jSONObject.toString().toLowerCase().hashCode() : 0)) * 19) + this.f133787i;
        Collection<String> collection = this.f133779a;
        if (collection != null) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                iHashCode6 = (iHashCode6 * 19) + it.next().toLowerCase().hashCode();
            }
        }
        return iHashCode6;
    }

    /* renamed from: i */
    public int m105056i() {
        return this.f133781c;
    }

    /* renamed from: j */
    public void m105057j(String str) throws JSONException {
        if (str != null) {
            this.f133780b = str;
            put(EnumC35160w.Alias.m105253b(), str);
        }
    }

    /* renamed from: k */
    public void m105058k(String str) throws JSONException {
        if (str != null) {
            this.f133785g = str;
            put(EnumC35160w.Campaign.m105253b(), str);
        }
    }

    /* renamed from: l */
    public void m105059l(String str) throws JSONException {
        if (str != null) {
            this.f133782d = str;
            put(EnumC35160w.Channel.m105253b(), str);
        }
    }

    /* renamed from: m */
    public void m105060m(int i14) throws JSONException {
        if (i14 > 0) {
            this.f133787i = i14;
            put(EnumC35160w.Duration.m105253b(), i14);
        }
    }

    /* renamed from: n */
    public void m105061n(String str) throws JSONException {
        if (str != null) {
            this.f133783e = str;
            put(EnumC35160w.Feature.m105253b(), str);
        }
    }

    /* renamed from: o */
    public void m105062o(JSONObject jSONObject) throws JSONException {
        this.f133786h = jSONObject;
        put(EnumC35160w.Data.m105253b(), jSONObject);
    }

    /* renamed from: p */
    public void m105063p() throws JSONException {
        put("source", EnumC35159v.URLSource.m105251b());
    }

    /* renamed from: q */
    public void m105064q(String str) throws JSONException {
        if (str != null) {
            this.f133784f = str;
            put(EnumC35160w.Stage.m105253b(), str);
        }
    }

    /* renamed from: r */
    public void m105065r(Collection<String> collection) throws JSONException {
        if (collection != null) {
            this.f133779a = collection;
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            put(EnumC35160w.Tags.m105253b(), jSONArray);
        }
    }

    /* renamed from: s */
    public void m105066s(int i14) throws JSONException {
        if (i14 != 0) {
            this.f133781c = i14;
            put(EnumC35160w.Type.m105253b(), i14);
        }
    }
}
