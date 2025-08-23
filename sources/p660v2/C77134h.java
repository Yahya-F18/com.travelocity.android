package p660v2;

import p502p2.C59327d;
import p502p2.C59332i;
import p660v2.C77130d;
import p660v2.C77131e;

/* compiled from: Guideline.java */
/* renamed from: v2.h */
/* loaded from: classes.dex */
public class C77134h extends C77131e {

    /* renamed from: L0 */
    public float f313453L0 = -1.0f;

    /* renamed from: M0 */
    public int f313454M0 = -1;

    /* renamed from: N0 */
    public int f313455N0 = -1;

    /* renamed from: O0 */
    public boolean f313456O0 = true;

    /* renamed from: P0 */
    public C77130d f313457P0 = this.f313310P;

    /* renamed from: Q0 */
    public int f313458Q0 = 0;

    /* renamed from: R0 */
    public int f313459R0 = 0;

    /* renamed from: S0 */
    public boolean f313460S0;

    /* compiled from: Guideline.java */
    /* renamed from: v2.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f313461a;

        static {
            int[] iArr = new int[C77130d.b.values().length];
            f313461a = iArr;
            try {
                iArr[C77130d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f313461a[C77130d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f313461a[C77130d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f313461a[C77130d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f313461a[C77130d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f313461a[C77130d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f313461a[C77130d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f313461a[C77130d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f313461a[C77130d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C77134h() {
        this.f313318X.clear();
        this.f313318X.add(this.f313457P0);
        int length = this.f313317W.length;
        for (int i14 = 0; i14 < length; i14++) {
            this.f313317W[i14] = this.f313457P0;
        }
    }

    /* renamed from: A1 */
    public void m242150A1(int i14) {
        if (i14 > -1) {
            this.f313453L0 = -1.0f;
            this.f313454M0 = -1;
            this.f313455N0 = i14;
        }
    }

    /* renamed from: B1 */
    public void m242151B1(float f14) {
        if (f14 > -1.0f) {
            this.f313453L0 = f14;
            this.f313454M0 = -1;
            this.f313455N0 = -1;
        }
    }

    /* renamed from: C1 */
    public void m242152C1(int i14) {
        if (this.f313458Q0 == i14) {
            return;
        }
        this.f313458Q0 = i14;
        this.f313318X.clear();
        if (this.f313458Q0 == 1) {
            this.f313457P0 = this.f313309O;
        } else {
            this.f313457P0 = this.f313310P;
        }
        this.f313318X.add(this.f313457P0);
        int length = this.f313317W.length;
        for (int i15 = 0; i15 < length; i15++) {
            this.f313317W[i15] = this.f313457P0;
        }
    }

    @Override // p660v2.C77131e
    /* renamed from: g */
    public void mo241908g(C59327d c59327d, boolean z14) {
        C77132f c77132f = (C77132f) m241965L();
        if (c77132f == null) {
            return;
        }
        C77130d c77130dMo242032o = c77132f.mo242032o(C77130d.b.LEFT);
        C77130d c77130dMo242032o2 = c77132f.mo242032o(C77130d.b.RIGHT);
        C77131e c77131e = this.f313322a0;
        boolean z15 = c77131e != null && c77131e.f313320Z[0] == C77131e.b.WRAP_CONTENT;
        if (this.f313458Q0 == 0) {
            c77130dMo242032o = c77132f.mo242032o(C77130d.b.TOP);
            c77130dMo242032o2 = c77132f.mo242032o(C77130d.b.BOTTOM);
            C77131e c77131e2 = this.f313322a0;
            z15 = c77131e2 != null && c77131e2.f313320Z[1] == C77131e.b.WRAP_CONTENT;
        }
        if (this.f313460S0 && this.f313457P0.m241935n()) {
            C59332i c59332iM185621q = c59327d.m185621q(this.f313457P0);
            c59327d.m185610f(c59332iM185621q, this.f313457P0.m241926e());
            if (this.f313454M0 != -1) {
                if (z15) {
                    c59327d.m185612h(c59327d.m185621q(c77130dMo242032o2), c59332iM185621q, 0, 5);
                }
            } else if (this.f313455N0 != -1 && z15) {
                C59332i c59332iM185621q2 = c59327d.m185621q(c77130dMo242032o2);
                c59327d.m185612h(c59332iM185621q, c59327d.m185621q(c77130dMo242032o), 0, 5);
                c59327d.m185612h(c59332iM185621q2, c59332iM185621q, 0, 5);
            }
            this.f313460S0 = false;
            return;
        }
        if (this.f313454M0 != -1) {
            C59332i c59332iM185621q3 = c59327d.m185621q(this.f313457P0);
            c59327d.m185609e(c59332iM185621q3, c59327d.m185621q(c77130dMo242032o), this.f313454M0, 8);
            if (z15) {
                c59327d.m185612h(c59327d.m185621q(c77130dMo242032o2), c59332iM185621q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f313455N0 == -1) {
            if (this.f313453L0 != -1.0f) {
                c59327d.m185608d(C59327d.m185598s(c59327d, c59327d.m185621q(this.f313457P0), c59327d.m185621q(c77130dMo242032o2), this.f313453L0));
                return;
            }
            return;
        }
        C59332i c59332iM185621q4 = c59327d.m185621q(this.f313457P0);
        C59332i c59332iM185621q5 = c59327d.m185621q(c77130dMo242032o2);
        c59327d.m185609e(c59332iM185621q4, c59332iM185621q5, -this.f313455N0, 8);
        if (z15) {
            c59327d.m185612h(c59332iM185621q4, c59327d.m185621q(c77130dMo242032o), 0, 5);
            c59327d.m185612h(c59332iM185621q5, c59332iM185621q4, 0, 5);
        }
    }

    @Override // p660v2.C77131e
    /* renamed from: h */
    public boolean mo241909h() {
        return true;
    }

    @Override // p660v2.C77131e
    /* renamed from: o */
    public C77130d mo242032o(C77130d.b bVar) {
        int i14 = a.f313461a[bVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            if (this.f313458Q0 == 1) {
                return this.f313457P0;
            }
            return null;
        }
        if ((i14 == 3 || i14 == 4) && this.f313458Q0 == 0) {
            return this.f313457P0;
        }
        return null;
    }

    @Override // p660v2.C77131e
    /* renamed from: p0 */
    public boolean mo241910p0() {
        return this.f313460S0;
    }

    @Override // p660v2.C77131e
    /* renamed from: q0 */
    public boolean mo241911q0() {
        return this.f313460S0;
    }

    @Override // p660v2.C77131e
    /* renamed from: s1 */
    public void mo242044s1(C59327d c59327d, boolean z14) {
        if (m241965L() == null) {
            return;
        }
        int iM185627y = c59327d.m185627y(this.f313457P0);
        if (this.f313458Q0 == 1) {
            m242034o1(iM185627y);
            m242036p1(0);
            m241970N0(m241965L().m242053x());
            m242028m1(0);
            return;
        }
        m242034o1(0);
        m242036p1(iM185627y);
        m242028m1(m241965L().m241991Y());
        m241970N0(0);
    }

    /* renamed from: t1 */
    public C77130d m242153t1() {
        return this.f313457P0;
    }

    /* renamed from: u1 */
    public int m242154u1() {
        return this.f313458Q0;
    }

    /* renamed from: v1 */
    public int m242155v1() {
        return this.f313454M0;
    }

    /* renamed from: w1 */
    public int m242156w1() {
        return this.f313455N0;
    }

    /* renamed from: x1 */
    public float m242157x1() {
        return this.f313453L0;
    }

    /* renamed from: y1 */
    public void m242158y1(int i14) {
        this.f313457P0.m241941t(i14);
        this.f313460S0 = true;
    }

    /* renamed from: z1 */
    public void m242159z1(int i14) {
        if (i14 > -1) {
            this.f313453L0 = -1.0f;
            this.f313454M0 = i14;
            this.f313455N0 = -1;
        }
    }
}
