package com.quantummetric.instrument.internal;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.quantummetric.instrument.CriticalErrorListener;
import com.quantummetric.instrument.QuantumMetric;
import org.json.JSONException;

/* renamed from: com.quantummetric.instrument.internal.cy */
/* loaded from: classes11.dex */
public class C19985cy {

    /* renamed from: a */
    private static C19985cy f67317a;

    /* renamed from: b */
    private Context f67318b;

    /* renamed from: c */
    private C19997di f67319c;

    /* renamed from: d */
    private C19931b f67320d;

    /* renamed from: e */
    private CriticalErrorListener f67321e;

    /* renamed from: f */
    private C20040p f67322f;

    /* renamed from: g */
    private volatile C19986cz f67323g;

    /* renamed from: h */
    private C20033l f67324h;

    /* renamed from: i */
    private C20037n f67325i;

    /* renamed from: j */
    private C20005dq f67326j;

    /* renamed from: k */
    private C20021f f67327k;

    /* renamed from: l */
    private C20041q f67328l;

    /* renamed from: m */
    private C20023g f67329m;

    /* renamed from: n */
    private C19955bw f67330n;

    /* renamed from: o */
    private C19908ad f67331o;

    /* renamed from: p */
    private C20046v f67332p;

    /* renamed from: q */
    private C20035m f67333q;

    /* renamed from: r */
    private C19975co f67334r;

    /* renamed from: s */
    private C19979cs f67335s;

    /* renamed from: t */
    private C19980ct f67336t;

    /* renamed from: u */
    private C19959c f67337u;

    /* renamed from: v */
    private C20003do f67338v;

    /* renamed from: w */
    private C20000dl f67339w;

    /* renamed from: a */
    public static C19985cy m56806a() {
        if (f67317a == null) {
            synchronized (C19985cy.class) {
                try {
                    if (f67317a == null) {
                        f67317a = new C19985cy();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return f67317a;
    }

    /* renamed from: A */
    public final C20046v m56807A() {
        if (this.f67332p == null) {
            synchronized (this) {
                try {
                    if (this.f67332p == null) {
                        this.f67332p = new C20046v();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67332p;
    }

    /* renamed from: B */
    public final C19975co m56808B() {
        if (this.f67334r == null) {
            synchronized (this) {
                try {
                    if (this.f67334r == null) {
                        this.f67334r = new C19975co(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67334r;
    }

    /* renamed from: C */
    public final C19979cs m56809C() {
        if (this.f67335s == null) {
            synchronized (this) {
                try {
                    if (this.f67335s == null) {
                        this.f67335s = new C19979cs(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67335s;
    }

    /* renamed from: D */
    public final C19980ct m56810D() {
        if (this.f67336t == null) {
            synchronized (this) {
                try {
                    if (this.f67336t == null) {
                        this.f67336t = new C19980ct();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67336t;
    }

    /* renamed from: E */
    public final C20003do m56811E() {
        if (this.f67338v == null) {
            synchronized (this) {
                try {
                    if (this.f67338v == null) {
                        this.f67338v = new C20003do(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67338v;
    }

    /* renamed from: b */
    public final boolean m56816b() {
        return this.f67323g != null;
    }

    /* renamed from: c */
    public final boolean m56817c() {
        return this.f67323g != null && this.f67323g.m56844c();
    }

    /* renamed from: d */
    public final void m56818d() {
        if (this.f67323g != null) {
            this.f67323g.m56841a();
            this.f67323g = null;
        }
    }

    /* renamed from: e */
    public final C20011dw m56819e() {
        return this.f67323g.m56843b();
    }

    /* renamed from: f */
    public final C19973cm m56820f() {
        return this.f67323g.m56845d();
    }

    /* renamed from: g */
    public final C19943bk m56821g() {
        return this.f67323g.m56846e();
    }

    /* renamed from: h */
    public final C20008dt m56822h() {
        return this.f67323g.m56847f();
    }

    /* renamed from: i */
    public final C20000dl m56823i() {
        if (this.f67339w == null) {
            synchronized (this) {
                try {
                    if (this.f67339w == null) {
                        this.f67339w = new C20000dl();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67339w;
    }

    /* renamed from: j */
    public final C20031k m56824j() {
        return this.f67323g.m56848g();
    }

    /* renamed from: k */
    public final CriticalErrorListener m56825k() {
        return this.f67321e;
    }

    /* renamed from: l */
    public final Context m56826l() {
        return this.f67318b;
    }

    /* renamed from: m */
    public final C19959c m56827m() {
        if (this.f67337u == null) {
            synchronized (this) {
                try {
                    if (this.f67337u == null) {
                        this.f67337u = new C19959c(this.f67318b);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67337u;
    }

    /* renamed from: n */
    public final C20035m m56828n() {
        if (this.f67333q == null) {
            synchronized (this) {
                try {
                    if (this.f67333q == null) {
                        this.f67333q = new C20035m(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67333q;
    }

    /* renamed from: o */
    public final C19931b m56829o() {
        if (this.f67320d == null) {
            synchronized (this) {
                try {
                    if (this.f67320d == null) {
                        this.f67320d = new C19931b(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67320d;
    }

    /* renamed from: p */
    public final C20040p m56830p() {
        if (this.f67322f == null) {
            synchronized (this) {
                try {
                    if (this.f67322f == null) {
                        this.f67322f = new C20040p(m56829o());
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67322f;
    }

    /* renamed from: q */
    public final C19997di m56831q() {
        if (this.f67319c == null) {
            synchronized (this) {
                try {
                    if (this.f67319c == null) {
                        this.f67319c = new C19997di(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67319c;
    }

    /* renamed from: r */
    public final C20033l m56832r() {
        if (this.f67324h == null) {
            synchronized (this) {
                try {
                    if (this.f67324h == null) {
                        this.f67324h = new C20033l();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67324h;
    }

    /* renamed from: s */
    public final C20037n m56833s() {
        if (this.f67325i == null) {
            synchronized (this) {
                try {
                    if (this.f67325i == null) {
                        this.f67325i = new C20037n(this, m56832r(), m56829o());
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67325i;
    }

    /* renamed from: t */
    public final C20005dq m56834t() {
        if (this.f67326j == null) {
            synchronized (this) {
                try {
                    if (this.f67326j == null) {
                        this.f67326j = new C20005dq(this, m56829o());
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67326j;
    }

    /* renamed from: u */
    public final C20021f m56835u() {
        if (this.f67327k == null) {
            synchronized (this) {
                try {
                    if (this.f67327k == null) {
                        this.f67327k = new C20021f();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67327k;
    }

    /* renamed from: v */
    public final C20041q m56836v() {
        if (this.f67328l == null) {
            synchronized (this) {
                try {
                    if (this.f67328l == null) {
                        this.f67328l = new C20041q(this);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67328l;
    }

    /* renamed from: w */
    public final C20023g m56837w() {
        return this.f67329m;
    }

    /* renamed from: x */
    public final boolean m56838x() {
        C20023g c20023g = this.f67329m;
        return c20023g != null && c20023g.f67803a;
    }

    /* renamed from: y */
    public final C19955bw m56839y() {
        if (this.f67330n == null) {
            synchronized (this) {
                try {
                    if (this.f67330n == null) {
                        this.f67330n = new C19955bw();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67330n;
    }

    /* renamed from: z */
    public final C19908ad m56840z() {
        if (this.f67331o == null) {
            synchronized (this) {
                try {
                    if (this.f67331o == null) {
                        this.f67331o = new C19908ad();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return this.f67331o;
    }

    /* renamed from: a */
    public final void m56812a(View view) {
        C20023g c20023g = this.f67329m;
        if (c20023g == null) {
            this.f67329m = new C20023g(view, m56832r(), m56829o(), m56831q(), this);
        } else if (c20023g.f67803a) {
            C20023g.m57273a(view);
        }
    }

    /* renamed from: a */
    public final void m56813a(CriticalErrorListener criticalErrorListener) {
        this.f67321e = criticalErrorListener;
    }

    /* renamed from: a */
    public final void m56814a(QuantumMetric.Builder builder) {
        if (this.f67323g != null) {
            Log.e("QM Native SDK", "QM is already initialized, no need to call start");
            return;
        }
        synchronized (this) {
            try {
                if (this.f67323g != null) {
                    Log.e("QM Native SDK", "QM is already initialized, no need to call start");
                } else {
                    if (this.f67318b == null) {
                        this.f67318b = C20011dw.m57120a(builder);
                    }
                    C20008dt c20008dt = new C20008dt();
                    C20031k c20031k = new C20031k();
                    C20011dw c20011dw = new C20011dw(builder, new C20004dp(this), new C20047w(), new C20025h(this.f67318b), c20031k, c20008dt, m56829o());
                    this.f67323g = new C19986cz(c20011dw, c20008dt, c20031k);
                    c20011dw.m57154j();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public final void m56815a(String str) throws JSONException {
        this.f67323g.m56842a(str, m56827m(), m56834t(), this);
    }
}
