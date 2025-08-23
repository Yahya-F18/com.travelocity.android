package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Preferences.d */
/* loaded from: classes11.dex */
public class C19593d {

    /* renamed from: a */
    public final SharedPreferences f64926a;

    /* renamed from: b */
    public SharedPreferencesC19595f f64927b;

    /* renamed from: c */
    public boolean f64928c;

    /* renamed from: d */
    public final Context f64929d;

    public C19593d(@NonNull Context context, @NonNull String str) {
        this.f64929d = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0);
        this.f64926a = sharedPreferences;
        if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            this.f64928c = true;
            this.f64927b = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }

    @NonNull
    /* renamed from: a */
    public SharedPreferences m55392a() {
        return this.f64928c ? this.f64927b : this.f64926a;
    }

    /* renamed from: b */
    public boolean m55393b() {
        SharedPreferences sharedPreferencesM55392a = m55392a();
        String string = sharedPreferencesM55392a.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        if (C19598b.m55455u(string)) {
            return false;
        }
        boolean z14 = Boolean.parseBoolean(string);
        int i14 = sharedPreferencesM55392a.getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1);
        if (z14 && i14 == 1) {
            return false;
        }
        return z14;
    }

    public C19593d(@NonNull Context context, @NonNull String str, boolean z14) {
        this.f64929d = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str, 0);
        this.f64926a = sharedPreferences;
        if (z14 && C19573z.m55339y(new C19593d(context, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            this.f64928c = z14;
            this.f64927b = new SharedPreferencesC19595f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
    }
}
