package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: PreferenceManager.java */
/* renamed from: androidx.preference.b */
/* loaded from: classes12.dex */
public class C4636b {
    /* renamed from: a */
    public static SharedPreferences m22110a(Context context) {
        return context.getSharedPreferences(m22112c(context), m22111b());
    }

    /* renamed from: b */
    public static int m22111b() {
        return 0;
    }

    /* renamed from: c */
    public static String m22112c(Context context) {
        return context.getPackageName() + "_preferences";
    }
}
