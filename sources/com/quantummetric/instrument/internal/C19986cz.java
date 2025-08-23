package com.quantummetric.instrument.internal;

import org.json.JSONException;

/* renamed from: com.quantummetric.instrument.internal.cz */
/* loaded from: classes11.dex */
public final class C19986cz {

    /* renamed from: a */
    private final C20011dw f67340a;

    /* renamed from: b */
    private final C20008dt f67341b;

    /* renamed from: c */
    private final C20031k f67342c;

    /* renamed from: d */
    private C19973cm f67343d;

    /* renamed from: e */
    private C19943bk f67344e;

    public C19986cz(C20011dw c20011dw, C20008dt c20008dt, C20031k c20031k) {
        this.f67340a = c20011dw;
        this.f67341b = c20008dt;
        this.f67342c = c20031k;
    }

    /* renamed from: a */
    public final void m56841a() {
        this.f67340a.m57157m();
    }

    /* renamed from: b */
    public final C20011dw m56843b() {
        return this.f67340a;
    }

    /* renamed from: c */
    public final boolean m56844c() {
        return this.f67343d != null;
    }

    /* renamed from: d */
    public final C19973cm m56845d() {
        return this.f67343d;
    }

    /* renamed from: e */
    public final C19943bk m56846e() {
        if (this.f67344e == null) {
            synchronized (this) {
                try {
                    if (this.f67344e == null) {
                        this.f67344e = new C19943bk();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67344e;
    }

    /* renamed from: f */
    public final C20008dt m56847f() {
        return this.f67341b;
    }

    /* renamed from: g */
    public final C20031k m56848g() {
        return this.f67342c;
    }

    /* renamed from: a */
    public final void m56842a(String str, C19959c c19959c, C20005dq c20005dq, C19985cy c19985cy) throws JSONException {
        this.f67343d = new C19973cm(str, c19959c, c20005dq, c19985cy);
    }
}
