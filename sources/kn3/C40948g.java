package kn3;

import android.util.Log;

/* compiled from: Logger.java */
/* renamed from: kn3.g */
/* loaded from: classes10.dex */
public class C40948g {

    /* renamed from: c */
    public static final C40948g f159473c = new C40948g("FirebaseCrashlytics");

    /* renamed from: a */
    public final String f159474a;

    /* renamed from: b */
    public int f159475b = 4;

    public C40948g(String str) {
        this.f159474a = str;
    }

    /* renamed from: f */
    public static C40948g m122788f() {
        return f159473c;
    }

    /* renamed from: a */
    public final boolean m122789a(int i14) {
        return this.f159475b <= i14 || Log.isLoggable(this.f159474a, i14);
    }

    /* renamed from: b */
    public void m122790b(String str) {
        m122791c(str, null);
    }

    /* renamed from: c */
    public void m122791c(String str, Throwable th4) {
        if (m122789a(3)) {
            Log.d(this.f159474a, str, th4);
        }
    }

    /* renamed from: d */
    public void m122792d(String str) {
        m122793e(str, null);
    }

    /* renamed from: e */
    public void m122793e(String str, Throwable th4) {
        if (m122789a(6)) {
            Log.e(this.f159474a, str, th4);
        }
    }

    /* renamed from: g */
    public void m122794g(String str) {
        m122795h(str, null);
    }

    /* renamed from: h */
    public void m122795h(String str, Throwable th4) {
        if (m122789a(4)) {
            Log.i(this.f159474a, str, th4);
        }
    }

    /* renamed from: i */
    public void m122796i(String str) {
        m122797j(str, null);
    }

    /* renamed from: j */
    public void m122797j(String str, Throwable th4) {
        if (m122789a(2)) {
            Log.v(this.f159474a, str, th4);
        }
    }

    /* renamed from: k */
    public void m122798k(String str) {
        m122799l(str, null);
    }

    /* renamed from: l */
    public void m122799l(String str, Throwable th4) {
        if (m122789a(5)) {
            Log.w(this.f159474a, str, th4);
        }
    }
}
