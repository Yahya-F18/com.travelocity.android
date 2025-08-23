package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Constants.C19540a;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import java.util.Map;
import java.util.Set;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Preferences.f */
/* loaded from: classes11.dex */
public class SharedPreferencesC19595f implements SharedPreferences {

    /* renamed from: a */
    public final SharedPreferencesEditorC19592c f64932a;

    /* renamed from: b */
    public final SharedPreferences f64933b;

    /* renamed from: c */
    public final SharedPreferences f64934c;

    public SharedPreferencesC19595f(@NonNull Context context, @NonNull SharedPreferences sharedPreferences, @NonNull String str) {
        this.f64933b = sharedPreferences;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new C19602d(context).m55492p(str), 0);
        this.f64934c = sharedPreferences2;
        this.f64932a = new SharedPreferencesEditorC19592c(sharedPreferences, sharedPreferences2);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).contains(str);
    }

    @Override // android.content.SharedPreferences
    @NonNull
    public SharedPreferences.Editor edit() {
        return this.f64932a;
    }

    @Override // android.content.SharedPreferences
    @Deprecated
    public Map<String, ?> getAll() {
        return null;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z14) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).getBoolean(str, z14);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f14) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).getFloat(str, f14);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i14) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).getInt(str, i14);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j14) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).getLong(str, j14);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return (C19540a.f64773a.contains(str) ? this.f64934c : this.f64933b).getStringSet(str, set);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f64933b.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        this.f64934c.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f64933b.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        this.f64934c.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
