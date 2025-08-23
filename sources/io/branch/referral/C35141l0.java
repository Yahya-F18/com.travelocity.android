package io.branch.referral;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import org.json.JSONObject;

/* compiled from: ServerResponse.java */
/* renamed from: io.branch.referral.l0 */
/* loaded from: classes11.dex */
public class C35141l0 {

    /* renamed from: a */
    public int f133822a;

    /* renamed from: b */
    public String f133823b;

    /* renamed from: c */
    public Object f133824c;

    /* renamed from: d */
    public String f133825d;

    /* renamed from: e */
    public String f133826e;

    public C35141l0(String str, int i14, String str2, String str3) {
        this.f133823b = str;
        this.f133822a = i14;
        this.f133825d = str2;
        this.f133826e = str3;
    }

    /* renamed from: a */
    public String m105122a() {
        String string = "";
        try {
            JSONObject jSONObjectM105124c = m105124c();
            if (jSONObjectM105124c == null || !jSONObjectM105124c.has("error") || !jSONObjectM105124c.getJSONObject("error").has(GrowthMobileProviderImpl.MESSAGE) || (string = jSONObjectM105124c.getJSONObject("error").getString(GrowthMobileProviderImpl.MESSAGE)) == null || string.trim().length() <= 0) {
                return string;
            }
            return string + TypeaheadConstants.DOT_VALUE;
        } catch (Exception e14) {
            C35134i.m105077m("Caught Exception " + e14.getMessage());
            return string;
        }
    }

    /* renamed from: b */
    public String m105123b() {
        return this.f133826e;
    }

    /* renamed from: c */
    public JSONObject m105124c() {
        Object obj = this.f133824c;
        return obj instanceof JSONObject ? (JSONObject) obj : new JSONObject();
    }

    /* renamed from: d */
    public int m105125d() {
        return this.f133822a;
    }

    /* renamed from: e */
    public void m105126e(Object obj) {
        this.f133824c = obj;
    }
}
