package p660v2;

import java.util.ArrayList;
import p660v2.C77131e;

/* compiled from: ChainHead.java */
/* renamed from: v2.c */
/* loaded from: classes.dex */
public class C77129c {

    /* renamed from: a */
    public C77131e f313242a;

    /* renamed from: b */
    public C77131e f313243b;

    /* renamed from: c */
    public C77131e f313244c;

    /* renamed from: d */
    public C77131e f313245d;

    /* renamed from: e */
    public C77131e f313246e;

    /* renamed from: f */
    public C77131e f313247f;

    /* renamed from: g */
    public C77131e f313248g;

    /* renamed from: h */
    public ArrayList<C77131e> f313249h;

    /* renamed from: i */
    public int f313250i;

    /* renamed from: j */
    public int f313251j;

    /* renamed from: k */
    public float f313252k = 0.0f;

    /* renamed from: l */
    public int f313253l;

    /* renamed from: m */
    public int f313254m;

    /* renamed from: n */
    public int f313255n;

    /* renamed from: o */
    public boolean f313256o;

    /* renamed from: p */
    public int f313257p;

    /* renamed from: q */
    public boolean f313258q;

    /* renamed from: r */
    public boolean f313259r;

    /* renamed from: s */
    public boolean f313260s;

    /* renamed from: t */
    public boolean f313261t;

    /* renamed from: u */
    public boolean f313262u;

    /* renamed from: v */
    public boolean f313263v;

    public C77129c(C77131e c77131e, int i14, boolean z14) {
        this.f313242a = c77131e;
        this.f313257p = i14;
        this.f313258q = z14;
    }

    /* renamed from: c */
    public static boolean m241919c(C77131e c77131e, int i14) {
        if (c77131e.m241989X() == 8 || c77131e.f313320Z[i14] != C77131e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i15 = c77131e.f313369y[i14];
        return i15 == 0 || i15 == 3;
    }

    /* renamed from: a */
    public void m241920a() {
        if (!this.f313263v) {
            m241921b();
        }
        this.f313263v = true;
    }

    /* renamed from: b */
    public final void m241921b() {
        int i14 = this.f313257p * 2;
        C77131e c77131e = this.f313242a;
        this.f313256o = true;
        C77131e c77131e2 = c77131e;
        boolean z14 = false;
        while (!z14) {
            this.f313250i++;
            C77131e[] c77131eArr = c77131e.f313296F0;
            int i15 = this.f313257p;
            C77131e c77131e3 = null;
            c77131eArr[i15] = null;
            c77131e.f313294E0[i15] = null;
            if (c77131e.m241989X() != 8) {
                this.f313253l++;
                C77131e.b bVarM242047u = c77131e.m242047u(this.f313257p);
                C77131e.b bVar = C77131e.b.MATCH_CONSTRAINT;
                if (bVarM242047u != bVar) {
                    this.f313254m += c77131e.m241953F(this.f313257p);
                }
                int iM241927f = this.f313254m + c77131e.f313317W[i14].m241927f();
                this.f313254m = iM241927f;
                int i16 = i14 + 1;
                this.f313254m = iM241927f + c77131e.f313317W[i16].m241927f();
                int iM241927f2 = this.f313255n + c77131e.f313317W[i14].m241927f();
                this.f313255n = iM241927f2;
                this.f313255n = iM241927f2 + c77131e.f313317W[i16].m241927f();
                if (this.f313243b == null) {
                    this.f313243b = c77131e;
                }
                this.f313245d = c77131e;
                C77131e.b[] bVarArr = c77131e.f313320Z;
                int i17 = this.f313257p;
                if (bVarArr[i17] == bVar) {
                    int i18 = c77131e.f313369y[i17];
                    if (i18 == 0 || i18 == 3 || i18 == 2) {
                        this.f313251j++;
                        float f14 = c77131e.f313292D0[i17];
                        if (f14 > 0.0f) {
                            this.f313252k += f14;
                        }
                        if (m241919c(c77131e, i17)) {
                            if (f14 < 0.0f) {
                                this.f313259r = true;
                            } else {
                                this.f313260s = true;
                            }
                            if (this.f313249h == null) {
                                this.f313249h = new ArrayList<>();
                            }
                            this.f313249h.add(c77131e);
                        }
                        if (this.f313247f == null) {
                            this.f313247f = c77131e;
                        }
                        C77131e c77131e4 = this.f313248g;
                        if (c77131e4 != null) {
                            c77131e4.f313294E0[this.f313257p] = c77131e;
                        }
                        this.f313248g = c77131e;
                    }
                    if (this.f313257p == 0) {
                        if (c77131e.f313365w != 0 || c77131e.f313371z != 0 || c77131e.f313285A != 0) {
                            this.f313256o = false;
                        }
                    } else if (c77131e.f313367x != 0 || c77131e.f313289C != 0 || c77131e.f313291D != 0) {
                        this.f313256o = false;
                    }
                    if (c77131e.f313328d0 != 0.0f) {
                        this.f313256o = false;
                        this.f313262u = true;
                    }
                }
            }
            if (c77131e2 != c77131e) {
                c77131e2.f313296F0[this.f313257p] = c77131e;
            }
            C77130d c77130d = c77131e.f313317W[i14 + 1].f313269f;
            if (c77130d != null) {
                C77131e c77131e5 = c77130d.f313267d;
                C77130d c77130d2 = c77131e5.f313317W[i14].f313269f;
                if (c77130d2 != null && c77130d2.f313267d == c77131e) {
                    c77131e3 = c77131e5;
                }
            }
            if (c77131e3 == null) {
                c77131e3 = c77131e;
                z14 = true;
            }
            c77131e2 = c77131e;
            c77131e = c77131e3;
        }
        C77131e c77131e6 = this.f313243b;
        if (c77131e6 != null) {
            this.f313254m -= c77131e6.f313317W[i14].m241927f();
        }
        C77131e c77131e7 = this.f313245d;
        if (c77131e7 != null) {
            this.f313254m -= c77131e7.f313317W[i14 + 1].m241927f();
        }
        this.f313244c = c77131e;
        if (this.f313257p == 0 && this.f313258q) {
            this.f313246e = c77131e;
        } else {
            this.f313246e = this.f313242a;
        }
        this.f313261t = this.f313260s && this.f313259r;
    }
}
