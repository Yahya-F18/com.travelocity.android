package com.onetrust.otpublishers.headless.Internal.Preferences;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19596a;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Preferences.b */
/* loaded from: classes11.dex */
public class C19591b {

    /* renamed from: a */
    public C19593d f64923a;

    public C19591b(C19593d c19593d) {
        this.f64923a = c19593d;
    }

    @NonNull
    /* renamed from: b */
    public static JSONObject m55388b(@NonNull Map<String, String> map, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return new JSONObject();
        }
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames == null) {
            return new JSONObject();
        }
        if (map.isEmpty()) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (int i14 = 0; i14 < jSONArrayNames.length(); i14++) {
            try {
                String string = jSONArrayNames.getString(i14);
                JSONObject jSONObject3 = jSONObject.getJSONObject(string);
                if (!C19596a.m55428d(jSONObject3) && jSONObject3.has("CookiesCategoryIds")) {
                    JSONArray jSONArray = jSONObject3.getJSONArray("CookiesCategoryIds");
                    int i15 = 0;
                    while (true) {
                        if (i15 >= jSONArray.length()) {
                            break;
                        }
                        if (map.containsKey(jSONArray.getString(i15).trim())) {
                            jSONObject2.put(string, jSONObject3);
                            break;
                        }
                        i15++;
                    }
                }
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "GeneralVendors", "General Vendor: error on filtering" + e14);
            }
        }
        OTLogger.m55341a(4, "GeneralVendors", "General Vendor: filtered vendors:" + jSONObject2);
        return jSONObject2;
    }

    @NonNull
    /* renamed from: a */
    public JSONObject m55389a() {
        String string = this.f64923a.m55392a().getString("OT_GENERAL_VENDORS", "");
        if (!C19598b.m55455u(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e14) {
                OTLogger.m55341a(3, "GeneralVendors", "Something went wrong while parsing savedGeneral Vendors: " + e14);
            }
        }
        return new JSONObject();
    }

    /* renamed from: c */
    public boolean m55390c() {
        return this.f64923a.m55392a().getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false);
    }

    /* renamed from: d */
    public boolean m55391d() {
        return this.f64923a.m55392a().getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false);
    }
}
