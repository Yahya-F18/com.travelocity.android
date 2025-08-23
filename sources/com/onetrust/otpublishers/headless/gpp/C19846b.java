package com.onetrust.otpublishers.headless.gpp;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19590a;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.gpp.b */
/* loaded from: classes11.dex */
public class C19846b {

    /* renamed from: d */
    public static final Integer f66451d = 10;

    /* renamed from: e */
    public static final Integer f66452e = 30;

    /* renamed from: a */
    public Context f66453a;

    /* renamed from: b */
    public Map<String, Integer> f66454b = new HashMap();

    /* renamed from: c */
    public C19590a f66455c;

    public C19846b(@NonNull Context context) {
        this.f66455c = new C19590a(context);
        this.f66453a = context;
        m56118h();
    }

    /* renamed from: e */
    public static boolean m56111e(String str) {
        return !C19598b.m55455u(str) && str.startsWith("IABGPP_TCFEU2_");
    }

    /* renamed from: a */
    public void m56112a() {
        if (this.f66454b.isEmpty()) {
            m56118h();
        }
        if (this.f66454b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.f66454b.keySet()) {
            if (!C19598b.m55455u(str)) {
                this.f66455c.m55383a(str);
            }
        }
    }

    /* renamed from: b */
    public void m56113b(@NonNull String str, @NonNull String str2, String str3) {
        OTLogger.m55341a(3, "GppDataStorage", "Saving Gpp data to default Shared Preferences");
        OTLogger.m55341a(3, "OneTrust", "Gpp string: " + str);
        this.f66455c.f64922a.edit().putString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str).apply();
        OTLogger.m55341a(3, "GppDataStorage", "Gpp version: 1");
        this.f66455c.f64922a.edit().putInt(OTGppKeys.IAB_GPP_HDR_VERSION, 1).apply();
        OTLogger.m55341a(3, "GppDataStorage", "Gpp Section Ids: " + str2);
        this.f66455c.f64922a.edit().putString(OTGppKeys.IAB_GPP_HDR_SECTIONS, str2).apply();
        OTLogger.m55341a(3, "GppDataStorage", "Gpp current region section id: " + str3);
        this.f66455c.f64922a.edit().putString(OTGppKeys.IAB_GPP_GPP_SID, str3).apply();
    }

    /* renamed from: c */
    public final void m56114c(JSONObject jSONObject) {
        for (String str : this.f66454b.keySet()) {
            if (!C19598b.m55455u(str)) {
                Integer num = this.f66454b.get(str);
                if (f66451d.equals(num) && this.f66455c.f64922a.contains(str)) {
                    jSONObject.put(str, this.f66455c.m55386d(str));
                }
                if (f66452e.equals(num) && this.f66455c.f64922a.contains(str)) {
                    jSONObject.put(str, this.f66455c.m55387e(str));
                }
            }
        }
    }

    /* renamed from: d */
    public final void m56115d(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (jSONObject.has(str)) {
            C19590a c19590a = this.f66455c;
            c19590a.f64922a.edit().putString(str, jSONObject.optString(str)).apply();
        }
    }

    /* renamed from: f */
    public void m56116f() {
        if (this.f66454b.isEmpty()) {
            m56118h();
        }
        if (this.f66454b.keySet().isEmpty()) {
            return;
        }
        for (String str : this.f66454b.keySet()) {
            if (m56111e(str)) {
                this.f66455c.m55383a(str);
            }
        }
    }

    /* renamed from: g */
    public final void m56117g(JSONObject jSONObject) {
        for (String str : this.f66454b.keySet()) {
            if (!C19598b.m55455u(str)) {
                Integer num = this.f66454b.get(str);
                if (f66451d.equals(num) && this.f66455c.f64922a.contains(str)) {
                    jSONObject.put(str, this.f66455c.m55386d(str));
                }
                if (f66452e.equals(num) && this.f66455c.f64922a.contains(str)) {
                    jSONObject.put(str, this.f66455c.m55387e(str));
                }
                this.f66455c.m55383a(str);
            }
        }
    }

    /* renamed from: h */
    public final void m56118h() {
        Map<String, Integer> map;
        String str;
        Map<String, Integer> map2 = this.f66454b;
        Integer num = f66452e;
        map2.put(OTGppKeys.IAB_GPP_HDR_GPP_STRING, num);
        Map<String, Integer> map3 = this.f66454b;
        Integer num2 = f66451d;
        map3.put(OTGppKeys.IAB_GPP_HDR_VERSION, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_HDR_SECTIONS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_GPP_SID, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_TCFEU2_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USP1_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_US_NAT_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USVA_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USCO_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USCT_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USUT_STRING, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_CMPSDKID, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_CMPSDKVERSION, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_POLICYVERSION, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_GDPRAPPLIES, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHERCC, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, num2);
        if (new C19594e(this.f66453a).m55396C()) {
            map = this.f66454b;
            str = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
        } else {
            map = this.f66454b;
            str = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
        }
        map.put(str, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_VENDORCONSENTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PURPOSECONSENTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESCONSENTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHERCUSTOMPURPOSESLEGITIMATEINTERESTS, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_1, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_2, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_3, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_4, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_5, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_6, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_7, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_8, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_9, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_PUBLISHER_RESTRICTION_10, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USP1_VERSION, num2);
        this.f66454b.put(OTGppKeys.IAB_GPP_USP1_NOTICE, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USP1_OPT_OUT, num);
        this.f66454b.put(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, num);
    }

    /* renamed from: i */
    public void m56119i(@NonNull JSONObject jSONObject) {
        for (String str : this.f66454b.keySet()) {
            if (!C19598b.m55455u(str)) {
                Integer num = this.f66454b.get(str);
                if (jSONObject.has(str) && f66451d.equals(num)) {
                    this.f66455c.m55384b(str, jSONObject.optInt(str));
                }
                if (jSONObject.has(str) && f66452e.equals(num)) {
                    this.f66455c.m55385c(str, jSONObject.optString(str));
                }
            }
        }
    }
}
