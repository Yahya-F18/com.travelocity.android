package com.onetrust.otpublishers.headless.Internal.Helper;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.p */
/* loaded from: classes11.dex */
public class C19563p {

    /* renamed from: a */
    public JSONObject f64835a;

    /* renamed from: b */
    public JSONObject f64836b;

    public C19563p(@NonNull JSONObject jSONObject) {
        new JSONObject();
        this.f64835a = jSONObject;
    }

    /* renamed from: a */
    public void m55249a(@NonNull String str, boolean z14) throws JSONException {
        String str2;
        if (this.f64835a.has(str)) {
            try {
                JSONObject jSONObject = this.f64835a.getJSONObject(str);
                int iOptInt = jSONObject.optInt(OTVendorUtils.CONSENT_TYPE, -1);
                if (-1 == iOptInt || 2 == iOptInt) {
                    return;
                }
                jSONObject.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(z14 ? 1 : 0));
                OTLogger.m55341a(4, "GeneralVendors", "Consent updated for Vendor: " + str + " as " + z14);
                return;
            } catch (JSONException e14) {
                str2 = "error while updating Vendor status:" + e14;
            }
        } else {
            str2 = "Given Vendor ID " + str + " does not match with any existing vendors. Please check and pass the correct Vendor ID";
        }
        OTLogger.m55341a(6, "GeneralVendors", str2);
    }

    /* renamed from: b */
    public void m55250b(JSONObject jSONObject) {
        this.f64836b = null;
    }
}
