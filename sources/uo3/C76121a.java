package uo3;

import java.util.Locale;

/* compiled from: AndroidLogger.java */
/* renamed from: uo3.a */
/* loaded from: classes10.dex */
public class C76121a {

    /* renamed from: c */
    public static volatile C76121a f308579c;

    /* renamed from: a */
    public final C76123c f308580a;

    /* renamed from: b */
    public boolean f308581b;

    public C76121a(C76123c c76123c) {
        this.f308581b = false;
        this.f308580a = c76123c == null ? C76123c.m238321c() : c76123c;
    }

    /* renamed from: e */
    public static C76121a m238306e() {
        if (f308579c == null) {
            synchronized (C76121a.class) {
                try {
                    if (f308579c == null) {
                        f308579c = new C76121a();
                    }
                } finally {
                }
            }
        }
        return f308579c;
    }

    /* renamed from: a */
    public void m238307a(String str) {
        if (this.f308581b) {
            this.f308580a.m238322a(str);
        }
    }

    /* renamed from: b */
    public void m238308b(String str, Object... objArr) {
        if (this.f308581b) {
            this.f308580a.m238322a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* renamed from: c */
    public void m238309c(String str) {
        if (this.f308581b) {
            this.f308580a.m238323b(str);
        }
    }

    /* renamed from: d */
    public void m238310d(String str, Object... objArr) {
        if (this.f308581b) {
            this.f308580a.m238323b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* renamed from: f */
    public void m238311f(String str) {
        if (this.f308581b) {
            this.f308580a.m238324d(str);
        }
    }

    /* renamed from: g */
    public void m238312g(String str, Object... objArr) {
        if (this.f308581b) {
            this.f308580a.m238324d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    /* renamed from: h */
    public boolean m238313h() {
        return this.f308581b;
    }

    /* renamed from: i */
    public void m238314i(boolean z14) {
        this.f308581b = z14;
    }

    /* renamed from: j */
    public void m238315j(String str) {
        if (this.f308581b) {
            this.f308580a.m238325e(str);
        }
    }

    /* renamed from: k */
    public void m238316k(String str, Object... objArr) {
        if (this.f308581b) {
            this.f308580a.m238325e(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public C76121a() {
        this(null);
    }
}
