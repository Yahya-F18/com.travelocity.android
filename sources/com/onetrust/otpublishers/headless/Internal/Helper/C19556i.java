package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.i */
/* loaded from: classes11.dex */
public class C19556i {

    /* renamed from: a */
    public Context f64816a;

    public C19556i(Context context) {
        this.f64816a = context;
    }

    /* renamed from: a */
    public void m55203a(@NonNull String str, int i14) {
        OTLogger.m55341a(4, "OTConsentChanges", "Sending " + str + " broadcast, value = " + i14);
        Intent intent = new Intent(str);
        intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i14);
        intent.setPackage(this.f64816a.getApplicationContext().getPackageName());
        this.f64816a.sendBroadcast(intent);
    }

    /* renamed from: b */
    public void m55204b(@NonNull JSONObject jSONObject) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        Context context = this.f64816a;
        boolean z14 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z14 = true;
            sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            sharedPreferencesC19595f = null;
        }
        if (z14) {
            sharedPreferences = sharedPreferencesC19595f;
        }
        String string = sharedPreferences.getString("OT_GROUP_ID_OBJECT", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int i14 = jSONObject.getInt(next);
                if (jSONObject2.has(next)) {
                    m55203a(next, i14);
                }
            }
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OTConsentChanges", "error in broadcasting status. err = " + e14.getMessage() + " changedConsents = " + jSONObject.toString());
        }
    }
}
