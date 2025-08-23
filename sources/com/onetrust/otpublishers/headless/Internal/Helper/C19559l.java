package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Network.C19584g;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19594e;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.l */
/* loaded from: classes11.dex */
public class C19559l {

    /* renamed from: a */
    public final Context f64820a;

    /* renamed from: b */
    public final SharedPreferences f64821b;

    public C19559l(@NonNull Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        this.f64820a = context;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        this.f64821b = z14 ? sharedPreferencesC19595f : sharedPreferences;
    }

    /* renamed from: a */
    public void m55218a(@NonNull JSONObject jSONObject, boolean z14) throws JSONException {
        String string = this.f64821b.getString("OTT_CONSENT_LOG_DATA", "");
        String string2 = this.f64821b.getString("OT_CL_DEFAULT_PAYLOAD", "");
        String str = "consentLogging not initialized.";
        if (!C19598b.m55455u(string)) {
            if (!z14 || !new OTPublishersHeadlessSDK(this.f64820a).shouldShowBanner()) {
                try {
                    JSONObject jSONObject2 = new JSONObject(string);
                    if (m55219b(jSONObject2, jSONObject, z14)) {
                        C19593d c19593d = new C19593d(this.f64820a, "OTT_DEFAULT_USER");
                        new C19594e(c19593d);
                        c19593d.m55392a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject2.toString()).apply();
                        String string3 = jSONObject2.getString("consentApi");
                        String string4 = jSONObject2.getJSONObject("consentPayload").toString();
                        OTLogger.m55341a(4, "ConsentLogging", "payloadObj" + string4);
                        OTLogger.m55341a(4, "ConsentLogging", "consent obj" + jSONObject2);
                        new C19584g(this.f64820a).m55368j("https://cookies2-ds.dev.otdev.org/request/v1/", string3, string4, 1);
                        return;
                    }
                    return;
                } catch (JSONException e14) {
                    OTLogger.m55341a(6, "ConsentLogging", "error in reading old consent data. error - " + e14.getMessage());
                    return;
                }
            }
            try {
                if (C19598b.m55455u(string2)) {
                    OTLogger.m55341a(5, "ConsentLogging", "consentLogging not initialized.");
                    return;
                }
                JSONObject jSONObject3 = new JSONObject(string2);
                OTLogger.m55341a(4, "ConsentLogging", "payloadObj default" + jSONObject3.getJSONObject("consentPayload"));
                OTLogger.m55341a(4, "ConsentLogging", "consent obj default" + jSONObject3);
                new C19584g(this.f64820a).m55368j("https://cookies2-ds.dev.otdev.org/request/v1/", jSONObject3.getString("consentApi"), jSONObject3.getJSONObject("consentPayload").toString(), 1);
                return;
            } catch (JSONException e15) {
                str = "Error while logging consent for default values." + e15.getMessage();
            }
        }
        OTLogger.m55341a(5, "ConsentLogging", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m55219b(@androidx.annotation.NonNull org.json.JSONObject r20, @androidx.annotation.NonNull org.json.JSONObject r21, boolean r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19559l.m55219b(org.json.JSONObject, org.json.JSONObject, boolean):boolean");
    }
}
