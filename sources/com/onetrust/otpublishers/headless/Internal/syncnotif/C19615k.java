package com.onetrust.otpublishers.headless.Internal.syncnotif;

import android.content.Context;
import android.content.SharedPreferences;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.Internal.syncnotif.k */
/* loaded from: classes11.dex */
public class C19615k {

    /* renamed from: c */
    public boolean f64990c;

    /* renamed from: d */
    public int f64991d;

    /* renamed from: a */
    public JSONObject f64988a = new JSONObject();

    /* renamed from: b */
    public JSONObject f64989b = new JSONObject();

    /* renamed from: e */
    public int f64992e = 10;

    /* renamed from: a */
    public void m55523a(Context context) {
        SharedPreferencesC19595f sharedPreferencesC19595f;
        if (C19827c.m56039j(context, "AppDataParser")) {
            boolean z14 = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                sharedPreferencesC19595f = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                sharedPreferencesC19595f = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            sharedPreferences.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
        }
    }
}
