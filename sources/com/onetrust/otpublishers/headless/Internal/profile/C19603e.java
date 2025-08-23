package com.onetrust.otpublishers.headless.Internal.profile;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.ClientLogConstants;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.profile.e */
/* loaded from: classes11.dex */
public class C19603e {

    /* renamed from: a */
    public final C19593d f64946a;

    public C19603e(@NonNull Context context) {
        this.f64946a = new C19593d(context, "OTT_DEFAULT_USER", false);
    }

    /* renamed from: a */
    public void m55501a(String str) {
        if (C19598b.m55455u(str)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("culture")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
            if (jSONObject2.has(ClientLogConstants.MOBILE_DATA)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(ClientLogConstants.MOBILE_DATA);
                if (jSONObject3.has("multiProfileConsent")) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("multiProfileConsent");
                    boolean zOptBoolean = jSONObject4.optBoolean("isEnabled", false);
                    boolean zOptBoolean2 = jSONObject4.optBoolean("downloadDataAfterSwitch", false);
                    int iOptInt = jSONObject4.optInt("maxProfilesLimit", 6);
                    OTLogger.m55341a(3, "MultiprofileConsent", "Multiprofile consent isEnabled = " + zOptBoolean + ", downloadAfterSwitch = " + zOptBoolean2 + " , maximumProfileLimit = " + iOptInt);
                    SharedPreferences.Editor editorEdit = this.f64946a.m55392a().edit();
                    editorEdit.putBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", zOptBoolean);
                    editorEdit.putBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", zOptBoolean2);
                    editorEdit.putInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", iOptInt);
                    editorEdit.apply();
                }
            }
        }
    }
}
