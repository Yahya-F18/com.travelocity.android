package uo3;

import android.util.Log;

/* compiled from: LogWrapper.java */
/* renamed from: uo3.c */
/* loaded from: classes10.dex */
public class C76123c {

    /* renamed from: a */
    public static C76123c f308582a;

    /* renamed from: c */
    public static synchronized C76123c m238321c() {
        try {
            if (f308582a == null) {
                f308582a = new C76123c();
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f308582a;
    }

    /* renamed from: a */
    public void m238322a(String str) {
        Log.d("FirebasePerformance", str);
    }

    /* renamed from: b */
    public void m238323b(String str) {
        Log.e("FirebasePerformance", str);
    }

    /* renamed from: d */
    public void m238324d(String str) {
        Log.i("FirebasePerformance", str);
    }

    /* renamed from: e */
    public void m238325e(String str) {
        Log.w("FirebasePerformance", str);
    }
}
