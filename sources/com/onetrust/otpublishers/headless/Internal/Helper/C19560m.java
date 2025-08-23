package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.C19574a;
import com.onetrust.otpublishers.headless.Internal.Network.C19584g;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.m */
/* loaded from: classes11.dex */
public class C19560m {

    /* renamed from: a */
    public C19593d f64822a;

    /* renamed from: b */
    public C19594e f64823b;

    public C19560m(@NonNull Context context) {
        C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
        this.f64822a = c19593d;
        this.f64823b = new C19594e(c19593d);
    }

    @NonNull
    /* renamed from: a */
    public String m55220a() {
        return this.f64822a.m55392a().getString("OTT_CONSENT_LOG_DATA", "");
    }

    /* renamed from: b */
    public void m55221b(int i14) {
        this.f64823b.f64930a.m55392a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", i14).apply();
    }

    /* renamed from: c */
    public void m55222c(@NonNull Context context, @NonNull String str) throws JSONException {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        OTLogger.m55341a(4, "consentLoggingDH", "override data subject identifier : " + str);
        JSONObject jSONObject = new JSONObject();
        if (this.f64823b.m55413n().equals(str)) {
            return;
        }
        m55224e(str);
        m55225f();
        if (!C19598b.m55455u(m55220a())) {
            jSONObject = new JSONObject(m55220a());
        }
        if (jSONObject.length() > 0) {
            boolean z14 = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                sharedPreferencesC19595f = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            if (sharedPreferences.getInt("OTT_USER_CONSENT_STATUS", -1) == 1) {
                OTLogger.m55341a(4, "consentLoggingDH", "Consent logging with overridden data subject identifier");
                if (jSONObject.getJSONObject("consentPayload").getJSONArray("purposes").length() > 0) {
                    new C19584g(context).m55368j("https://cookies2-ds.dev.otdev.org/request/v1/", jSONObject.getString("consentApi"), jSONObject.getJSONObject("consentPayload").toString(), 1);
                }
            }
        }
    }

    /* renamed from: d */
    public void m55223d(@NonNull C19574a c19574a) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put(ConditionArgument.JSON_PROPERTY_IDENTIFIER, c19574a.f64865b.f64868c);
        jSONObject.put("purposes", c19574a.f64865b.f64867b);
        jSONObject.put("requestInformation", c19574a.f64865b.f64866a);
        jSONObject2.put("consentApi", c19574a.f64864a);
        jSONObject2.put("consentPayload", jSONObject);
        OTLogger.m55341a(3, "consent data", "data" + jSONObject2);
        this.f64822a.m55392a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject2.toString()).apply();
        this.f64822a.m55392a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        if (this.f64822a.m55392a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
            return;
        }
        String string = this.f64822a.m55392a().getString("OT_CL_DEFAULT_PAYLOAD", "");
        String string2 = this.f64822a.m55392a().getString("OT_CL_DEFAULT_TRANSACTION_VALUES", "");
        JSONObject jSONObject3 = new JSONObject(string);
        jSONObject3.getJSONObject("consentPayload").put("purposes", new JSONArray(string2));
        OTLogger.m55341a(3, "consentLoggingDH", "default payload " + jSONObject3);
        this.f64822a.m55392a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject3.toString()).apply();
    }

    /* renamed from: e */
    public void m55224e(@NonNull String str) {
        this.f64823b.f64930a.m55392a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str).apply();
    }

    /* renamed from: f */
    public void m55225f() throws JSONException {
        try {
            if (C19598b.m55455u(m55220a())) {
                return;
            }
            OTLogger.m55341a(4, "consentLoggingDH", "setting DSID to Consent payload");
            JSONObject jSONObject = new JSONObject(m55220a());
            String strM55413n = this.f64823b.m55413n();
            jSONObject.getJSONObject("consentPayload").put(ConditionArgument.JSON_PROPERTY_IDENTIFIER, strM55413n);
            this.f64822a.m55392a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject.toString()).apply();
            if (this.f64822a.m55392a().getString("OT_CL_DEFAULT_PAYLOAD", "").isEmpty()) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(this.f64822a.m55392a().getString("OT_CL_DEFAULT_PAYLOAD", ""));
            jSONObject2.getJSONObject("consentPayload").put(ConditionArgument.JSON_PROPERTY_IDENTIFIER, strM55413n);
            this.f64822a.m55392a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        } catch (Exception e14) {
            OTLogger.m55341a(6, "consentLoggingDH", "error while setting DSID to consent payload" + e14.getMessage());
        }
    }
}
