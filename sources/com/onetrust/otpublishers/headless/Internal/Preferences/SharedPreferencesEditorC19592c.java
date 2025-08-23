package com.onetrust.otpublishers.headless.Internal.Preferences;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Constants.C19540a;
import java.util.Set;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Preferences.c */
/* loaded from: classes11.dex */
public class SharedPreferencesEditorC19592c implements SharedPreferences.Editor {

    /* renamed from: a */
    public final SharedPreferences.Editor f64924a;

    /* renamed from: b */
    public final SharedPreferences.Editor f64925b;

    public SharedPreferencesEditorC19592c(@NonNull SharedPreferences sharedPreferences, @NonNull SharedPreferences sharedPreferences2) {
        this.f64924a = sharedPreferences.edit();
        this.f64925b = sharedPreferences2.edit();
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        this.f64924a.apply();
        this.f64925b.apply();
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor clear() {
        this.f64924a.clear();
        this.f64925b.clear();
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        return this.f64924a.commit() && this.f64925b.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putBoolean(String str, boolean z14) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).putBoolean(str, z14);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putFloat(String str, float f14) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).putFloat(str, f14);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putInt(String str, int i14) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).putInt(str, i14);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putLong(String str, long j14) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).putLong(str, j14);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putString(String str, String str2) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).putString(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).putStringSet(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    @NonNull
    public SharedPreferences.Editor remove(String str) {
        (C19540a.f64773a.contains(str) ? this.f64925b : this.f64924a).remove(str);
        return this;
    }
}
