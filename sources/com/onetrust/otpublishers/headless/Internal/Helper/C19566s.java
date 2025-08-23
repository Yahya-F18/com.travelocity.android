package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.s */
/* loaded from: classes11.dex */
public class C19566s {
    @NonNull
    /* renamed from: b */
    public static JSONArray m55255b(@NonNull JSONObject jSONObject, @NonNull String str) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("purposeID")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("id", jSONObject.getString("purposeID"));
                jSONObject2.put("TransactionType", str);
                jSONArray.put(jSONObject2);
                return jSONArray;
            } catch (JSONException e14) {
                OTLogger.m55341a(6, "GoogleAdInfo", "Error on getting Google Ad purposeID. Error = " + e14.getMessage());
            }
        }
        return jSONArray;
    }

    /* renamed from: c */
    public final void m55256c(Context context, JSONObject jSONObject) {
        OTLogger.m55341a(4, "GoogleAdInfo", "Getting AdvertisingIdClient info in BG thread");
        try {
            boolean zIsLimitAdTrackingEnabled = AdvertisingIdClient.getAdvertisingIdInfo(context).isLimitAdTrackingEnabled();
            C19593d c19593d = new C19593d(context, "OTT_DEFAULT_USER");
            String string = c19593d.m55392a().getString("OT_IS_LIMIT_AD_TRACKING_ENABLED", "");
            if (C19598b.m55455u(string)) {
                c19593d.m55392a().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(zIsLimitAdTrackingEnabled)).apply();
                OTLogger.m55341a(4, "GoogleAdInfo", "Saving Google Ad isLimitAdTrackingEnabled, value = " + zIsLimitAdTrackingEnabled);
            } else {
                if (Boolean.parseBoolean(string) == zIsLimitAdTrackingEnabled) {
                    OTLogger.m55341a(4, "GoogleAdInfo", "Google Ad isLimitAdTrackingEnabled status not changed.");
                    return;
                }
                c19593d.m55392a().edit().putString("OT_IS_LIMIT_AD_TRACKING_ENABLED", Boolean.toString(zIsLimitAdTrackingEnabled)).apply();
                OTLogger.m55341a(4, "GoogleAdInfo", "Updating Google Ad isLimitAdTrackingEnabled, value = " + zIsLimitAdTrackingEnabled);
            }
            m55257d(context, jSONObject, zIsLimitAdTrackingEnabled);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "GoogleAdInfo", "Error on saveAndConsentLogGooglePermissionState. Error = " + e14.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x017b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m55257d(@androidx.annotation.NonNull android.content.Context r19, @androidx.annotation.NonNull org.json.JSONObject r20, boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Helper.C19566s.m55257d(android.content.Context, org.json.JSONObject, boolean):void");
    }

    /* renamed from: e */
    public void m55258e(@NonNull final Context context, @NonNull final JSONObject jSONObject) {
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Helper.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f64838d.m55256c(context, jSONObject);
            }
        }).start();
    }
}
