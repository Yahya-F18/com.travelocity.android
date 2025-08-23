package com.salesforce.marketingcloud.analytics.etanalytics;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.AnalyticsManager;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.analytics.C20076c;
import com.salesforce.marketingcloud.analytics.C20077d;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import com.salesforce.marketingcloud.util.C20351g;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.c */
/* loaded from: classes11.dex */
public class C20081c implements C20148c.c, C20063b.b {

    /* renamed from: d */
    final MarketingCloudConfig f68289d;

    /* renamed from: e */
    final String f68290e;

    /* renamed from: f */
    final C20335h f68291f;

    /* renamed from: g */
    final C20148c f68292g;

    /* renamed from: h */
    final C20063b f68293h;

    /* renamed from: i */
    private final C20163l f68294i;

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.c$a */
    public class a extends AbstractRunnableC20158g {
        public a(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            List<C20075b> listMo58724c = C20081c.this.f68291f.m58980h().mo58724c(C20081c.this.f68291f.mo58975b());
            if (listMo58724c.isEmpty()) {
                C20081c.this.f68293h.m57587d(AbstractC20062a.a.f68195c);
                return;
            }
            EnumC20146a enumC20146a = EnumC20146a.f68694h;
            C20081c c20081c = C20081c.this;
            MarketingCloudConfig marketingCloudConfig = c20081c.f68289d;
            InterfaceC20301b interfaceC20301bMo58976c = c20081c.f68291f.mo58976c();
            C20081c c20081c2 = C20081c.this;
            C20147b c20147bM57971a = enumC20146a.m57971a(marketingCloudConfig, interfaceC20301bMo58976c, c20081c2.m57650a(c20081c2.f68289d.applicationId(), C20081c.this.f68290e, listMo58724c).toString());
            c20147bM57971a.m57985a(C20076c.m57625a(listMo58724c));
            C20081c.this.f68292g.m58019a(c20147bM57971a);
        }
    }

    public C20081c(MarketingCloudConfig marketingCloudConfig, String str, C20335h c20335h, C20148c c20148c, C20063b c20063b, @NonNull C20163l c20163l) {
        this.f68289d = (MarketingCloudConfig) C20351g.m59061a(marketingCloudConfig, "Config is null");
        this.f68290e = (String) C20351g.m59061a(str, "DeviceId is null");
        this.f68291f = (C20335h) C20351g.m59061a(c20335h, "MCStorage is null");
        this.f68292g = (C20148c) C20351g.m59061a(c20148c, "RequestManager is null");
        this.f68293h = (C20063b) C20351g.m59061a(c20063b, "AlarmScheduler is null");
        this.f68294i = c20163l;
        c20148c.m58018a(EnumC20146a.f68694h, this);
        c20063b.m57580a(this, AbstractC20062a.a.f68195c);
    }

    /* renamed from: a */
    public JSONArray m57650a(String str, String str2, List<C20075b> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (C20075b c20075b : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("etAppId", str);
                jSONObject.put("deviceId", str2);
                jSONObject.put("eventDate", C20354j.m59071a(c20075b.m57611b()));
                jSONObject.put("value", c20075b.m57620g());
                jSONObject.put("analyticTypes", new JSONArray((Collection) Collections.singletonList(Integer.valueOf(c20075b.m57608a()))));
                jSONObject.put("objectIds", new JSONArray((Collection) c20075b.m57622i()));
                String strM57614c = c20075b.m57614c();
                if (!TextUtils.isEmpty(strM57614c)) {
                    JSONObject jSONObject2 = new JSONObject(strM57614c);
                    String strOptString = jSONObject2.optString("requestId");
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject.put("requestId", strOptString);
                    }
                    JSONObject jSONObject3 = jSONObject2.optJSONObject("propertyBag") != null ? jSONObject2.getJSONObject("propertyBag") : new JSONObject();
                    jSONObject3.put(C20314k.a.f69530b, "Android");
                    jSONObject.put("propertyBag", jSONObject3);
                }
                jSONArray.put(jSONObject);
            } catch (Exception e14) {
                C20144g.m57928b(AnalyticsManager.TAG, e14, "Failed to update EtAnalyticItem or convert it to JSON for transmission.", new Object[0]);
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    public void m57653b() {
        this.f68292g.m58017a(EnumC20146a.f68694h);
        C20063b c20063b = this.f68293h;
        AbstractC20062a.a aVar = AbstractC20062a.a.f68195c;
        c20063b.m57587d(aVar);
        this.f68293h.m57588e(aVar);
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public void mo57589a(@NonNull AbstractC20062a.a aVar) {
        if (aVar == AbstractC20062a.a.f68195c) {
            m57651a();
        }
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) {
        if (!c20149d.m58028g()) {
            C20144g.m57931c(AnalyticsManager.TAG, "Request failed: %d - %s", Integer.valueOf(c20149d.m58023b()), c20149d.m58026e());
            this.f68293h.m57584b(AbstractC20062a.a.f68195c);
            return;
        }
        this.f68293h.m57585c(AbstractC20062a.a.f68195c);
        if (c20147b.m58000q() != null) {
            this.f68294i.m58122b().execute(new C20077d(this.f68291f.m58980h(), C20076c.m57626a(c20147b.m58000q())));
        }
    }

    /* renamed from: a */
    public void m57651a() {
        this.f68294i.m58122b().execute(new a("send_analytics", new Object[0]));
    }
}
