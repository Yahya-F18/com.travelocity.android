package com.salesforce.marketingcloud.analytics.piwama;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.salesforce.marketingcloud.analytics.piwama.a */
/* loaded from: classes11.dex */
class C20092a extends AbstractC20101j {

    /* renamed from: v */
    private static final Object[] f68321v = {""};

    public C20092a(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h) {
        super(marketingCloudConfig, c20335h);
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.AbstractC20101j
    @NonNull
    /* renamed from: a */
    public JSONObject mo57672a(@NonNull JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("api_key", "849f26e2-2df6-11e4-ab12-14109fdc48df");
            jSONObject2.put("app_id", this.f68374b.applicationId());
            String strMo58658b = this.f68373a.mo58976c().mo58658b(InterfaceC20301b.f69432g, null);
            if (!TextUtils.isEmpty(strMo58658b)) {
                jSONObject2.put("user_id", strMo58658b);
            }
            String strMo58658b2 = this.f68373a.mo58976c().mo58658b(InterfaceC20301b.f69431f, null);
            if (!TextUtils.isEmpty(strMo58658b2)) {
                jSONObject2.put("session_id", strMo58658b2);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", this.f68374b.getAppPackageName());
            jSONObject3.put("user_info", jSONObject);
            jSONObject2.put("payload", jSONObject3);
            return jSONObject2;
        } catch (JSONException e14) {
            C20144g.m57928b(C20100i.f68341m, e14, "Failed to construct PiWama payload JSON Object.", new Object[0]);
            return new JSONObject();
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.piwama.AbstractC20101j
    @NonNull
    /* renamed from: b */
    public Object[] mo57673b() {
        return f68321v;
    }
}
