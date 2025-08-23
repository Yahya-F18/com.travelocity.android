package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Preferences.a */
/* loaded from: classes11.dex */
public class C19590a {

    /* renamed from: a */
    public SharedPreferences f64922a;

    public C19590a(@NonNull Context context) {
        this.f64922a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* renamed from: a */
    public void m55383a(String str) {
        if (this.f64922a.contains(str)) {
            this.f64922a.edit().remove(str).apply();
        }
    }

    /* renamed from: b */
    public void m55384b(@NonNull String str, int i14) {
        this.f64922a.edit().putInt(str, i14).apply();
    }

    /* renamed from: c */
    public void m55385c(@NonNull String str, String str2) {
        this.f64922a.edit().putString(str, str2).apply();
    }

    /* renamed from: d */
    public int m55386d(String str) {
        return this.f64922a.getInt(str, -1);
    }

    /* renamed from: e */
    public String m55387e(String str) {
        return this.f64922a.getString(str, "");
    }
}
